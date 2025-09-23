package br.com.application.comment;

import br.com.domain.comment.Comment;
import br.com.domain.comment.CommentGateway;

public class DefaultRegisterNewComment extends RegisterNewComment {

    private final CommentGateway commentGateway;

    public DefaultRegisterNewComment(CommentGateway commentGateway) {
        this.commentGateway = commentGateway;
    }

    @Override
    protected RegisterNewCommentOutput execute(RegistrerNewCommentCommand input) {
        var userId = input.userId();
        var comment = Comment.newComment(input.comment(), userId);
        return RegisterNewCommentOutput.from(commentGateway.create(comment));
    }
}
