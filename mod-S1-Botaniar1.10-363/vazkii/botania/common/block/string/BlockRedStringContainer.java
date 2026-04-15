// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.string;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.string.TileRedStringContainer;
import vazkii.botania.common.block.tile.string.TileRedString;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;

public class BlockRedStringContainer extends BlockRedString
{
    public BlockRedStringContainer() {
        super("redStringContainer");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)EnumFacing.DOWN));
    }
    
    @Nonnull
    public TileRedString createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileRedStringContainer();
    }
}
