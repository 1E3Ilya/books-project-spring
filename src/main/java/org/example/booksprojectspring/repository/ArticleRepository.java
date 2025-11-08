package org.example.booksprojectspring.repository;

import org.example.booksprojectspring.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long>{
    List<Article> findAllByOrderByCountOfLikesAsc();
    List<Article> findAllByOrderByCountOfLikesDesc();
    @Query("""
    SELECT a FROM Article a
    WHERE a.id NOT IN (
        SELECT al.article.id FROM ArticleLike al WHERE al.user.id = :userId
    )
    ORDER BY a.countOfLikes DESC
    """)
    List<Article> findArticlesNotLikedByUser(@Param("userId") Long userId);
}
