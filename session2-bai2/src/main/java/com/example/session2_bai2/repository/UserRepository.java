package com.example.session2_bai2.repository;

import com.example.session2_bai2.model.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1L,"quatao","qua@tao.btdi","user"));
        users.add(new User(2L,"quatao1","qua@tao.btdi1","user"));
        users.add(new User(3L,"quatao2","qua@tao.btdi2","user"));
    }

    public List<User> findAll(){
        return users;
    }
}
