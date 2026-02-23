package com.ddlab.rnd.storage;

import com.ddlab.rnd.entity.Resource;

public class PostgreSQLStorage implements Storage {

    @Override
    public void store(final Resource resource) {
    	System.out.println("DB implementation to store data in Database...");
        // Store resource to PostgreSQL Database
    }
}