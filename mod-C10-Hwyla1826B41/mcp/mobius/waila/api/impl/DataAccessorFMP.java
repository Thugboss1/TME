// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.impl;

import mcp.mobius.waila.utils.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import mcp.mobius.waila.api.IWailaFMPAccessor;

public class DataAccessorFMP implements IWailaFMPAccessor
{
    public static DataAccessorFMP instance;
    String id;
    World world;
    EntityPlayer player;
    RayTraceResult mop;
    Vec3d renderingvec;
    TileEntity entity;
    NBTTagCompound partialNBT;
    NBTTagCompound remoteNBT;
    long timeLastUpdate;
    double partialFrame;
    
    public DataAccessorFMP() {
        this.renderingvec = null;
        this.partialNBT = null;
        this.remoteNBT = null;
        this.timeLastUpdate = System.currentTimeMillis();
    }
    
    public void set(final World _world, final EntityPlayer _player, final RayTraceResult _mop, final NBTTagCompound _partialNBT, final String id) {
        this.set(_world, _player, _mop, _partialNBT, id, null, 0.0);
    }
    
    public void set(final World _world, final EntityPlayer _player, final RayTraceResult _mop, final NBTTagCompound _partialNBT, final String id, final Vec3d renderVec, final double partialTicks) {
        this.world = _world;
        this.player = _player;
        this.mop = _mop;
        this.entity = this.world.func_175625_s(_mop.func_178782_a());
        this.partialNBT = _partialNBT;
        this.id = id;
        this.renderingvec = renderVec;
        this.partialFrame = partialTicks;
    }
    
    @Override
    public World getWorld() {
        return this.world;
    }
    
    @Override
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public TileEntity getTileEntity() {
        return this.entity;
    }
    
    @Override
    public RayTraceResult getPosition() {
        return this.mop;
    }
    
    @Override
    public NBTTagCompound getNBTData() {
        return this.partialNBT;
    }
    
    @Override
    public NBTTagCompound getFullNBTData() {
        if (this.entity == null) {
            return null;
        }
        if (this.isTagCorrect(this.remoteNBT)) {
            return this.remoteNBT;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        this.entity.func_189515_b(tag);
        return tag;
    }
    
    @Override
    public int getNBTInteger(final NBTTagCompound tag, final String keyname) {
        return NBTUtil.getNBTInteger(tag, keyname);
    }
    
    @Override
    public double getPartialFrame() {
        return this.partialFrame;
    }
    
    @Override
    public Vec3d getRenderingPosition() {
        return this.renderingvec;
    }
    
    @Override
    public String getID() {
        return this.id;
    }
    
    private boolean isTagCorrect(final NBTTagCompound tag) {
        if (tag == null) {
            this.timeLastUpdate = System.currentTimeMillis() - 250L;
            return false;
        }
        final int x = tag.func_74762_e("x");
        final int y = tag.func_74762_e("y");
        final int z = tag.func_74762_e("z");
        if (x == this.mop.func_178782_a().func_177958_n() && y == this.mop.func_178782_a().func_177956_o() && z == this.mop.func_178782_a().func_177952_p()) {
            return true;
        }
        this.timeLastUpdate = System.currentTimeMillis() - 250L;
        return false;
    }
    
    static {
        DataAccessorFMP.instance = new DataAccessorFMP();
    }
}
