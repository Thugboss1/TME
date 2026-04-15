// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraft.world.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.net.props.NetPropertyAbstract;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketSetProperty implements IPacket
{
    protected NBTTagCompound nbt;
    
    @SideOnly(Side.CLIENT)
    public static void toServer(final TileSyncable tile, final NetPropertyAbstract abs) {
        HCNet.INSTANCE.sendToServer(new PacketSetProperty(tile, abs));
    }
    
    public PacketSetProperty(final TileSyncable tile, final NetPropertyAbstract property) {
        (this.nbt = new NBTTagCompound()).func_74772_a("Pos", tile.func_174877_v().func_177986_g());
        this.nbt.func_74768_a("Dim", tile.func_145831_w().field_73011_w.getDimension());
        this.nbt.func_74782_a("Data", (NBTBase)property.writeToNBT(new NBTTagCompound()));
        this.nbt.func_74768_a("Id", property.getId());
    }
    
    public PacketSetProperty() {
    }
    
    @Override
    public void executeOnServer2(final PacketContext net) {
        final int dim = this.nbt.func_74762_e("Dim");
        final BlockPos pos = BlockPos.func_177969_a(this.nbt.func_74763_f("Pos"));
        final NBTTagCompound prop = this.nbt.func_74775_l("Data");
        final int id = this.nbt.func_74762_e("Id");
        final MinecraftServer server = net.server;
        final WorldServer world = server.func_71218_a(dim);
        if (world != null && world.func_175667_e(pos) && world.func_175625_s(pos) instanceof TileSyncable) {
            ((TileSyncable)world.func_175625_s(pos)).load(id, prop);
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("Data", (NBTBase)this.nbt);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.nbt = nbt.func_74775_l("Data");
    }
    
    static {
        IPacket.handle(PacketSetProperty.class, PacketSetProperty::new);
    }
}
