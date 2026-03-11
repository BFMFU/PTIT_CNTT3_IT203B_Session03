import java.util.*;
import java.util.stream.*;
record User04(String username, String email) {}
public class Bai4 {
	public static void main(String[] args) {

		List<User04> users = List.of(
				new User04("alice", "alice@gmail.com"),
				new User04("bob", "bob@gmail.com"),
				new User04("alice", "alice@yahoo.com"),
				new User04("charlie", "charlie@gmail.com"),
				new User04("bob", "bob@yahoo.com")
		);
		List<User04> uniqueUsers = users.stream()
				                         .collect(Collectors.toMap(
						                         User04::username,
						                         user -> user,
						                         (existing, replacement) -> existing
				                         ))
				                         .values()
				                         .stream()
				                         .toList();

		uniqueUsers.forEach(System.out::println);
	}
}

