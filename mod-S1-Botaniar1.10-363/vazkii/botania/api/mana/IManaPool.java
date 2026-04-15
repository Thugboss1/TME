// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.item.EnumDyeColor;

public interface IManaPool extends IManaReceiver
{
    boolean isOutputtingPower();
    
    EnumDyeColor getColor();
    
    void setColor(final EnumDyeColor p0);
}
