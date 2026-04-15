// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.worldgen;

import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.function.Consumer;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.oredict.OreDictionary;
import java.util.HashSet;
import net.minecraft.block.Block;
import java.util.Set;
import forestry.api.apiculture.hives.IHiveGen;

public class WorldGenHiveMarble implements IHiveGen
{
    private final Set<Block> validBlocks;
    
    public WorldGenHiveMarble() {
        this.validBlocks = new HashSet<Block>();
        OreDictionary.getOres("stoneMarble").stream().filter(s -> s.func_77973_b() instanceof ItemBlock).map(s -> ((ItemBlock)s.func_77973_b()).func_179223_d()).forEach(this.validBlocks::add);
    }
    
    @Nullable
    public BlockPos getPosForHive(final World world, final int x, final int z) {
        final BlockPos topPos = world.func_175645_m(new BlockPos(x, 0, z));
        final int worldHeight = topPos.func_177956_o();
        if (topPos.func_177956_o() <= 0) {
            return null;
        }
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(topPos);
        for (int i = 0; i < 10; ++i) {
            pos.func_185336_p(world.field_73012_v.nextInt(worldHeight));
            if (this.isValidLocation(world, (BlockPos)pos)) {
                return (BlockPos)pos;
            }
        }
        return null;
    }
    
    public boolean isValidLocation(final World world, final BlockPos pos) {
        final Block blockAtPos = world.func_180495_p(pos).func_177230_c();
        if (world.func_175623_d(pos) || !this.validBlocks.contains(blockAtPos)) {
            return false;
        }
        int otherFace = 0;
        for (final EnumFacing face : EnumFacing.values()) {
            if (!world.func_180495_p(pos.func_177972_a(face)).func_177230_c().equals(blockAtPos)) {
                ++otherFace;
            }
        }
        return otherFace == 1;
    }
    
    public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
        final Block block = blockState.func_177230_c();
        return this.validBlocks.contains(block);
    }
}
