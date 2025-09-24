package com.example.PP_3_1_1_SpringBoot.repisitory;

import com.example.PP_3_1_1_SpringBoot.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

//import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    //List<User> findBySurname(String surname); для меня!!!
    // (для запроса списка по фамилии, (вдруг есть однофамильцы))
}
