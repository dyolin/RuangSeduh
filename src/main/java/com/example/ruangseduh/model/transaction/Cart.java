package com.example.ruangseduh.model.transaction;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class Cart {
    private int id;
    @NonNull private int productId;
    @NonNull private int userId;
}
