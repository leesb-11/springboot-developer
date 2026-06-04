package me.sblee.springdeveloper.service;

import lombok.RequiredArgsConstructor;
import me.sblee.springdeveloper.dao.Article;
import me.sblee.springdeveloper.dto.AddArticleRequest;
import me.sblee.springdeveloper.dto.UpdateArticleRequest;
import me.sblee.springdeveloper.repository.BlogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final BlogRepository blogRepository;

    public Article save(AddArticleRequest articleRequest) {
        return blogRepository.save(articleRequest.toEntity());

    }
    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findById(long id) {
        return blogRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("not found: " + id));
    }

    public void delete(long id) {
        blogRepository.deleteById(id);
    }

    @Transactional
    public Article update(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Not found:"+ id));
        article.update(request.getTitle(), request.getContent());
        return article;
    }
}
