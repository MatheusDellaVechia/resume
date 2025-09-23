package br.com.infra.comment.like;

import br.com.infra.comment.persistence.CommentEntity;
import br.com.infra.user.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

@Table(name = "comment_likes")
@Entity
public class CommentLikeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comment_like_seq")
    @SequenceGenerator(sequenceName = "comment_like_seq", name = "comment_like_seq", allocationSize = 1)
    private Long id;

    @Column(name = "liked_at", nullable = false)
    @NotNull
    private Instant likedAt;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "comment_id", nullable = false)
    private CommentEntity comment;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
}