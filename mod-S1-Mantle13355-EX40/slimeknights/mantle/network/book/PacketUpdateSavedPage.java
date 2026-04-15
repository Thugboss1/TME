// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.network.book;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import slimeknights.mantle.client.book.BookHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacket;

public class PacketUpdateSavedPage extends AbstractPacket
{
    private String pageName;
    
    public PacketUpdateSavedPage() {
    }
    
    public PacketUpdateSavedPage(final String pageName) {
        this.pageName = pageName;
    }
    
    @Override
    public IMessage handleClient(final NetHandlerPlayClient netHandler) {
        return null;
    }
    
    @Override
    public IMessage handleServer(final NetHandlerPlayServer netHandler) {
        if (netHandler.field_147369_b != null && this.pageName != null) {
            final EntityPlayer player = (EntityPlayer)netHandler.field_147369_b;
            final ItemStack is = player.func_184586_b(EnumHand.MAIN_HAND);
            if (!is.func_190926_b()) {
                BookHelper.writeSavedPage(is, this.pageName);
            }
        }
        return null;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pageName = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.pageName);
    }
}
