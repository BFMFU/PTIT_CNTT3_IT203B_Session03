import java.util.List;
import java.util.Optional;

class UserRepository {

	private List<User03> users = List.of(
			new User03("alice"),
			new User03("bob"),
			new User03("charlie")
	);

	public Optional<User03> findUserByUsername(String username) {
		return users.stream()
				       .filter(user -> user.getUsername().equals(username))
				       .findFirst();
	}
}
class User03 {
	private String username;

	public User03(String username) {
		this.username = username;
	}

	public String getUsername() {
		return username;
	}
}

public class Bai3 {
	public static void main(String[] args) {

		UserRepository repo = new UserRepository();

		Optional<User03> user = repo.findUserByUsername("alice");

		user.ifPresent(u -> System.out.println("Welcome " + u.getUsername()));

		System.out.println(
				user.map(u -> "Welcome " + u.getUsername())
						.orElse("Guest login")
		);
	}
}
