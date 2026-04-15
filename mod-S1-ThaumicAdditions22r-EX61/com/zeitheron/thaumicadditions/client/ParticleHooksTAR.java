// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client;

import com.zeitheron.hammercore.utils.FinalFieldHelper;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;
import thaumcraft.client.fx.particles.FXGeneric;

public class ParticleHooksTAR
{
    private static ReFl<Integer> gridSize;
    private static ReFl<float[]> scaleFrames;
    
    public static boolean isSoundingFX(final FXGeneric fx) {
        final float[] sf;
        return fx.field_70547_e == 44 && ParticleHooksTAR.gridSize.get(fx) == 16 && (sf = ParticleHooksTAR.scaleFrames.get(fx)).length == 45 && sf[0] == 9.0f;
    }
    
    static {
        ParticleHooksTAR.gridSize = (ReFl<Integer>)getf((Class<Object>)Integer.TYPE, FXGeneric.class, "gridSize");
        ParticleHooksTAR.scaleFrames = (ReFl<float[]>)getf((Class<Object>)float[].class, FXGeneric.class, "scaleFrames");
    }
    
    static class ReMg
    {
        private static <T> ReFl<T> getf(final Class<T> retType, final Class<?> cls, final String fn) {
            try {
                return new ReFl<T>(cls.getDeclaredField(fn));
            }
            catch (final NoSuchFieldException | SecurityException ex) {
                return null;
            }
        }
    }
    
    static class ReFl<T>
    {
        private final Field f;
        private final boolean fn;
        
        public ReFl(final Field f) {
            this.f = f;
            this.fn = Modifier.isFinal(f.getModifiers());
            this.f.setAccessible(true);
        }
        
        boolean set(final Object inst, final T val) {
            try {
                if (this.fn) {
                    return FinalFieldHelper.setFinalField(this.f, inst, (Object)val);
                }
                this.f.set(inst, val);
                return true;
            }
            catch (final ReflectiveOperationException ex) {
                return false;
            }
        }
        
        T get(final Object inst) {
            try {
                return (T)this.f.get(inst);
            }
            catch (final IllegalArgumentException | IllegalAccessException ex) {
                return null;
            }
        }
    }
}
