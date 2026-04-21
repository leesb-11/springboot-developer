package me.sblee.springdeveloper.service;

import lombok.RequiredArgsConstructor;
import me.sblee.springdeveloper.dao.Article;
import me.sblee.springdeveloper.dto.AddArticleRequest;
import me.sblee.springdeveloper.dto.UpdateArticleRequest;
import me.sblee.springdeveloper.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {
    //@Autowired //밑에 줄을 주입받는 법 근데 얘는 final 붙이면 안됨-private final BlogRepository blogRepository;이렇게 노노
    private final BlogRepository blogRepository; //한번 초기화되면 변경할 수 없도록

    //게시글 하나 등록하려고 하는거임
    //게시글 하나 등록하려면 save에 메서드 하나 넘어와야된다
    public Article save(AddArticleRequest articleRequest) {
        return blogRepository.save(articleRequest.toEntity());

    }

    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findById(long id) {
        return blogRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("not found: " +id));
    }

    public void delete(long id) {
        blogRepository.deleteById(id);
    }

    public Article update(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() ->new IllegalArgumentException("not found:" + id));
        article.update(request.getTitle(), request.getContent());
        return article;
    }

}

