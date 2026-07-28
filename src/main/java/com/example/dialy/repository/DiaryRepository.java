package com.example.dialy.repository;

import com.example.dialy.entity.Diary;
import com.example.dialy.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Diaryエンティティの永続化を担当するリポジトリ。
 */
@Repository
public interface DiaryRepository extends JpaRepository<Diary, Long> {

    List<Diary> findByUser(User user);

    List<Diary> findByUserAndEntryDateBetween(User user, LocalDate startDate, LocalDate endDate);

    List<Diary> findByUserAndMood(User user, String mood);
}
