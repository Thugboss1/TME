// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.fruits;

import java.util.Locale;

public enum FruitPod
{
    COCOA, 
    BANANA, 
    COCONUT, 
    PLANTAIN, 
    RED_BANANA, 
    PAPAYIMAR;
    
    public String getModelName() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
}
