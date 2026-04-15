// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.storage;

import it.unimi.dsi.fastutil.bytes.Byte2ObjectOpenHashMap;

public enum ClientWardStorageValue
{
    EMPTY((byte)0), 
    OWNED_SELF((byte)1), 
    OWNED_OTHER((byte)2);
    
    private static final Byte2ObjectOpenHashMap<ClientWardStorageValue> LOOKUP;
    private byte id;
    
    private ClientWardStorageValue(final byte val) {
        this.id = val;
    }
    
    public byte getID() {
        return this.id;
    }
    
    public static ClientWardStorageValue fromID(final byte id) {
        return (ClientWardStorageValue)ClientWardStorageValue.LOOKUP.get(id);
    }
    
    static {
        (LOOKUP = new Byte2ObjectOpenHashMap()).put(ClientWardStorageValue.EMPTY.getID(), (Object)ClientWardStorageValue.EMPTY);
        ClientWardStorageValue.LOOKUP.put(ClientWardStorageValue.OWNED_SELF.getID(), (Object)ClientWardStorageValue.OWNED_SELF);
        ClientWardStorageValue.LOOKUP.put(ClientWardStorageValue.OWNED_OTHER.getID(), (Object)ClientWardStorageValue.OWNED_OTHER);
    }
}
