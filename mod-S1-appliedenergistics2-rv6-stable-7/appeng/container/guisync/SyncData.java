// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.guisync;

import java.util.Iterator;
import java.util.EnumSet;
import appeng.core.sync.packets.PacketProgressBar;
import net.minecraft.inventory.Container;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import java.io.IOException;
import appeng.core.AELog;
import net.minecraft.inventory.IContainerListener;
import java.lang.reflect.Field;
import appeng.container.AEBaseContainer;

public class SyncData
{
    private final AEBaseContainer source;
    private final Field field;
    private final int channel;
    private Object clientVersion;
    
    public SyncData(final AEBaseContainer container, final Field field, final GuiSync annotation) {
        this.clientVersion = null;
        this.source = container;
        this.field = field;
        this.channel = annotation.value();
    }
    
    public int getChannel() {
        return this.channel;
    }
    
    public void tick(final IContainerListener c) {
        try {
            final Object val = this.field.get(this.source);
            if (val != null && this.clientVersion == null) {
                this.send(c, val);
            }
            else if (!val.equals(this.clientVersion)) {
                this.send(c, val);
            }
        }
        catch (final IllegalArgumentException e) {
            AELog.debug(e);
        }
        catch (final IllegalAccessException e2) {
            AELog.debug(e2);
        }
        catch (final IOException e3) {
            AELog.debug(e3);
        }
    }
    
    private void send(final IContainerListener o, final Object val) throws IOException {
        if (val instanceof String) {
            if (o instanceof EntityPlayerMP) {
                NetworkHandler.instance().sendTo(new PacketValueConfig("SyncDat." + this.channel, (String)val), (EntityPlayerMP)o);
            }
        }
        else if (this.field.getType().isEnum()) {
            o.func_71112_a((Container)this.source, this.channel, ((Enum)val).ordinal());
        }
        else if (val instanceof Long || val.getClass() == Long.TYPE) {
            if (o instanceof EntityPlayerMP) {
                NetworkHandler.instance().sendTo(new PacketProgressBar(this.channel, (long)val), (EntityPlayerMP)o);
            }
        }
        else if (val instanceof Boolean || val.getClass() == Boolean.TYPE) {
            o.func_71112_a((Container)this.source, this.channel, (int)(((boolean)val) ? 1 : 0));
        }
        else {
            o.func_71112_a((Container)this.source, this.channel, (int)val);
        }
        this.clientVersion = val;
    }
    
    public void update(final Object val) {
        try {
            final Object oldValue = this.field.get(this.source);
            if (val instanceof String) {
                this.updateString(oldValue, (String)val);
            }
            else {
                this.updateValue(oldValue, (long)val);
            }
        }
        catch (final IllegalArgumentException e) {
            AELog.debug(e);
        }
        catch (final IllegalAccessException e2) {
            AELog.debug(e2);
        }
    }
    
    private void updateString(final Object oldValue, final String val) {
        try {
            this.field.set(this.source, val);
        }
        catch (final IllegalArgumentException e) {
            AELog.debug(e);
        }
        catch (final IllegalAccessException e2) {
            AELog.debug(e2);
        }
    }
    
    private void updateValue(final Object oldValue, final long val) {
        try {
            if (this.field.getType().isEnum()) {
                final EnumSet<? extends Enum> valList = EnumSet.allOf(this.field.getType());
                for (final Enum e : valList) {
                    if (e.ordinal() == val) {
                        this.field.set(this.source, e);
                        break;
                    }
                }
            }
            else if (this.field.getType().equals(Integer.TYPE)) {
                this.field.set(this.source, (int)val);
            }
            else if (this.field.getType().equals(Long.TYPE)) {
                this.field.set(this.source, val);
            }
            else if (this.field.getType().equals(Boolean.TYPE)) {
                this.field.set(this.source, val == 1L);
            }
            else if (this.field.getType().equals(Integer.class)) {
                this.field.set(this.source, (int)val);
            }
            else if (this.field.getType().equals(Long.class)) {
                this.field.set(this.source, val);
            }
            else if (this.field.getType().equals(Boolean.class)) {
                this.field.set(this.source, val == 1L);
            }
            this.source.onUpdate(this.field.getName(), oldValue, this.field.get(this.source));
        }
        catch (final IllegalArgumentException e2) {
            AELog.debug(e2);
        }
        catch (final IllegalAccessException e3) {
            AELog.debug(e3);
        }
    }
}
