# Day 1 复盘

## 我昨天完成了什么

1. 理解 D:\code\iot-monitor-backend\src\main\java\com\example\iotmonitorbackend\entity\Device.java 的代码
2. 修改数据库数据
3. 理解接口继承了数据库访问数据的依赖

## 一个请求经过哪些层

浏览器-controller-mapper-entity

## 每层分别负责什么

| 角色 | 你项目里的文件 | 它负责什么（自己写） |
|------|--------------|-------------------|
| Controller | DeviceController.java | 接受和响应浏览器请求 |
| Mapper | DeviceMapper.java | 访问 MySQL 数据 |
| Entity | Device.java | 获取 MySQL 数据 |
| MySQL | device 表 | 数据库 |
| Git | | |

## 今天做的小实验

我在 DBeaver 里把 DEV-002 的 device_name 从"智能电表-A1"改成"智能电表-测试改"，提交后刷新接口，返回的 JSON 里名字也跟着变了。

这说明：直接在数据库修改，不用动代码就可以修改。

## 目前还不理解的地方

1. import 很多行不知道有什么用
2. 看不懂 DeviceController
