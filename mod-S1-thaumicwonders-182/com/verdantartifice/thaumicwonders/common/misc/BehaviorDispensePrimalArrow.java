// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.misc;

import com.verdantartifice.thaumicwonders.common.entities.EntityPrimalArrow;
import net.minecraft.entity.IProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IPosition;
import net.minecraft.world.World;
import net.minecraft.dispenser.BehaviorProjectileDispense;

public class BehaviorDispensePrimalArrow extends BehaviorProjectileDispense
{
    protected IProjectile func_82499_a(final World worldIn, final IPosition position, final ItemStack stackIn) {
        final EntityPrimalArrow entity = new EntityPrimalArrow(worldIn, position.func_82615_a(), position.func_82617_b(), position.func_82616_c());
        entity.setArrowType(stackIn.func_77960_j());
        return (IProjectile)entity;
    }
}
