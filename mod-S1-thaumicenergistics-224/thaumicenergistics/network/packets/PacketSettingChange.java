// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.client.gui.GuiScreen;
import thaumicenergistics.client.gui.GuiBase;
import net.minecraft.client.Minecraft;
import appeng.api.util.IConfigManager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import appeng.api.util.IConfigurableObject;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import appeng.api.config.Settings;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketSettingChange implements IMessage
{
    private String setting;
    private String value;
    
    public PacketSettingChange() {
    }
    
    public PacketSettingChange(final Settings setting, final Enum value) {
        this(setting.name(), value.name());
    }
    
    public PacketSettingChange(final String s, final String v) {
        this.setting = s;
        this.value = v;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.setting = ByteBufUtils.readUTF8String(buf);
        this.value = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.setting);
        ByteBufUtils.writeUTF8String(buf, this.value);
    }
    
    public Settings getSetting() {
        return Settings.valueOf(this.setting);
    }
    
    public Enum getValue() {
        for (final Enum e : this.getSetting().getPossibleValues()) {
            if (e.name().equalsIgnoreCase(this.value)) {
                return e;
            }
        }
        return null;
    }
    
    public static class HandlerServer implements IMessageHandler<PacketSettingChange, IMessage>
    {
        public IMessage onMessage(final PacketSettingChange message, final MessageContext ctx) {
            final NetHandlerPlayServer handler = ctx.getServerHandler();
            final EntityPlayerMP player = handler.field_147369_b;
            final IThreadListener thread = (IThreadListener)player.field_70170_p;
            thread.func_152344_a(() -> {
                if (player.field_71070_bA instanceof IConfigurableObject) {
                    final IConfigManager cm = ((IConfigurableObject)player.field_71070_bA).getConfigManager();
                    if (cm != null) {
                        cm.putSetting(message.getSetting(), message.getValue());
                    }
                }
                return;
            });
            return null;
        }
    }
    
    public static class HandlerClient implements IMessageHandler<PacketSettingChange, IMessage>
    {
        public IMessage onMessage(final PacketSettingChange message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
                if (gui instanceof GuiBase) {
                    ((GuiBase)gui).updateSetting(message.getSetting(), message.getValue());
                }
                return;
            });
            return null;
        }
    }
}
