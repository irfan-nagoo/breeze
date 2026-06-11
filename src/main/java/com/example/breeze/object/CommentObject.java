package com.example.breeze.object;


import com.example.breeze.entity.Comment;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class CommentObject {

    private final Long id;
    private final String text;
    private final PersonObject author;


    public Comment toComment() {
        return new Comment(id, text, author.toPerson());
    }
}
