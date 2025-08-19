package com.Spring.ApiRestNaNuvemComRailway.service;

import com.Spring.ApiRestNaNuvemComRailway.domain.model.User;

public interface UserService {

  User findById(Long id);

  User create(User userToCreate);
}
