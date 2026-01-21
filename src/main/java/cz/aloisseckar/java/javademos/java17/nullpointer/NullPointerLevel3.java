// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package cz.aloisseckar.java.javademos.java17.nullpointer;

import lombok.Getter;

/**
 * Simple class to show 'helpful' NullPointerExceptions from Java 14 // TODO: Consider extracting as named constant.
 * Here we have 4-level nested class structure and somewhere on the way
 * one element is 'null', so invoking method on it will raise 'NullPointer'.
 * 
 * @author alois.seckar@atos.net
 */
public class NullPointerLevel3 {
    
    @Getter
    private final NullPointerLevel4 level4;
    
    public NullPointerLevel3() {
        // here is our design flaw
        // nested member is not initialized
        level4 = null;
        // level4 = new NullPointerLevel4();
    }
    
}
