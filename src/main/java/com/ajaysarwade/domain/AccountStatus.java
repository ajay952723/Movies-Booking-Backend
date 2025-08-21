package com.ajaysarwade.domain;

public enum AccountStatus {
    PENDING_VERIFICATION, // Account is created but not yet verified
    ACTIVE, // Account is active and in good standing
    SUSPENDED, // Account is temporarily suspended, possible due to violation
    DEACTIVATED, // Account is deactivated, user may have chosen to deactivated
    BANNED, // Account is permanently banned due to server violation
    CLOSED // Account is permanently close, possibly at user request
}
