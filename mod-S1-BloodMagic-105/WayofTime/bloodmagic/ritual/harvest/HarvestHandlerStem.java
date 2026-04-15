// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.harvest;

import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.BlockStem;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;

public class HarvestHandlerStem implements IHarvestHandler
{
    public HarvestHandlerStem() {
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            HarvestRegistry.registerStemCrop(Blocks.field_150423_aK.func_176223_P().func_177226_a((IProperty)BlockPumpkin.field_185512_D, (Comparable)facing), Blocks.field_150393_bb.func_176223_P().func_177226_a((IProperty)BlockStem.field_176484_a, (Comparable)7));
        }
        HarvestRegistry.registerStemCrop(Blocks.field_150440_ba.func_176223_P(), Blocks.field_150394_bc.func_176223_P().func_177226_a((IProperty)BlockStem.field_176484_a, (Comparable)7));
    }
    
    @Override
    public boolean harvest(final World world, final BlockPos pos, final IBlockState state, final List<ItemStack> drops) {
        final EnumFacing cropDir = (EnumFacing)state.func_185899_b((IBlockAccess)world, pos).func_177229_b((IProperty)BlockStem.field_176483_b);
        if (cropDir != EnumFacing.UP) {
            final BlockPos cropPos = pos.func_177972_a(cropDir);
            final IBlockState probableCrop = world.func_180495_p(cropPos);
            final Collection<IBlockState> registeredCrops = HarvestRegistry.getStemCrops().get((Object)state);
            for (final IBlockState registeredCrop : registeredCrops) {
                if (registeredCrop == probableCrop) {
                    final NonNullList<ItemStack> blockDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    probableCrop.func_177230_c().getDrops((NonNullList)blockDrops, (IBlockAccess)world, cropPos, probableCrop, 0);
                    drops.addAll((Collection<? extends ItemStack>)blockDrops);
                    world.func_175655_b(cropPos, false);
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean test(final World world, final BlockPos pos, final IBlockState state) {
        return HarvestRegistry.getStemCrops().containsKey((Object)state);
    }
}
