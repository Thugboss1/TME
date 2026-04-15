// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util;

import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import org.apache.logging.log4j.core.util.Loader;
import java.io.IOException;
import java.io.File;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class Utils
{
    public static final int[][] SIDE_COORD_MOD;
    
    public static int getHighestY(final World world, final int x, final int z) {
        return world.func_175726_f(new BlockPos(x, 0, z)).func_76625_h() + 16;
    }
    
    public static int getSurfaceBlockY(final World world, final int x, final int z) {
        int y = world.func_175726_f(new BlockPos(x, 0, z)).func_76625_h() + 16;
        while (--y >= 0) {
            final BlockPos pos = new BlockPos(x, y, z);
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (!block.isAir(state, (IBlockAccess)world, pos) && !block.func_176200_f((IBlockAccess)world, pos) && !block.isWood((IBlockAccess)world, pos) && !block.isFoliage((IBlockAccess)world, pos) && !block.isLeaves(state, (IBlockAccess)world, pos) && !block.canBeReplacedByLeaves(state, (IBlockAccess)world, pos)) {
                return y;
            }
        }
        return y;
    }
    
    public static int getTopBlockY(final World world, final int x, final int z) {
        int y = world.func_175726_f(new BlockPos(x, 0, z)).func_76625_h() + 16;
        while (--y >= 0) {
            final BlockPos pos = new BlockPos(x, y, z);
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (!block.isAir(state, (IBlockAccess)world, pos)) {
                return y;
            }
        }
        return y;
    }
    
    public static Fluid lookupFluidForBlock(final Block block) {
        if (block == Blocks.field_150358_i) {
            return FluidRegistry.WATER;
        }
        if (block == Blocks.field_150356_k) {
            return FluidRegistry.LAVA;
        }
        return FluidRegistry.lookupFluidForBlock(block);
    }
    
    public static ItemStack cloneStack(final ItemStack stack, final int stackSize) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack retStack = stack.func_77946_l();
        retStack.func_190920_e(stackSize);
        return retStack;
    }
    
    public static boolean oreNameExists(final String oreName) {
        return OreDictionary.doesOreNameExist(oreName);
    }
    
    public static void copyFileUsingStream(final String source, final String dest) throws IOException {
        copyFileUsingStream(source, new File(dest));
    }
    
    public static void copyFileUsingStream(final String source, final File dest) throws IOException {
        final InputStream is = Loader.getResource(source, (ClassLoader)null).openStream();
        final OutputStream os = new FileOutputStream(dest);
        final byte[] buffer = new byte[1024];
        int length;
        while ((length = is.read(buffer)) > 0) {
            os.write(buffer, 0, length);
        }
    }
    
    public static void copyFileUsingChannel(final File source, final File dest) throws IOException {
        final FileInputStream sourceStream = new FileInputStream(source);
        final FileChannel sourceChannel = sourceStream.getChannel();
        final FileOutputStream outputStream = new FileOutputStream(dest);
        outputStream.getChannel().transferFrom(sourceChannel, 0L, sourceChannel.size());
    }
    
    static {
        SIDE_COORD_MOD = new int[][] { { 0, -1, 0 }, { 0, 1, 0 }, { 0, 0, -1 }, { 0, 0, 1 }, { -1, 0, 0 }, { 1, 0, 0 } };
    }
}
