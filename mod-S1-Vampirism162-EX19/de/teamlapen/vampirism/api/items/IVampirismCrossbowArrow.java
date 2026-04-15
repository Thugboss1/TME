// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.projectile.EntityArrow;

public interface IVampirismCrossbowArrow<T extends EntityArrow & IEntityCrossbowArrow>
{
    T createEntity(final ItemStack p0, final World p1, final EntityPlayer p2, final double p3, final double p4, final boolean p5);
    
    boolean isCanBeInfinite(final ItemStack p0);
    
    boolean isBurning(final ItemStack p0);
    
    void onHitBlock(final ItemStack p0, final BlockPos p1, final IEntityCrossbowArrow p2, final Entity p3);
    
    void onHitEntity(final ItemStack p0, final EntityLivingBase p1, final IEntityCrossbowArrow p2, final Entity p3);
}
