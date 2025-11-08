package org.example.booksprojectspring.event;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dictionary.BookGenre;
import org.example.booksprojectspring.dictionary.UserRole;
import org.example.booksprojectspring.dictionary.UserStatus;
import org.example.booksprojectspring.entity.Article;
import org.example.booksprojectspring.entity.ArticleLike;
import org.example.booksprojectspring.entity.Author;
import org.example.booksprojectspring.entity.Book;
import org.example.booksprojectspring.entity.Forum;
import org.example.booksprojectspring.entity.ForumMessage;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.repository.ArticleLikeRepository;
import org.example.booksprojectspring.repository.ArticleRepository;
import org.example.booksprojectspring.repository.AuthorRepository;
import org.example.booksprojectspring.repository.BookRepository;
import org.example.booksprojectspring.repository.ForumMessageRepository;
import org.example.booksprojectspring.repository.ForumRepository;
import org.example.booksprojectspring.repository.UserRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class ApplicationReadyEventListener {

    private static final String ADMIN_EMAIL = "admin@mail.ru";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final ForumRepository forumRepository;
    private final ForumMessageRepository forumMessageRepository;
    private final ArticleRepository articleRepository;
    private final ArticleLikeRepository articleLikeRepository;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        User user = null;
        if (userRepository.findByEmail(ADMIN_EMAIL).isEmpty()) {
            user = new User()
                    .setRole(UserRole.ADMIN)
                    .setEmail(ADMIN_EMAIL)
                    .setPassword(passwordEncoder.encode("123"))
                    .setStatus(UserStatus.ACTIVE)
                    .setFirstName("Ilya")
                    .setLastName("Admin")
                    .setRegistrationDate(LocalDate.now())
                    .setAvatarUrl("https://avatars.mds.yandex.net/i?id=292dd259f657d395a6aa14238c54ad6a_l-4239917-images-thumbs&n=13");
            userRepository.save(user);
        }

        if (authorRepository.findAll().isEmpty()) {
            Author author = new Author()
                    .setFirstName("Криштиану")
                    .setLastName("Роналдов")
                    .setBirthDate(LocalDate.EPOCH)
                    .setPhotoUrl("https://i.pinimg.com/originals/a3/28/23/a3282323a03597a83c39fac9e890c3ba.jpg");
            authorRepository.save(author);
        }

        if(bookRepository.findAll().isEmpty()) {
            Book firstTestBook = new Book()
                    .setAuthor(authorRepository.findAll().get(0))
                    .setTitle("TestBook One")
                    .setPublishDate(LocalDate.now())
                    .setDescription("description")
                    .setImageUrl("https://img.artlebedev.ru/everything/byblos/ivanov2/process/ivanov2-process-07.jpg")
                    .setGenre(BookGenre.FANTASY);

            Book secondTestBook = new Book()
                    .setAuthor(authorRepository.findAll().get(0))
                    .setTitle("TestBook Two")
                    .setPublishDate(LocalDate.now())
                    .setDescription("description")
                    .setImageUrl("https://img.artlebedev.ru/everything/byblos/ivanov2/process/ivanov2-process-07.jpg")
                    .setGenre(BookGenre.NOVEL);

            bookRepository.save(firstTestBook);
            bookRepository.save(secondTestBook);
        }
        if(forumRepository.findAll().isEmpty()) {
            Forum forum = new Forum()
                    .setAuthor(userRepository.findAll().get(0))
                    .setTitle("Forum One")
                    .setClosed(false)
                    .setCreatedAt(LocalDate.now());
            forumRepository.save(forum);
        }
        if (forumMessageRepository.findAll().isEmpty()) {
            ForumMessage forumMessage = new ForumMessage()
                    .setForum(forumRepository.findAll().get(0))
                    .setMessageAuthor(userRepository.findAll().get(0))
                    .setContent("Siu")
                    .setCreatedAt(LocalDate.now());
            forumMessageRepository.save(forumMessage);
        }

        if(articleRepository.findAll().isEmpty()) {
            Article article = new Article()
                    .setAuthor("Cristiano Ronaldo")
                    .setTitle("How to be a GOAT?")
                    .setCountOfLikes(1)
                    .setContent("I AM GOAT");
            Article article2 = new Article()
                    .setAuthor("Lamine Yamal")
                    .setTitle("How i lost to portugal in final?")
                    .setCountOfLikes(1)
                    .setContent("nunu mendes, i love you");
            articleRepository.save(article);
            articleRepository.save(article2);

            articleLikeRepository.save(
                    new ArticleLike()
                            .setArticle(article)
                            .setUser(userRepository.findAll().get(0))
            );

            articleLikeRepository.save(
                    new ArticleLike()
                            .setArticle(article2)
                            .setUser(userRepository.findAll().get(0))
            );

        }
    }

}
