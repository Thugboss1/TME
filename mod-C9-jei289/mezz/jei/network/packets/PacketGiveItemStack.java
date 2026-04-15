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
import mezz.jei.util.GiveMode;
import net.minecraft.item.ItemStack;

public class PacketGiveItemStack extends PacketJei
{
    private final ItemStack itemStack;
    private final GiveMode giveMode;
    
    public PacketGiveItemStack(final ItemStack itemStack, final GiveMode giveMode) {
        this.itemStack = itemStack;
        this.giveMode = giveMode;
    }
    
    @Override
    public IPacketId getPacketId() {
        return PacketIdServer.GIVE_ITEM;
    }
    
    @Override
    public void writePacketData(final PacketBuffer buf) {
        final NBTTagCompound nbt = this.itemStack.serializeNBT();
        buf.func_150786_a(nbt);
        buf.func_179249_a((Enum)this.giveMode);
    }
    
    public static void readPacketData(final PacketBuffer buf, final EntityPlayer player) throws IOException {
        if (player instanceof EntityPlayerMP) {
            final EntityPlayerMP sender = (EntityPlayerMP)player;
            final NBTTagCompound itemStackSerialized = buf.func_150793_b();
            if (itemStackSerialized != null) {
                final GiveMode giveMode = (GiveMode)buf.func_179257_a((Class)GiveMode.class);
                final ItemStack itemStack = new ItemStack(itemStackSerialized);
                if (!itemStack.func_190926_b()) {
                    CommandUtilServer.executeGive(sender, itemStack, giveMode);
                }
            }
        }
    }
}
