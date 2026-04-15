// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.entities;

import net.minecraft.item.EnumRarity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import thaumcraft.api.items.RechargeHelper;
import com.verdantartifice.thaumicwonders.common.entities.EntityFlyingCarpet;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCauldron;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.items.IRechargable;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemFlyingCarpet extends ItemTW implements IRechargable
{
    public static final int CAPACITY = 240;
    
    public ItemFlyingCarpet() {
        super("flying_carpet");
        this.func_185043_a(new ResourceLocation("thaumicwonders", "color"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                EnumDyeColor color = null;
                if (stack != null && stack.func_77973_b() instanceof ItemFlyingCarpet) {
                    color = ((ItemFlyingCarpet)stack.func_77973_b()).getDyeColor(stack);
                }
                if (color == null) {
                    color = EnumDyeColor.RED;
                }
                return color.func_176765_a() / 16.0f;
            }
        });
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final IBlockState state = world.func_180495_p(pos);
        if (!world.field_72995_K && state.func_177230_c() == Blocks.field_150383_bp) {
            final int level = (int)state.func_177229_b((IProperty)BlockCauldron.field_176591_a);
            if (level > 0) {
                this.removeDyeColor(player.func_184586_b(hand));
                Blocks.field_150383_bp.func_176590_a(world, pos, state, level - 1);
                return EnumActionResult.SUCCESS;
            }
            return EnumActionResult.PASS;
        }
        else {
            if (world.field_72995_K || state.func_177230_c() == BlocksTC.rechargePedestal) {
                return EnumActionResult.PASS;
            }
            if (side != EnumFacing.UP) {
                return EnumActionResult.PASS;
            }
            final double posX = pos.func_177958_n() + (double)hitX;
            final double posY = pos.func_177956_o() + (double)hitY;
            final double posZ = pos.func_177952_p() + (double)hitZ;
            final EntityFlyingCarpet entityCarpet = new EntityFlyingCarpet(world, posX, posY, posZ);
            if (player.func_184586_b(hand).func_77942_o()) {
                entityCarpet.setVisCharge(RechargeHelper.getCharge(player.func_184586_b(hand)));
                entityCarpet.setEnergy(player.func_184586_b(hand).func_77978_p().func_74762_e("energy"));
                entityCarpet.setDyeColor(this.getDyeColor(player.func_184586_b(hand)));
            }
            entityCarpet.field_70177_z = player.field_70177_z;
            world.func_72838_d((Entity)entityCarpet);
            world.func_184148_a((EntityPlayer)null, posX, posY, posZ, SoundEvents.field_187552_ah, SoundCategory.BLOCKS, 1.0f, 1.0f);
            player.func_184586_b(hand).func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase player) {
        return 240;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack stack, final EntityLivingBase player) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
    
    public EnumDyeColor getDyeColor(final ItemStack stack) {
        final NBTTagCompound compound = stack.func_77978_p();
        if (compound != null) {
            final NBTTagCompound innerCompound = compound.func_74775_l("display");
            if (innerCompound != null && innerCompound.func_74764_b("color")) {
                return EnumDyeColor.func_176764_b(innerCompound.func_74762_e("color"));
            }
        }
        return null;
    }
    
    public void setDyeColor(final ItemStack stack, final EnumDyeColor color) {
        if (color == null) {
            return;
        }
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound compound = stack.func_77978_p();
        if (!compound.func_74764_b("display")) {
            compound.func_74782_a("display", (NBTBase)new NBTTagCompound());
        }
        compound.func_74775_l("display").func_74768_a("color", color.func_176765_a());
    }
    
    public void removeDyeColor(final ItemStack stack) {
        final NBTTagCompound compound = stack.func_77978_p();
        if (compound != null) {
            final NBTTagCompound innerCompound = compound.func_74775_l("display");
            if (innerCompound != null && innerCompound.func_74764_b("color")) {
                innerCompound.func_82580_o("color");
            }
        }
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
}
