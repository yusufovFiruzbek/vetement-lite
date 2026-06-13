package com.vetement.lite.model;

/**
 * Application roles used for RBAC. Spring Security authorities are derived as
 * "ROLE_" + name(), e.g. ROLE_USER and ROLE_ADMIN.
 */
public enum Role {
    USER,
    ADMIN
}
