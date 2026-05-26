package me.sblee.springdeveloper.dao;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Article {
    /*
        id(bigint, not null, primary key)
        title (varchar(255), not null)
        content (varchar
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", updatable=false)
    private Long id;

    @Column(name = "title", nullable = false)//name 코드 볼 사람이 편하도록 추가한 것임
    private String title;

    @Column(name = "content", nullable = false)
    private String content;

    @CreatedDate
    @Column(name = "createdAt")
    private LocalDateTime createAt;

    @LastModifiedDate
    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;


    @Builder
    public Article(String title, String content) {
        this.title = title;
        this.content = content;
    } //이거 만드는 순간 자동 생성자 없으니깐 NoArgsConstructor만들어라 이거심

    // 롱붐꺼다? Article.builder().title("제목").content("내용").build();
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
