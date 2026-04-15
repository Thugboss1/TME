// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import java.util.HashMap;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import java.util.Map;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraftforge.fml.common.Optional;
import ic2.api.tile.IWrenchable;
import net.minecraft.block.Block;

@Optional.Interface(modid = "ic2", iface = "ic2.api.tile.IWrenchable")
public class BlockLight extends Block implements IWrenchable
{
    public static final int DAMAGE_WHITE_OFF = 0;
    public static final int DAMAGE_WHITE_ON = 1;
    public static final int DAMAGE_ORANGE_OFF = 2;
    public static final int DAMAGE_ORANGE_ON = 3;
    public static final int DAMAGE_MAX = 3;
    public static final PropertyInteger TYPE;
    public static Map<Integer, Boolean> blocks;
    
    public BlockLight() {
        super(Material.field_151591_t);
        this.func_149711_c(0.3f);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_149647_a((CreativeTabs)EnergyControl.creativeTab);
        BlockLight.blocks = new HashMap<Integer, Boolean>();
        this.register(0, false);
        this.register(1, true);
        this.register(2, false);
        this.register(3, true);
    }
    
    public void register(final int damage, final boolean isOn) {
        BlockLight.blocks.put(damage, isOn);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockLight.TYPE });
    }
    
    public final IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLight.TYPE, (Comparable)meta);
    }
    
    public final int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockLight.TYPE);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final int meta = this.func_176201_c(state);
        if (meta == 1 || meta % 2 == 1) {
            return 15;
        }
        return 0;
    }
    
    public int func_180651_a(final IBlockState state) {
        final int i = this.func_176201_c(state);
        if (i % 2 == 0) {
            return i;
        }
        return i - 1;
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        this.updateBlockState(world, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        this.updateBlockState(world, pos, state);
    }
    
    private void updateBlockState(final World world, final BlockPos pos, final IBlockState state) {
        if (world.field_72995_K) {
            return;
        }
        final int meta = this.func_176201_c(state);
        if (meta % 2 == 1) {
            if (world.func_175687_A(pos) == 0) {
                world.func_175656_a(pos, this.func_176203_a(meta - 1));
            }
        }
        else if (world.func_175687_A(pos) > 0) {
            world.func_175656_a(pos, this.func_176203_a(meta + 1));
        }
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i <= 3; ++i) {
            if (i % 2 == 0) {
                items.add((Object)new ItemStack((Block)this, 1, i));
            }
        }
    }
    
    public EnumFacing getFacing(final World world, final BlockPos pos) {
        return EnumFacing.UP;
    }
    
    public boolean setFacing(final World world, final BlockPos pos, final EnumFacing newDirection, final EntityPlayer player) {
        return false;
    }
    
    public boolean wrenchCanRemove(final World world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public List<ItemStack> getWrenchDrops(final World world, final BlockPos pos, final IBlockState state, final TileEntity te, final EntityPlayer player, final int fortune) {
        return this.getDrops((IBlockAccess)world, pos, state, 1);
    }
    
    static {
        TYPE = PropertyInteger.func_177719_a("type", 0, 3);
    }
}
