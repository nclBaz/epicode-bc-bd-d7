package riccardogulin.d6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import riccardogulin.d6.entities.ContentBlock;
import riccardogulin.d6.entities.TextBlock;

import java.util.List;
import java.util.UUID;

@Repository
public interface BlocksRepository extends JpaRepository<ContentBlock, UUID> {

	@Query("SELECT t FROM TextBlock t")
	List<TextBlock> getTextBlockOnly();
}
