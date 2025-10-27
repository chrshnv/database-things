package ltd.chrshnv.distributed_things.config.context;

import ltd.chrshnv.distributed_things.config.DatabaseLookupKey;

public class DatabaseContext {
	private static final ThreadLocal<DatabaseLookupKey> val = new ThreadLocal<>();

	public static DatabaseLookupKey get() {
		DatabaseLookupKey key = val.get();

		return key == null ? DatabaseLookupKey.WRITE : key;
	}

	public static void set(DatabaseLookupKey key) {
		val.set(key);
	}
}
