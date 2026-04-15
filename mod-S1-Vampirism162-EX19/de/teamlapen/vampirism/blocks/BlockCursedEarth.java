// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.block.BlockTallGrass;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.core.ModBlocks;
import java.util.Random;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.block.BlockBush;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.IGrowable;

public class BlockCursedEarth extends VampirismBlock implements IGrowable
{
    private static final String name = "cursed_earth";
    
    public BlockCursedEarth() {
        super("cursed_earth", Material.field_151578_c);
        this.func_149711_c(0.5f).func_149752_b(2.0f).setHarvestLevel("shovel", 0);
        this.func_149672_a(SoundType.field_185849_b);
    }
    
    public boolean func_176473_a(final World worldIn, final BlockPos pos, final IBlockState state, final boolean isClient) {
        return true;
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        return plantable instanceof BlockBush || plantable.getPlantType(world, pos).equals((Object)VReference.VAMPIRE_PLANT_TYPE);
    }
    
    public boolean func_180670_a(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        return true;
    }
    
    public void func_176474_b(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        final BlockPos blockpos = pos.func_177984_a();
        int i = 0;
    Label_0226_Outer:
        while (i < 128) {
            BlockPos blockpos2 = blockpos;
            int j = 0;
            while (true) {
                while (j < i / 16) {
                    blockpos2 = blockpos2.func_177982_a(rand.nextInt(3) - 1, (rand.nextInt(3) - 1) * rand.nextInt(3) / 2, rand.nextInt(3) - 1);
                    if (worldIn.func_180495_p(blockpos2.func_177977_b()).func_177230_c() == ModBlocks.cursed_earth) {
                        if (!worldIn.func_180495_p(blockpos2).func_185915_l()) {
                            ++j;
                            continue Label_0226_Outer;
                        }
                    }
                    ++i;
                    continue Label_0226_Outer;
                }
                if (!worldIn.func_175623_d(blockpos2)) {
                    continue;
                }
                if (rand.nextInt(8) == 0) {
                    final VampirismFlower blockflower = ModBlocks.vampirism_flower;
                    final IBlockState iblockstate = blockflower.func_176223_P().func_177226_a((IProperty)VampirismFlower.TYPE, (Comparable)VampirismFlower.EnumFlowerType.ORCHID);
                    if (blockflower.func_180671_f(worldIn, blockpos2, iblockstate)) {
                        worldIn.func_180501_a(blockpos2, iblockstate, 3);
                    }
                    continue;
                }
                final IBlockState iblockstate2 = Blocks.field_150329_H.func_176223_P().func_177226_a((IProperty)BlockTallGrass.field_176497_a, (Comparable)BlockTallGrass.EnumType.GRASS);
                if (Blocks.field_150329_H.func_180671_f(worldIn, blockpos2, iblockstate2)) {
                    worldIn.func_180501_a(blockpos2, iblockstate2, 3);
                }
                continue;
            }
        }
    }
}
