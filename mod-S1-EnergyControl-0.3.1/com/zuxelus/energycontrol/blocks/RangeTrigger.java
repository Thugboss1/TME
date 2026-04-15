// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityRangeTrigger;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.block.properties.PropertyEnum;

public class RangeTrigger extends FacingHorizontalEC
{
    public static final PropertyEnum<EnumState> STATE;
    
    public TileEntityFacing createTileEntity(final int meta) {
        return new TileEntityRangeTrigger();
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return super.func_176203_a(meta).func_177226_a((IProperty)RangeTrigger.STATE, (Comparable)EnumState.getState(meta / 4));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return super.func_176201_c(state) + 4 * ((EnumState)state.func_177229_b((IProperty)RangeTrigger.STATE)).getId();
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)RangeTrigger.field_185512_D, (IProperty)RangeTrigger.STATE });
    }
    
    @Override
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return super.func_180642_a(world, pos, facing, hitZ, hitZ, hitZ, meta, placer).func_177226_a((IProperty)RangeTrigger.STATE, (Comparable)EnumState.OFF);
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = blockAccess.func_175625_s(pos);
        if (!(te instanceof TileEntityRangeTrigger)) {
            return 0;
        }
        return ((TileEntityRangeTrigger)te).getPowered() ? 15 : 0;
    }
    
    @Override
    protected int getBlockGuiId() {
        return 8;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    static {
        STATE = PropertyEnum.func_177709_a("state", (Class)EnumState.class);
    }
    
    public enum EnumState implements IStringSerializable
    {
        OFF(0, "off"), 
        ON(1, "on"), 
        ERROR(2, "error");
        
        private final int id;
        private final String name;
        
        private EnumState(final int id, final String name) {
            this.id = id;
            this.name = name;
        }
        
        public int getId() {
            return this.id;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public static EnumState getState(final int id) {
            switch (id) {
                default: {
                    return EnumState.OFF;
                }
                case 1: {
                    return EnumState.ON;
                }
                case 2: {
                    return EnumState.ERROR;
                }
            }
        }
    }
}
