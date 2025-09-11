package co.com.bancolombia.dynamodb.mapper;

import co.com.bancolombia.dynamodb.entity.BranchOfficeEntity;
import co.com.bancolombia.model.branchoffice.BranchOffice;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BranchOfficeDynamoMapper {
    BranchOfficeEntity toEntity(BranchOffice model);
    BranchOffice toModel(BranchOfficeEntity entity);

    List<BranchOfficeEntity> toEntityList(List<BranchOffice> modelList);
    List<BranchOffice> toModelList(List<BranchOfficeEntity> entityList);
}
