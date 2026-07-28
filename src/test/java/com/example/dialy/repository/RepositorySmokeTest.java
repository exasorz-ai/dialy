package com.example.dialy.repository;

import com.example.dialy.DialyApplication;
import com.example.dialy.entity.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RepositorySmokeTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("UserRepository が起動する")
    void userRepositoryLoads() {
        User user = new User("taro", "taro@example.com", "encoded-password");
        User saved = userRepository.save(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(userRepository.findByEmail("taro@example.com")).isPresent();
    }
}
