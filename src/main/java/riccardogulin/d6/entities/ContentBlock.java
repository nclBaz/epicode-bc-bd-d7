package riccardogulin.d6.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "content_blocks")
@Inheritance(strategy = InheritanceType.JOINED)
// @DiscriminatorColumn(name = "block_type")
public abstract class ContentBlock {
	@Id
	@GeneratedValue
	protected UUID id;
	protected LocalDateTime createdAt;
	@ManyToOne
	@JoinColumn(name = "blog_id")
	protected Blog post;

	public ContentBlock() {
	}

	public ContentBlock(Blog post) {
		this.post = post;
		this.createdAt = LocalDateTime.now();
	}

	public UUID getId() {
		return id;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public Blog getPost() {
		return post;
	}
}
