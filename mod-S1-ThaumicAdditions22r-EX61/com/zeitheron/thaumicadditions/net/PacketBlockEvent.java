// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import java.util.function.Supplier;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.hammercore.net.IPacket;

public class PacketBlockEvent implements IPacket
{
    public int id;
    public int type;
    public long pos;
    
    public static void performBlockEvent(final World world, final BlockPos pos, final int id, final int type) {
        if (world.field_72995_K) {
            world.func_175641_c(pos, world.func_180495_p(pos).func_177230_c(), id, type);
        }
        else {
            final PacketBlockEvent bpe = new PacketBlockEvent();
            bpe.id = id;
            bpe.type = type;
            bpe.pos = pos.func_177986_g();
            HCNet.INSTANCE.sendToAllAround((IPacket)bpe, new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 128.0));
        }
    }
    
    public IPacket executeOnClient(final PacketContext net) {
        final EntityPlayer player = HammerCore.renderProxy.getClientPlayer();
        if (player != null) {
            final World wc = player.field_70170_p;
            final BlockPos pos = BlockPos.func_177969_a(this.pos);
            wc.func_175641_c(pos, wc.func_180495_p(pos).func_177230_c(), this.id, this.type);
        }
        return null;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("a", this.id);
        nbt.func_74768_a("b", this.type);
        nbt.func_74772_a("c", this.pos);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.id = nbt.func_74762_e("a");
        this.type = nbt.func_74762_e("b");
        this.pos = nbt.func_74763_f("c");
    }
    
    static {
        IPacket.handle((Class)PacketBlockEvent.class, (Supplier)PacketBlockEvent::new);
    }
}
