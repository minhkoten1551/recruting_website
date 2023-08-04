package com.internship.jobportal.mapper;

import com.internship.jobportal.dto.auth.PermissionDto;
import com.internship.jobportal.model.auth.Permission;
import com.internship.jobportal.model.contanst.Action;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.ArrayList;
import java.util.List;

import static java.util.stream.Collectors.*;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    @Mapping(source = "resource", target = "resource")
    @Mapping(source = "actions", target = "actions")
    PermissionDto toDto(String resource, List<Action> actions);
    @Named("toPermissionDtoList")
    default List<PermissionDto> toPermissionDtoList(List<Permission> permissions){
        var permissionByResource = permissions.stream()
                .collect(
                        groupingBy(
                                Permission::getResource,
                                mapping(
                                        Permission::getAction,
                                        toList()
                                )
                        )
                );
        List<PermissionDto> result = new ArrayList<>();
        permissionByResource.forEach(
                (resource, actions) -> {
                    result.add(toDto(resource, actions));
                }
        );
        return result;
    }
}
