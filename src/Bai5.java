import java.util.Comparator;
import java.util.List;
record User05(String username) {}
public class Bai5 {
	public static void main(String[] args) {

		List<User05> users = List.of(
				new User05("alex"),
				new User05("alexander"),
				new User05("charlotte"),
				new User05("Benjamin"),
				new User05("bob"),
				new User05("daniel")
		);

		users.stream()
				.sorted(Comparator.comparingInt(
						(User05 u) -> u.username().length()
				).reversed())
				.limit(3)
				.forEach(u -> System.out.println(u.username()));
	}
}
