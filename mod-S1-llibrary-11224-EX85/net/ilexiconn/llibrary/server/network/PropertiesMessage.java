// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.network;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.server.capability.IEntityData;
import net.ilexiconn.llibrary.server.entity.EntityProperties;
import net.ilexiconn.llibrary.server.capability.EntityDataHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.ilexiconn.llibrary.server.entity.PropertiesTracker;
import net.minecraft.nbt.NBTTagCompound;

public class PropertiesMessage extends AbstractMessage<PropertiesMessage>
{
    private String propertyID;
    private NBTTagCompound compound;
    private int entityID;
    
    public PropertiesMessage() {
    }
    
    public PropertiesMessage(final PropertiesTracker<?> tracker, final Entity entity) {
        this.propertyID = tracker.getProperties().getID();
        this.compound = tracker.getTrackingTag().getChangedCopy();
        this.entityID = entity.func_145782_y();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onClientReceived(final Minecraft client, final PropertiesMessage message, final EntityPlayer player, final MessageContext messageContext) {
        final Entity entity = player.field_70170_p.func_73045_a(message.entityID);
        if (entity != null) {
            final IEntityData<?> extendedProperties = EntityDataHandler.INSTANCE.getEntityData((Object)entity, message.propertyID);
            if (extendedProperties instanceof EntityProperties) {
                final EntityProperties<?> properties = (EntityProperties)extendedProperties;
                properties.loadTrackingSensitiveData(message.compound);
                properties.onSync();
            }
        }
    }
    
    @Override
    public void onServerReceived(final MinecraftServer server, final PropertiesMessage message, final EntityPlayer player, final MessageContext messageContext) {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.propertyID = ByteBufUtils.readUTF8String(buf);
        this.compound = ByteBufUtils.readTag(buf);
        this.entityID = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.propertyID);
        ByteBufUtils.writeTag(buf, this.compound);
        buf.writeInt(this.entityID);
    }
}
