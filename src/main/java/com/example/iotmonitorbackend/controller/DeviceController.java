package com.example.iotmonitorbackend.controller;

import com.example.iotmonitorbackend.entity.Device;
import com.example.iotmonitorbackend.mapper.DeviceMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 设备接口：对外提供设备数据的增删改查
 */
@RestController
@RequestMapping("/api")
public class DeviceController {

    // 注入 Mapper：Spring 自动把 DeviceMapper 对象传进来
    private final DeviceMapper deviceMapper;

    public DeviceController(DeviceMapper deviceMapper) {
        this.deviceMapper = deviceMapper;
    }

    /**
     * GET /api/devices
     * 查询所有设备
     */
    @GetMapping("/devices")
    public List<Device> list() {
        return deviceMapper.selectList(null);
    }

    /**
     * GET /api/devices/{id}
     * 按 id 查询单台设备
     * {id} 是路径变量，@PathVariable 把它取出来传给方法参数
     */
    @GetMapping("/devices/{id}")
    public Device getById(@PathVariable Long id) {
        // selectById 是 BaseMapper 自带的现成方法，按主键查，不用写 SQL
        return deviceMapper.selectById(id);
    }

    /**
     * POST /api/devices
     * 新增一台设备
     */
    @PostMapping("/devices")
    public Device add(@RequestBody Device device) {
        deviceMapper.insert(device);
        return device;
    }
}
