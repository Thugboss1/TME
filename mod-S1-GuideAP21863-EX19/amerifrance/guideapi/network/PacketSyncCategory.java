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

public class PacketSyncCategory implements IMessage, IMessageHandler<PacketSyncCategory, IMessage>
{
    public int category;
    public int page;
    
    public PacketSyncCategory() {
        this.category = -1;
        this.page = -1;
    }
    
    public PacketSyncCategory(final int category, final int page) {
        this.category = category;
        this.page = page;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.category = buf.readInt();
        this.page = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.category);
        buf.writeInt(this.page);
    }
    
    public IMessage onMessage(final PacketSyncCategory message, final MessageContext ctx) {
        ItemStack book = ctx.getServerHandler().field_147369_b.func_184592_cb();
        if (book.func_190926_b() || !(book.func_77973_b() instanceof IGuideItem)) {
            book = ctx.getServerHandler().field_147369_b.func_184614_ca();
        }
        if (!book.func_190926_b() && book.func_77973_b() instanceof IGuideItem && message.category != -1 && message.page != -1) {
            if (!book.func_77942_o()) {
                book.func_77982_d(new NBTTagCompound());
            }
            book.func_77978_p().func_74768_a(NBTBookTags.CATEGORY_TAG, message.category);
            book.func_77978_p().func_74768_a(NBTBookTags.ENTRY_PAGE_TAG, message.page);
            book.func_77978_p().func_82580_o(NBTBookTags.ENTRY_TAG);
        }
        return null;
    }
}
