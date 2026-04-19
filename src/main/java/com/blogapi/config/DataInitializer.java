package com.blogapi.config;

import com.blogapi.model.entity.Category;
import com.blogapi.model.entity.Comment;
import com.blogapi.model.entity.Post;
import com.blogapi.repository.CategoryRepository;
import com.blogapi.repository.CommentRepository;
import com.blogapi.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    @Override
    public void run(String... args) {
        log.info("Initializing sample data...");

        Category tech = Category.builder().name("Technology").description("Latest tech trends").build();
        Category lifestyle = Category.builder().name("Lifestyle").description("Daily life topics").build();
        categoryRepository.saveAll(Arrays.asList(tech, lifestyle));

        Post post1 = Post.builder()
                .title("Getting Started with Spring Boot")
                .content("Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications...")
                .author("John Doe")
                .category(tech)
                .build();

        Post post2 = Post.builder()
                .title("Healthy Living Tips")
                .content("Eating well and exercising regularly are the keys to a long and happy life...")
                .author("Jane Smith")
                .category(lifestyle)
                .build();

        postRepository.saveAll(Arrays.asList(post1, post2));

        Comment comment1 = Comment.builder()
                .content("Great article! Very helpful.")
                .author("Alice")
                .post(post1)
                .build();

        commentRepository.save(comment1);

        log.info("Sample data initialization completed.");
    }
}
