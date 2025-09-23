package br.com.domain.comment;

import java.util.Optional;

public interface CommentGateway {

    Optional<Comment> create(Comment comment);
}
