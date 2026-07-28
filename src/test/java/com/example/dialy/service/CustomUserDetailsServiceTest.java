package com.example.dialy.service;

import com.example.dialy.entity.User;
import com.example.dialy.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserDetailsService customUserDetailsService;

    @Test
    @DisplayName("メールアドレスでユーザーを取得できる")
    void loadUserByUsernameWithEmail() {
        User user = new User("taro", "taro@example.com", "encoded-password");
        when(userRepository.findByEmail("taro@example.com")).thenReturn(Optional.of(user));

        UserDetails userDetails = customUserDetailsService.loadUserByUsername("taro@example.com");

        assertThat(userDetails.getUsername()).isEqualTo("taro@example.com");
        assertThat(userDetails.getPassword()).isEqualTo("encoded-password");
    }

    @Test
    @DisplayName("ユーザーが存在しない場合は例外を投げる")
    void loadUserByUsernameNotFound() {
        when(userRepository.findByEmail("missing@example.com")).thenReturn(Optional.empty());
        when(userRepository.findByUsername("missing@example.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> customUserDetailsService.loadUserByUsername("missing@example.com"))
                .isInstanceOf(UsernameNotFoundException.class)
                .hasMessage("ユーザーが見つかりません。");
    }
}
