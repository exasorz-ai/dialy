package com.example.dialy.service;

import com.example.dialy.entity.Diary;
import com.example.dialy.entity.User;
import com.example.dialy.repository.DiaryRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DiaryServiceTest {

    @Mock
    private DiaryRepository diaryRepository;

    @InjectMocks
    private DiaryService diaryService;

    @Test
    @DisplayName("ユーザーの日記一覧を取得できる")
    void findByUser() {
        User user = new User("taro", "taro@example.com", "encoded-password");
        Diary diary = new Diary(user, "title", "content", LocalDate.of(2026, 7, 28), "Happy");
        when(diaryRepository.findByUser(user)).thenReturn(List.of(diary));

        List<Diary> result = diaryService.findByUser(user);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("title");
    }
}
