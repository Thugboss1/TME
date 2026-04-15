// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.farming;

import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import binnie.botany.api.genetics.IFlowerRoot;
import net.minecraft.tileentity.TileEntity;
import binnie.botany.api.genetics.IFlower;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import binnie.botany.api.genetics.EnumFlowerStage;
import binnie.botany.core.BotanyCore;
import binnie.botany.tile.TileEntityFlower;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import binnie.botany.modules.ModuleFlowers;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.farming.IFarmable;

public class FarmableFlower implements IFarmable
{
    public boolean isSaplingAt(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c() == ModuleFlowers.flower;
    }
    
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == ModuleFlowers.flower;
    }
    
    @Nullable
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        IFlower flower = null;
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileEntityFlower) {
            flower = ((TileEntityFlower)tileEntity).getFlower();
        }
        if (flower != null && flower.getAge() > 1) {
            final IFlowerRoot flowerRoot = BotanyCore.getFlowerRoot();
            final ItemStack mature = flowerRoot.getMemberStack((IIndividual)flower, (ISpeciesType)EnumFlowerStage.FLOWER);
            final ItemStack seed = flowerRoot.getMemberStack((IIndividual)flower, (ISpeciesType)EnumFlowerStage.SEED);
            if (!mature.func_190926_b() && !seed.func_190926_b()) {
                world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 2);
                return (ICrop)new FlowerCrop(pos, new ItemStack[] { mature, seed });
            }
        }
        return null;
    }
    
    public boolean isGermling(final ItemStack itemstack) {
        final EnumFlowerStage stage = BotanyCore.getFlowerRoot().getType(itemstack);
        return stage == EnumFlowerStage.FLOWER || stage == EnumFlowerStage.SEED;
    }
    
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
    
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        final IFlowerRoot flowerRoot = BotanyCore.getFlowerRoot();
        final IFlower flower = flowerRoot.getMember(germling);
        if (flower != null) {
            flowerRoot.plant(world, pos, flower, player.func_146103_bH());
            return true;
        }
        return false;
    }
}
