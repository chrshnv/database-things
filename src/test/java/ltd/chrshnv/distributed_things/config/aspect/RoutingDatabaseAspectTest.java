package ltd.chrshnv.distributed_things.config.aspect;

import ltd.chrshnv.distributed_things.config.DatabaseLookupKey;
import ltd.chrshnv.distributed_things.config.context.DatabaseContext;
import ltd.chrshnv.distributed_things.test_vals.TestEntity;
import ltd.chrshnv.distributed_things.test_vals.TestRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles({"test"})
class RoutingDatabaseAspectTest {
	@Autowired
	TestRepository testRepository;

	@Test
	void should_set_read_db() {
		try {
			testRepository.findAll();
		} catch (RuntimeException _) {}

		DatabaseLookupKey val = DatabaseContext.get();
		assertEquals(DatabaseLookupKey.READ, val);
	}

	@Test
	void should_read_db_on_custom_query_methods() {
		try {
			testRepository.findIds();
		} catch (RuntimeException _) {}

		DatabaseLookupKey val = DatabaseContext.get();
		assertEquals(DatabaseLookupKey.READ, val);
	}

	@Test
	void should_write_db_on_save_methods() {
		try {
			testRepository.save(new TestEntity());
		} catch (RuntimeException _) {}

		DatabaseLookupKey val = DatabaseContext.get();
		assertEquals(DatabaseLookupKey.WRITE, val);
	}
}
