package com.fpt.scms.common;

public interface Constants {
    interface ROLE {
        String ADMIN = "ROLE_ADMIN";
        String USER = "ROLE_USER";
        String PM = "ROLE_PM";
        String LEADER = "ROLE_LEADER";
        String STAFF = "ROLE_STAFF";
        String TRAINER = "ROLE_TEACHER";
        String STUDENT = "ROLE_STUDENT";
        String REVIEWER = "ROLE_REVIEWER";
        String ACADEMIC_STAFF = "ROLE_ACADEMIC_STAFF";
        String DEP_LEADER = "ROLE_HEADOFDEPARTMENT";
    }
    interface UserStatus {
        String ACTIVE = "ACTIVE";
        String INACTIVE = "INACTIVE";
        String LOCKED = "LOCKED";
    }
}
