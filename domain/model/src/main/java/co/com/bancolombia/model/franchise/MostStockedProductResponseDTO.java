package co.com.bancolombia.model.franchise;

import co.com.bancolombia.model.product.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MostStockedProductResponseDTO {
    private String branchOfficeId;
    private String branchOfficeName;
    private Product mostStockedProduct;
}
