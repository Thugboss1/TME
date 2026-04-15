// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.seed;

import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.text.translation.I18n;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import com.zeitheron.thaumicadditions.blocks.plants.BlockVisCrop;
import thaumcraft.api.aspects.Aspect;
import net.minecraftforge.common.IPlantable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import net.minecraft.item.ItemSeeds;

public class ItemVisSeeds extends ItemSeeds implements IEssentiaContainerItem
{
    public static final int ASPECT_COUNT = 2;
    
    public ItemVisSeeds() {
        super((Block)null, Blocks.field_150458_ak);
        this.func_77655_b("vis_seeds");
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack itemstack = player.func_184586_b(hand);
        final IBlockState state = worldIn.func_180495_p(pos);
        if (facing == EnumFacing.UP && player.func_175151_a(pos.func_177972_a(facing), facing, itemstack) && state.func_177230_c().canSustainPlant(state, (IBlockAccess)worldIn, pos, EnumFacing.UP, (IPlantable)this) && worldIn.func_175623_d(pos.func_177984_a())) {
            final Aspect asp = Aspect.getAspect(itemstack.func_77978_p().func_74779_i("Aspect"));
            worldIn.func_175656_a(pos.func_177984_a(), BlocksTAR.VIS_CROPS.get(asp).func_176223_P());
            if (player instanceof EntityPlayerMP) {
                CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, pos.func_177984_a(), itemstack);
            }
            itemstack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Crop;
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return BlocksTAR.VIS_CROPS.get(AspectUtil.cycleRandomAspect()).func_176223_P();
    }
    
    public static int getColor(final ItemStack stack, final int layer) {
        if (layer == 1 && stack.func_77942_o() && stack.func_77978_p().func_150297_b("Aspect", 8)) {
            final Aspect a = Aspect.getAspect(stack.func_77978_p().func_74779_i("Aspect"));
            if (a != null) {
                return a.getColor();
            }
        }
        return 16777215;
    }
    
    public static ItemStack create(final Aspect aspect, final int count) {
        final ItemStack stack = new ItemStack((Item)ItemsTAR.VIS_SEEDS, count);
        stack.func_77982_d(new NBTTagCompound());
        stack.func_77978_p().func_74778_a("Aspect", aspect.getTag());
        return stack;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final Aspect a : Aspect.aspects.values()) {
                items.add((Object)create(a, 1));
            }
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        String an = "Unknown";
        if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("Aspect", 8)) {
            final Aspect a = Aspect.getAspect(stack.func_77978_p().func_74779_i("Aspect"));
            if (a != null) {
                an = a.getName();
            }
        }
        return I18n.func_74837_a(this.func_77657_g(stack) + ".name", new Object[] { an }).trim();
    }
    
    public AspectList getAspects(final ItemStack stack) {
        final AspectList al = new AspectList();
        if (stack.func_77942_o()) {
            final NBTTagCompound nbt = stack.func_77978_p();
            if (nbt.func_150297_b("Aspect", 8)) {
                al.add(Aspect.getAspect(nbt.func_74779_i("Aspect")), 2);
            }
        }
        return al;
    }
    
    public boolean ignoreContainedAspects() {
        return false;
    }
    
    public void setAspects(final ItemStack stack, final AspectList list) {
        if (list.getAspects().length > 0) {
            final Aspect a = list.getAspects()[0];
            final int ac = list.getAmount(a) / 2;
            stack.func_190920_e(ac);
            if (!stack.func_77942_o()) {
                stack.func_77982_d(new NBTTagCompound());
            }
            stack.func_77978_p().func_74778_a("Aspect", a.getTag());
        }
    }
}
