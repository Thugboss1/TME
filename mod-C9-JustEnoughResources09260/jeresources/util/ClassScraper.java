// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class ClassScraper
{
    public static Set<Class> getSuperInterfaces(final Class[] childInterfaces) {
        final Set<Class> allInterfaces = new HashSet<Class>();
        for (final Class childInterface : childInterfaces) {
            allInterfaces.add(childInterface);
            allInterfaces.addAll(getSuperInterfaces(childInterface.getInterfaces()));
        }
        return allInterfaces;
    }
    
    public static Set<Class> getGeneralizations(final Class classObject) {
        final Set<Class> generalizations = new HashSet<Class>();
        generalizations.add(classObject);
        final Class superClass = classObject.getSuperclass();
        if (superClass != null) {
            generalizations.addAll(getGeneralizations(superClass));
        }
        final Class[] interfaces;
        final Class[] superInterfaces = interfaces = classObject.getInterfaces();
        for (final Class superInterface : interfaces) {
            generalizations.addAll(getGeneralizations(superInterface));
        }
        return generalizations;
    }
}
