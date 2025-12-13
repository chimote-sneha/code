package com.info.SpringJDBC;

import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableJpaRepositories(basePackages = "com.info.SpringJDBC.repo")
@Configuration
@ComponentScan(basePackages = "com.info.SpringJDBC.service")
@EnableTransactionManagement

public class JavaConfig {

    @Bean
    public DriverManagerDataSource getDataSource(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.driver");
        dataSource.setUrl("jdbc://localhost:3306//mysql/spring_db");
        dataSource.setUsername("root");
        dataSource.setPassword(" ");
        return dataSource;
    }
    
    @Bean(name = "entityManagerFactory")
    public LocalContainerEntityManagerFactoryBean getFatory(DriverManagerDataSource dataSource) {
    	 LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
    	 factory.setPackagesToScan("com.info.SpringJDBC.entity");
    	 HibernateJpaVendorAdapter adapter = new HibernateJpaVendorAdapter();
    	 adapter.setShowSql(true);
    	 Properties property = new Properties();
    	 property.put("hibernate.dbm2ddl.auto", "update");
    	 property.put("hibernte.dialect", "org.hibernate.dialect.MySQL8Dialect");
    	 factory.setJpaVendorAdapter(adapter);
    	 factory.setDataSource(dataSource);
    	 factory.setJpaProperties(property);
    	 return factory;
    }
    
    @Bean(name = "transactionManager")
    public JpaTransactionManager getTransaction(LocalContainerEntityManagerFactoryBean factory) {
    	JpaTransactionManager transactionManager = new JpaTransactionManager();
    	transactionManager.setEntityManagerFactory(factory.getObject());
		return transactionManager;
    	
    }

    }
