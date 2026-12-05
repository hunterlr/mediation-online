package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.Version;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 * 
 * @author ruoyi
 */
public interface VersionMapper {


    /**
     * 选择对应角色用户信息
     * @param
     * @return
     */
    public Version getVers(@Param("name") String name);
}
