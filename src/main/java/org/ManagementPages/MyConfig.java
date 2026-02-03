package org.ManagementPages;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc //With the help of String type date convert in into LocalDate format
@ComponentScan(basePackages = "org.ManagementPages")
public class MyConfig {

	//With the help of this our springApplication connect to the DB
		@Bean
		public DriverManagerDataSource myDataSource() {
			
			DriverManagerDataSource dataSource = new DriverManagerDataSource();
			
			dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
			dataSource.setUrl("jdbc:mysql://localhost:3306/std_management_db_springmvc_proj");
			dataSource.setUsername("root");
			dataSource.setPassword("admin");
			
			return dataSource;
		}
		
		//With the help of this we perform CRUD operation(we pass the '?')
		@Bean(value="jdbcTemplate")
		public JdbcTemplate myJdbcTemplate() {
			JdbcTemplate temp = new JdbcTemplate();
			
			temp.setDataSource(myDataSource());
			return temp;
		}
}
