// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.properties.PropertyEnum;
import com.jaquadro.minecraft.storagedrawers.api.storage.INetworked;
import net.minecraft.block.Block;

public class BlockTrim extends Block implements INetworked
{
    public static final PropertyEnum VARIANT;
    
    public String[] getResourceVariants() {
        final String[] variants = new String[BlockPlanks.EnumType.values().length];
        int index = 0;
        for (final BlockPlanks.EnumType type : BlockPlanks.EnumType.values()) {
            variants[index++] = '_' + type.func_176610_l();
        }
        return variants;
    }
    
    public BlockTrim(final String registryName, final String name) {
        super(Material.field_151575_d);
        this.func_149663_c(name);
        this.setRegistryName(registryName);
        this.func_149647_a(ModCreativeTabs.tabStorageDrawers);
        this.func_149711_c(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.setDefaultState();
    }
    
    protected void setDefaultState() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockTrim.VARIANT, (Comparable)BlockPlanks.EnumType.OAK));
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, true);
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, @Nonnull final ItemStack stack) {
        super.func_180657_a(worldIn, player, pos, state, te, stack);
        worldIn.func_175698_g(pos);
    }
    
    @Nonnull
    protected ItemStack getMainDrop(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return new ItemStack(Item.func_150898_a((Block)this), 1, state.func_177230_c().func_176201_c(state));
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final ItemStack dropStack = this.getMainDrop(world, pos, state);
        final ArrayList<ItemStack> drops = new ArrayList<ItemStack>();
        drops.add(dropStack);
        return drops;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        for (final BlockPlanks.EnumType type : BlockPlanks.EnumType.values()) {
            list.add((Object)new ItemStack((Block)this, 1, type.func_176839_a()));
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockTrim.VARIANT, (Comparable)BlockPlanks.EnumType.func_176837_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockPlanks.EnumType)state.func_177229_b((IProperty)BlockTrim.VARIANT)).func_176839_a();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockTrim.VARIANT });
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)BlockPlanks.EnumType.class);
    }
}
