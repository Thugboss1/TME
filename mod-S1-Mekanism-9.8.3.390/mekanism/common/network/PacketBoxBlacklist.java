// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import mekanism.common.Mekanism;
import java.util.Iterator;
import java.util.Set;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraft.block.Block;
import mekanism.api.util.BlockInfo;
import mekanism.api.MekanismAPI;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketBoxBlacklist implements IMessageHandler<BoxBlacklistMessage, IMessage>
{
    public IMessage onMessage(final BoxBlacklistMessage message, final MessageContext context) {
        return null;
    }
    
    public static class BoxBlacklistMessage implements IMessage
    {
        public void toBytes(final ByteBuf dataStream) {
            final Set<BlockInfo> boxIgnore = MekanismAPI.getBoxIgnore();
            dataStream.writeInt(boxIgnore.size());
            for (final BlockInfo info : boxIgnore) {
                dataStream.writeInt(Block.func_149682_b(info.block));
                dataStream.writeInt(info.meta);
            }
            final Set<String> boxModIgnore = MekanismAPI.getBoxModIgnore();
            dataStream.writeInt(boxModIgnore.size());
            for (final String modid : boxModIgnore) {
                ByteBufUtils.writeUTF8String(dataStream, modid);
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            MekanismAPI.getBoxIgnore().clear();
            final int amount = dataStream.readInt();
            for (int i = 0; i < amount; ++i) {
                MekanismAPI.addBoxBlacklist(Block.func_149729_e(dataStream.readInt()), dataStream.readInt());
            }
            final int amountMods = dataStream.readInt();
            for (int j = 0; j < amountMods; ++j) {
                MekanismAPI.addBoxBlacklistMod(ByteBufUtils.readUTF8String(dataStream));
            }
            Mekanism.logger.info("Received Cardboard Box blacklist entries from server (" + amount + " explicit blocks, " + amountMods + " mod wildcards)");
        }
    }
}
