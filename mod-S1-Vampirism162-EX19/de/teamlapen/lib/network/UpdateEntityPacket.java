// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.network;

import de.teamlapen.lib.lib.network.AbstractPacketDispatcher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import de.teamlapen.vampirism.network.AbstractClientMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import de.teamlapen.lib.VampLib;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.lib.HelperRegistry;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.EntityLiving;
import de.teamlapen.lib.lib.network.ISyncable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class UpdateEntityPacket implements IMessage
{
    private static final String TAG = "UpdateEntityPacket";
    private int id;
    private NBTTagCompound data;
    private NBTTagCompound caps;
    private boolean playerItself;
    
    public static UpdateEntityPacket create(final ISyncable.ISyncableEntityCapabilityInst cap) {
        final NBTTagCompound data = new NBTTagCompound();
        cap.writeFullUpdateToNBT(data);
        return create(cap, data);
    }
    
    public static UpdateEntityPacket create(final EntityLiving entity, final ISyncable.ISyncableEntityCapabilityInst... caps) {
        if (!(entity instanceof ISyncable)) {
            throw new IllegalArgumentException("You cannot use this packet to sync this entity. The entity has to implement ISyncable");
        }
        final UpdateEntityPacket packet = create(caps);
        packet.data = new NBTTagCompound();
        ((ISyncable)entity).writeFullUpdateToNBT(packet.data);
        return packet;
    }
    
    public static UpdateEntityPacket create(final ISyncable.ISyncableEntityCapabilityInst... caps) {
        final UpdateEntityPacket packet = new UpdateEntityPacket();
        packet.id = caps[0].getTheEntityID();
        packet.caps = new NBTTagCompound();
        for (final ISyncable.ISyncableEntityCapabilityInst cap : caps) {
            final NBTTagCompound data = new NBTTagCompound();
            cap.writeFullUpdateToNBT(data);
            packet.caps.func_74782_a(cap.getCapKey().toString(), (NBTBase)data);
        }
        return packet;
    }
    
    public static UpdateEntityPacket create(final ISyncable.ISyncableEntityCapabilityInst cap, final NBTTagCompound data) {
        final UpdateEntityPacket packet = new UpdateEntityPacket();
        packet.id = cap.getTheEntityID();
        (packet.caps = new NBTTagCompound()).func_74782_a(cap.getCapKey().toString(), (NBTBase)data);
        return packet;
    }
    
    public static UpdateEntityPacket create(final Entity entity) {
        if (!(entity instanceof ISyncable)) {
            throw new IllegalArgumentException("You cannot use this packet to sync this entity. The entity has to implement ISyncable");
        }
        final UpdateEntityPacket packet = new UpdateEntityPacket();
        packet.id = entity.func_145782_y();
        packet.data = new NBTTagCompound();
        ((ISyncable)entity).writeFullUpdateToNBT(packet.data);
        return packet;
    }
    
    public static UpdateEntityPacket create(final Entity entity, final NBTTagCompound data) {
        if (!(entity instanceof ISyncable)) {
            throw new IllegalArgumentException("You cannot use this packet to sync this entity. The entity has to implement ISyncable");
        }
        final UpdateEntityPacket packet = new UpdateEntityPacket();
        packet.id = entity.func_145782_y();
        packet.data = data;
        return packet;
    }
    
    @Nullable
    public static UpdateEntityPacket createJoinWorldPacket(final Entity entity) {
        List<ISyncable.ISyncableEntityCapabilityInst> capsToSync = null;
        Collection<Capability> allCaps = null;
        if (entity instanceof EntityCreature) {
            allCaps = (Collection<Capability>)HelperRegistry.getSyncableEntityCaps().values();
        }
        else if (entity instanceof EntityPlayer) {
            allCaps = (Collection<Capability>)HelperRegistry.getSyncablePlayerCaps().values();
        }
        if (allCaps != null && allCaps.size() > 0) {
            capsToSync = new ArrayList<ISyncable.ISyncableEntityCapabilityInst>();
            for (final Capability cap : allCaps) {
                final ISyncable.ISyncableEntityCapabilityInst p = (ISyncable.ISyncableEntityCapabilityInst)entity.getCapability(cap, (EnumFacing)null);
                if (p != null) {
                    capsToSync.add(p);
                }
            }
        }
        if (capsToSync != null) {
            if (entity instanceof ISyncable) {
                return create((EntityLiving)entity, (ISyncable.ISyncableEntityCapabilityInst[])capsToSync.toArray(new ISyncable.ISyncableEntityCapabilityInst[capsToSync.size()]));
            }
            return create((ISyncable.ISyncableEntityCapabilityInst[])capsToSync.toArray(new ISyncable.ISyncableEntityCapabilityInst[capsToSync.size()]));
        }
        else {
            if (entity instanceof ISyncable) {
                return create(entity);
            }
            VampLib.log.w("RequestUpdatePacket", "There is nothing to update for entity %s", entity);
            return null;
        }
    }
    
    public UpdateEntityPacket() {
        this.playerItself = false;
    }
    
    public void fromBytes(final ByteBuf buf) {
        final NBTTagCompound tag = ByteBufUtils.readTag(buf);
        this.id = tag.func_74762_e("id");
        if (tag.func_74764_b("data")) {
            this.data = tag.func_74775_l("data");
        }
        if (tag.func_74764_b("caps")) {
            this.caps = tag.func_74775_l("caps");
        }
        if (tag.func_74764_b("itself")) {
            this.playerItself = tag.func_74767_n("itself");
        }
    }
    
    public UpdateEntityPacket markAsPlayerItself() {
        this.playerItself = true;
        return this;
    }
    
    public void toBytes(final ByteBuf buf) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("id", this.id);
        if (this.data != null) {
            tag.func_74782_a("data", (NBTBase)this.data);
        }
        if (this.caps != null) {
            tag.func_74782_a("caps", (NBTBase)this.caps);
        }
        if (this.playerItself) {
            tag.func_74757_a("itself", true);
        }
        ByteBufUtils.writeTag(buf, tag);
    }
    
    public static class Handler extends AbstractClientMessageHandler<UpdateEntityPacket>
    {
        @SideOnly(Side.CLIENT)
        @Override
        public IMessage handleClientMessage(final EntityPlayer player, final UpdateEntityPacket message, final MessageContext ctx) {
            Entity e = player.func_130014_f_().func_73045_a(message.id);
            if (e == null) {
                VampLib.log.e("UpdateEntityPacket", "Did not find entity %s", message.id);
                if (!message.playerItself) {
                    return null;
                }
                VampLib.log.e("UpdateEntityPacket", "Message is meant for player itself, but id mismatch %s %s. Loading anyway.", player.func_145782_y(), message.id);
                e = (Entity)player;
            }
            if (message.data != null) {
                ISyncable syncable;
                try {
                    syncable = (ISyncable)e;
                }
                catch (final ClassCastException ex) {
                    VampLib.log.w("UpdateEntityPacket", "Target entity %s does not implement ISyncable (%s)", e, ex);
                    return null;
                }
                syncable.loadUpdateFromNBT(message.data);
            }
            if (message.caps != null) {
                for (final String key : message.caps.func_150296_c()) {
                    this.handleCapability(e, new ResourceLocation(key), message.caps.func_74775_l(key));
                }
            }
            return null;
        }
        
        @Override
        protected AbstractPacketDispatcher getDispatcher() {
            return VampLib.dispatcher;
        }
        
        @Override
        protected boolean handleOnMainThread() {
            return true;
        }
        
        @SideOnly(Side.CLIENT)
        private void handleCapability(final Entity e, final ResourceLocation key, final NBTTagCompound data) {
            Capability cap = (Capability)HelperRegistry.getSyncableEntityCaps().get((Object)key);
            if (cap == null && e instanceof EntityPlayer) {
                cap = (Capability)HelperRegistry.getSyncablePlayerCaps().get((Object)key);
            }
            if (cap == null) {
                VampLib.log.w("UpdateEntityPacket", "Capability with key %s is not registered in the HelperRegistry", key);
            }
            ISyncable syncable;
            try {
                syncable = (ISyncable)e.getCapability(cap, (EnumFacing)null);
            }
            catch (final ClassCastException ex) {
                VampLib.log.w("UpdateEntityPacket", "Target entity's capability %s (%s)does not implement ISyncable (%s)", e.getCapability(cap, (EnumFacing)null), cap, ex);
                return;
            }
            if (syncable == null) {
                VampLib.log.w("UpdateEntityPacket", "Target entity %s does not have capability %s", e, cap);
            }
            else {
                syncable.loadUpdateFromNBT(data);
            }
        }
    }
}
