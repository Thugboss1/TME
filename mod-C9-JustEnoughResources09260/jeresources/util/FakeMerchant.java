// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.util.math.BlockPos;
import jeresources.compatibility.CompatBase;
import net.minecraft.world.World;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import javax.annotation.Nullable;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.IMerchant;

public class FakeMerchant implements IMerchant
{
    public void func_70932_a_(final EntityPlayer player) {
    }
    
    public EntityPlayer func_70931_l_() {
        return null;
    }
    
    @Nullable
    public MerchantRecipeList func_70934_b(final EntityPlayer player) {
        return null;
    }
    
    public void func_70930_a(@Nullable final MerchantRecipeList recipeList) {
    }
    
    public void func_70933_a(final MerchantRecipe recipe) {
    }
    
    public void func_110297_a_(final ItemStack stack) {
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
    
    public World func_190670_t_() {
        return CompatBase.getWorld();
    }
    
    public BlockPos func_190671_u_() {
        return BlockPos.field_177992_a;
    }
}
