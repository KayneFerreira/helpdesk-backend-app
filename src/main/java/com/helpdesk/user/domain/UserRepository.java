package com.helpdesk.user.domain;

import java.util.List;

public interface UserRepository {
    User save(User user);
    List<User> findAll();
    User findById(String id);
    User update(User user, String id);
    void deleteById(String id);
}
