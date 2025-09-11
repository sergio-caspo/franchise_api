package co.com.bancolombia.api.mapper;

import co.com.bancolombia.api.dto.BranchOfficeRequestDTO;
import co.com.bancolombia.model.branchoffice.BranchOffice;
import org.springframework.stereotype.Component;

@Component
public class BranchOfficeMapper {

    public BranchOffice toBranchOffice(BranchOfficeRequestDTO branchOfficeRequestDTO) {
        BranchOffice branchOffice = new BranchOffice();
        branchOffice.setName(branchOfficeRequestDTO.getName());
        return branchOffice;
    }
}
