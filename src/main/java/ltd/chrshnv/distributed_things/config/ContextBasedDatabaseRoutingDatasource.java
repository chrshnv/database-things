package ltd.chrshnv.distributed_things.config;

import ltd.chrshnv.distributed_things.config.context.DatabaseContext;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class ContextBasedDatabaseRoutingDatasource extends AbstractRoutingDataSource {
	@Override
	protected Object determineCurrentLookupKey() {
		return DatabaseContext.get();
	}
}
