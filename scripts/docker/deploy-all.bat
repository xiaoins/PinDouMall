@echo off
chcp 65001 >nul
echo ========================================
echo   PinDou Mall 完整部署脚本
echo   (包含所有微服务的 Docker 部署)
echo ========================================
echo.

echo [1/4] 使用 Maven 打包所有模块...
cd /d %~dp0\..\..
call mvn clean package -DskipTests
if %errorlevel% neq 0 (
    echo [错误] Maven 打包失败，请检查代码！
    pause
    exit /b 1
)

echo.
echo [2/4] 返回 docker 目录...
cd /d %~dp0

echo.
echo [3/4] 启动基础设施...
docker-compose up -d mysql redis nacos kafka elasticsearch minio kibana

echo.
echo [等待] 等待基础设施就绪 (90秒)...
timeout /t 90 /nobreak >nul

echo.
echo [4/4] 构建并启动所有微服务...
docker-compose up -d --build

echo.
echo ========================================
echo   部署完成！服务访问地址：
echo ========================================
echo   API 网关:      http://localhost:8080
echo   Nacos 控制台:  http://localhost:8848/nacos
echo   Kibana:        http://localhost:5601
echo   MinIO 控制台:  http://localhost:9001
echo ========================================
echo.
echo 使用 docker-compose logs -f [服务名] 查看日志
echo 使用 docker-compose ps 查看服务状态
echo.
pause
