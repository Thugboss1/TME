// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools;

import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IAmmoUser
{
    @Nonnull
    ItemStack findAmmo(@Nonnull final ItemStack p0, final EntityLivingBase p1);
    
    @Nonnull
    ItemStack getAmmoToRender(@Nonnull final ItemStack p0, final EntityLivingBase p1);
}
