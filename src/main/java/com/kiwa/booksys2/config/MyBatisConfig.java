package com.kiwa.booksys2.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver; // 必须导入这个

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;

@Configuration
public class MyBatisConfig {

	@Bean
	MybatisSqlSessionFactoryBean sqlSessionFactory(DataSource dataSource) throws Exception {
		MybatisSqlSessionFactoryBean factoryBean = new MybatisSqlSessionFactoryBean();
		factoryBean.setDataSource(dataSource);

		// 1. 扫描 XML
		PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
		factoryBean.setMapperLocations(resolver.getResources("classpath:mapper/*.xml"));

		// 2. 创建并设置 MP 的核心配置对象
		MybatisConfiguration configuration = new MybatisConfiguration();
		// 开启控制台 SQL 日志
		configuration.setLogImpl(org.apache.ibatis.logging.stdout.StdOutImpl.class);
		// 开启驼峰命名转换 (例如：数据库 user_name -> 实体类 userName)
		configuration.setMapUnderscoreToCamelCase(true);
		factoryBean.setConfiguration(configuration);

		// 3. 别名包扫描（这样 XML 里的 ResultType 就可以直接写 Book 而不用写全路径）
		factoryBean.setTypeAliasesPackage("com.kiwa.booksys2.domain");

		// 4. 注入插件（分页等）
		factoryBean.setPlugins(mybatisPlusInterceptor());

		return factoryBean;
	}

	@Bean
	MybatisPlusInterceptor mybatisPlusInterceptor() {
		MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
		interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
		return interceptor;
	}
}