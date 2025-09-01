package com.Karollyne.projeto.meu_projeto_api.service;

import com.Karollyne.projeto.meu_projeto_api.model.User;
import java.util.List;

public interface UserService {
    User findById(Long id);
    User create(User userToCreate);
    User update(Long id, User userToUpdate);
    void delete(Long id);
    List<User> findAll();
}