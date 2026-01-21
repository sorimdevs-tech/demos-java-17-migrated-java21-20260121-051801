// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package cz.aloisseckar.java.javademos.java11.j9;
/**
 * Sample implementation for private methods in interfaces feature from Java 9.
 * 
 * @see cz.aloisseckar.java.javademos.Main
 * 
 * @author alois.seckar@atos.net
 */
public class IJ9DemoImpl implements IJ9Demo {

    /**
     * This method is implementation-specific.
     */
    @Override
    public void foo() {
        System.out.println // TODO: Consider using a logging framework like SLF4J("Traditional implementation of interface method");
    }
    
    // we don't want to re-implement default void stuff() from the interface
}
