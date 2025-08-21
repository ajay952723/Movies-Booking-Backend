package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.config.JwtProvider;
import com.ajaysarwade.domain.USER_ROLE;
import com.ajaysarwade.exception.UserAlreadyExistsException;
import com.ajaysarwade.model.Cart;
import com.ajaysarwade.model.User;
import com.ajaysarwade.model.VerificationCode;
import com.ajaysarwade.repository.CartRepository;
import com.ajaysarwade.repository.UserRepository;
import com.ajaysarwade.repository.VerificationCodeRepository;
import com.ajaysarwade.request.LoginRequest;
import com.ajaysarwade.request.SignupRequest;
import com.ajaysarwade.response.AuthResponse;
import com.ajaysarwade.service.AuthService;
import com.ajaysarwade.service.EmailService;
import com.ajaysarwade.service.OtpService;
import com.ajaysarwade.util.OtpUtil;
import  lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CartRepository cartRepository;
    private final JwtProvider jwtProvider;
    private final VerificationCodeRepository verificationCodeRepository;
    private final EmailService emailService;
    private final OtpService otpService;


    private static final long OTP_EXPIRY_TIME_MS = 10 * 60 * 1000; // 10 minutes
    private static final String SIGNIN_PREFIX = "signin_";

    @Override
    public void sendLoginOtp(String email, USER_ROLE role) throws Exception {
        boolean isLogin = false;

        if (email.startsWith(SIGNIN_PREFIX)) {
            isLogin = true;
            email = email.substring(SIGNIN_PREFIX.length());
        }

        if (role != USER_ROLE.ROLE_USER && role != USER_ROLE.ROLE_ADMIN) {
            throw new IllegalArgumentException("Only USER and ADMIN roles are supported.");
        }

        Optional<User> user = userRepository.findByEmail(email);
        if (isLogin && user == null) {
            throw new Exception(role.name() + " not found with email: " + email);
        }
        if (!isLogin && user != null) {
            throw new Exception(role.name() + " already exists with email: " + email);
        }


        VerificationCode existing = verificationCodeRepository.findByEmail(email);
        if (existing != null) {
            verificationCodeRepository.delete(existing);
        }

        String otp = OtpUtil.generatedOtp();
        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setOtp(otp);
        verificationCode.setEmail(email);
        verificationCode.setExpiryTime(System.currentTimeMillis() + OTP_EXPIRY_TIME_MS);
        verificationCodeRepository.save(verificationCode);

        // Updated subject and body for movie ticket app
        String subject = "🎬 MovieTicketApp Login/Signup OTP";
        String text = String.format(
                "Hello Movie Buff,\n\nYour OTP for login/signup is: %s\nThis OTP is valid for 10 minutes.\n\n" +
                        "Enjoy booking your favorite movies hassle-free!\n\n- MovieTicketApp Team",
                otp
        );

        emailService.sendVerificationOtpEmail(email, otp, subject, text);
    }




    @Override
    public String createUser(SignupRequest req) {

        VerificationCode verificationCode = verificationCodeRepository.findByEmail(req.getEmail());
        if (verificationCode == null || !verificationCode.getOtp().equals(req.getOtp())) {
            throw new IllegalArgumentException("Invalid or expired OTP for email: " + req.getEmail());
        }

        if (verificationCode.getExpiryTime() < System.currentTimeMillis()) {
            throw new IllegalArgumentException("OTP has expired.");
        }

        Optional<User> existingUser = userRepository.findByEmail(req.getEmail());
        if (existingUser != null) {
            throw new UserAlreadyExistsException("User already exists with email: " + req.getEmail());
        }



        // Create new user
        User createdUser = new User();
        createdUser.setEmail(req.getEmail());
        createdUser.setFirstName(req.getFirstName());
        createdUser.setRole(USER_ROLE.ROLE_USER);
        createdUser.setPhone("8997469885");  // Use mobile from request
        createdUser.setPassword(passwordEncoder.encode(req.getOtp()));  // Use actual password, not OTP

        User savedUser = userRepository.save(createdUser);

        // Create user cart
        Cart cart = new Cart();
        cart.setUser(savedUser);
        cartRepository.save(cart);

        // Authenticate user and generate JWT token
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + USER_ROLE.ROLE_USER.name()));
        Authentication authentication = new UsernamePasswordAuthenticationToken(req.getEmail(), null, authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return jwtProvider.generateToken(authentication);
    }

    @Override
    public AuthResponse signing(LoginRequest request) throws Exception {
        String email = request.getEmail();
        String otp = request.getOtp();
        USER_ROLE role = request.getRole();

        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            throw new Exception("No user found with email: " + email);
        }

        User user = userOpt.get();

        if (!user.getRole().equals(role)) {
            throw new Exception("Email is not registered as " + role.name());
        }

        // Validate OTP (you should have stored OTP somewhere securely, e.g., Redis, DB, etc.)
        if (!otpService.verifyOtp(email, otp)) {
            throw new Exception("Invalid OTP");
        }

        String jwt = jwtProvider.generateToken(user.getEmail(), user.getRole());
        AuthResponse response = new AuthResponse();
        response.setJwt(jwt);
        response.setMessage("Login successful");
        response.setRole(user.getRole());

        return response;
    }




}
