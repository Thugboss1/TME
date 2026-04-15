// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.harvest;

import java.util.Collection;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockReed;
import net.minecraft.init.Blocks;

public class HarvestHandlerTall implements IHarvestHandler
{
    public HarvestHandlerTall() {
        for (int i = 0; i < 15; ++i) {
            HarvestRegistry.registerTallCrop(Blocks.field_150436_aH.func_176223_P().func_177226_a((IProperty)BlockReed.field_176355_a, (Comparable)i));
            HarvestRegistry.registerTallCrop(Blocks.field_150434_aF.func_176223_P().func_177226_a((IProperty)BlockCactus.field_176587_a, (Comparable)i));
        }
    }
    
    @Override
    public boolean harvest(final World world, final BlockPos pos, final IBlockState state, final List<ItemStack> drops) {
        final IBlockState up = world.func_180495_p(pos.func_177984_a());
        if (up.func_177230_c() == state.func_177230_c()) {
            final NonNullList<ItemStack> blockDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            up.func_177230_c().getDrops((NonNullList)blockDrops, (IBlockAccess)world, pos.func_177984_a(), up, 0);
            drops.addAll((Collection<? extends ItemStack>)blockDrops);
            world.func_175655_b(pos.func_177984_a(), false);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean test(final World world, final BlockPos pos, final IBlockState state) {
        return HarvestRegistry.getTallCrops().contains(state);
    }
}
