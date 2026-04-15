// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.nbt.NBTBase;
import com.zeitheron.hammercore.utils.WritablePos;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketSyncSyncableTile implements IPacket
{
    private String pos;
    private int world;
    private NBTTagCompound nbt;
    private String clazz;
    
    public PacketSyncSyncableTile() {
    }
    
    public PacketSyncSyncableTile(final TileSyncable tile) {
        this.nbt = tile.func_189517_E_();
        this.pos = WritablePos.toStr(tile.func_174877_v());
        this.world = tile.func_145831_w().field_73011_w.getDimension();
        this.clazz = tile.getClass().getName();
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("data", (NBTBase)this.nbt);
        nbt.func_74778_a("pos", this.pos);
        nbt.func_74768_a("dim", this.world);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.nbt = nbt.func_74775_l("data");
        this.pos = nbt.func_74779_i("pos");
        this.world = nbt.func_74762_e("dim");
    }
    
    @Override
    public IPacket execute(final Side side, final PacketContext net) {
        final World world = WorldUtil.getWorld(net, this.world);
        final BlockPos pos = WritablePos.fromStr(this.pos);
        if (world != null && world.func_175707_a(pos, pos)) {
            TileSyncable sync = WorldUtil.cast(world.func_175625_s(pos), TileSyncable.class);
            if (sync == null) {
                try {
                    sync = (TileSyncable)Class.forName(this.clazz).newInstance();
                }
                catch (final Throwable t) {}
            }
            if (sync != null) {
                sync.onPreSync(this.nbt);
                sync.handleUpdateTag(this.nbt);
                sync.onSynced();
            }
        }
        return null;
    }
    
    static {
        IPacket.handle(PacketSyncSyncableTile.class, PacketSyncSyncableTile::new);
    }
}
