@echo off
chcp 65001 >nul
echo 停止所有 PinDou Mall 服务...
docker-compose down
echo.
echo 所有服务已停止！
echo.
echo 如需清除数据，请手动删除以下目录：
echo   - mysql-data/
echo   - redis-data/
echo   - nacos-data/
echo   - kafka-data/
echo   - es-data/
echo   - minio-data/
echo.
pause
