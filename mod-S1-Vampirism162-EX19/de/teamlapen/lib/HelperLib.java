// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib;

import net.minecraft.entity.player.EntityPlayerMP;
import de.teamlapen.lib.lib.network.ISyncable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.lib.network.UpdateEntityPacket;
import net.minecraft.entity.Entity;

public class HelperLib
{
    public static void sync(final Entity entity) {
        if (!entity.func_130014_f_().field_72995_K) {
            final IMessage m = (IMessage)UpdateEntityPacket.create(entity);
            VampLib.dispatcher.sendToAllTrackingPlayers(m, entity);
        }
    }
    
    public static void sync(final Entity entity, final NBTTagCompound data) {
        if (!entity.func_130014_f_().field_72995_K) {
            final IMessage m = (IMessage)UpdateEntityPacket.create(entity, data);
            VampLib.dispatcher.sendToAllTrackingPlayers(m, entity);
        }
    }
    
    public static void sync(final ISyncable.ISyncableEntityCapabilityInst cap, final Entity entity, final boolean all) {
        if (!entity.func_130014_f_().field_72995_K) {
            final IMessage m = (IMessage)UpdateEntityPacket.create(cap);
            if (entity instanceof EntityPlayerMP && !all) {
                if (((EntityPlayerMP)entity).field_71135_a != null) {
                    VampLib.dispatcher.sendTo(m, (EntityPlayerMP)entity);
                }
            }
            else {
                VampLib.dispatcher.sendToAllTrackingPlayers(m, entity);
            }
        }
    }
    
    public static void sync(final ISyncable.ISyncableEntityCapabilityInst cap, final NBTTagCompound data, final Entity entity, final boolean all) {
        if (!entity.func_130014_f_().field_72995_K) {
            final IMessage m = (IMessage)UpdateEntityPacket.create(cap, data);
            if (entity instanceof EntityPlayerMP && !all) {
                if (((EntityPlayerMP)entity).field_71135_a != null) {
                    VampLib.dispatcher.sendTo(m, (EntityPlayerMP)entity);
                }
            }
            else {
                VampLib.dispatcher.sendToAllTrackingPlayers(m, entity);
            }
        }
    }
}
