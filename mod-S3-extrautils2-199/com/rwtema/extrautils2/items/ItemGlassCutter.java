// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.compatibility.CompatHelper112;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Items;
import javax.annotation.Nonnull;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.api.recipes.ICustomRecipeMatching;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemGlassCutter extends XUItemFlatMetadata implements ICustomRecipeMatching
{
    public ItemGlassCutter() {
        super(new String[] { "glasscutter" });
        this.func_77625_d(1);
        this.func_77656_e(250);
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState blockIn, final BlockPos pos, final EntityLivingBase entityLiving) {
        if (blockIn.func_185887_b(worldIn, pos) != 0.0f) {
            stack.func_77972_a(1, entityLiving);
        }
        return true;
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        final NBTTagList tagList = stack.func_77986_q();
        if (tagList != null) {
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                if (tagList.func_150305_b(i).func_74765_d("id") == Enchantment.func_185258_b(Enchantments.field_185306_r)) {
                    tagList.func_74744_a(i);
                    break;
                }
            }
        }
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return false;
    }
    
    @Override
    public boolean renderAsTool() {
        return true;
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        final IBlockState blockState = player.field_70170_p.func_180495_p(pos);
        if (!player.field_71075_bZ.field_75098_d && blockState.func_177230_c().func_149688_o(blockState) == Material.field_151592_s) {
            if (EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, itemstack) == 0) {
                itemstack.func_77966_a(Enchantments.field_185306_r, 1);
            }
        }
        else {
            final NBTTagList tagList = itemstack.func_77986_q();
            if (tagList != null) {
                for (int i = 0; i < tagList.func_74745_c(); ++i) {
                    if (tagList.func_150305_b(i).func_74765_d("id") == Enchantment.func_185258_b(Enchantments.field_185306_r)) {
                        tagList.func_74744_a(i);
                        break;
                    }
                }
            }
        }
        return super.onBlockStartBreak(itemstack, pos, player);
    }
    
    public boolean canHarvestBlock(@Nonnull final IBlockState state, final ItemStack stack) {
        return state.func_185904_a() == Material.field_151592_s;
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return (state.func_185904_a() == Material.field_151592_s) ? 4.0f : super.func_150893_a(stack, state);
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return OreDictionary.itemMatches(new ItemStack(Items.field_151042_j), repair, false) || super.func_82789_a(toRepair, repair);
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        final ItemStack copy = itemStack.func_77946_l();
        CompatHelper112.damage(copy, 1, ExtraUtils2.RANDOM);
        return copy;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return stack.func_77952_i() < stack.func_77958_k();
    }
    
    @Override
    public boolean itemsMatch(final ItemStack slot, @Nonnull final ItemStack target) {
        return slot.func_77973_b() == target.func_77973_b();
    }
}
