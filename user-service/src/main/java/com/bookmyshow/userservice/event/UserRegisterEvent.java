package com.bookmyshow.userservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterEvent {
    private Long userId;
    private String name;
    private String email;
}
