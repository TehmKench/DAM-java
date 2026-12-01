public class EJ66 {

	public static void main(String[] args) {

		/*3. Crea dues arrays, en una s'emmagatzemen els noms de les assignatures i en l'altra les notes. Mostra la nota de cada assignatura posant el nom i la nota, i calcula la mitjana de totes les assignatures. */

		// La posició i de les dues arrays és la mateixa assignatura
		String[] assignatures = { "Programació", "Bases de dades", "Sistemes informàtics", "Llenguatges de marques", "Entorns de desenvolupament" };
		double[] notes = { 7.5, 8.0, 6.25, 9.0, 7.0 };

		double suma = 0;
		for (int i = 0; i < assignatures.length; i++) {
			System.out.println(assignatures[i] + ": " + notes[i]);
			suma += notes[i];
		}

		double mitjana = suma / notes.length;
		System.out.printf("Mitjana de totes les assignatures: %.2f%n", mitjana);
	}
}
