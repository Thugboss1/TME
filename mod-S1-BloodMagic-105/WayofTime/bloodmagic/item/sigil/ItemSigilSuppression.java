// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.tile.TileSpectralBlock;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilSuppression extends ItemSigilToggleableBase
{
    public ItemSigilSuppression() {
        super("suppression", 400);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        final int x = (int)player.field_70165_t;
        final int y = (int)player.field_70163_u;
        final int z = (int)player.field_70161_v;
        final int radius = 5;
        final int refresh = 100;
        for (int i = -5; i <= 5; ++i) {
            for (int j = -5; j <= 5; ++j) {
                for (int k = -5; k <= 5; ++k) {
                    if (i * i + j * j + k * k < 30.25f) {
                        final BlockPos blockPos = new BlockPos(x + i, y + j, z + k);
                        final IBlockState state = world.func_180495_p(blockPos);
                        if (Utils.isBlockLiquid(state) && world.func_175625_s(blockPos) == null) {
                            TileSpectralBlock.createSpectralBlock(world, blockPos, 100);
                        }
                        else {
                            final TileEntity tile = world.func_175625_s(blockPos);
                            if (tile instanceof TileSpectralBlock) {
                                ((TileSpectralBlock)tile).resetDuration(100);
                            }
                        }
                    }
                }
            }
        }
    }
}
