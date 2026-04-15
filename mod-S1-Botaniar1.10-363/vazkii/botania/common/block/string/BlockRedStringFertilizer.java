// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.string;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.string.TileRedString;
import java.util.Random;
import vazkii.botania.common.block.tile.string.TileRedStringFertilizer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.IGrowable;

public class BlockRedStringFertilizer extends BlockRedString implements IGrowable
{
    public BlockRedStringFertilizer() {
        super("redStringFertilizer");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)EnumFacing.DOWN));
    }
    
    public boolean func_176473_a(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final boolean isClient) {
        return ((TileRedStringFertilizer)world.func_175625_s(pos)).canGrow(world, isClient);
    }
    
    public boolean func_180670_a(@Nonnull final World world, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        return ((TileRedStringFertilizer)world.func_175625_s(pos)).canUseBonemeal(world, rand);
    }
    
    public void func_176474_b(@Nonnull final World world, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        ((TileRedStringFertilizer)world.func_175625_s(pos)).grow(world, rand);
    }
    
    @Nonnull
    public TileRedString createTileEntity(@Nonnull final World world, @Nonnull final IBlockState meta) {
        return new TileRedStringFertilizer();
    }
}
