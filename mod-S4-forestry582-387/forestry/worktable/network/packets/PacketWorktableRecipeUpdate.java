// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.network.packets;

import java.io.IOException;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.IStreamable;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.worktable.tiles.TileWorktable;
import javax.annotation.Nullable;
import forestry.worktable.recipes.MemorizedRecipe;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketWorktableRecipeUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    @Nullable
    private final MemorizedRecipe recipe;
    
    public PacketWorktableRecipeUpdate(final TileWorktable worktable) {
        this.pos = worktable.func_174877_v();
        this.recipe = worktable.getCurrentRecipe();
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.WORKTABLE_CRAFTING_UPDATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeStreamable(this.recipe);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final MemorizedRecipe recipe = data.readStreamable(MemorizedRecipe::new);
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, TileWorktable.class, tile -> tile.setCurrentRecipe(recipe));
        }
    }
}
