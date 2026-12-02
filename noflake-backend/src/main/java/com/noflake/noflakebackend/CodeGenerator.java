package com.noflake.noflakebackend;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import java.util.Collections;

public class CodeGenerator {
    public static void main(String[] args) {
        FastAutoGenerator.create("jdbc:mysql://localhost:3306/no_flake?serverTimezone=Asia/Shanghai", "root", "527134")
                .globalConfig(builder -> {
                    builder.author("qimengdan") // 设置作者
                            .outputDir(System.getProperty("user.dir") + "/src/main/java"); // 指定输出目录
                })
                .packageConfig(builder -> {
                    builder.parent("com.noflake.noflakebackend") // 设置父包名
                            .mapper("mapper")
                            .entity("entity")
                            .service("service")
                            .controller("controller")
                            .pathInfo(Collections.singletonMap(OutputFile.xml, System.getProperty("user.dir") + "/src/main/resources/mapper")); // 设置 mapperXml 生成路径
                })
                .strategyConfig(builder -> {
                    builder.addInclude("user", "habit", "goal", "check_in_record") // 设置需要生成的表名
                            .entityBuilder().enableLombok() // 开启 lombok
                            .controllerBuilder().enableRestStyle(); // 开启 RestController
                })
                .templateEngine(new FreemarkerTemplateEngine())
                .execute();
        System.out.println("====== 代码生成完毕！ ======");
    }
}