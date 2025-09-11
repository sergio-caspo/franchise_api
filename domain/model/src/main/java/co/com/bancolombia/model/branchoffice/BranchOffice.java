package co.com.bancolombia.model.branchoffice;
import co.com.bancolombia.model.product.Product;
import lombok.*;
//import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class BranchOffice {
    private String id;
    private String name;
    private List<Product> products;
    //private String franchiseId;
}
