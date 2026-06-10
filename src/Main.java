import functional_interfaces.StringModifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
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

		System.out.println(random100IntListSupplier.get());
		System.out.println(random100IntListSupplier.get());

	}
}
