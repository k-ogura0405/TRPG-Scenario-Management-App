package com.example.trpgscenariomanagementapp.mapper;

import com.example.trpgscenariomanagementapp.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    User findByUsername(@Param("username") String username);
}