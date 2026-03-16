package Creational;
/*
 * Lazy Initialized
 * The object is created only when it is needed — not before.
 */

// public class Singleton {
// static private Singleton instance;

// private Singleton() {
// }

// public static Singleton getInstance() {
// if (instance == null) {
// instance = new Singleton();
// }
// return instance;
// }
// }

/* 
 * Eager Initialized
 */
// public class Singleton {
// private static final Singleton instance = new Singleton();

// private Singleton() {
// }

// public static Singleton getInstance() {
// return instance;
// }
// }

/*
 * Double Checked Logging
 */
// public class Singleton {

//     // Uses volatile to avoid instruction reordering
//     private static volatile Singleton instance;

//     private Singleton() {
//     }

//     public static Singleton getInstance() {
//         if (instance == null) {
//             synchronized (Singleton.class) {
//                 if (instance == null) {
//                     instance = new Singleton();
//                 }
//             }
//         }
//         return instance;
//     }
// }

/*
 * Bill Pugh Singleton
 */
// public class Singleton {

//     private Singleton() {
//     }

//     private static class Helper {
//         private static final Singleton INSTANCE = new Singleton();
//     }

//     public static Singleton getInstance() {
//         return Helper.INSTANCE;
//     }
// }

/*
 * Enum Singleton (Recommended by Joshua Bloch)
*/
// public enum Singleton {
//     INSTANCE;

//     public void doSomething() {
//         System.out.println("Doing");
//     }
// }

// Practice
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Logger {

    private static volatile Logger instance;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void log(String message) {
        String time = LocalDateTime.now().format(formatter);
        String thread = Thread.currentThread().getName();
        System.out.println("[" + time + "] [" + thread + "] " + message);
    }

}

class SingletonMain {
    public static void main(String[] args) {
        for (int i = 0; i < 10000; i++) {
            Logger.getInstance().log("Hello User");
        }
    }
}