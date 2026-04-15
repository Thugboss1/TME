// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import javax.annotation.Nullable;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketRecoil implements IMessage
{
    protected int id;
    protected RecoilType type;
    
    public PacketRecoil() {
    }
    
    public PacketRecoil(final int entityID, final RecoilType recoilType) {
        this.id = entityID;
        this.type = recoilType;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
        this.type = RecoilType.fromID(buf.readInt());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
        buf.writeInt(this.type.getID());
    }
    
    public int getEntityID() {
        return this.id;
    }
    
    public RecoilType getRecoilType() {
        return this.type;
    }
    
    public enum RecoilType
    {
        IMPULSE_BURST(0), 
        IMPULSE_RAILGUN(1);
        
        private int id;
        
        private RecoilType(final int i) {
            this.id = i;
        }
        
        public int getID() {
            return this.id;
        }
        
        @Nullable
        public static RecoilType fromID(final int id) {
            for (final RecoilType effect : values()) {
                if (effect.getID() == id) {
                    return effect;
                }
            }
            return null;
        }
    }
}
