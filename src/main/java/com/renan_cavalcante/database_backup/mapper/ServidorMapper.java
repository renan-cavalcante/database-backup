package com.renan_cavalcante.database_backup.mapper;

import com.renan_cavalcante.database_backup.domain.dto.ServidorDTO;
import com.renan_cavalcante.database_backup.domain.dto.ServidorResponseDTO;
import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ServidorMapper {


    Servidor toEntity(ServidorDTO dto);


    ServidorResponseDTO toResponseDTO(Servidor servidor);
}
