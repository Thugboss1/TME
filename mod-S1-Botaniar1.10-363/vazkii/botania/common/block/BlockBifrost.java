// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.block.tile.TileBifrost;
import net.minecraft.tileentity.TileEntity;
import java.util.Random;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockBifrost extends BlockBifrostPerm implements ILexiconable
{
    public BlockBifrost() {
        super("bifrost");
        this.func_149722_s();
    }
    
    public boolean registerInCreative() {
        return false;
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(ModItems.rainbowRod);
    }
    
    public int quantityDropped(final IBlockState state, final int fortune, @Nonnull final Random random) {
        return 0;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileBifrost();
    }
}
