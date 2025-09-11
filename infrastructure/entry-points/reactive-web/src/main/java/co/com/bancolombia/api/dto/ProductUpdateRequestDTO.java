package co.com.bancolombia.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductUpdateRequestDTO {

    @NotBlank(message = "id property is required")
    private String id;

    private String name;

    private Integer stock;
}
