package com.example.ruangseduh.model.product;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class ProductDTO {
    private int id;
    @NonNull private String productName;
    @NonNull private int productQuantity;
    @NonNull private double productPrice;
    @NonNull private String productType;
    @NonNull private String productDescription;
    @NonNull private MultipartFile productImage;
}
