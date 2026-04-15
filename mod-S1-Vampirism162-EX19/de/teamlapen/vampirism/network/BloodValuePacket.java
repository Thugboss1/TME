// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.network;

import de.teamlapen.vampirism.entity.converted.VampirismEntityRegistry;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.VampirismMod;
import com.google.common.collect.Maps;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

@Deprecated
public class BloodValuePacket implements IMessage
{
    private NBTTagCompound nbt;
    
    public BloodValuePacket() {
    }
    
    public BloodValuePacket(final Map<ResourceLocation, Integer> values) {
        this.nbt = new NBTTagCompound();
        for (final Map.Entry<ResourceLocation, Integer> entry : values.entrySet()) {
            this.nbt.func_74768_a(entry.getKey().toString(), (int)entry.getValue());
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.nbt = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, this.nbt);
    }
    
    private Map<ResourceLocation, Integer> getValues() {
        final Map<ResourceLocation, Integer> values = Maps.newHashMap();
        try {
            for (final String s : this.nbt.func_150296_c()) {
                values.put(new ResourceLocation(s), this.nbt.func_74762_e(s));
            }
        }
        catch (final Exception e) {
            VampirismMod.log.e("SyncBloodValuePacket", "Failed to parse nbt packet", new Object[0]);
        }
        return values;
    }
    
    public static class Handler extends AbstractClientMessageHandler<BloodValuePacket>
    {
        @Override
        public IMessage handleClientMessage(final EntityPlayer player, final BloodValuePacket message, final MessageContext ctx) {
            VampirismMod.log.d("SyncBloodValuePacket", "Received blood value packet", new Object[0]);
            if (!FMLCommonHandler.instance().getSide().isClient()) {
                VampirismMod.log.e(null, "Trying to apply synced blood values on server side", new Object[0]);
                return null;
            }
            if (UtilLib.isSameInstanceAsServer()) {
                VampirismMod.log.d("SyncBloodValuePakcet", "Not loading since same as server", new Object[0]);
                return null;
            }
            final Map<ResourceLocation, Integer> values = message.getValues();
            VampirismEntityRegistry.getBiteableEntryManager().addDynamic(values);
            return null;
        }
        
        @Override
        protected boolean handleOnMainThread() {
            return true;
        }
    }
}
