// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.entity.IProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IPosition;
import net.minecraft.world.World;
import net.minecraft.dispenser.BehaviorProjectileDispense;

public class BehaviorDynamiteDispense extends BehaviorProjectileDispense
{
    private final boolean sticky;
    
    public BehaviorDynamiteDispense(final boolean sticky) {
        this.sticky = sticky;
    }
    
    protected IProjectile func_82499_a(final World world, final IPosition pos, final ItemStack stack) {
        if (this.sticky) {
            return (IProjectile)new EntityStickyDynamite(world, pos.func_82615_a(), pos.func_82617_b(), pos.func_82616_c());
        }
        return (IProjectile)new EntityDynamite(world, pos.func_82615_a(), pos.func_82617_b(), pos.func_82616_c());
    }
}
