// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import javax.annotation.Nullable;

public final class WrappedIngredient
{
    public final Object wrappedIngredient;
    public boolean tooltip;
    
    @Nullable
    public static Object unwrap(@Nullable final Object object) {
        if (object instanceof WrappedIngredient) {
            return unwrap(((WrappedIngredient)object).wrappedIngredient);
        }
        return object;
    }
    
    public WrappedIngredient(@Nullable final Object o) {
        this.tooltip = false;
        this.wrappedIngredient = o;
    }
    
    public WrappedIngredient tooltip() {
        this.tooltip = true;
        return this;
    }
}
