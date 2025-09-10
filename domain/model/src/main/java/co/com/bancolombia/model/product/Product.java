package co.com.bancolombia.model.product;
import lombok.*;
//import lombok.NoArgsConstructor;


//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Data
public class Product {
    private String name;
    private Integer stock;
}
