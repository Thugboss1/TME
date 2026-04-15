// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import forestry.core.network.packets.PacketHandlerDummyServer;

public enum PacketIdServer implements IPacketId
{
    INVALID, 
    GUI_SELECTION_REQUEST, 
    PIPETTE_CLICK, 
    CHIPSET_CLICK, 
    SOLDERING_IRON_CLICK, 
    INSERT_ITEM, 
    EXTRACT_ITEM, 
    FILTER_CHANGE_RULE, 
    FILTER_CHANGE_GENOME, 
    SELECT_CLIMATE_TARGETED, 
    CLIMATE_LISTENER_UPDATE_REQUEST, 
    CLIMATE_LISTENER_UPDATE_REQUEST_ENTITY, 
    WORKTABLE_RECIPE_REQUEST, 
    RECIPE_TRANSFER_REQUEST, 
    BEE_LOGIC_ACTIVE_ENTITY_REQUEST, 
    LETTER_INFO_REQUEST, 
    TRADING_ADDRESS_REQUEST, 
    LETTER_TEXT_SET;
    
    public static final PacketIdServer[] VALUES;
    private IForestryPacketHandlerServer packetHandler;
    
    private PacketIdServer() {
        this.packetHandler = PacketHandlerDummyServer.instance;
    }
    
    public void setPacketHandler(final IForestryPacketHandlerServer packetHandler) {
        this.packetHandler = packetHandler;
    }
    
    public IForestryPacketHandlerServer getPacketHandler() {
        return this.packetHandler;
    }
    
    static {
        VALUES = values();
    }
}
