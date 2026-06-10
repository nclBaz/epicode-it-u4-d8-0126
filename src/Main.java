import com.github.javafaker.Faker;
import entities.User;
import functional_interfaces.StringModifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

	public static void main(String[] args) {
		// Se abbiamo già definito (o se è già presente) un' INTERFACCIA FUNZIONALE
		// possiamo creare una LAMBDA FUNCTION a partire da essa

//		StringModifier starsWrapper = testo -> {
//			return "***" + testo + "***";
//		};
		StringModifier starsWrapper = testo -> "***" + testo + "***";
		System.out.println(starsWrapper.modify("HELLO"));

		StringModifier dotsWrapper = testo -> "...." + testo + "....";
		System.out.println(dotsWrapper.modify("HELLO"));

		StringModifier stringInverter = testo -> {
			String[] split = testo.split("");
			String inverted = "";
			for (int i = split.length - 1; i >= 0; i--) {
				inverted += split[i];
			}
			return inverted;
		};

		System.out.println(stringInverter.modify("HELLO"));

		// ************************************ SUPPLIER **************************************
		Supplier<Integer> randomIntSupplier = () -> {
			Random rndm = new Random();
			return rndm.nextInt(1, 100000);
		};

		Supplier<String> stringSupplier = () -> "Ciao";

		for (int i = 0; i < 100; i++) {
			System.out.println(randomIntSupplier.get());
		}

		Supplier<List<Integer>> random100IntListSupplier = () -> {
			ArrayList<Integer> integers = new ArrayList<>();

			Random random = new Random();

			for (int i = 0; i < 100; i++) {
				integers.add(random.nextInt(1, 1000));
			}
			return integers;
		};

		Supplier<List<User>> randomUserSupplier = () -> {
			ArrayList<User> users = new ArrayList<>();

			Random random = new Random();

			Faker faker = new Faker(Locale.ITALIAN);

			for (int i = 0; i < 100; i++) {
				users.add(new User(faker.lordOfTheRings().character(), faker.name().lastName(), random.nextInt(0, 100)));
			}
			return users;
		};

		List<User> randomUsers = randomUserSupplier.get();

//		randomUsers.forEach(user -> System.out.println(user));
//		randomUsers.forEach(System.out::println); // Questa versione è ancora più concisa della riga precedente

		// ******************************************** PREDICATES ************************************************************
		Predicate<Integer> isPositive = num -> num > 0;
		Predicate<Integer> isLessThan100 = num -> num < 100;

//		System.out.println(isPositive.test(40));
//		System.out.println(isLessThan100.test(40));
//
//		System.out.println(isPositive.or(isLessThan100).test(200));

		Predicate<User> isAdult = user -> user.getAge() >= 18;

//		randomUsers.forEach(user -> {
//			if (isAdult.test(user)) System.out.println("L'utente " + user + " è maggiorenne");
//			else System.out.println("L'utente " + user + " è minorenne");
//		});


		System.out.println("******************************* REMOVE IF ********************************");
		randomUsers.removeIf(user -> user.getAge() >= 18); // Rimuove tutti quelli che passano il test (tutti i maggiorenni) dalla lista (non ne crea una nuova)
		// randomUsers.removeIf(isAdult); // se ho già definito un Predicate (isAdult) in precedenza posso riutilizzarlo qua


		randomUsers.forEach(user -> System.out.println(user));


	}
}
