package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Patient A = new Patient("A", 1);
		Patient B = new Patient("B", 10);
		Patient C = new Patient("C", 5);
		Patient D = new Patient("D", 7);
		
		PrioListe pL = new PrioListe();
		pL.addPatient(A);
		pL.addPatient(B);
		pL.addPatient(C);
		pL.addPatient(D);

		
		for(int i=0; i < pL.myList.size(); i++) {
			System.out.println(pL.myList.get(i).name);
		}
		
        System.out.println("Nächster Patient: " + pL.getNextPatient().name);
        System.out.println("Position von D: " + pL.getPosition(D));

	}

}
