package riccardogulin.d6.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "image_blocks")
// @DiscriminatorValue("image_block")
public class ImageBlock extends ContentBlock {
	private String imageURL;
	private String caption;

	public ImageBlock() {
	}

	public ImageBlock(Blog post, String imageURL, String caption) {
		super(post);
		this.imageURL = imageURL;
		this.caption = caption;
	}

	public String getImageURL() {
		return imageURL;
	}

	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}

	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	@Override
	public String toString() {
		return "ImageBlock{" +
				"caption='" + caption + '\'' +
				", id=" + id +
				", createdAt=" + createdAt +
				", post=" + post +
				", imageURL='" + imageURL + '\'' +
				"} ";
	}
}
