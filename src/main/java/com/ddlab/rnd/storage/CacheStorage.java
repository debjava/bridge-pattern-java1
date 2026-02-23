package com.ddlab.rnd.storage;

import com.ddlab.rnd.entity.Resource;

class CacheStorage implements Storage {

    @Override
    public void store(final Resource resource) {
        // Store resource to cache
    	System.out.println("Storing resource in Cache system ...");
    }
}