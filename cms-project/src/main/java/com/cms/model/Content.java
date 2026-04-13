package com.cms.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "content")
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "author_id", nullable = false)
    private int authorId;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "brief", nullable = false, columnDefinition = "TEXT")
    private String brief;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "sort")
    private int sort;

    @Column(name = "create_date", updatable = false)
    private LocalDateTime createDate;

    @Column(name = "update_time")
    private LocalDateTime updateTime;

    // Transient field để hiển thị tên tác giả
    @Transient
    private String authorName;

    @PrePersist
    protected void onCreate() {
        createDate = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBrief() { return brief; }
    public void setBrief(String brief) { this.brief = brief; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public int getSort() { return sort; }
    public void setSort(int sort) { this.sort = sort; }

    public LocalDateTime getCreateDate() { return createDate; }
    public LocalDateTime getUpdateTime() { return updateTime; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}
