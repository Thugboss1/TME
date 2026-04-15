// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network;

public enum PacketIdServer implements IPacketId
{
    RECIPE_TRANSFER, 
    DELETE_ITEM, 
    GIVE_ITEM, 
    SET_HOTBAR_ITEM, 
    CHEAT_PERMISSION_REQUEST;
    
    public static final PacketIdServer[] VALUES;
    
    static {
        VALUES = values();
    }
}
