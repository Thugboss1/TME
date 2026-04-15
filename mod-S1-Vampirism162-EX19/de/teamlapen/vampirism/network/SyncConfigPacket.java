// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.network;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.entity.SundamageRegistry;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class SyncConfigPacket implements IMessage
{
    private NBTTagCompound nbt;
    
    public static SyncConfigPacket createSyncConfigPacket() {
        final SyncConfigPacket packet = new SyncConfigPacket();
        packet.loadConfig();
        return packet;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.nbt = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, this.nbt);
    }
    
    @SideOnly(Side.CLIENT)
    private void applyConfig() {
        if (UtilLib.isSameInstanceAsServer()) {
            VampirismMod.log.d("SyncConfigPacket", "Not applying as same instance as server", new Object[0]);
            return;
        }
        Configs.readFromNBTClient(this.nbt);
        ((SundamageRegistry)VampirismAPI.sundamageRegistry()).readFromNBTClient(this.nbt);
    }
    
    private void loadConfig() {
        Configs.writeToNBTServer(this.nbt = new NBTTagCompound());
        ((SundamageRegistry)VampirismAPI.sundamageRegistry()).writeToNBTServer(this.nbt);
    }
    
    public static class Handler extends AbstractClientMessageHandler<SyncConfigPacket>
    {
        @Override
        public IMessage handleClientMessage(final EntityPlayer player, final SyncConfigPacket message, final MessageContext ctx) {
            VampirismMod.log.d("SyncConfigPacket", "Received config packet", new Object[0]);
            if (!FMLCommonHandler.instance().getSide().isClient()) {
                VampirismMod.log.e(null, "Trying to apply synced configs on server side", new Object[0]);
                return null;
            }
            message.applyConfig();
            return null;
        }
        
        @Override
        protected boolean handleOnMainThread() {
            return true;
        }
    }
}
