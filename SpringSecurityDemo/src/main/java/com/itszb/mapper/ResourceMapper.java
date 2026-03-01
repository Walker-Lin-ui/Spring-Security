package com.itszb.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ResourceMapper {
    @Select("select r.authority from user_role ur" +
            " left join role_resource rr on ur.role_id=rr.role_id" +
            " left join resource r on rr.resource_id=r.id" +
            " where ur.user_id=#{uid}")
    List<String> getAuthorities(Long uid);
}
