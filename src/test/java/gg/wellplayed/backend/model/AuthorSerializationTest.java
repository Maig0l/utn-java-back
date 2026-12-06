package gg.wellplayed.backend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

// Test unitario: serializa como lo hace la API y mira qué campos del autor salen
class AuthorSerializationTest {

	ObjectMapper mapper = new ObjectMapper().findAndRegisterModules();

	User author;

	@BeforeEach
	void setUp() {
		author = User.builder()
			.id(7L)
			.nick("ana")
			.email("ana@example.com")
			.hashedPassword("hash")
			.profileImg("ana.png")
			.biographyText("bio")
			.role(UserRole.ADMIN)
			.linkedAccounts(List.of("steam:ana"))
			.likedTags(List.of())
			.build();
	}

	@Test
	void playlistAuthorOnlyShowsPublicFields() throws Exception {
		Playlist playlist = new Playlist();
		playlist.setName("Favoritos");
		playlist.setAuthor(author);

		assertOnlyPublicFields(mapper.valueToTree(playlist).get("author"));
	}

	@Test
	void reviewAuthorOnlyShowsPublicFields() throws Exception {
		Review review = Review.builder().score(5).author(author).build();

		assertOnlyPublicFields(mapper.valueToTree(review).get("author"));
	}

	private void assertOnlyPublicFields(JsonNode json) {
		assertEquals(7, json.get("id").asLong());
		assertEquals("ana", json.get("nick").asText());
		assertEquals("ana.png", json.get("profileImg").asText());

		for (String privateField : List.of("email", "role", "biographyText", "likedTags", "linkedAccounts", "hashedPassword")) {
			assertFalse(json.has(privateField), privateField + " no debería salir en la respuesta");
		}
		assertEquals(3, json.size(), "solo id, nick y profileImg: " + json);
	}
}
