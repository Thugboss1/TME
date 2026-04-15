// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.net;

import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import com.zeitheron.hammercore.net.internal.thunder.Thunder;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketFXLine implements IPacket
{
    public Vec3d start;
    public Vec3d end;
    public int particles;
    public int color;
    
    public PacketFXLine() {
    }
    
    public PacketFXLine(final Vec3d start, final Vec3d end, final int details, final int color) {
        this.start = start;
        this.end = end;
        this.particles = details;
        this.color = color;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        IPacket.Helper.setVec3d(nbt, "s", this.start);
        IPacket.Helper.setVec3d(nbt, "e", this.end);
        nbt.func_74768_a("p", this.particles);
        nbt.func_74768_a("c", this.color);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.start = IPacket.Helper.getVec3d(nbt, "s");
        this.end = IPacket.Helper.getVec3d(nbt, "e");
        this.particles = nbt.func_74762_e("p");
        this.color = nbt.func_74762_e("c");
    }
    
    @SideOnly(Side.CLIENT)
    public IPacket executeOnClient(final PacketContext net) {
        HammerCore.particleProxy.spawnSimpleThunder((World)Minecraft.func_71410_x().field_71441_e, this.start, this.end, ThreadLocalRandom.current().nextLong(), this.particles, 1.0f, new Thunder.Layer(771, this.color, true), new Thunder.Layer(771, this.color, true));
        return null;
    }
    
    static {
        IPacket.handle((Class)PacketFXLine.class, (Supplier)PacketFXLine::new);
    }
}
