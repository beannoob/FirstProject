# 编译并运行Spring Boot应用程序的脚本

# 设置工作目录为项目根目录
$projectDir = (Get-Location).Path
Write-Host "项目目录: $projectDir"

# 输出一些基本信息来检查环境
Write-Host "Java版本:" 
java -version

Write-Host "正在查找编译后的class文件..."
# 检查SpringBootDemoApplication类是否存在
$mainClassFile = "$projectDir\out\production\classes\org\example\SpringBootDemoApplication.class"
if (Test-Path $mainClassFile) {
    Write-Host "找到主类文件: $mainClassFile"
    
    # 尝试运行应用程序
    Write-Host "正在运行Spring Boot应用程序..."
    try {
        java -cp "$projectDir\out\production\classes;$projectDir\lib\*" org.example.SpringBootDemoApplication
    } catch {
        Write-Host "运行失败: $_"
    }
} else {
    Write-Host "未找到编译后的主类文件，请确保已经编译项目"
    # 提供一些编译建议
    Write-Host "可以尝试使用以下命令编译项目："
    Write-Host "javac -d out\production\classes -cp lib\* src\main\java\org\example\SpringBootDemoApplication.java"
}
