package riccardogulin.d6.tools;

import kong.unirest.core.HttpResponse;
import kong.unirest.core.JsonNode;
import kong.unirest.core.Unirest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import riccardogulin.d6.entities.User;

@Component
public class MailgunSender {
	private String domainName;
	private String apiKey;
	private String sender;

	public MailgunSender(@Value("${mailgun.domain}") String domainName,
	                     @Value("${mailgun.apiKey}") String apiKey,
	                     @Value("${mailgun.sender}") String sender) {
		this.domainName = domainName;
		this.apiKey = apiKey;
	}

	public void sendRegistrationEmail(User recipient) {
		HttpResponse<JsonNode> response = Unirest.post("https://api.mailgun.net/v3/" + this.domainName + "/messages")
				.basicAuth("api", this.apiKey)
				.queryString("from", this.sender)
				.queryString("to", recipient.getEmail())
				.queryString("subject", "Benvenuto sulla piattaforma")
				.queryString("text", "Ciao, " + recipient.getFirstName() + ", la registrazione è avvenuta con successo!")
				.asJson();

		System.out.println(response.getBody()); // <-- Consiglio questo log per debuggare eventuali problemi
	}


}
