package com.example.ruangseduh.model.user;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class User {
    private int id;
    @NonNull private String username;
    @NonNull private String password;
    @NonNull private String role;
}
