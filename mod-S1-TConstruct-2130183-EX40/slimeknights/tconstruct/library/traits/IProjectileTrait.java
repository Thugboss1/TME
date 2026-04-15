// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.traits;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;

public interface IProjectileTrait extends ITrait
{
    void onLaunch(final EntityProjectileBase p0, final World p1, @Nullable final EntityLivingBase p2);
    
    void onProjectileUpdate(final EntityProjectileBase p0, final World p1, final ItemStack p2);
    
    void onMovement(final EntityProjectileBase p0, final World p1, final double p2);
    
    void afterHit(final EntityProjectileBase p0, final World p1, final ItemStack p2, final EntityLivingBase p3, final Entity p4, final double p5);
}
