// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.item.ItemStack;

public interface ILensEffect
{
    void apply(final ItemStack p0, final BurstProperties p1);
    
    boolean collideBurst(final IManaBurst p0, final RayTraceResult p1, final boolean p2, final boolean p3, final ItemStack p4);
    
    void updateBurst(final IManaBurst p0, final ItemStack p1);
    
    boolean doParticles(final IManaBurst p0, final ItemStack p1);
    
    default int getManaToTransfer(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack, final IManaReceiver receiver) {
        return burst.getMana();
    }
}
