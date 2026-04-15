// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.asm;

import java.lang.reflect.Method;
import java.lang.reflect.Field;

public interface FieldFilter
{
    boolean canUse(final Field p0);
    
    boolean canUse(final Field p0, final Method p1);
    
    boolean canRead(final Field p0);
    
    boolean canWrite(final Field p0);
}
