// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.item.ItemStack;

public interface ILensControl extends ILens
{
    boolean isControlLens(final ItemStack p0);
    
    boolean allowBurstShooting(final ItemStack p0, final IManaSpreader p1, final boolean p2);
    
    void onControlledSpreaderTick(final ItemStack p0, final IManaSpreader p1, final boolean p2);
    
    void onControlledSpreaderPulse(final ItemStack p0, final IManaSpreader p1, final boolean p2);
}
