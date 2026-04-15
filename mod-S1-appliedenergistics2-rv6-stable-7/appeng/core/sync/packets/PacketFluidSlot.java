// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraft.inventory.Container;
import appeng.fluids.container.IFluidSyncContainer;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import appeng.fluids.util.AEFluidStack;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import java.util.HashMap;
import io.netty.buffer.ByteBuf;
import appeng.api.storage.data.IAEFluidStack;
import java.util.Map;
import appeng.core.sync.AppEngPacket;

public class PacketFluidSlot extends AppEngPacket
{
    private final Map<Integer, IAEFluidStack> list;
    
    public PacketFluidSlot(final ByteBuf stream) {
        this.list = new HashMap<Integer, IAEFluidStack>();
        final NBTTagCompound tag = ByteBufUtils.readTag(stream);
        for (final String key : tag.func_150296_c()) {
            this.list.put(Integer.parseInt(key), AEFluidStack.fromNBT(tag.func_74775_l(key)));
        }
    }
    
    public PacketFluidSlot(final Map<Integer, IAEFluidStack> list) {
        this.list = list;
        final NBTTagCompound sendTag = new NBTTagCompound();
        for (final Map.Entry<Integer, IAEFluidStack> fs : list.entrySet()) {
            final NBTTagCompound tag = new NBTTagCompound();
            if (fs.getValue() != null) {
                fs.getValue().writeToNBT(tag);
            }
            sendTag.func_74782_a(fs.getKey().toString(), (NBTBase)tag);
        }
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        ByteBufUtils.writeTag(data, sendTag);
        this.configureWrite(data);
    }
    
    @Override
    public void clientPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final Container c = player.field_71070_bA;
        if (c instanceof IFluidSyncContainer) {
            ((IFluidSyncContainer)c).receiveFluidSlots(this.list);
        }
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final Container c = player.field_71070_bA;
        if (c instanceof IFluidSyncContainer) {
            ((IFluidSyncContainer)c).receiveFluidSlots(this.list);
        }
    }
}
