package co.com.bancolombia.api.mapper;

import co.com.bancolombia.api.dto.FranchiseRequestDTO;
import co.com.bancolombia.model.franchise.Franchise;
import org.springframework.stereotype.Component;

@Component
public class FranchiseMapper {

    public Franchise toFranchise(FranchiseRequestDTO dto) {
        Franchise franchise = new Franchise();
        franchise.setName(dto.getName());
        return franchise;
    }
}
