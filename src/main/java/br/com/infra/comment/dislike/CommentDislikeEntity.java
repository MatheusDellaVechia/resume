package br.com.infra.comment.dislike;

import br.com.infra.comment.persistence.CommentEntity;
import br.com.infra.user.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

@Table(name = "comment_dislikes")
@Entity
public class CommentDislikeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comment_dislike_seq")
    @SequenceGenerator(sequenceName = "comment_dislike_seq", name = "comment_dislike_seq", allocationSize = 1)
    private Long id;

    @NotNull
    @Column(name = "created_at", nullable = false)
    private Instant dislikedAt;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "comment_id", nullable = false)
    private CommentEntity comment;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
}