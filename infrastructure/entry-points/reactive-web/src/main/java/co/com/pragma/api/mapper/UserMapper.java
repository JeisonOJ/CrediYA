package co.com.pragma.api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.com.pragma.api.dto.UserRequest;
import co.com.pragma.api.dto.UserResponse;
import co.com.pragma.model.user.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toDomain(UserRequest userRequest);

    UserResponse toResponse(User user);

}
