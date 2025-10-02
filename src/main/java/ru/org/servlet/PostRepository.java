package ru.org.servlet;

import org.springframework.stereotype.Repository;

@Repository
public class PostRepository {
    public String getPost() {
        return "Post from repository";
    }
}