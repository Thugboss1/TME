// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IToolBow
{
    default void onBowFired(final EntityPlayer player, final ItemStack item) {
    }
    
    default boolean hasCustomArrow(final ItemStack item) {
        return false;
    }
    
    default EntityArrow createEntityArrow(final World world, final ItemStack item, final EntityLivingBase shooter) {
        return null;
    }
    
    default float getArrowDamageMultiplier(final ItemStack item) {
        return 0.0f;
    }
    
    default float getArrowSpeedMultiplier(final ItemStack item) {
        return 0.0f;
    }
}
