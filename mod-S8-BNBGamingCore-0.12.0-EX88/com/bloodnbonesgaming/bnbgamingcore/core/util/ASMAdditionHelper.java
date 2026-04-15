// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.util;

import java.util.Iterator;

public abstract class ASMAdditionHelper
{
    public Object get(final Object obj, final String fieldName) {
        return null;
    }
    
    public void set(final Object obj, final String fieldName, final Object value) {
    }
    
    public Object invoke(final Object obj, final String methodName, final Object... parameters) {
        return null;
    }
    
    static {
        for (final BNBGamingClassTransformer transformer : BNBGamingClassTransformer.getTransformers()) {
            transformer.setAdditionHelper(new ASMAdditionHelperWrapper(transformer.getName()));
        }
    }
    
    public static class ASMAdditionHelperWrapper extends ASMAdditionHelper
    {
        private final String wrap;
        
        public ASMAdditionHelperWrapper(final String wrap) {
            this.wrap = wrap;
        }
        
        @Override
        public Object get(final Object obj, final String fieldName) {
            return super.get(obj, this.wrap + fieldName);
        }
        
        @Override
        public void set(final Object obj, final String fieldName, final Object value) {
            super.set(obj, this.wrap + fieldName, value);
        }
        
        @Override
        public Object invoke(final Object obj, final String methodName, final Object... parameters) {
            return super.invoke(obj, this.wrap + methodName, parameters);
        }
    }
}
