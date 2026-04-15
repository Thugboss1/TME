// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.WeightedRandom;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Predicate;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.ArrayList;
import java.util.List;
import cofh.cofhworld.util.random.WeightedBlock;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public abstract class WorldGen extends WorldGenerator
{
    public abstract boolean func_180709_b(final World p0, final Random p1, final BlockPos p2);
    
    public static List<WeightedBlock> fabricateList(final WeightedBlock resource) {
        final List<WeightedBlock> list = new ArrayList<WeightedBlock>();
        list.add(resource);
        return list;
    }
    
    public static List<WeightedBlock> fabricateList(final Block resource) {
        final List<WeightedBlock> list = new ArrayList<WeightedBlock>();
        list.add(new WeightedBlock(new ItemStack(resource, 1, 0)));
        return list;
    }
    
    public static boolean canGenerateInBlock(final World world, final int x, final int y, final int z, final WeightedBlock[] mat) {
        return canGenerateInBlock(world, new BlockPos(x, y, z), mat);
    }
    
    public static boolean canGenerateInBlock(final World world, final BlockPos pos, final WeightedBlock[] mat) {
        if (mat == null || mat.length == 0) {
            return true;
        }
        final IBlockState state = world.func_180495_p(pos);
        for (int j = 0, e = mat.length; j < e; ++j) {
            final WeightedBlock genBlock = mat[j];
            if ((-1 == genBlock.metadata || genBlock.metadata == state.func_177230_c().func_176201_c(state)) && (state.func_177230_c().isReplaceableOreGen(state, (IBlockAccess)world, pos, (Predicate)BlockMatcher.func_177642_a(genBlock.block)) || state.func_177230_c().func_149667_c(genBlock.block))) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean generateBlock(final World world, final Random rand, final int x, final int y, final int z, final WeightedBlock[] mat, final List<WeightedBlock> o) {
        if (mat == null || mat.length == 0) {
            return generateBlock(world, rand, x, y, z, o);
        }
        return canGenerateInBlock(world, x, y, z, mat) && generateBlock(world, rand, x, y, z, o);
    }
    
    public static boolean generateBlock(final World world, final Random rand, final int x, final int y, final int z, final List<WeightedBlock> o) {
        return setBlock(world, new BlockPos(x, y, z), selectBlock(rand, o));
    }
    
    public static boolean setBlock(final World world, final BlockPos pos, final WeightedBlock ore) {
        if (ore != null && world.func_180501_a(pos, ore.getState(), 18)) {
            if (ore.block.hasTileEntity(ore.getState())) {
                final TileEntity tile = world.func_175625_s(pos);
                if (tile != null) {
                    tile.func_145839_a(ore.getData(tile.func_189515_b(new NBTTagCompound())));
                }
            }
            return true;
        }
        return false;
    }
    
    public static WeightedBlock selectBlock(final Random rand, final List<WeightedBlock> o) {
        final int size = o.size();
        if (size == 0) {
            return null;
        }
        if (size > 1) {
            return (WeightedBlock)WeightedRandom.func_76271_a(rand, (List)o);
        }
        return o.get(0);
    }
}
