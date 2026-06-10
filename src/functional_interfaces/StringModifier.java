package functional_interfaces;

@FunctionalInterface
public interface StringModifier {
	String modify(String str);

	// void blabla(); <-- Non posso aggiungere un secondo metodo a quest'interfaccia se voglio che sia un'interfaccia FUNZIONALE
}
