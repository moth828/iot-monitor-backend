package com.example.iotmonitorbackend.controller;

import com.example.iotmonitorbackend.entity.Device;
import com.example.iotmonitorbackend.mapper.DeviceMapper;
import org.springframework.web.bind.annotation.GetMapping;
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
     * 查询所有设备，selectList(null) 表示不加任何条件、查全部
     */
    @GetMapping("/devices")
    public List<Device> list() {
        return deviceMapper.selectList(null);
    }

    /**
     * POST /api/devices
     * 新增一台设备
     * @RequestBody 表示把请求体里的 JSON 自动转成 Device 对象
     */
    @PostMapping("/devices")
    public Device add(@RequestBody Device device) {
        // insert 执行插入，并自动把生成的 id 回填到 device 对象
        deviceMapper.insert(device);
        return device;
    }
}
