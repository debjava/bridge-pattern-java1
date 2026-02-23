package com.ddlab.rnd.repository;

import com.ddlab.rnd.entity.Resource;
import com.ddlab.rnd.storage.Storage;

public abstract class Repository<T extends Resource> {
	protected Storage storage;

	protected Repository(final Storage storage) {
		this.storage = storage;
	}

	public abstract void save(final T resource);
}