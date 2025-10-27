package ltd.chrshnv.distributed_things.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Profile("!test")
@Configuration
public class DatabaseConfiguration {
	@Bean
	@ConfigurationProperties("spring.datasource.read")
	public DataSource readDataSource() {
		return DataSourceBuilder.create().build();
	}

	@Bean
	@ConfigurationProperties("spring.datasource.write")
	public DataSource writeDataSource() {
		return DataSourceBuilder.create().build();
	}

	@Bean
	@Primary
	public DataSource routeDataSource() {
		ContextBasedDatabaseRoutingDatasource datasource = new ContextBasedDatabaseRoutingDatasource();

		Map<Object, Object> sources = new HashMap<>();
		sources.put(DatabaseLookupKey.READ, readDataSource());
		sources.put(DatabaseLookupKey.WRITE, writeDataSource());

		datasource.setTargetDataSources(sources);
		datasource.setDefaultTargetDataSource(writeDataSource());

		return datasource;
	}
}
