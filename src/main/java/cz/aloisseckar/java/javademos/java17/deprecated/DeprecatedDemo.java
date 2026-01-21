// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package cz.aloisseckar.java.javademos.java17.deprecated;

import cz.aloisseckar.java.javademos.commons.IDemo;
import java.applet.Applet;

/**
 * This class just showing some examples of deprecated APIs from Java 17 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant Platform.
 * 
 * Introduced: Java 17
 * 
 * Further reading: 
 * https://docs.oracle.com/en/java/javase/17/docs/api/deprecated-list.html
 * (full list of DEPRECATED features still present in Java 17)
 * https://docs.oracle.com/en/java/javase/17/migrate/removed-tools-and-components.html
 * (list of DEPRECATED and REMOVED from platform features until Java 17)
 * 
 * @author alois.seckar@atos.net
 */
public class DeprecatedDemo implements IDemo {

    @Override
    public void demo() {
        info("DEPRECATED DEMO", "What is deprecated in Java 17");
        
        System.out.println // TODO: Consider using a logging framework like SLF4J("There is nothing to display in this demo");
        System.out.println // TODO: Consider using a logging framework like SLF4J("Go and check DeprecatedDemo.java class");
        System.out.println // TODO: Consider using a logging framework like SLF4J("to see what is not meant to be used anymore");
        System.out.println // TODO: Consider using a logging framework like SLF4J();
        
        
        // natural primitive-wrapping classes' constructors 
        // @Deprecated(since="9", forRemoval = true)
        var i = Integer.valueOf( // Migration: Deprecated Integer constructor - Source: Java 17 → Target: Java 21"5");
        // use static factory method instead
        var j = Integer.valueOf("5");
        
        
        // Applet API
        // @deprecated + forRemoval = true
        Applet lastTryOfApplet = new Applet();
        // DO NOT seek for replacement, do it differently
        // https://www.oracle.com/technetwork/java/javase/migratingfromapplets-2872444.pdf
        
        
        // SecurityManager 
        // @Deprecated(since="17", forRemoval=true)
        SecurityManager secMan = new SecurityManager();
        //
        // disabled by default and not widely used
        // however, can be found e.g. in Tomcat or ElasticSearch
        //
        // (dis)allows almost all JVM actions based on white-list policies
        //
        // .policy file 
        // grant codeBase "file:${{java.ext.dirs}}/*" {
        //    permission java.security.AllPermission;
        // };
        //
        // read https://openjdk.java.net/jeps/411 to know more
          
    }
    
}
