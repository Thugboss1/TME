// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.capability.projectile;

import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.traits.IProjectileTrait;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public interface ITinkerProjectile extends INBTSerializable<NBTTagCompound>
{
    @Nonnull
    ItemStack getItemStack();
    
    void setItemStack(@Nonnull final ItemStack p0);
    
    @Nonnull
    ItemStack getLaunchingStack();
    
    void setLaunchingStack(@Nonnull final ItemStack p0);
    
    List<IProjectileTrait> getProjectileTraits();
    
    boolean pickup(final EntityLivingBase p0, final boolean p1);
    
    void setPower(final float p0);
    
    float getPower();
}
