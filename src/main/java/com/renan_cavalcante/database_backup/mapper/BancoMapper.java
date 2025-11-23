package com.renan_cavalcante.database_backup.mapper;

import com.renan_cavalcante.database_backup.domain.dto.BancoDTO;
import com.renan_cavalcante.database_backup.domain.dto.BancoResponseDTO;
import com.renan_cavalcante.database_backup.domain.entity.Banco;
import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface BancoMapper {


    @Mapping(source = "servidor.id", target = "servidorId")
    @Mapping(source = "servidor.nome", target = "servidorNome")
    BancoResponseDTO toResponseDTO(Banco banco);

    @Mapping(source = "servidorId", target = "servidor", qualifiedByName = "mapServidorId")
    Banco toEntity(BancoDTO dto);


    @Named("mapServidorId")
    default Servidor mapServidorId(Long servidorId) {
        if (servidorId == null) return null;
        Servidor s = new Servidor();
        s.setId(servidorId);
        return s;
    }

}
