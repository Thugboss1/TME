// 
// Decompiled by Procyon v0.6.0
// 

package squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore;

import org.objectweb.asm.ClassWriter;

public class ObfRemappingClassWriter extends ClassWriter
{
    public ObfRemappingClassWriter(final int flags) {
        super(flags);
    }
    
    protected String getCommonSuperClass(final String type1, final String type2) {
        final ClassLoader classLoader = this.getClass().getClassLoader();
        Class<?> c;
        Class<?> d;
        try {
            c = Class.forName(ObfHelper.toDeobfClassName(type1.replace('/', '.')), false, classLoader);
            d = Class.forName(ObfHelper.toDeobfClassName(type2.replace('/', '.')), false, classLoader);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        if (c.isAssignableFrom(d)) {
            return type1;
        }
        if (d.isAssignableFrom(c)) {
            return type2;
        }
        if (c.isInterface() || d.isInterface()) {
            return "java/lang/Object";
        }
        do {
            c = c.getSuperclass();
        } while (!c.isAssignableFrom(d));
        return ObfHelper.toObfClassName(c.getName()).replace('.', '/');
    }
}
