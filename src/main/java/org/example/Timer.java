package org.example;

import java.util.concurrent.TimeUnit;

public class Timer {

    Counter counter = new Counter();
    ListCountdowns countdowns = new ListCountdowns();

    public void start() {
        if(counter.getMillis() !=0){
            Message.countdownIsNotNull();
        }else {
            counter.setMillis(0L);
            counter.timeStart();

        }
    }

    public void stop() {
        if (counter.getMillis() == 0) {
            Message.countdownIsNull();
        } else {
            counter.timeStop();
            countdowns.addSession(counter.getMillis());
        }

        resetVariable();
    }
    public void resetVariable(){
        counter.setMillis(0L);

    }
    public void reset() {
        countdowns.resetList();
        Message.reset();

    }
    public void status() {
        if(countdowns.isEmpty()){
            Message.listSessionsEmpty();
        }else {
            countdowns.printSessions();
        }


    }
    public void sleep() {
        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
