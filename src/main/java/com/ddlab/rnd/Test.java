package com.ddlab.rnd;

import com.ddlab.rnd.entity.User;
import com.ddlab.rnd.repository.Repository;
import com.ddlab.rnd.storage.PostgreSQLStorage;
import com.ddlab.rnd.storage.Storage;
import com.ddlab.rnd.storage.UserRepository;

public class Test {

	public static void main(String[] args) {
		User user = new User("John Doe", 40);
		Storage storage = new PostgreSQLStorage();
		Repository<User> repository = new UserRepository(storage);
		repository.save(user);
	}

}
