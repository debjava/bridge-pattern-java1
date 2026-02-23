package com.ddlab.rnd.storage;

import com.ddlab.rnd.entity.User;
import com.ddlab.rnd.repository.Repository;

public class UserRepository extends Repository<User> {

    public UserRepository(Storage storage) {
        super(storage);
    }

    @Override
    public void save(final User user) {
        // Some user-specific logic
    	System.out.println("Called Repo class to store the data in persistence");
        storage.store(user);
        
    }
}