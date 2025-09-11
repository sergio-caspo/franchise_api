package co.com.bancolombia.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BranchOfficeRequestDTO {

    @NotBlank(message = "name property is required")
    private String name;
}