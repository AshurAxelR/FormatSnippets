package com.xrbpowered.snippets;

import java.util.HashMap;
import java.util.Map;

public abstract class ValueCache<K, V> {

	private final Map<K, V> cache = new HashMap<>();

	public void clear() {
		cache.clear();
	}

	public abstract V create(K key);

	public V get(K key) {
		V v = cache.get(key);
		if(v == null) {
			v = create(key);
			cache.put(key, v);
		}
		return v;
	}

}
