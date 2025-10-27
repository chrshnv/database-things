package ltd.chrshnv.distributed_things.test_vals;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface TestRepository extends JpaRepository<TestEntity, UUID> {
	@Query("SELECT t.id FROM TestEntity t")
	List<UUID> findIds();
}
