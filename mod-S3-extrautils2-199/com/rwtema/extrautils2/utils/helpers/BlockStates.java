// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import net.minecraft.block.BlockSand;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockStone;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;

public class BlockStates
{
    public static final IBlockState AIR;
    public static final IBlockState COBBLESTONE;
    public static final IBlockState LAVA_LEVEL_0;
    public static final IBlockState WATER_LEVEL_0;
    public static final IBlockState WATER_LEVEL_1;
    public static final IBlockState BEDROCK;
    public static final IBlockState STONE;
    public static final IBlockState TORCH_UP;
    public static final IBlockState SAND;
    public static final IBlockState RED_SAND;
    public static final IBlockState SANDSTONE;
    public static final IBlockState RED_SANDSTONE;
    public static final IBlockState SNOW_LEVEL_0;
    
    static {
        AIR = Blocks.field_150350_a.func_176223_P();
        COBBLESTONE = Blocks.field_150347_e.func_176223_P();
        LAVA_LEVEL_0 = Blocks.field_150353_l.func_176223_P();
        WATER_LEVEL_0 = Blocks.field_150355_j.func_176223_P();
        WATER_LEVEL_1 = Blocks.field_150355_j.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)1);
        BEDROCK = Blocks.field_150357_h.func_176223_P();
        STONE = Blocks.field_150348_b.func_176223_P().func_177226_a((IProperty)BlockStone.field_176247_a, (Comparable)BlockStone.EnumType.STONE);
        TORCH_UP = Blocks.field_150478_aa.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.UP);
        SAND = Blocks.field_150354_m.func_176223_P().func_177226_a((IProperty)BlockSand.field_176504_a, (Comparable)BlockSand.EnumType.SAND);
        RED_SAND = Blocks.field_150354_m.func_176223_P().func_177226_a((IProperty)BlockSand.field_176504_a, (Comparable)BlockSand.EnumType.RED_SAND);
        SANDSTONE = Blocks.field_150322_A.func_176223_P();
        RED_SANDSTONE = Blocks.field_180395_cM.func_176223_P();
        SNOW_LEVEL_0 = Blocks.field_150431_aC.func_176223_P();
    }
}
