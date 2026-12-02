package org.battlearena;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main{
    public static final Logger LOG = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new Game(scanner).run();
    }

}
