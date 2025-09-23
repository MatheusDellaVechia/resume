package br.com.domain.comment;

import br.com.domain.user.UserID;

import java.time.LocalDateTime;
import java.util.List;

public class Comment {

    private final String comment;
    private final LocalDateTime registerDate;
    private final UserID userId;
    private Integer likes;
    private Integer desLikes;
    private List<Comment> replys;

    public Comment(String comment, LocalDateTime registerDate, UserID userId) {
        this.comment = comment;
        this.registerDate = registerDate;
        this.userId = userId;
    }

    public static Comment newComment(String comment, UserID userId) {
        return new Comment(comment, LocalDateTime.now(), userId);
    }

    public String getComment() {
        return comment;
    }

    public LocalDateTime getRegisterDate() {
        return registerDate;
    }

    public UserID getUserId() {
        return userId;
    }

    public Integer getLikes() {
        return likes;
    }

    public Integer getDesLikes() {
        return desLikes;
    }

    public List<Comment> getReplys() {
        return replys;
    }
}
