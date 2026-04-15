// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network.packet;

import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import thelm.packagedauto.container.ContainerEncoder;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import java.util.Map;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.ISelfHandleMessage;

public class PacketSetRecipe implements ISelfHandleMessage<IMessage>
{
    private Int2ObjectMap<ItemStack> map;
    
    public PacketSetRecipe() {
        this.map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
    }
    
    public PacketSetRecipe(final Int2ObjectMap<ItemStack> map) {
        (this.map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap()).putAll((Map)map);
    }
    
    public PacketSetRecipe addItem(final int index, final ItemStack stack) {
        this.map.put(index, (Object)stack);
        return this;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.map.size());
        for (final Int2ObjectMap.Entry<ItemStack> entry : this.map.int2ObjectEntrySet()) {
            buf.writeByte(entry.getIntKey());
            ByteBufUtils.writeItemStack(buf, (ItemStack)entry.getValue());
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.map.clear();
        for (int size = buf.readByte(), i = 0; i < size; ++i) {
            final int index = buf.readByte();
            final ItemStack stack = ByteBufUtils.readItemStack(buf);
            this.map.put(index, (Object)stack);
        }
    }
    
    @Override
    public IMessage onMessage(final MessageContext ctx) {
        final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
        final WorldServer world = player.func_71121_q();
        world.func_152344_a(() -> {
            if (player.field_71070_bA instanceof ContainerEncoder) {
                final ContainerEncoder container = (ContainerEncoder)player.field_71070_bA;
                container.patternInventory.setRecipe(this.map);
            }
            return;
        });
        return null;
    }
}
