// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.blocks;

import net.minecraft.world.IBlockAccess;
import com.zuxelus.zlib.tileentities.TileEntityInventory;
import java.util.List;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.common.Optional;
import ic2.api.tile.IWrenchable;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.BlockDirectional;

@Optional.Interface(modid = "ic2", iface = "ic2.api.tile.IWrenchable")
public abstract class FacingBlock extends BlockDirectional implements ITileEntityProvider, IWrenchable
{
    public FacingBlock() {
        super(Material.field_151573_f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149711_c(3.0f);
        this.func_149647_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    protected abstract TileEntityFacing createTileEntity();
    
    public TileEntity func_149915_a(final World world, final int meta) {
        final TileEntityFacing te = this.createTileEntity();
        te.setFacing(meta);
        return te;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FacingBlock.field_176387_N)).func_176745_a();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)FacingBlock.field_176387_N });
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        if (placer.field_70125_A >= 65.0f) {
            return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)EnumFacing.UP);
        }
        if (placer.field_70125_A <= -65.0f) {
            return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)EnumFacing.DOWN);
        }
        switch (MathHelper.func_76128_c(placer.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3) {
            case 0: {
                return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)EnumFacing.NORTH);
            }
            case 1: {
                return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)EnumFacing.EAST);
            }
            case 2: {
                return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)EnumFacing.SOUTH);
            }
            case 3: {
                return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)EnumFacing.WEST);
            }
            default: {
                return this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)placer.func_174811_aO().func_176734_d());
            }
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityFacing) {
            switch (((TileEntityFacing)te).getFacing()) {
                case UP:
                case DOWN: {
                    ((TileEntityFacing)te).setRotation(placer.func_174811_aO().func_176734_d());
                    break;
                }
                case NORTH:
                case SOUTH:
                case EAST:
                case WEST: {
                    ((TileEntityFacing)te).setRotation(EnumFacing.DOWN);
                    break;
                }
            }
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IInventory) {
            InventoryHelper.func_180175_a(world, pos, (IInventory)te);
            world.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(world, pos, state);
    }
    
    protected abstract int getBlockGuiId();
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (CrossModLoader.getCrossMod("ic2").isWrench(player.func_184586_b(hand))) {
            return true;
        }
        if (!world.field_72995_K) {
            player.openGui((Object)EnergyControl.instance, this.getBlockGuiId(), world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public EnumFacing getFacing(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityFacing) {
            return ((TileEntityFacing)te).getFacing();
        }
        return EnumFacing.NORTH;
    }
    
    public boolean setFacing(final World world, final BlockPos pos, final EnumFacing newDirection, final EntityPlayer player) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityFacing) {
            ((TileEntityFacing)te).setFacing(newDirection.func_176745_a());
            if (newDirection.func_176745_a() > 1 && te instanceof TileEntityInfoPanel) {
                ((TileEntityFacing)te).setRotation(newDirection.func_176745_a());
            }
            world.func_175656_a(pos, this.func_176223_P().func_177226_a((IProperty)FacingBlock.field_176387_N, (Comparable)newDirection));
            return true;
        }
        return false;
    }
    
    public boolean wrenchCanRemove(final World world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public List<ItemStack> getWrenchDrops(final World world, final BlockPos pos, final IBlockState state, final TileEntity te, final EntityPlayer player, final int fortune) {
        if (!(te instanceof TileEntityInventory)) {
            return this.getDrops((IBlockAccess)world, pos, state, 1);
        }
        final List<ItemStack> list = ((TileEntityInventory)te).getDrops(fortune);
        list.add(new ItemStack((Block)this));
        return list;
    }
}
