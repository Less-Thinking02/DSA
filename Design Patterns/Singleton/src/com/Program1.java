// Java Coding Question: Singleton Logger
// ❓Problem:

// You're asked to implement a Logger class using the Singleton design pattern in Java.

// The Logger should:

// Allow only one instance of the Logger to ever exist.

// Provide a method log(String message) that prints messages to the console.

// Track the number of messages logged using a private counter.

// Provide a method getLogCount() to return how many messages have been logged.

// 📌 Requirements:

// You must use the eager initialization or lazy initialization approach.

// Prevent external classes from instantiating the Logger directly.

// The log() method should print:

// [LOG 1] Message here
// [LOG 2] Another message

// 🧪 Example Usage:
// Logger logger1 = Logger.getInstance();
// Logger logger2 = Logger.getInstance();

// logger1.log("Starting application");
// logger2.log("Loading config");

// System.out.println(logger1 == logger2);  // true
// System.out.println(logger1.getLogCount());  // 2

// 🚨 Bonus Challenge:

// Make your singleton thread-safe using lazy initialization.



// lazy initialization
 class Logger {

private static Logger instance;

private int logCount;



private Logger() {
    logCount = 0;
}

public static synchronized Logger getInstance() {
    if (instance == null) {
        instance = new Logger();
    }
    return instance;
}

}

// eager initialization
class Logger2{
    private static Logger2 instance = new Logger2();
private Logger2() { };

public static Logger2 getInstance() {
    return instance;}

}


 class Logger3 {
    private Logger3() {}

    private static class LoggerHolder {
        private static final Logger3 INSTANCE = new Logger3(); // will be thread safe internally via JVM
    }

    public static Logger3 getInstance() {
        return LoggerHolder.INSTANCE;
    }
}



public class Program1 {

    public static void main(String[] args) {

        Logger logobj = Logger.getInstance(); // lazy initialization
        Logger2 logobj2 = Logger2.getInstance(); // eager initialization
        Logger3 logobj3 = Logger3.getInstance(); // eager initialization
     
    }
}