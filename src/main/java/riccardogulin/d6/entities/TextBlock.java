package riccardogulin.d6.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "text_blocks")
// @DiscriminatorValue("text_block")
public class TextBlock extends ContentBlock {
	private String text;

	public TextBlock() {
	}

	public TextBlock(Blog post, String text) {
		super(post);
		this.text = text;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	@Override
	public String toString() {
		return "TextBlock{" +
				"text='" + text + '\'' +
				", id=" + id +
				", createdAt=" + createdAt +
				", post=" + post +
				"} ";
	}
}
