// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.network;

import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.util.NBTBookTags;
import net.minecraft.nbt.NBTTagCompound;
import amerifrance.guideapi.api.IGuideItem;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketSyncEntry implements IMessage, IMessageHandler<PacketSyncEntry, IMessage>
{
    public int category;
    public ResourceLocation entry;
    public int page;
    
    public PacketSyncEntry() {
        this.category = -1;
        this.entry = new ResourceLocation("guideapi", "none");
        this.page = -1;
    }
    
    public PacketSyncEntry(final int category, final ResourceLocation entry, final int page) {
        this.category = category;
        this.entry = entry;
        this.page = page;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.category = buf.readInt();
        this.entry = new ResourceLocation(ByteBufUtils.readUTF8String(buf));
        this.page = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.category);
        ByteBufUtils.writeUTF8String(buf, this.entry.toString());
        buf.writeInt(this.page);
    }
    
    public IMessage onMessage(final PacketSyncEntry message, final MessageContext ctx) {
        ItemStack book = ctx.getServerHandler().field_147369_b.func_184592_cb();
        if (book.func_190926_b() || !(book.func_77973_b() instanceof IGuideItem)) {
            book = ctx.getServerHandler().field_147369_b.func_184614_ca();
        }
        if (!book.func_190926_b() && book.func_77973_b() instanceof IGuideItem && message.category != -1 && !message.entry.equals((Object)new ResourceLocation("guideapi", "none")) && message.page != -1) {
            if (!book.func_77942_o()) {
                book.func_77982_d(new NBTTagCompound());
            }
            book.func_77978_p().func_74768_a(NBTBookTags.CATEGORY_TAG, message.category);
            book.func_77978_p().func_74778_a(NBTBookTags.ENTRY_TAG, message.entry.toString());
            book.func_77978_p().func_74768_a(NBTBookTags.PAGE_TAG, message.page);
        }
        return null;
    }
}
