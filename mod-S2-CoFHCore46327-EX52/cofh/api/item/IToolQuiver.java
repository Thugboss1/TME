// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public interface IToolQuiver
{
    EntityArrow createEntityArrow(final World p0, final ItemStack p1, final EntityLivingBase p2);
    
    default boolean allowCustomArrowOverride(final ItemStack item) {
        return true;
    }
    
    boolean isEmpty(final ItemStack p0, final EntityLivingBase p1);
    
    void onArrowFired(final ItemStack p0, final EntityLivingBase p1);
}
