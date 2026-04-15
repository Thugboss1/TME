// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.api.util.IConfigManager;
import java.util.EnumSet;
import appeng.util.Platform;
import appeng.api.util.IConfigurableObject;
import appeng.container.AEBaseContainer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.api.config.Settings;
import appeng.core.sync.AppEngPacket;

public final class PacketConfigButton extends AppEngPacket
{
    private final Settings option;
    private final boolean rotationDirection;
    
    public PacketConfigButton(final ByteBuf stream) {
        this.option = Settings.values()[stream.readInt()];
        this.rotationDirection = stream.readBoolean();
    }
    
    public PacketConfigButton(final Settings option, final boolean rotationDirection) {
        this.option = option;
        this.rotationDirection = rotationDirection;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(option.ordinal());
        data.writeBoolean(rotationDirection);
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final EntityPlayerMP sender = (EntityPlayerMP)player;
        if (sender.field_71070_bA instanceof AEBaseContainer) {
            final AEBaseContainer baseContainer = (AEBaseContainer)sender.field_71070_bA;
            if (baseContainer.getTarget() instanceof IConfigurableObject) {
                final IConfigManager cm = ((IConfigurableObject)baseContainer.getTarget()).getConfigManager();
                final Enum<?> newState = Platform.rotateEnum(cm.getSetting(this.option), this.rotationDirection, this.option.getPossibleValues());
                cm.putSetting(this.option, newState);
            }
        }
    }
}
