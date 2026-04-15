// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal.thunder;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import com.zeitheron.hammercore.client.particle.def.thunder.ThunderHelper;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.net.IPacket;

public class PacketCreateThunder implements IPacket
{
    public Vec3d start;
    public Vec3d end;
    public Thunder base;
    public Thunder.Layer core;
    public Thunder.Layer aura;
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("b", (NBTBase)this.base.serializeNBT());
        nbt.func_74782_a("c", (NBTBase)this.core.serializeNBT());
        nbt.func_74782_a("a", (NBTBase)this.aura.serializeNBT());
        Helper.setVec3d(nbt, "s", this.start);
        Helper.setVec3d(nbt, "e", this.end);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.aura = Thunder.Layer.deserializeNBT(nbt.func_74775_l("a"));
        this.base = Thunder.deserializeNBT(nbt.func_74775_l("b"));
        this.core = Thunder.Layer.deserializeNBT(nbt.func_74775_l("c"));
        this.start = Helper.getVec3d(nbt, "s");
        this.end = Helper.getVec3d(nbt, "e");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        ThunderHelper.thunder((World)Minecraft.func_71410_x().field_71441_e, this.start, this.end, this.base, this.core, this.aura, Thunder.Fractal.DEFAULT_FRACTAL);
    }
    
    static {
        IPacket.handle(PacketCreateThunder.class, PacketCreateThunder::new);
    }
}
