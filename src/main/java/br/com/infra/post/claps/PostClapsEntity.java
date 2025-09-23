package br.com.infra.post.claps;

import br.com.infra.post.PostEntity;
import br.com.infra.user.UserEntity;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "post_claps")
public class PostClapsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "post_claps_seq")
    @SequenceGenerator(sequenceName = "post_claps_seq", name = "post_claps_seq", allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)
    private PostEntity post;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
}