// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities.projectiles.dispenser;

import biomesoplenty.common.entities.projectiles.EntityMudball;
import net.minecraft.entity.IProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IPosition;
import net.minecraft.world.World;
import net.minecraft.dispenser.BehaviorProjectileDispense;

public class DispenserBehaviorMudball extends BehaviorProjectileDispense
{
    protected IProjectile func_82499_a(final World world, final IPosition position, final ItemStack stack) {
        return (IProjectile)new EntityMudball(world, position.func_82615_a(), position.func_82617_b(), position.func_82616_c());
    }
}
