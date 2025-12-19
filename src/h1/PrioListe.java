package h1;

import java.util.ArrayList;

public class PrioListe {
	
	/*
	private ArrayList<Patient> myList;

    public PrioListe() {
        myList = new ArrayList<>();
    }
    */
	
	public ArrayList<Patient> myList = new ArrayList<Patient>();
	
	// fügt Patient abhängig von prio sortiert ein
	public void addPatient(Patient p) {
		
		if (myList.size() == 0) {
			myList.add(p);
			return;
		} else { 
			for(int i=0; i < myList.size(); i++) {
				if (p.prio < myList.get(i).prio) {
					myList.add(i, p);
					return;
				}
			}
			myList.add(p);
		}
		
		
		/*
		if (myList.isEmpty()) {
            myList.add(p);
            return;
        }

        int i = 0;
        while (i < myList.size() && myList.get(i).prio < p.prio) {
            i++;
        }
        myList.add(i, p);
		*/
	}
	
	// gibt den nächsten Patienten zurück und entfernt ihn aus der Liste
	public Patient getNextPatient() {
		if (myList.size() != 0) {
			Patient p = myList.get(0);
			myList.remove(0);
			return p;
		}

		return null;
		
		/*
        if (myList.isEmpty()) {
            return null;
        }
        return myList.remove(0);
        */
	}
	
	// gibt die Position eines Patienten zurück
	public int getPosition(Patient p) {
		int pos;
		if (myList.contains(p) ) {
			pos = myList.indexOf(p);
		} else {
			pos = -1;
		}
		return pos;
		
		// return myList.indexOf(p);
	}


}
