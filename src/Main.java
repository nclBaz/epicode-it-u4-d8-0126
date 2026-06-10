import com.github.javafaker.Faker;
import entities.User;
import functional_interfaces.StringModifier;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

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
//		randomUsers.removeIf(user -> user.getAge() >= 18); // Rimuove tutti quelli che passano il test (tutti i maggiorenni) dalla lista (non ne crea una nuova)
		// randomUsers.removeIf(isAdult); // se ho già definito un Predicate (isAdult) in precedenza posso riutilizzarlo qua


//		randomUsers.forEach(user -> System.out.println(user));


		// ******************************************************* STREAMS - OPERAZIONI INTERMEDIE *********************************************************

		// Le operazioni intermedie restituiscono SEMPRE UNO STREAM, non una nuova lista (come in js un nuovo array), questo serve per poter
		// concatenare N operazioni intermedie una dopo l'altra

		System.out.println("----------------------------------------------- FILTER -------------------------------------------------------------");
		// Il FILTER prende come parametro una LAMBDA DI TIPO PREDICATE (quindi deve tornare BOOLEAN)
		// Essendo un'operazione INTERMEDIA non mi tornerà una nuova Lista di User ma mi tornerà uno Stream<User>
//		Stream<User> filteredStream = randomUsers.stream().filter(user -> user.getAge() < 18);

//		filteredStream.forEach(user -> System.out.println(user)); // Stampare il contenuto di uno Stream si può fare comodamente con un .forEach()
		// però comunque non stiamo ottenendo una List

		randomUsers.stream().filter(user -> user.getAge() < 18 && user.getName().equals("Aragorn")).forEach(user -> System.out.println(user)); // equivalente a sopra ma
		// con i metodi concatenati uno dopo l'altro


		System.out.println("----------------------------------------------- MAP -------------------------------------------------------------");
		Stream<String> nomiCognomi = randomUsers.stream().map(user -> user.getName() + " " + user.getSurname() + " " + user.getAge());
		nomiCognomi.forEach(nomeCompleto -> System.out.println(nomeCompleto));


		System.out.println("----------------------------------------------- FILTER & MAP -------------------------------------------------------------");
		randomUsers.stream()
				.filter(user -> user.getAge() < 18) // da qua ottengo uno Stream<User>
				.map(user -> user.getName() + " - " + user.getAge()) // da qua ottengo uno Stream<String>
				.forEach(cognomeEtà -> System.out.println(cognomeEtà));


		// ******************************************************* STREAMS - OPERAZIONI TERMINALI *********************************************************
		// Questi metodi ci consento di "convertire" lo stream in un booleano (matching), oppure in un valore singolo (reduction), oppure in
		// list,set, map ecc (collection)


		System.out.println("----------------------------------------------- ANYMATCH & ALLMATCH -------------------------------------------------------------");

		if (randomUsers.stream().anyMatch(user -> user.getAge() < 18)) System.out.println("Almeno uno della lista è minorenne");
		else System.out.println("Sono tutti maggiorenni");

		if (randomUsers.stream().allMatch(user -> user.getAge() < 18)) System.out.println("Sono tutti minorenni");
		else System.out.println("C'è almeno un minorenne");


		System.out.println("----------------------------------------------- REDUCE -------------------------------------------------------------");

		int sommaEtà = randomUsers.stream()
				.filter(user -> user.getAge() < 18)
				.map(user -> user.getAge())
				.reduce(0, (partialSum, currentAge) -> partialSum + currentAge);
		System.out.println("La somma totale delle età è: " + sommaEtà);

		System.out.println("----------------------------------------------- TO LIST -------------------------------------------------------------");

		List<User> minorenniList = randomUsers.stream().filter(user -> user.getAge() < 18).toList();
		System.out.println(minorenniList);

		List<String> nomiMinorenniList = randomUsers.stream().filter(user -> user.getAge() < 18).map(user -> user.getName()).toList();
		System.out.println(nomiMinorenniList);

		// ******************************************************** DATE IN JAVA *******************************************************
		LocalDate today = LocalDate.now();
		System.out.println(today);

		LocalDateTime todayTime = LocalDateTime.now();
		System.out.println(todayTime);

		LocalDate tomorrow = today.plusDays(1);
		System.out.println(tomorrow);

		LocalDate todayLastYear = today.minusYears(1);
		System.out.println(todayLastYear);

		System.out.println(todayLastYear.isAfter(today));

		System.out.println(todayLastYear.isLeapYear());

		LocalDate customDate = LocalDate.of(1990, 3, 8);
		System.out.println(customDate);

	}
}
