// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import forestry.core.network.packets.PacketHandlerDummyClient;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public enum PacketIdClient implements IPacketId
{
    INVALID, 
    ERROR_UPDATE, 
    ERROR_UPDATE_ENTITY, 
    GUI_UPDATE, 
    GUI_UPDATE_ENTITY, 
    GUI_LAYOUT_SELECT, 
    GUI_ENERGY, 
    SOCKET_UPDATE, 
    TILE_FORESTRY_UPDATE, 
    ITEMSTACK_DISPLAY, 
    FX_SIGNAL, 
    TANK_LEVEL_UPDATE, 
    GENOME_TRACKER_UPDATE, 
    WORKTABLE_MEMORY_UPDATE, 
    WORKTABLE_CRAFTING_UPDATE, 
    TILE_FORESTRY_ACTIVE, 
    BEE_LOGIC_ACTIVE, 
    BEE_LOGIC_ACTIVE_ENTITY, 
    HABITAT_BIOME_POINTER, 
    CANDLE_UPDATE, 
    IMPRINT_SELECTION_RESPONSE, 
    ALVERAY_CONTROLLER_CHANGE, 
    RIPENING_UPDATE, 
    TRADING_ADDRESS_RESPONSE, 
    LETTER_INFO_RESPONSE, 
    POBOX_INFO_RESPONSE, 
    UPDATE_CLIMATE, 
    CLIMATE_LISTENER_UPDATE, 
    CLIMATE_LISTENER_UPDATE_ENTITY, 
    CLIMATE_PLAYER, 
    GUI_UPDATE_FILTER, 
    RECIPE_TRANSFER_UPDATE;
    
    public static final PacketIdClient[] VALUES;
    @SideOnly(Side.CLIENT)
    @Nullable
    private IForestryPacketHandlerClient packetHandler;
    
    @SideOnly(Side.CLIENT)
    public void setPacketHandler(final IForestryPacketHandlerClient packetHandler) {
        this.packetHandler = packetHandler;
    }
    
    @SideOnly(Side.CLIENT)
    public IForestryPacketHandlerClient getPacketHandler() {
        if (this.packetHandler == null) {
            return PacketHandlerDummyClient.INSTANCE;
        }
        return this.packetHandler;
    }
    
    static {
        VALUES = values();
    }
}
