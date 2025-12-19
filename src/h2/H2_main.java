package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * Bus A enthält die Passagiere: Anna, Ben, Clara.
– Bus B ist leer.
– Anna und Clara steigen aus Bus A aus und in Bus B ein.
– Nach der Ausführung enthält Bus A nur Ben, und Bus B enthält Anna und Clara.
		 */
		
		Bus A = new Bus();
		Bus B = new Bus();
		
		Passenger anna = new Passenger("Anna", 2, true);
		Passenger ben = new Passenger("Ben", 3, true);
		Passenger clara = new Passenger("Clara", 5, false);
		
		A.enterBus(clara);
		A.enterBus(ben);
		A.enterBus(anna);
		
        System.out.println("Bus A: ");
		System.out.println(A.passengers);
		
		System.out.println("Bus B: ");
		System.out.println(B.passengers);
		
        A.nextStop(); // eine Haltestelle
        
		String[] passengerNames = {"Anna", "Clara"};
		A.transferPassengers(B, passengerNames);
		
		//A.transferPassengers(B, new String[]{"Anna", "Clara"});

        System.out.println("Bus A: ");
		System.out.println(A.passengers);
		
		System.out.println("Bus B: ");
		System.out.println(B.passengers);


	}

}
