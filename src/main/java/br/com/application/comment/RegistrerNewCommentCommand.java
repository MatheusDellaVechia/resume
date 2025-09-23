package br.com.application.comment;

import br.com.domain.user.UserID;

public record RegistrerNewCommentCommand(String comment, UserID userId) {
}
