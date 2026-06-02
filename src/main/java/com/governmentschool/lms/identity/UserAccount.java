package com.governmentschool.lms.identity;

public record UserAccount(String id, String displayName, Role role, boolean active) {
}

