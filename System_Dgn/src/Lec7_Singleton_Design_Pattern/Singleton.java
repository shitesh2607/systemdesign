package Lec7_Singleton_Design_Pattern;

import com.sun.source.tree.SynchronizedTree;

public class Singleton {
    private static volatile Singleton instance=null;
    Singleton(){
        System.out.println("Singleton constructor called..");
    }

public static synchronized Singleton getInstance(){
        if(instance==null){ // First check (without locking)
            synchronized(Singleton.class){
                if (instance == null) { // Second check (with locking)
                    instance=new Singleton();
                }
            }
        }
    return instance;
}
}