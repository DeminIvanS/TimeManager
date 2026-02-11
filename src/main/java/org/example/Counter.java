package org.example;


public class Counter {
    private long millis;
    final private long TIMELIMITSESSION = 604800000;

    public Long getMillis() {

        return millis;
    }

    public void setMillis(long millis) {
        this.millis = millis;
    }

    public void timeStart(){
        millis = System.currentTimeMillis();
        Message.timeStart();
    }
    public void timeStop(){

        millis = System.currentTimeMillis() - millis;
        Message.timeStop();
        if(millis<TIMELIMITSESSION){

            Message.timeSession(Message.toString(millis));
        }else {
            millis = -1;
            Message.timeSessionOutOfLimit();
        }
    }
}
