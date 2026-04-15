// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.util.EnumHand;
import java.util.Iterator;
import mekanism.common.frequency.FrequencyManager;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import mekanism.common.tile.TileEntityTeleporter;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.Entity;
import mekanism.api.Coord4D;
import mekanism.common.frequency.Frequency;
import mekanism.common.Mekanism;
import mekanism.common.item.ItemPortableTeleporter;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketPortableTeleporter implements IMessageHandler<PortableTeleporterMessage, IMessage>
{
    public IMessage onMessage(final PortableTeleporterMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final ItemStack itemstack = player.func_184586_b(message.currentHand);
            final World world = player.field_70170_p;
            if (!itemstack.func_190926_b() && itemstack.func_77973_b() instanceof ItemPortableTeleporter) {
                final ItemPortableTeleporter item = (ItemPortableTeleporter)itemstack.func_77973_b();
                switch (message.packetType) {
                    case DATA_REQUEST: {
                        this.sendDataResponse(message.frequency, world, player, item, itemstack, message.currentHand);
                        break;
                    }
                    case DATA_RESPONSE: {
                        Mekanism.proxy.handleTeleporterUpdate(message);
                        break;
                    }
                    case SET_FREQ: {
                        final FrequencyManager manager1 = this.getManager(message.frequency.isPublic() ? null : player.func_110124_au(), world);
                        Frequency toUse = null;
                        manager1.getFrequencies().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Frequency freq = iterator.next();
                            if (freq.name.equals(message.frequency.name)) {
                                toUse = freq;
                                break;
                            }
                        }
                        if (toUse == null) {
                            toUse = new Frequency(message.frequency.name, player.getPersistentID()).setPublic(message.frequency.isPublic());
                            manager1.addFrequency(toUse);
                        }
                        item.setFrequency(itemstack, toUse);
                        this.sendDataResponse(toUse, world, player, item, itemstack, message.currentHand);
                        break;
                    }
                    case DEL_FREQ: {
                        final FrequencyManager manager2 = this.getManager(message.frequency.isPublic() ? null : player.func_110124_au(), world);
                        manager2.remove(message.frequency.name, player.func_110124_au());
                        item.setFrequency(itemstack, null);
                        break;
                    }
                    case TELEPORT: {
                        final FrequencyManager manager3 = this.getManager(message.frequency.isPublic() ? null : player.func_110124_au(), world);
                        Frequency found = null;
                        manager3.getFrequencies().iterator();
                        final Iterator iterator2;
                        while (iterator2.hasNext()) {
                            final Frequency freq2 = iterator2.next();
                            if (message.frequency.name.equals(freq2.name)) {
                                found = freq2;
                                break;
                            }
                        }
                        if (found == null) {
                            break;
                        }
                        else {
                            final Coord4D coords = found.getClosestCoords(new Coord4D((Entity)player));
                            if (coords != null) {
                                final World teleWorld = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(coords.dimensionId);
                                final TileEntityTeleporter teleporter = (TileEntityTeleporter)coords.getTileEntity((IBlockAccess)teleWorld);
                                if (teleporter != null) {
                                    try {
                                        teleporter.didTeleport.add(player.getPersistentID());
                                        teleporter.teleDelay = 5;
                                        item.setEnergy(itemstack, item.getEnergy(itemstack) - ItemPortableTeleporter.calculateEnergyCost((Entity)player, coords));
                                        if (player instanceof EntityPlayerMP) {
                                            ((EntityPlayerMP)player).field_71135_a.field_147365_f = 0;
                                        }
                                        player.func_71053_j();
                                        final PacketHandler packetHandler = Mekanism.packetHandler;
                                        new PacketPortalFX.PortalFXMessage(new Coord4D((Entity)player));
                                        final PacketPortalFX.PortalFXMessage message2;
                                        packetHandler.sendToAllTracking((IMessage)message2, coords);
                                        if (player instanceof EntityPlayerMP) {
                                            TileEntityTeleporter.teleportPlayerTo((EntityPlayerMP)player, coords, teleporter);
                                            TileEntityTeleporter.alignPlayer((EntityPlayerMP)player, coords);
                                        }
                                        world.func_184148_a(player, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f);
                                        Mekanism.packetHandler.sendToAllTracking((IMessage)new PacketPortalFX.PortalFXMessage(coords), coords);
                                    }
                                    catch (final Exception ex) {}
                                    break;
                                }
                                else {
                                    break;
                                }
                            }
                            else {
                                break;
                            }
                        }
                        break;
                    }
                }
            }
            return;
        }, player);
        return null;
    }
    
    public void sendDataResponse(Frequency given, final World world, final EntityPlayer player, final ItemPortableTeleporter item, final ItemStack itemstack, final EnumHand hand) {
        final List<Frequency> publicFreqs = new ArrayList<Frequency>(this.getManager(null, world).getFrequencies());
        final List<Frequency> privateFreqs = new ArrayList<Frequency>(this.getManager(player.func_110124_au(), world).getFrequencies());
        byte status = 3;
        if (given != null) {
            final FrequencyManager manager = given.isPublic() ? this.getManager(null, world) : this.getManager(player.func_110124_au(), world);
            boolean found = false;
            for (final Frequency iterFreq : manager.getFrequencies()) {
                if (given.equals(iterFreq)) {
                    given = iterFreq;
                    found = true;
                    break;
                }
            }
            if (!found) {
                given = null;
            }
        }
        if (given != null) {
            if (given.activeCoords.size() == 0) {
                status = 3;
            }
            else {
                final Coord4D coords = given.getClosestCoords(new Coord4D((Entity)player));
                final double energyNeeded = ItemPortableTeleporter.calculateEnergyCost((Entity)player, coords);
                if (energyNeeded > item.getEnergy(itemstack)) {
                    status = 4;
                }
                else {
                    status = 1;
                }
            }
        }
        Mekanism.packetHandler.sendTo((IMessage)new PortableTeleporterMessage(hand, given, status, publicFreqs, privateFreqs), (EntityPlayerMP)player);
    }
    
    public FrequencyManager getManager(final UUID owner, final World world) {
        if (owner == null) {
            return Mekanism.publicTeleporters;
        }
        if (!Mekanism.privateTeleporters.containsKey(owner)) {
            final FrequencyManager manager = new FrequencyManager(Frequency.class, "Teleporter", owner);
            Mekanism.privateTeleporters.put(owner, manager);
            manager.createOrLoad(world);
        }
        return Mekanism.privateTeleporters.get(owner);
    }
    
    public enum PortableTeleporterPacketType
    {
        DATA_REQUEST, 
        DATA_RESPONSE, 
        SET_FREQ, 
        DEL_FREQ, 
        TELEPORT;
    }
    
    public static class PortableTeleporterMessage implements IMessage
    {
        public PortableTeleporterPacketType packetType;
        public EnumHand currentHand;
        public Frequency frequency;
        public byte status;
        public List<Frequency> publicCache;
        public List<Frequency> privateCache;
        
        public PortableTeleporterMessage() {
            this.publicCache = new ArrayList<Frequency>();
            this.privateCache = new ArrayList<Frequency>();
        }
        
        public PortableTeleporterMessage(final PortableTeleporterPacketType type, final EnumHand hand, final Frequency freq) {
            this.publicCache = new ArrayList<Frequency>();
            this.privateCache = new ArrayList<Frequency>();
            this.packetType = type;
            this.currentHand = hand;
            if (type == PortableTeleporterPacketType.DATA_REQUEST) {
                this.frequency = freq;
            }
            else if (type == PortableTeleporterPacketType.SET_FREQ) {
                this.frequency = freq;
            }
            else if (type == PortableTeleporterPacketType.DEL_FREQ) {
                this.frequency = freq;
            }
            else if (type == PortableTeleporterPacketType.TELEPORT) {
                this.frequency = freq;
            }
        }
        
        public PortableTeleporterMessage(final EnumHand hand, final Frequency freq, final byte b, final List<Frequency> publicFreqs, final List<Frequency> privateFreqs) {
            this.publicCache = new ArrayList<Frequency>();
            this.privateCache = new ArrayList<Frequency>();
            this.packetType = PortableTeleporterPacketType.DATA_RESPONSE;
            this.currentHand = hand;
            this.frequency = freq;
            this.status = b;
            this.publicCache = publicFreqs;
            this.privateCache = privateFreqs;
        }
        
        public void toBytes(final ByteBuf buffer) {
            buffer.writeInt(this.packetType.ordinal());
            if (this.packetType == PortableTeleporterPacketType.DATA_REQUEST) {
                buffer.writeInt(this.currentHand.ordinal());
                if (this.frequency != null) {
                    buffer.writeBoolean(true);
                    PacketHandler.writeString(buffer, this.frequency.name);
                    buffer.writeBoolean(this.frequency.publicFreq);
                }
                else {
                    buffer.writeBoolean(false);
                }
            }
            else if (this.packetType == PortableTeleporterPacketType.DATA_RESPONSE) {
                buffer.writeInt(this.currentHand.ordinal());
                if (this.frequency != null) {
                    buffer.writeBoolean(true);
                    PacketHandler.writeString(buffer, this.frequency.name);
                    buffer.writeBoolean(this.frequency.publicFreq);
                }
                else {
                    buffer.writeBoolean(false);
                }
                buffer.writeByte((int)this.status);
                final TileNetworkList data = new TileNetworkList();
                data.add((Object)this.publicCache.size());
                for (final Frequency freq : this.publicCache) {
                    freq.write(data);
                }
                data.add((Object)this.privateCache.size());
                for (final Frequency freq : this.privateCache) {
                    freq.write(data);
                }
                PacketHandler.encode(data.toArray(), buffer);
            }
            else if (this.packetType == PortableTeleporterPacketType.SET_FREQ) {
                buffer.writeInt(this.currentHand.ordinal());
                PacketHandler.writeString(buffer, this.frequency.name);
                buffer.writeBoolean(this.frequency.publicFreq);
            }
            else if (this.packetType == PortableTeleporterPacketType.DEL_FREQ) {
                buffer.writeInt(this.currentHand.ordinal());
                PacketHandler.writeString(buffer, this.frequency.name);
                buffer.writeBoolean(this.frequency.publicFreq);
            }
            else if (this.packetType == PortableTeleporterPacketType.TELEPORT) {
                buffer.writeInt(this.currentHand.ordinal());
                PacketHandler.writeString(buffer, this.frequency.name);
                buffer.writeBoolean(this.frequency.publicFreq);
            }
        }
        
        public void fromBytes(final ByteBuf buffer) {
            this.packetType = PortableTeleporterPacketType.values()[buffer.readInt()];
            if (this.packetType == PortableTeleporterPacketType.DATA_REQUEST) {
                this.currentHand = EnumHand.values()[buffer.readInt()];
                if (buffer.readBoolean()) {
                    this.frequency = new Frequency(PacketHandler.readString(buffer), null).setPublic(buffer.readBoolean());
                }
            }
            else if (this.packetType == PortableTeleporterPacketType.DATA_RESPONSE) {
                this.currentHand = EnumHand.values()[buffer.readInt()];
                if (buffer.readBoolean()) {
                    this.frequency = new Frequency(PacketHandler.readString(buffer), null).setPublic(buffer.readBoolean());
                }
                this.status = buffer.readByte();
                for (int amount = buffer.readInt(), i = 0; i < amount; ++i) {
                    this.publicCache.add(new Frequency(buffer));
                }
                for (int amount = buffer.readInt(), i = 0; i < amount; ++i) {
                    this.privateCache.add(new Frequency(buffer));
                }
            }
            else if (this.packetType == PortableTeleporterPacketType.SET_FREQ) {
                this.currentHand = EnumHand.values()[buffer.readInt()];
                this.frequency = new Frequency(PacketHandler.readString(buffer), null).setPublic(buffer.readBoolean());
            }
            else if (this.packetType == PortableTeleporterPacketType.DEL_FREQ) {
                this.currentHand = EnumHand.values()[buffer.readInt()];
                this.frequency = new Frequency(PacketHandler.readString(buffer), null).setPublic(buffer.readBoolean());
            }
            else if (this.packetType == PortableTeleporterPacketType.TELEPORT) {
                this.currentHand = EnumHand.values()[buffer.readInt()];
                this.frequency = new Frequency(PacketHandler.readString(buffer), null).setPublic(buffer.readBoolean());
            }
        }
    }
}
