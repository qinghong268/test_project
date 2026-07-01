# 新人学习打卡系统

## 环境

MySQL、Redis、RocketMQ(NameServer 9876)

## 启动

1. 执行 init.sql

2. mvn spring-boot:run

## 主要接口

- GET/POST /employees（POST 注册不需 X-User-Id）

- GET /tasks（需 X-User-Id）

- GET/POST /completions（需 X-User-Id）

## 知识点

MVC、@Transactional、AOP、拦截器、Redis 缓存/锁、RocketMQ