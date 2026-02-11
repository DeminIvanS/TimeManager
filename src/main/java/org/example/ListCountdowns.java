package org.example;

import java.util.ArrayList;
import java.util.List;


public class ListCountdowns {


    private List<Long> listCountdowns = new ArrayList<>() ;

    public void addSession(Long millis){
        listCountdowns.add(millis);
    }
    public void resetList(){
        listCountdowns.clear();
    }
    public void printSessions(){
        long totalTimeSession = 0;
        for (int i = 0; i < listCountdowns.size(); i++) {
            long time = listCountdowns.get(i);
            totalTimeSession = totalTimeSession + time;
            Message.numSessionAndTime(i+1, Message.toString(time));

        }
        Message.timeSession(Message.toString(totalTimeSession));
    }
    public boolean isEmpty(){
        return listCountdowns.isEmpty();
    }


}

