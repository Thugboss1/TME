// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import java.io.IOException;
import appeng.me.GridAccessException;
import io.netty.buffer.ByteBuf;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.GridFlags;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.IPowerChannelState;

public abstract class PartBasicState extends AEBasePart implements IPowerChannelState
{
    protected static final int POWERED_FLAG = 1;
    protected static final int CHANNEL_FLAG = 2;
    private int clientFlags;
    
    public PartBasicState(final ItemStack is) {
        super(is);
        this.clientFlags = 0;
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
    }
    
    @MENetworkEventSubscribe
    public void chanRender(final MENetworkChannelsChanged c) {
        this.getHost().markForUpdate();
    }
    
    @MENetworkEventSubscribe
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.getHost().markForUpdate();
    }
    
    @Override
    public void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        this.setClientFlags(0);
        try {
            if (this.getProxy().getEnergy().isNetworkPowered()) {
                this.setClientFlags(this.getClientFlags() | 0x1);
            }
            if (this.getProxy().getNode().meetsChannelRequirements()) {
                this.setClientFlags(this.getClientFlags() | 0x2);
            }
            this.setClientFlags(this.populateFlags(this.getClientFlags()));
        }
        catch (final GridAccessException ex) {}
        data.writeByte((int)(byte)this.getClientFlags());
    }
    
    protected int populateFlags(final int cf) {
        return cf;
    }
    
    @Override
    public boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean eh = super.readFromStream(data);
        final int old = this.getClientFlags();
        this.setClientFlags(data.readByte());
        return eh || old != this.getClientFlags();
    }
    
    @Override
    public boolean isPowered() {
        return (this.getClientFlags() & 0x1) == 0x1;
    }
    
    @Override
    public boolean isActive() {
        return (this.getClientFlags() & 0x2) == 0x2;
    }
    
    public int getClientFlags() {
        return this.clientFlags;
    }
    
    private void setClientFlags(final int clientFlags) {
        this.clientFlags = clientFlags;
    }
}
