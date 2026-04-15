// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.multiblock;

import mekanism.api.TileNetworkList;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.tile.prefab.TileEntityBasicBlock;

public class TileEntityInternalMultiblock extends TileEntityBasicBlock
{
    public String multiblockUUID;
    
    @Override
    public void onUpdate() {
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            if (dataStream.readBoolean()) {
                this.multiblockUUID = PacketHandler.readString(dataStream);
            }
            else {
                this.multiblockUUID = null;
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        if (this.multiblockUUID != null) {
            data.add((Object)true);
            data.add((Object)this.multiblockUUID);
        }
        else {
            data.add((Object)false);
        }
        return data;
    }
    
    public void setMultiblock(final String id) {
        this.multiblockUUID = id;
    }
    
    public String getMultiblock() {
        return this.multiblockUUID;
    }
}
