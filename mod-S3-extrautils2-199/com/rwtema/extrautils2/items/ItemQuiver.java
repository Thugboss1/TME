// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.IXUItemTexture;
import net.minecraft.item.ItemArrow;

public class ItemQuiver extends ItemArrow implements IXUItemTexture
{
    public ItemQuiver() {
        this.func_77625_d(1);
    }
    
    public boolean isInfinite(final ItemStack stack, final ItemStack bow, final EntityPlayer player) {
        return true;
    }
    
    public EntityArrow func_185052_a(final World worldIn, final ItemStack stack, final EntityLivingBase shooter) {
        return super.func_185052_a(worldIn, stack, shooter);
    }
    
    public String getTexture(final int i) {
        return "quiver";
    }
    
    public int getMaxMetadata() {
        return 0;
    }
    
    public boolean renderAsTool() {
        return false;
    }
}
