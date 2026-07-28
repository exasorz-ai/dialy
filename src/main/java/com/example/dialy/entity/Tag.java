package com.example.dialy.entity;

import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * 日記に付与するタグを保持するエンティティ。
 */
@Entity
@Table(name = "tags")
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @ManyToMany(mappedBy = "tags", fetch = FetchType.LAZY)
    private Set<Diary> diaries = new LinkedHashSet<>();

    protected Tag() {
        // JPA用コンストラクタ
    }

    public Tag(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Diary> getDiaries() {
        return diaries;
    }
}
