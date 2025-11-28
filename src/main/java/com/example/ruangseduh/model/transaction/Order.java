package com.example.ruangseduh.model.transaction;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class Order {
    private int id;
    @NonNull private int userId;
    @NonNull private String status;
}
