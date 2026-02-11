package org.example;


import java.util.Scanner;


public class Console {
    Timer timer = new Timer();
    public Scanner scanner() {
        Scanner scanner = new Scanner(System.in);
        String str;

        Message.helloMessage();
        Message.instructionMessage();


        while (true) {
            str = scanner.nextLine();
            switch (str){
                case "exit" -> {
                    timer.stop();
                    timer.status();
                    timer.sleep();
                    scanner.close();
                    System.exit(0);
                }
                case "start" -> {
                    timer.start();
                }
                case "stop" -> {
                    timer.stop();
                }
                case "reset" -> {
                    timer.reset();
                }
                case "status" -> {
                    timer.status();
                }
                default -> Message.erMessage();
            };
        }
    }
}
