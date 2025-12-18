package h2;

import java.util.ArrayList;

public class Bus {

    private ArrayList<Passenger> passengers;

    public Bus() {
        passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    public void exitBus() {
        for (int i = 0; i < passengers.size(); i++) {
            if (passengers.get(i).getVisited() == passengers.get(i).getPlanned()) {
                passengers.remove(i);
                return; 
            }
        }
    }

   
    public void nextStop(Passenger[] boarding) {

        for (Passenger p : passengers) {
            p.setVisited(p.getVisited() + 1);
        }
        	exitBus();
       
        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }
    public void nextStop() {

        for (Passenger p : passengers) {
            p.setVisited(p.getVisited() + 1);
        }
        	exitBus();
       
    }
    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> noTicket = new ArrayList<>();

        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);
            if (!p.getTicket()) { 
                noTicket.add(p);
                passengers.remove(i);
                i--; 
            }
        }

        return noTicket;
    }
    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (int i = passengers.size() - 1; i >= 0; i--) { 
            Passenger p = passengers.get(i);
            for (String name : passengerNames) {
                if (p.getName().equals(name)) {
                    passengers.remove(i);
                    otherBus.enterBus(p);
                    break;
                }
            }
      
		   
		   
	   }
	   
	   
   }
}
