package com.example.breeze.entity;


import com.example.breeze.object.CommentObject;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Comment {

    private final Long id;
    private final String text;
    private final Person author;

    public CommentObject toCommentObject() {
        return new CommentObject(id, text, author.toPersonObject());
    }
}
