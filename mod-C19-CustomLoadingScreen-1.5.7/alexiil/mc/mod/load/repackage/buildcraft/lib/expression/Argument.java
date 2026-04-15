// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import java.util.Locale;

public class Argument
{
    public final String name;
    public final Class<?> type;
    
    public Argument(final String name, final Class<?> type) {
        this.name = name;
        this.type = type;
    }
    
    public static Argument argLong(final String name) {
        return new Argument(name, Long.TYPE);
    }
    
    public static Argument argDouble(final String name) {
        return new Argument(name, Double.TYPE);
    }
    
    public static Argument argBoolean(final String name) {
        return new Argument(name, Boolean.TYPE);
    }
    
    public static Argument argString(final String name) {
        return new Argument(name, String.class);
    }
    
    public static Argument argObject(final String name, final Class<?> type) {
        return new Argument(name, type);
    }
    
    @Override
    public String toString() {
        return this.type.getSimpleName().toLowerCase(Locale.ROOT) + " '" + this.name + "'";
    }
}
