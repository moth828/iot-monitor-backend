package com.example.iotmonitorbackend.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.iotmonitorbackend.entity.Device;

/**
 * 设备表的数据访问接口
 * 继承 BaseMapper<Device> 后，就自动拥有增删改查方法，不用自己写 SQL
 */
public interface DeviceMapper extends BaseMapper<Device> {
}