package h2;

import java.util.ArrayList;

public class Bus {
	
	public ArrayList<Passenger> passengers;
	
	public Bus() {
		passengers = new ArrayList<>();
	}

	public void enterBus(Passenger p){
		passengers.add(p);
	}
	
	private void exitBus() {
		for(int i=0; i < passengers.size(); i++) {
			if (passengers.get(i).visited == passengers.get(i).planned) {
				passengers.remove(i);
			}
		}
	}
	
	public void nextStop(Passenger[] boarding) {
		// alle Passagiere fahren eine Station weiter
		for(int i=0; i < passengers.size(); i++) {
			passengers.get(i).visited++;
			}
		
		/*
		 * for (Passenger p : passengers) {
            p.visited++;
        	}
		 */
		
		// aussteigende Passagiere entfernen
		exitBus();
		
		// neue Passagiere steigen ein
		for(int i=0; i < boarding.length; i++) {
			passengers.add(boarding[i]);
			}
		
		/*
		 * if (boarding != null) {
	            for (Passenger p : boarding) {
	                passengers.add(p);
	            }
        	}
		 */

		}
	
	public void nextStop() {
		for(int i=0; i < passengers.size(); i++) {
			passengers.get(i).visited++;
			}
		exitBus();
	}
	
	/*
	 * // Überladung ohne neue Passagiere
		    public void nextStop() {
		        nextStop(null);
		    }
	 */
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> passengersWithoutTicket = new ArrayList<>();
		
		for(int i=0; i < passengers.size(); i++) {
			if (passengers.get(i).ticket == false) {
				passengersWithoutTicket.add(passengers.get(i));
				passengers.remove(i);
			}
		}
		
		return passengersWithoutTicket;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for (int j=0; j< passengerNames.length; j++) {
			for(int i=0; i < passengers.size(); i++) {
				if ( passengers.get(i).name.equals(passengerNames[j]) ) {
					otherBus.enterBus(this.passengers.get(i));
					this.passengers.remove(i);
					break;
				}
			}
		}
	}
	
}
	


