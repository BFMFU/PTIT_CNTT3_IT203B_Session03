import java.util.List;
public class Bai2 {
	public static void main(String[] args) {

		List<String> emails = List.of(
				"alice@gmail.com",
				"bob@yahoo.com",
				"charlie@gmail.com"
		);

		emails.stream()
				.filter(email -> email.endsWith("@gmail.com"))
				.map(email -> email.substring(0, email.indexOf("@")))
				.forEach(System.out::println);
	}
}
