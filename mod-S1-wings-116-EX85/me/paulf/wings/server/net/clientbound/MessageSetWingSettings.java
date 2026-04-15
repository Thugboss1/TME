// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.net.clientbound;

import me.paulf.wings.server.item.ItemWings;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import me.paulf.wings.server.item.ImmutableWingSettings;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import net.minecraft.network.PacketBuffer;
import me.paulf.wings.server.item.WingSettings;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import me.paulf.wings.server.net.Message;

public final class MessageSetWingSettings extends Message
{
    private ImmutableMap<ResourceLocation, WingSettings> settings;
    
    public MessageSetWingSettings() {
    }
    
    public MessageSetWingSettings(final ImmutableMap<ResourceLocation, WingSettings> settings) {
        this.settings = settings;
    }
    
    @Override
    protected void serialize(final PacketBuffer buf) {
        final ImmutableSet<Map.Entry<ResourceLocation, WingSettings>> entries = (ImmutableSet<Map.Entry<ResourceLocation, WingSettings>>)this.settings.entrySet();
        buf.writeInt(entries.size());
        for (final Map.Entry<ResourceLocation, WingSettings> entry : entries) {
            buf.func_192572_a((ResourceLocation)entry.getKey());
            final WingSettings value = entry.getValue();
            buf.writeInt(value.getRequiredFlightSatiation());
            buf.writeFloat(value.getFlyingExertion());
            buf.writeInt(value.getRequiredLandSatiation());
            buf.writeFloat(value.getLandingExertion());
            buf.writeShort(value.getItemDurability());
        }
    }
    
    @Override
    protected void deserialize(final PacketBuffer buf) {
        final ImmutableMap.Builder<ResourceLocation, WingSettings> builder = (ImmutableMap.Builder<ResourceLocation, WingSettings>)ImmutableMap.builder();
        int remaining = buf.readInt();
        while (remaining-- > 0) {
            builder.put((Object)buf.func_192575_l(), (Object)ImmutableWingSettings.of(buf.readInt(), buf.readFloat(), buf.readInt(), buf.readFloat(), buf.readShort()));
        }
        this.settings = (ImmutableMap<ResourceLocation, WingSettings>)builder.build();
    }
    
    @Override
    protected void process(final MessageContext ctx) {
        for (final Map.Entry<ResourceLocation, WingSettings> entry : this.settings.entrySet()) {
            final Item item = (Item)ForgeRegistries.ITEMS.getValue((ResourceLocation)entry.getKey());
            if (item instanceof ItemWings) {
                ((ItemWings)item).setSettings(entry.getValue());
            }
        }
    }
}
