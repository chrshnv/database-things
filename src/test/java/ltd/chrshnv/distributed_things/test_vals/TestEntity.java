package ltd.chrshnv.distributed_things.test_vals;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "test_entities")
public class TestEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
}
