// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

public interface IManaReceiver extends IManaBlock
{
    boolean isFull();
    
    void recieveMana(final int p0);
    
    boolean canRecieveManaFromBursts();
}
