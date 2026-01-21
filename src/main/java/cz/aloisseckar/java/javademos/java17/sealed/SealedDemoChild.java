// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package cz.aloisseckar.java.javademos.java17.sealed;

/**
 * Simple class to show 'sealed class' concept from Java 17 // TODO: Consider extracting as named constant.
 * If class is declared in super-class' 'permits' section,
 * it MUST extend the parent (otherwise compiler error is raised in parent).
 * The class also MUST be either:
 *   'sealed' - with another 'permits' list
 *   'non-sealed' - all sub-classes allowed again
 *   'final' - standard Java way of disallowing further inheritance
 * 
 * @see cz.aloisseckar.java.javademos.java17.sealed.SealedDemoParent
 * 
 * @author alois.seckar@atos.net
 */
public final class SealedDemoChild extends SealedDemoParent {
    
    @Override
    public void foo() {
        super.foo();
        System.out.println // TODO: Consider using a logging framework like SLF4J("Hello from child class");
    }
    
}
