@echo off
chcp 65001 >nul
echo ========================================
echo   PinDou Mall 开发环境启动脚本
echo ========================================
echo.

echo [1/2] 启动基础设施服务 (MySQL, Redis, Nacos, Kafka, ES, MinIO)...
docker-compose up -d mysql redis nacos kafka elasticsearch minio

echo.
echo [等待] 基础设施启动中，请等待约 60 秒...
timeout /t 60 /nobreak >nul

echo.
echo [2/2] 基础设施已启动完成！
echo.
echo ========================================
echo   服务访问地址：
echo ========================================
echo   MySQL:         localhost:3306 (root/root123456)
echo   Redis:         localhost:6379 (密码: redis123456)
echo   Nacos:         http://localhost:8848/nacos (nacos/nacos)
echo   Kafka:         localhost:9092
echo   Elasticsearch: http://localhost:9200
echo   MinIO:         http://localhost:9001 (admin/admin123456)
echo   Kibana:        http://localhost:5601
echo ========================================
echo.
echo 接下来您可以：
echo   1. 使用 IDEA 运行各微服务
echo   2. 或使用 mvn spring-boot:run 启动服务
echo.
pause
