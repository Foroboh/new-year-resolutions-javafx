package assignment6;

import java.util.ArrayList;
import java.util.List;

public class NyrData {

    public interface Listener {

        void onChange(NyrData nyrdata);
    }//Interface Listener
    private List< Listener> listeners = new ArrayList<>();

    private ArrayList<String> unconfirmedResolutions = new ArrayList<>();
    private ArrayList<String> confirmedResolutions = new ArrayList<>();
    private ArrayList<String> history = new ArrayList<>();

    public NyrData() {
        unconfirmedResolutions.add("start running");
        unconfirmedResolutions.add("go to gym");
        unconfirmedResolutions.add("8 hours sleep");
        unconfirmedResolutions.add("eat healthy");
        unconfirmedResolutions.add("be on time");
    }//NyrData

    public void addListener(Listener listener) {
        listeners.add(listener);
    }

    public void notifyObservers() {
        listeners.stream().forEach(ls -> ls.onChange(this));
    }

    void confirm() {
        //Take top unconfirmed and move it to confirmed
        //Update history
        //Do it!..
        if (!unconfirmedResolutions.isEmpty()) {
            String resolution = unconfirmedResolutions.remove(0);
            confirmedResolutions.add(resolution);
            history.add("CONFIRMED: " + resolution);
            notifyObservers();
        }

    }//confirm

    void oops() {
        //Take last item from confirmed and move it to unconfirmed
        //Update history
        //DO it!..

        if (!confirmedResolutions.isEmpty()) {
            String resolution = confirmedResolutions.remove(confirmedResolutions.size() - 1);
            unconfirmedResolutions.add(0, resolution);
            history.add("UNCONFIRMED: " + resolution);
            notifyObservers();
        }

    }//oops

    public void clearHistory() {
        history.clear();
        notifyObservers();
    }//clearHistory

    public ArrayList<String> getUnconfirmedResolutions() {
        return unconfirmedResolutions;
    } //getUnconfirmedResolutions

    public ArrayList<String> getConfirmedResolutions() {
        return confirmedResolutions;
    }//getconfirmedResolutions

    public ArrayList<String> getHistory() {
        return history;
    }//getHistory

}//class NyrData
