// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.network;

import arcaratus.bloodarsenal.item.IProfilable;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class ProfilablePacketProcessor implements IMessage, IMessageHandler<ProfilablePacketProcessor, IMessage>
{
    private int slot;
    private int mode;
    
    public ProfilablePacketProcessor() {
    }
    
    public ProfilablePacketProcessor(final int slot, final int mode) {
        this.slot = slot;
        this.mode = mode;
    }
    
    public void toBytes(final ByteBuf buffer) {
        buffer.writeInt(this.slot);
        buffer.writeInt(this.mode);
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.slot = buffer.readInt();
        this.mode = buffer.readInt();
    }
    
    public IMessage onMessage(final ProfilablePacketProcessor message, final MessageContext ctx) {
        ItemStack itemStack = ItemStack.field_190927_a;
        final IProfilable profilable = BloodArsenalUtils.Profilable.getProfilable(itemStack);
        if (profilable != null) {
            if (message.slot > -1 && message.slot < profilable.getMaxProfiles(itemStack)) {
                itemStack = ctx.getServerHandler().field_147369_b.field_71071_by.func_70301_a(message.slot);
            }
            if (!itemStack.func_190926_b()) {
                BloodArsenalUtils.Profilable.setProfileIndex(itemStack, message.mode);
            }
        }
        return null;
    }
}
