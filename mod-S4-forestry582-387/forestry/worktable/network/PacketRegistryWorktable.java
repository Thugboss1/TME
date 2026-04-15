// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.worktable.network.packets.PacketWorktableRecipeUpdate;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.worktable.network.packets.PacketWorktableMemoryUpdate;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.worktable.network.packets.PacketWorktableRecipeRequest;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IPacketRegistry;

public class PacketRegistryWorktable implements IPacketRegistry
{
    @Override
    public void registerPacketsServer() {
        PacketIdServer.WORKTABLE_RECIPE_REQUEST.setPacketHandler(new PacketWorktableRecipeRequest.Handler());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerPacketsClient() {
        PacketIdClient.WORKTABLE_MEMORY_UPDATE.setPacketHandler(new PacketWorktableMemoryUpdate.Handler());
        PacketIdClient.WORKTABLE_CRAFTING_UPDATE.setPacketHandler(new PacketWorktableRecipeUpdate.Handler());
    }
}
