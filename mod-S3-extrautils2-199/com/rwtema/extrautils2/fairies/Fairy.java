// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fairies;

import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.OverridingMethodsMustInvokeSuper;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public abstract class Fairy implements INBTSerializable<NBTTagCompound>
{
    public static int currentID;
    public final int id;
    private final HashMap<String, INBTSerializable> nbtHandlers;
    public NBTSerializable.Vec pos;
    public NBTSerializable.Vec dest;
    public double speed;
    public boolean joinedWorld;
    public boolean dirty;
    public boolean dead;
    
    public Fairy() {
        this.id = Fairy.currentID++;
        this.nbtHandlers = new HashMap<String, INBTSerializable>();
        this.pos = this.registerNBT("pos", new NBTSerializable.Vec());
        this.dest = this.registerNBT("dest", new NBTSerializable.Vec());
        this.dirty = true;
        this.dead = false;
    }
    
    public void moveToDest(final Vec3d vec, final double speed) {
        this.speed = speed;
        this.dest.set(vec);
        this.dirty = true;
    }
    
    public void moveTick() {
        if (this.speed == 0.0) {
            return;
        }
        final double dx = this.dest.x - this.pos.x;
        final double dy = this.dest.y - this.pos.y;
        final double dz = this.dest.z - this.pos.z;
        final double d = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (d < this.speed) {
            this.pos.x = this.dest.x;
            this.pos.y = this.dest.y;
            this.pos.z = this.dest.z;
            this.speed = 0.0;
        }
        else {
            final NBTSerializable.Vec pos = this.pos;
            pos.x += dx / d * this.speed;
            final NBTSerializable.Vec pos2 = this.pos;
            pos2.y += dy / d * this.speed;
            final NBTSerializable.Vec pos3 = this.pos;
            pos3.z += dz / d * this.speed;
        }
    }
    
    public boolean atDestination() {
        return this.pos.x == this.dest.x && this.pos.y == this.dest.y && this.pos.z == this.dest.z;
    }
    
    @OverridingMethodsMustInvokeSuper
    public void addToPacket(final XUPacketBuffer buffer) {
        this.pos.writeToPacket(buffer);
        this.dest.writeToPacket(buffer);
        buffer.writeDouble(this.speed);
    }
    
    @OverridingMethodsMustInvokeSuper
    public void getFromPacket(final XUPacketBuffer buffer) {
        this.pos.readFromPacket(buffer);
        this.dest.readFromPacket(buffer);
        this.speed = buffer.readDouble();
    }
    
    protected <T extends INBTSerializable> T registerNBT(final String key, final T t) {
        this.nbtHandlers.put(key, t);
        return t;
    }
    
    @OverridingMethodsMustInvokeSuper
    public void writeToNBT(final NBTTagCompound nbt) {
        for (final Map.Entry<String, INBTSerializable> entry : this.nbtHandlers.entrySet()) {
            final String key = entry.getKey();
            final NBTBase value = entry.getValue().serializeNBT();
            nbt.func_74782_a(key, value);
        }
        nbt.func_74780_a("speed", this.speed);
    }
    
    @OverridingMethodsMustInvokeSuper
    public void readFromNBT(final NBTTagCompound compound) {
        for (final Map.Entry<String, INBTSerializable> entry : this.nbtHandlers.entrySet()) {
            final NBTBase tag = compound.func_74781_a((String)entry.getKey());
            entry.getValue().deserializeNBT(tag);
        }
        this.speed = compound.func_74769_h("speed");
    }
    
    public void joinWorld(final World world, final Vec3d position) {
        this.pos.set(position);
        this.dest.set(position);
        this.dirty = true;
        if (!this.joinedWorld) {
            Fairies.register(world, this);
        }
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        this.writeToNBT(nbt);
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.readFromNBT(nbt);
    }
}
