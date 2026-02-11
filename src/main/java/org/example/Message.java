package org.example;

public class Message {


    public static void helloMessage(){
        System.out.println("Привет! Это простой таймер. Может отсчитать время сессии (До недели) и их сумму");

    }
    public static String toString(long millis){
        java.time.Duration duration = java.time.Duration.ofMillis(millis);
        long h = duration.toHours();
        long m = duration.toMinutesPart();
        long s = duration.toSecondsPart();
        long ms = duration.toMillisPart();
        return String.format("%02d:%02d:%02d.%03d", h, m, s, ms);
    }
    public static void instructionMessage(){
        System.out.println("Введи \"exit\" для выхода из приложения.");
        System.out.println("Для старта таймера введи \"start\".");
        System.out.println("Чтобы остановить отсчет введи \"stop\".");
        System.out.println("чтобы сбросить таймеры введи \"reset\".");
        System.out.println("показать суммарное время сессий \"status\".");

    }
    public static void erMessage(){
        System.out.println("Друг, ты ввел что-то не то, попробуй еще раз.");
    }
    public static void timeStart(){
        System.out.println("Отсчет пошел");
    }
    public static void timeStop(){
        System.out.println("Сессия закрыта");
    }
    public static void countdownIsNull(){
        System.out.println("Чтобы что-то остановить, сначала запусти это");
    }
    public static void timeSession(String str){

        System.out.println(str+"ms");

    }
    public static void timeSessionOutOfLimit(){
        System.out.println("Друг, ты заработался, я не считаю сессии больше недели, давай заново");
    }

    public static void countdownIsNotNull() {
        System.out.println("Не торопись, останови предыдущую сессию!");
    }
    public static void numSessionAndTime(int num, String str){
        System.out.println("Сессия № " + num + " - " +str+"ms");

    }

    public static void reset() {
        System.out.println("Все херня, считай заново.");
    }
    public static void listSessionsEmpty() {
        System.out.println("Список отсчетов пуст");
    }
}
