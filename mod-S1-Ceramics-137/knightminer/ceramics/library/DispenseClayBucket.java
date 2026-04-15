// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.DispenseFluidContainer;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import knightminer.ceramics.items.ItemClayBucket;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class DispenseClayBucket extends BehaviorDefaultDispenseItem
{
    public static final DispenseClayBucket INSTANCE;
    private final BehaviorDefaultDispenseItem dispenseBehavior;
    
    private DispenseClayBucket() {
        this.dispenseBehavior = new BehaviorDefaultDispenseItem();
    }
    
    public ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        final World world = source.func_82618_k();
        final EnumFacing dispenserFacing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final BlockPos pos = source.func_180699_d().func_177972_a(dispenserFacing);
        final IBlockState state = source.func_82618_k().func_180495_p(pos);
        final ItemClayBucket.SpecialFluid fluid = Ceramics.clayBucket.getSpecialFluid(stack);
        final IBlockState fluidState = fluid.getState();
        if (fluidState == null) {
            if (!Ceramics.clayBucket.hasFluid(stack) && Config.bucketSand) {
                final ItemClayBucket.SpecialFluid newFluid = ItemClayBucket.SpecialFluid.fromState(state);
                if (newFluid != null) {
                    world.func_184133_a((EntityPlayer)null, pos, state.func_177230_c().getSoundType(state, world, pos, (Entity)null).func_185845_c(), SoundCategory.BLOCKS, 1.0f, 0.8f);
                    if (!world.field_72995_K) {
                        world.func_175698_g(pos);
                    }
                    final ItemStack filled = Ceramics.clayBucket.withSpecialFluid(newFluid);
                    stack.func_190918_g(1);
                    if (stack.func_190926_b()) {
                        return filled;
                    }
                    if (((TileEntityDispenser)source.func_150835_j()).func_146019_a(filled) < 0) {
                        this.dispenseBehavior.func_82482_a(source, filled);
                    }
                    return stack;
                }
            }
            return DispenseFluidContainer.getInstance().func_82487_b(source, stack);
        }
        if (state.func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
            if (!world.field_72995_K) {
                world.func_175656_a(pos, fluidState);
            }
            world.func_184133_a((EntityPlayer)null, pos, fluidState.func_177230_c().getSoundType(fluidState, world, pos, (Entity)null).func_185841_e(), SoundCategory.BLOCKS, 1.0f, 0.8f);
            return new ItemStack((Item)Ceramics.clayBucket);
        }
        return this.dispenseBehavior.func_82482_a(source, stack);
    }
    
    static {
        INSTANCE = new DispenseClayBucket();
    }
}
