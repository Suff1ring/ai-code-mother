package com.suff.aicodemotherbackend.generator;

import cn.hutool.core.lang.Dict;
import cn.hutool.setting.yaml.YamlUtil;
import com.mybatisflex.codegen.Generator;
import com.mybatisflex.codegen.config.GlobalConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.util.Map;

/**
 * 这是 MyBatis-Flex 的【代码自动生成器】
 * 作用：你只需要写个表名，它自动帮你生成全套后端代码：Entity、Mapper、Service、Controller、Xml
 */
public class MyBatisCodeGenerator {

    /**
     * 【重要配置】需要生成代码的数据库表名
     * 可以填写多个，例如：{"user", "order", "product"}
     */
    private static final String[] TABLE_NAMES = {"chat_history"};

    public static void main(String[] args) {
        // 1. 从项目的 application.yml 配置文件中，自动读取数据库连接信息
        Dict dict = YamlUtil.loadByPath("application.yml");

        // 2. 获取 spring.datasource 下的数据库配置
        Map<String, Object> dataSourceConfig = dict.getByPath("spring.datasource");

        // 3. 读取数据库连接地址、用户名、密码
        String url = String.valueOf(dataSourceConfig.get("url"));
        String username = String.valueOf(dataSourceConfig.get("username"));
        String password = String.valueOf(dataSourceConfig.get("password"));

        // 4. 创建数据源（连接数据库）
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(url);        // 设置数据库连接URL
        dataSource.setUsername(username);  // 设置数据库账号
        dataSource.setPassword(password);  // 设置数据库密码

        // 5. 获取代码生成的配置信息（自定义生成规则）
        GlobalConfig globalConfig = createGlobalConfig();

        // 6. 创建代码生成器对象，传入数据源和配置
        Generator generator = new Generator(dataSource, globalConfig);

        // 7. 【执行】开始自动生成代码
        generator.generate();
    }

    /**
     * 代码生成器的详细配置
     * 配置：生成哪些文件、包名、作者、是否启用Lombok等
     */
    public static GlobalConfig createGlobalConfig() {
        // 1. 创建全局配置对象
        GlobalConfig globalConfig = new GlobalConfig();

        // 2. 包路径配置：生成的代码放在哪个包下
        globalConfig.getPackageConfig()
                // 【重要】生成代码的根包名（建议改成你自己的项目包名）
                .setBasePackage("com.suff.aicodemotherbackend");

        // 3. 生成策略配置：哪些表、逻辑删除字段、是否覆盖文件等
        globalConfig.getStrategyConfig()
                // 只给配置的 TABLE_NAMES 表生成代码
                .setGenerateTable(TABLE_NAMES)
                // 数据库逻辑删除字段名（默认isDelete，和实体类对应）
                .setLogicDeleteColumn("isDelete");

        // 4. Entity 实体类配置
        globalConfig.enableEntity()
                // 启用Lombok注解（@Data、@NoArgsConstructor...）
                .setWithLombok(true)
                // 使用的JDK版本
                .setJdkVersion(21);

        // 5. 开启生成 Mapper 接口
        globalConfig.enableMapper();

        // 6. 开启生成 Mapper.xml 文件
        globalConfig.enableMapperXml();

        // 7. 开启生成 Service 接口
        globalConfig.enableService();

        // 8. 开启生成 Service 实现类
        globalConfig.enableServiceImpl();

        // 9. 开启生成 Controller 控制器
        globalConfig.enableController();

        // 10. 文档注释配置（生成代码的作者、版本等信息）
        globalConfig.getJavadocConfig()
                // 设置作者名称
                .setAuthor("suff")
                // 设置版本信息，这里为空
                .setSince("");

        // 返回配置好的全局配置
        return globalConfig;
    }
}
