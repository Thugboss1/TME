// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraft.server.MinecraftServer;
import mcp.mobius.waila.Waila;
import mcp.mobius.waila.utils.NBTUtil;
import mcp.mobius.waila.api.IWailaEntityProvider;
import java.util.List;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageRequestEntity implements IMessage
{
    public int dim;
    public int entityId;
    public Set<String> keys;
    
    public MessageRequestEntity() {
        this.keys = Sets.newHashSet();
    }
    
    public MessageRequestEntity(final Entity entity, final Set<String> keys) {
        this.keys = Sets.newHashSet();
        this.dim = entity.func_130014_f_().field_73011_w.getDimension();
        this.entityId = entity.func_145782_y();
        this.keys = keys;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.dim = buf.readInt();
        this.entityId = buf.readInt();
        for (int nKeys = buf.readInt(), i = 0; i < nKeys; ++i) {
            this.keys.add(ByteBufUtils.readUTF8String(buf));
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.dim);
        buf.writeInt(this.entityId);
        buf.writeInt(this.keys.size());
        for (final String key : this.keys) {
            ByteBufUtils.writeUTF8String(buf, key);
        }
    }
    
    public static class Handler implements IMessageHandler<MessageRequestEntity, IMessage>
    {
        public IMessage onMessage(final MessageRequestEntity message, final MessageContext ctx) {
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            server.func_152344_a(() -> {
                final World world = (World)DimensionManager.getWorld(message.dim);
                final Entity entity = world.func_73045_a(message.entityId);
                final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
                if (entity == null) {
                    return;
                }
                else {
                    NBTTagCompound tag = new NBTTagCompound();
                    if (ModuleRegistrar.instance().hasNBTEntityProviders(entity)) {
                        ModuleRegistrar.instance().getNBTEntityProviders(entity).values().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final List<IWailaEntityProvider> providersList = iterator.next();
                            providersList.iterator();
                            final Iterator iterator2;
                            while (iterator2.hasNext()) {
                                final IWailaEntityProvider provider = iterator2.next();
                                tag = provider.getNBTData(player, entity, tag, world);
                            }
                        }
                    }
                    else {
                        entity.func_189511_e(tag);
                        tag = NBTUtil.createTag(tag, message.keys);
                    }
                    tag.func_74768_a("WailaEntityID", entity.func_145782_y());
                    Waila.NETWORK_WRAPPER.sendTo((IMessage)new MessageReceiveData(tag), player);
                    return;
                }
            });
            return null;
        }
    }
}
