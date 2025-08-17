package org.newcomb;

public class Main {
    public static void main(String[] args) {
        App app = new App();
        app.start();
    }
}

/*
    Build and Run Java from command line
    mvn clean package
    java -cp target/<jar-file-name> <package-and-main-class-path>
 */