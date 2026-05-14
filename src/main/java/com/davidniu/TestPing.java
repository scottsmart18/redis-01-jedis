package com.davidniu;

import redis.clients.jedis.Jedis;

public class TestPing {
    public static void main(String[] args) {
        // 1. 创建 Jedis 对象，连接 Redis 服务器
        // 注意：如果 Redis 服务器不在本地，需替换 "localhost" 为服务器 IP 地址
        Jedis jedis = new Jedis("localhost", 6379); // 默认端口是 6379

        // 2. 使用 ping 命令测试连接
        String response = jedis.ping();

        // 3. 输出响应结果
        System.out.println("Ping Response: " + response); // 应该输出 "PONG"

        // 4. 关闭 Jedis 连接
        jedis.close();
    }
}
