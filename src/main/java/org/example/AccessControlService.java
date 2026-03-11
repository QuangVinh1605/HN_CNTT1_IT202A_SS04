package org.example;

public class AccessControlService {
    public boolean canPerformAction(User user, Action action) {
        if (user == null || action == null) return false;

        return switch (user.getRole()) {
            case ADMIN -> true;
            case MODERATOR -> action != Action.DELETE_USER;
            case USER -> action == Action.VIEW_PROFILE;
        };
    }
}