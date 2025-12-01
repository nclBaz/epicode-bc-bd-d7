package riccardogulin.d6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import riccardogulin.d6.dto.blogs.NewBlogDTO;
import riccardogulin.d6.dto.blogs.NewImageBlockDTO;
import riccardogulin.d6.dto.blogs.NewTextBlockDTO;
import riccardogulin.d6.entities.Blog;
import riccardogulin.d6.entities.TextBlock;
import riccardogulin.d6.services.BlogsService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/blogs")
public class BlogsController {
	@Autowired
	private BlogsService blogsService;

	@GetMapping
	public Page<Blog> getBlogs(@RequestParam(defaultValue = "0") int page,
	                           @RequestParam(defaultValue = "10") int size,
	                           @RequestParam(defaultValue = "id") String sortBy) {
		return this.blogsService.findAll(page, size, sortBy);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Blog createUser(@RequestBody NewBlogDTO body) {
		return this.blogsService.createPost(body);
	}

	@GetMapping("/{blogId}")
	public Blog getUserById(@PathVariable("blogId") UUID blogId) {
		return this.blogsService.findById(blogId);
	}

	@PostMapping("/{blogId}/block/text")
	public Blog addTextBlock(@PathVariable("blogId") UUID blogId, @RequestBody NewTextBlockDTO body) {
		return this.blogsService.addTextBlock(blogId, body);
	}

	@PostMapping("/{blogId}/block/image")
	public Blog addImageBlock(@PathVariable("blogId") UUID blogId, @RequestBody NewImageBlockDTO body) {
		return this.blogsService.addImageBlock(blogId, body);
	}

	@GetMapping("/{blogId}/blocks")
	public List<TextBlock> getBlocks(@PathVariable("blogId") UUID blogId) {
		return this.blogsService.getBlocks();
	}

}
