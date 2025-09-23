package br.com.application.comment;

import br.com.domain.comment.Comment;

import java.util.Optional;

public record RegisterNewCommentOutput(Long commentId) {

    public static RegisterNewCommentOutput from(Optional<Comment> comment) {
        return new RegisterNewCommentOutput(comment.get().getUserId().getValue());
    }
}
