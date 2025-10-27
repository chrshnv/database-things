package ltd.chrshnv.distributed_things.config;

import ltd.chrshnv.distributed_things.test_vals.TestEntity;
import ltd.chrshnv.distributed_things.test_vals.TestRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles({"test", "ds-test"})
class ContextBasedDatabaseRoutingDatasourceTest {
	@Autowired
	TestRepository testRepository;

	private final ContextBasedDatabaseRoutingDatasource datasource = new ContextBasedDatabaseRoutingDatasource();

	@Test
	void should_set_read_db() {
		try {
			testRepository.findIds();
		} catch (RuntimeException _) {
		}

		Object o = datasource.determineCurrentLookupKey();
		assertEquals(DatabaseLookupKey.READ, o);
	}

	@Test
	void should_set_write_db() {
		testRepository.save(new TestEntity());

		Object o = datasource.determineCurrentLookupKey();
		assertEquals(DatabaseLookupKey.WRITE, o);
	}
}
