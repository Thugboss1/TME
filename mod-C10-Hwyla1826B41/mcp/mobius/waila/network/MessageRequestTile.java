// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.server.MinecraftServer;
import mcp.mobius.waila.Waila;
import mcp.mobius.waila.utils.NBTUtil;
import mcp.mobius.waila.api.IWailaDataProvider;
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
import net.minecraft.tileentity.TileEntity;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageRequestTile implements IMessage
{
    public int dim;
    public BlockPos pos;
    public Set<String> keys;
    
    public MessageRequestTile() {
        this.keys = Sets.newHashSet();
    }
    
    public MessageRequestTile(final TileEntity tile, final Set<String> keys) {
        this.keys = Sets.newHashSet();
        this.dim = tile.func_145831_w().field_73011_w.getDimension();
        this.pos = tile.func_174877_v();
        this.keys = keys;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.dim = buf.readInt();
        this.pos = BlockPos.func_177969_a(buf.readLong());
        for (int nKeys = buf.readInt(), i = 0; i < nKeys; ++i) {
            this.keys.add(ByteBufUtils.readUTF8String(buf));
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.dim);
        buf.writeLong(this.pos.func_177986_g());
        buf.writeInt(this.keys.size());
        for (final String key : this.keys) {
            ByteBufUtils.writeUTF8String(buf, key);
        }
    }
    
    public static class Handler implements IMessageHandler<MessageRequestTile, IMessage>
    {
        public IMessage onMessage(final MessageRequestTile message, final MessageContext ctx) {
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            server.func_152344_a(() -> {
                final World world = (World)DimensionManager.getWorld(message.dim);
                if (!world.func_175667_e(message.pos)) {
                    return;
                }
                else {
                    final TileEntity tile = world.func_175625_s(message.pos);
                    final IBlockState state = world.func_180495_p(message.pos);
                    final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
                    if (tile == null) {
                        return;
                    }
                    else {
                        NBTTagCompound tag = new NBTTagCompound();
                        final boolean hasNBTBlock = ModuleRegistrar.instance().hasNBTProviders(state.func_177230_c());
                        final boolean hasNBTEnt = ModuleRegistrar.instance().hasNBTProviders(tile);
                        if (hasNBTBlock || hasNBTEnt) {
                            tag.func_74768_a("x", message.pos.func_177958_n());
                            tag.func_74768_a("y", message.pos.func_177956_o());
                            tag.func_74768_a("z", message.pos.func_177952_p());
                            tag.func_74778_a("id", TileEntity.func_190559_a((Class)tile.getClass()).toString());
                            ModuleRegistrar.instance().getNBTProviders(state.func_177230_c()).values().iterator();
                            final Iterator iterator;
                            while (iterator.hasNext()) {
                                final List<IWailaDataProvider> providersList = iterator.next();
                                providersList.iterator();
                                final Iterator iterator2;
                                while (iterator2.hasNext()) {
                                    final IWailaDataProvider provider = iterator2.next();
                                    tag = provider.getNBTData(player, tile, tag, world, message.pos);
                                }
                            }
                            ModuleRegistrar.instance().getNBTProviders(tile).values().iterator();
                            final Iterator iterator3;
                            while (iterator3.hasNext()) {
                                final List<IWailaDataProvider> providersList2 = iterator3.next();
                                providersList2.iterator();
                                final Iterator iterator4;
                                while (iterator4.hasNext()) {
                                    final IWailaDataProvider provider2 = iterator4.next();
                                    tag = provider2.getNBTData(player, tile, tag, world, message.pos);
                                }
                            }
                        }
                        else {
                            final NBTTagCompound tag2 = tile.func_189517_E_();
                            tag = NBTUtil.createTag(tag2, message.keys);
                        }
                        tag.func_74768_a("WailaX", message.pos.func_177958_n());
                        tag.func_74768_a("WailaY", message.pos.func_177956_o());
                        tag.func_74768_a("WailaZ", message.pos.func_177952_p());
                        tag.func_74778_a("WailaID", TileEntity.func_190559_a((Class)tile.getClass()).toString());
                        Waila.NETWORK_WRAPPER.sendTo((IMessage)new MessageReceiveData(tag), player);
                        return;
                    }
                }
            });
            return null;
        }
    }
}
