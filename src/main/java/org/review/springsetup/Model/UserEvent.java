package org.review.springsetup.Model;

import lombok.Data;

@Data  // Lombok or manual getters/setters
public class UserEvent {
    private Long userId;
    private String action;  // "CREATED", "UPDATED"
    private String email;
}
