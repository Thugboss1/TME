// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import hellfirepvp.modularmachinery.common.block.BlockMachineComponent;

public abstract class AnimatedBlockMachineComponent extends BlockMachineComponent
{
    public static PropertyEnum<EnumFacing> FACING;
    
    protected AnimatedBlockMachineComponent(final Material material) {
        super(material);
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)AnimatedBlockMachineComponent.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)AnimatedBlockMachineComponent.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)AnimatedBlockMachineComponent.FACING)).func_176736_b();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)AnimatedBlockMachineComponent.FACING, (Comparable)EnumFacing.func_176731_b(meta));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)AnimatedBlockMachineComponent.FACING });
    }
    
    static {
        AnimatedBlockMachineComponent.FACING = (PropertyEnum<EnumFacing>)PropertyEnum.func_177706_a("facing", (Class)EnumFacing.class, (Enum[])EnumFacing.field_176754_o);
    }
}
