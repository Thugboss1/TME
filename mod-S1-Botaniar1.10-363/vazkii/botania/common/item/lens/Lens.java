// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.api.mana.IManaSpreader;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;

public class Lens
{
    public void apply(final ItemStack stack, final BurstProperties props) {
    }
    
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        return dead;
    }
    
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
    }
    
    public boolean allowBurstShooting(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        return true;
    }
    
    public void onControlledSpreaderTick(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
    }
    
    public void onControlledSpreaderPulse(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
    }
    
    public int getManaToTransfer(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack, final IManaReceiver receiver) {
        return burst.getMana();
    }
}
