package com.example.dialy.service;

import com.example.dialy.entity.Diary;
import com.example.dialy.entity.User;
import com.example.dialy.repository.DiaryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * 日記の基本操作を担当するサービス。
 */
@Service
@Transactional
public class DiaryService {

    private final DiaryRepository diaryRepository;

    public DiaryService(DiaryRepository diaryRepository) {
        this.diaryRepository = diaryRepository;
    }

    public Diary save(Diary diary) {
        return diaryRepository.save(diary);
    }

    @Transactional(readOnly = true)
    public List<Diary> findByUser(User user) {
        return diaryRepository.findByUser(user);
    }

    @Transactional(readOnly = true)
    public List<Diary> findByUserAndEntryDateBetween(User user, LocalDate startDate, LocalDate endDate) {
        return diaryRepository.findByUserAndEntryDateBetween(user, startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<Diary> findByUserAndMood(User user, String mood) {
        return diaryRepository.findByUserAndMood(user, mood);
    }
}
