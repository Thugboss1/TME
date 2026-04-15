// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools.ranged;

import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IAmmo
{
    int getCurrentAmmo(@Nonnull final ItemStack p0);
    
    int getMaxAmmo(@Nonnull final ItemStack p0);
    
    boolean addAmmo(@Nonnull final ItemStack p0, @Nullable final EntityLivingBase p1);
    
    boolean useAmmo(@Nonnull final ItemStack p0, @Nullable final EntityLivingBase p1);
    
    void setAmmo(final int p0, @Nonnull final ItemStack p1);
    
    EntityProjectileBase getProjectile(@Nonnull final ItemStack p0, @Nonnull final ItemStack p1, final World p2, final EntityPlayer p3, final float p4, final float p5, final float p6, final boolean p7);
}
