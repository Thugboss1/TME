// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.network.packets.PacketAlvearyChange;
import forestry.apiculture.network.packets.PacketCandleUpdate;
import forestry.apiculture.network.packets.PacketHabitatBiomePointer;
import forestry.apiculture.network.packets.PacketBeeLogicActiveEntity;
import forestry.apiculture.network.packets.PacketBeeLogicActive;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.apiculture.network.packets.PacketImprintSelectionResponse;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.apiculture.network.packets.PacketBeeLogicEntityRequest;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IPacketRegistry;

public class PacketRegistryApiculture implements IPacketRegistry
{
    @Override
    public void registerPacketsServer() {
        PacketIdServer.BEE_LOGIC_ACTIVE_ENTITY_REQUEST.setPacketHandler(new PacketBeeLogicEntityRequest.Handler());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerPacketsClient() {
        PacketIdClient.IMPRINT_SELECTION_RESPONSE.setPacketHandler(new PacketImprintSelectionResponse.Handler());
        PacketIdClient.BEE_LOGIC_ACTIVE.setPacketHandler(new PacketBeeLogicActive.Handler());
        PacketIdClient.BEE_LOGIC_ACTIVE_ENTITY.setPacketHandler(new PacketBeeLogicActiveEntity.Handler());
        PacketIdClient.HABITAT_BIOME_POINTER.setPacketHandler(new PacketHabitatBiomePointer.Handler());
        PacketIdClient.CANDLE_UPDATE.setPacketHandler(new PacketCandleUpdate.Handler());
        PacketIdClient.ALVERAY_CONTROLLER_CHANGE.setPacketHandler(new PacketAlvearyChange.Handler());
    }
}
