package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.MovementsView;
import com.mycompany.myapp.service.dto.MovementsViewDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MovementsView} and its DTO {@link MovementsViewDTO}.
 */
@Mapper(componentModel = "spring")
public interface MovementsViewMapper extends EntityMapper<MovementsViewDTO, MovementsView> {}
