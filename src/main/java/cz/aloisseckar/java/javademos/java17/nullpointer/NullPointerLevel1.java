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
public class NullPointerLevel1 {
    
    @Getter
    private final NullPointerLevel2 level2;
    
    public NullPointerLevel1() {
        // this is ok, nested member is properly initialized
        level2 = new NullPointerLevel2();
    }
    
}
