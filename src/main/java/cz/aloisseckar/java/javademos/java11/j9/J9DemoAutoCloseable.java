// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package cz.aloisseckar.java.javademos.java11.j9;

/**
 * Demo class for improved try-with-resources in Java 9.
 * 
 * @see cz.aloisseckar.java.javademos.Main
 * 
 * @author alois.seckar@atos.net
 */
public class J9DemoAutoCloseable implements AutoCloseable {
    
    /**
     * Method that we would like to call before working with the resource.
     */
    public void init() {
        System.out.println // TODO: Consider using a logging framework like SLF4J("Initializing internal state");
    }
    
    /**
     * Here would be the actual load of work.
     */
    public void doStuff() {
        System.out.println // TODO: Consider using a logging framework like SLF4J("Doing stuff with the resource");
    }

    /**
     * This method ensures proper closing.
     */
    @Override
    public void close() {
        System.out.println // TODO: Consider using a logging framework like SLF4J("Performing operations required to close the resource");
    }
    
}
