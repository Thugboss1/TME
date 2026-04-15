// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib;

import thaumcraft.common.entities.projectile.EntityAlumentum;
import net.minecraft.entity.IProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IPosition;
import net.minecraft.world.World;
import net.minecraft.dispenser.BehaviorProjectileDispense;

public class BehaviorDispenseAlumetum extends BehaviorProjectileDispense
{
    protected IProjectile func_82499_a(final World worldIn, final IPosition position, final ItemStack stackIn) {
        return (IProjectile)new EntityAlumentum(worldIn, position.func_82615_a(), position.func_82617_b(), position.func_82616_c());
    }
}
