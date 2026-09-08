package singleton;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger {
    private static Logger instance;
    private PrintWriter writer;
    private String fileName = "log.txt";

    private Logger() {
        openFile(fileName);
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    private void openFile(String name) {
        try {
            writer = new PrintWriter(new FileWriter(name, true));
        } catch (IOException e) {
            System.out.println("Failed to open log file: " + name);
        }
    }

    public synchronized void setFileName(String newName) {
        close();
        fileName = newName;
        openFile(fileName);
    }

    public synchronized void write(String message) {
        try {
            writer.println(message);
            writer.flush();
        } catch (Exception e) {
            System.out.println("Failed to write log message.");
        }
    }

    public synchronized void close() {
        if (writer != null) {
            writer.close();
        }
    }
}
