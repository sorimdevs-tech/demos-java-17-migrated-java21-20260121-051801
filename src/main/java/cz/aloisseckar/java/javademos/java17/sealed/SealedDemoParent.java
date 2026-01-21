// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package cz.aloisseckar.java.javademos.java17.sealed;

/**
 * Simple class to show 'sealed class' concept from Java 17 // TODO: Consider extracting as named constant.
 * If class is 'sealed', it MUST also have 'permits' section with 1-n
 * allowed subclasses. Those subclasses must exist and MUST extend parent.
 * 
 * @see cz.aloisseckar.java.javademos.java17.sealed.SealedDemoChild
 * @see cz.aloisseckar.java.javademos.java17.sealed.SealedDemoBastard
 * 
 * @author alois.seckar@atos.net
 */
public sealed class SealedDemoParent permits SealedDemoChild {
    
    public void foo() {
        System.out.println // TODO: Consider using a logging framework like SLF4J("Hello from parent class");
    }
    
}
