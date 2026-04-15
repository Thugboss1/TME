// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.items;

import net.minecraft.util.NonNullList;
import net.minecraft.block.SoundType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import ic2.core.util.StackUtil;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import ic2.core.ref.ItemName;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import ic2.core.ref.IItemModelProvider;
import net.minecraft.item.ItemBlock;

public class ItemDoubleSlab extends ItemBlock implements IItemModelProvider
{
    protected final String location;
    
    public ItemDoubleSlab() {
        super((Block)Blocks.field_150334_T);
        this.func_77637_a((CreativeTabs)IC2.tabIC2);
        BlocksItems.registerItem((Item)this, new ResourceLocation("advanced_solar_panels", this.location = ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)Blocks.field_150334_T)).func_110623_a()));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("advanced_solar_panels:" + this.location, (String)null));
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        final ItemStack stack = StackUtil.get(player, hand);
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(facing);
        }
        if (!StackUtil.isEmpty(stack) && player.func_175151_a(pos, facing, stack) && world.func_190527_a(block, pos, false, facing, (Entity)player)) {
            if (this.placeBlockAt(stack, player, world, pos, facing, hitX, hitY, hitZ, block.func_176203_a(this.func_77647_b(stack.func_77960_j())))) {
                final SoundType soundtype = this.field_150939_a.getSoundType(state, world, pos, (Entity)player);
                world.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                StackUtil.consumeOrError(player, hand, 1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this));
        }
    }
}
