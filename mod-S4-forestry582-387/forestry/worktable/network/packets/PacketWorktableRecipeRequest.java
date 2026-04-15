// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.network.packets;

import java.io.IOException;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.core.utils.NetworkUtil;
import forestry.worktable.gui.ContainerWorktable;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import forestry.worktable.tiles.TileWorktable;
import forestry.worktable.recipes.MemorizedRecipe;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketWorktableRecipeRequest extends ForestryPacket implements IForestryPacketServer
{
    private final BlockPos pos;
    private final MemorizedRecipe recipe;
    
    public PacketWorktableRecipeRequest(final TileWorktable worktable, final MemorizedRecipe recipe) {
        this.pos = worktable.func_174877_v();
        this.recipe = recipe;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.WORKTABLE_RECIPE_REQUEST;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        this.recipe.writeData(data);
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final MemorizedRecipe recipe = new MemorizedRecipe(data);
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, TileWorktable.class, worktable -> {
                worktable.setCurrentRecipe(recipe);
                if (player.field_71070_bA instanceof ContainerWorktable) {
                    final ContainerWorktable containerWorktable = (ContainerWorktable)player.field_71070_bA;
                    containerWorktable.updateCraftMatrix();
                }
                NetworkUtil.sendNetworkPacket(new PacketWorktableRecipeUpdate(worktable), pos, player.field_70170_p);
            });
        }
    }
}
