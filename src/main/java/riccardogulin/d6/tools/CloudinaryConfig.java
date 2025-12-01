package riccardogulin.d6.tools;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {
	@Bean
	public Cloudinary getImageUploader(@Value("${cloudinary.name}") String cloudName,
	                                   @Value("${cloudinary.apikey}") String apiKey,
	                                   @Value("${cloudinary.secret}") String apiSecret
	) {
		// Verificate sempre che i value vengano presi correttamente da application.properties
		// Basta un system.out
		Map<String, String> configuration = new HashMap<>();
		configuration.put("cloud_name", cloudName);
		configuration.put("api_key", apiKey);
		configuration.put("api_secret", apiSecret);
		return new Cloudinary(configuration);
	}
}
