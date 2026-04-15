// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network.packets;

import java.io.IOException;
import mezz.jei.util.CommandUtilServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketBuffer;
import mezz.jei.network.PacketIdServer;
import mezz.jei.network.IPacketId;
import com.google.common.base.Preconditions;
import net.minecraft.entity.player.InventoryPlayer;
import mezz.jei.util.ErrorUtil;
import net.minecraft.item.ItemStack;

public class PacketSetHotbarItemStack extends PacketJei
{
    private final ItemStack itemStack;
    private final int hotbarSlot;
    
    public PacketSetHotbarItemStack(final ItemStack itemStack, final int hotbarSlot) {
        ErrorUtil.checkNotNull(itemStack, "itemStack");
        Preconditions.checkArgument(InventoryPlayer.func_184435_e(hotbarSlot), (Object)("hotbar slot must be in the hotbar. got: " + hotbarSlot));
        this.itemStack = itemStack;
        this.hotbarSlot = hotbarSlot;
    }
    
    @Override
    public IPacketId getPacketId() {
        return PacketIdServer.SET_HOTBAR_ITEM;
    }
    
    @Override
    public void writePacketData(final PacketBuffer buf) {
        final NBTTagCompound nbt = this.itemStack.serializeNBT();
        buf.func_150786_a(nbt);
        buf.func_150787_b(this.hotbarSlot);
    }
    
    public static void readPacketData(final PacketBuffer buf, final EntityPlayer player) throws IOException {
        if (player instanceof EntityPlayerMP) {
            final EntityPlayerMP sender = (EntityPlayerMP)player;
            final NBTTagCompound itemStackSerialized = buf.func_150793_b();
            if (itemStackSerialized != null) {
                final int hotbarSlot = buf.func_150792_a();
                final ItemStack itemStack = new ItemStack(itemStackSerialized);
                if (!itemStack.func_190926_b()) {
                    CommandUtilServer.setHotbarSlot(sender, itemStack, hotbarSlot);
                }
            }
        }
    }
}
