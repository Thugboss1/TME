// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net;

import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.utils.NPEUtils;
import java.util.function.Supplier;
import com.zeitheron.hammercore.lib.zlib.utils.Threading;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.nbt.NBTTagCompound;

public interface IPacket
{
    default void readFromNBT(final NBTTagCompound nbt) {
    }
    
    default void writeToNBT(final NBTTagCompound nbt) {
    }
    
    @SideOnly(Side.CLIENT)
    default IPacket executeOnClient(final PacketContext net) {
        return this.execute(Side.CLIENT, net);
    }
    
    @SideOnly(Side.CLIENT)
    default void executeOnClient2(final PacketContext net) {
        net.withReply(this.executeOnClient(net));
    }
    
    default IPacket executeOnServer(final PacketContext net) {
        return this.execute(Side.SERVER, net);
    }
    
    default void executeOnServer2(final PacketContext net) {
        net.withReply(this.executeOnServer(net));
    }
    
    default IPacket execute(final Side side, final PacketContext net) {
        return null;
    }
    
    default boolean executeOnMainThread() {
        return Threading.isMainThreaded(this.getClass());
    }
    
    default <T extends IPacket> void handle(final Class<T> t, final Supplier<T> nev) {
        HCNet.INSTANCE.handle(t, nev);
    }
    
    public static final class Helper
    {
        private Helper() {
            NPEUtils.noInstancesError();
        }
        
        public static Vec3d getVec3d(final NBTTagCompound nbt, final String key) {
            return new Vec3d((double)nbt.func_74760_g(key + "X"), (double)nbt.func_74760_g(key + "Y"), (double)nbt.func_74760_g(key + "Z"));
        }
        
        public static NBTTagCompound setVec3d(final NBTTagCompound nbt, final String key, final Vec3d vec) {
            nbt.func_74776_a(key + "X", (float)vec.field_72450_a);
            nbt.func_74776_a(key + "Y", (float)vec.field_72448_b);
            nbt.func_74776_a(key + "Z", (float)vec.field_72449_c);
            return nbt;
        }
    }
}
