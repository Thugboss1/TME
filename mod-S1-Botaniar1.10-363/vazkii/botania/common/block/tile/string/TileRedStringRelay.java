// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.string;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import vazkii.botania.api.subtile.ISubTileContainer;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.BlockFlower;
import net.minecraft.util.math.BlockPos;

public class TileRedStringRelay extends TileRedString
{
    @Override
    public boolean acceptBlock(final BlockPos pos) {
        if (pos.equals((Object)this.func_174877_v().func_177984_a())) {
            return false;
        }
        final Block block = this.field_145850_b.func_180495_p(pos).func_177230_c();
        final TileEntity tile = this.field_145850_b.func_175625_s(pos);
        return (block instanceof BlockFlower || block instanceof BlockMushroom || block instanceof BlockDoublePlant) && (tile == null || !(tile instanceof ISubTileContainer));
    }
}
