// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.container.implementations.ContainerPatternTerm;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import io.netty.buffer.Unpooled;
import net.minecraftforge.items.IItemHandler;
import appeng.util.item.AEItemStack;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.storage.data.IAEItemStack;
import appeng.core.sync.AppEngPacket;

public class PacketPatternSlot extends AppEngPacket
{
    public final IAEItemStack slotItem;
    public final IAEItemStack[] pattern;
    public final boolean shift;
    
    public PacketPatternSlot(final ByteBuf stream) throws IOException {
        this.pattern = new IAEItemStack[9];
        this.shift = stream.readBoolean();
        this.slotItem = this.readItem(stream);
        for (int x = 0; x < 9; ++x) {
            this.pattern[x] = this.readItem(stream);
        }
    }
    
    private IAEItemStack readItem(final ByteBuf stream) throws IOException {
        final boolean hasItem = stream.readBoolean();
        if (hasItem) {
            return AEItemStack.fromPacket(stream);
        }
        return null;
    }
    
    public PacketPatternSlot(final IItemHandler pat, final IAEItemStack slotItem, final boolean shift) throws IOException {
        this.pattern = new IAEItemStack[9];
        this.slotItem = slotItem;
        this.shift = shift;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeBoolean(shift);
        this.writeItem(slotItem, data);
        for (int x = 0; x < 9; ++x) {
            this.writeItem(this.pattern[x] = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(pat.getStackInSlot(x)), data);
        }
        this.configureWrite(data);
    }
    
    private void writeItem(final IAEItemStack slotItem, final ByteBuf data) throws IOException {
        if (slotItem == null) {
            data.writeBoolean(false);
        }
        else {
            data.writeBoolean(true);
            slotItem.writeToPacket(data);
        }
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final EntityPlayerMP sender = (EntityPlayerMP)player;
        if (sender.field_71070_bA instanceof ContainerPatternTerm) {
            final ContainerPatternTerm patternTerminal = (ContainerPatternTerm)sender.field_71070_bA;
            patternTerminal.craftOrGetItem(this);
        }
    }
}
