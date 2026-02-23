package com.ddlab.rnd.storage;

import com.ddlab.rnd.entity.Resource;

class FileStorage implements Storage {

    @Override
    public void store(final Resource resource) {
        // Store resource to a file on file system
    	System.out.println("Storing resource in file system ...");
    }
}