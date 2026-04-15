// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net.fxh;

import java.util.function.Supplier;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.TAReconstructed;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.thaumicadditions.tiles.TileAuraDisperser;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.net.IPacket;

public class FXHPacket implements IPacket
{
    BlockPos pos;
    int sub;
    
    public FXHPacket(final BlockPos pos, final int sub) {
        this.pos = pos;
        this.sub = sub;
    }
    
    public FXHPacket() {
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74772_a("p", this.pos.func_177986_g());
        nbt.func_74768_a("s", this.sub);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.pos = BlockPos.func_177969_a(nbt.func_74763_f("p"));
        this.sub = nbt.func_74762_e("s");
    }
    
    public IPacket executeOnClient(final PacketContext net) {
        final EntityPlayer ep = HammerCore.renderProxy.getClientPlayer();
        switch (this.sub) {
            case 0: {
                final TileAuraDisperser tad = (TileAuraDisperser)Cast.cast((Object)ep.field_70170_p.func_175625_s(this.pos), (Class)TileAuraDisperser.class);
                if (tad != null) {
                    TAReconstructed.proxy.getFX().spawnAuraDisperserFX(tad);
                    break;
                }
                break;
            }
        }
        return null;
    }
    
    static {
        IPacket.handle((Class)FXHPacket.class, (Supplier)FXHPacket::new);
    }
}
