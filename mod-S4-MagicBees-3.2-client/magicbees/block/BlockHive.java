// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.block;

import javax.annotation.Nullable;
import magicbees.tile.TileHive;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import forestry.api.apiculture.IHiveTile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.block.ITileEntityProvider;
import magicbees.bees.EnumBeeHives;

public class BlockHive extends magicbees.elec332.corerepack.compat.forestry.bee.BlockHive<EnumBeeHives> implements ITileEntityProvider
{
    @Nonnull
    @Override
    public Class<EnumBeeHives> getHiveTypes() {
        return EnumBeeHives.class;
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        super.func_180649_a(world, pos, player);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IHiveTile) {
            final IHiveTile hive = (IHiveTile)tile;
            hive.onAttack(world, pos, player);
        }
    }
    
    @Nonnull
    public String getUnlocalizedName(final ItemStack stack) {
        return this.func_149739_a() + "." + EnumBeeHives.values()[stack.func_77952_i()].func_176610_l();
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IHiveTile) {
            final IHiveTile hive = (IHiveTile)tile;
            hive.onBroken(world, pos, player, this.canHarvestBlock((IBlockAccess)world, pos, player));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @Nullable
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return (TileEntity)new TileHive();
    }
}
