// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.network;

import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.util.NBTBookTags;
import net.minecraft.nbt.NBTTagCompound;
import amerifrance.guideapi.api.IGuideItem;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketSyncHome implements IMessage, IMessageHandler<PacketSyncHome, IMessage>
{
    public int page;
    
    public PacketSyncHome() {
        this.page = -1;
    }
    
    public PacketSyncHome(final int page) {
        this.page = page;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.page = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.page);
    }
    
    public IMessage onMessage(final PacketSyncHome message, final MessageContext ctx) {
        ItemStack book = ctx.getServerHandler().field_147369_b.func_184592_cb();
        if (book.func_190926_b() || !(book.func_77973_b() instanceof IGuideItem)) {
            book = ctx.getServerHandler().field_147369_b.func_184614_ca();
        }
        if (!book.func_190926_b() && book.func_77973_b() instanceof IGuideItem && message.page != -1) {
            if (!book.func_77942_o()) {
                book.func_77982_d(new NBTTagCompound());
            }
            book.func_77978_p().func_74768_a(NBTBookTags.CATEGORY_PAGE_TAG, message.page);
            book.func_77978_p().func_82580_o(NBTBookTags.CATEGORY_TAG);
            book.func_77978_p().func_82580_o(NBTBookTags.ENTRY_TAG);
        }
        return null;
    }
}
