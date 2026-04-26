package org.example;

// MyBatis 整合 Spring Boot 的核心注解
// 作用：告诉 Spring 去哪里扫描 Mapper 接口（DAO 层接口）
// Spring 会自动为这些接口创建代理对象，并放入 IoC 容器
// 你可以直接使用 @Autowired 注入 Mapper 对象
import org.mybatis.spring.annotation.MapperScan;

// Spring Boot 的核心启动类注解（组合注解）
// 它包含了以下三个核心注解：
//   1. @SpringBootConfiguration - 标记这是一个配置类
//   2. @EnableAutoConfiguration - 开启自动配置（根据 pom.xml 依赖自动配置框架）
//   3. @ComponentScan - 扫描当前包及子包的组件（@Service、@Controller、@Repository 等）
import org.springframework.boot.SpringApplication;

// 标记这是一个 Spring Boot 应用程序
// 加上这个注解后，Spring Boot 会自动读取 application.yml、自动配置 DataSource、自动创建 IoC 容器等
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ============================================
// 以下是你已经删除的 DataSource 手动配置代码（不会再用到，仅供参考）
// ============================================
// 如果你想手动配置数据源，需要导入下面的包
// 但 Spring Boot + application.yml 可以自动配置，不需要手动写
// import org.springframework.context.annotation.Bean;
// import org.springframework.jdbc.datasource.DriverManagerDataSource;
// import javax.sql.DataSource;

/**
 * Spring Boot 项目启动类（主类）
 * 
 * 作用：这是整个 Spring Boot 应用程序的入口，启动内嵌的 Tomcat 服务器，
 *       加载所有配置，扫描并注册 Bean，最终让项目运行起来。
 * 
 * 你可以把它理解为：整个项目的“总开关”或“总指挥”。
 * 没有它，Spring Boot 项目跑不起来。
 */
@SpringBootApplication
@MapperScan("org.example.mapper")
public class Main {

    /**
     * main 方法是 Java 程序的固定入口。
     * SpringApplication.run() 会做以下几件核心事情：
     * 1. 启动内嵌的 Tomcat（不需要单独部署到 Tomcat 服务器）
     * 2. 读取 application.yml 配置文件
     * 3. 扫描当前包及子包下的注解（@Service、@Controller、@Mapper 等）
     * 4. 创建并管理所有 Bean（IoC 容器）
     * 5. 启动后，项目就处于等待请求的状态
     */
    public static void main(String[] args) {
        // 这行代码启动 Spring Boot 应用程序
        // Main.class 告诉 Spring Boot 从当前类开始扫描
        SpringApplication.run(Main.class, args);
    }
}