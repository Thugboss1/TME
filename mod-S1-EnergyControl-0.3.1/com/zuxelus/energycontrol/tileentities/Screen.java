// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;

public class Screen
{
    public int minX;
    public int minY;
    public int minZ;
    public int maxX;
    public int maxY;
    public int maxZ;
    private BlockPos corePos;
    private boolean powered;
    
    public Screen(final TileEntityInfoPanel panel) {
        final BlockPos pos = panel.func_174877_v();
        final int func_177958_n = pos.func_177958_n();
        this.minX = func_177958_n;
        this.maxX = func_177958_n;
        final int func_177956_o = pos.func_177956_o();
        this.minY = func_177956_o;
        this.maxY = func_177956_o;
        final int func_177952_p = pos.func_177952_p();
        this.minZ = func_177952_p;
        this.maxZ = func_177952_p;
        this.corePos = pos;
        this.powered = panel.getPowered();
    }
    
    public Screen(final TileEntityInfoPanel panel, final NBTTagCompound tag) {
        this.minX = tag.func_74762_e("minX");
        this.minY = tag.func_74762_e("minY");
        this.minZ = tag.func_74762_e("minZ");
        this.maxX = tag.func_74762_e("maxX");
        this.maxY = tag.func_74762_e("maxY");
        this.maxZ = tag.func_74762_e("maxZ");
        this.corePos = panel.func_174877_v();
        this.powered = panel.getPowered();
    }
    
    public TileEntityInfoPanel getCore(final IBlockAccess world) {
        final TileEntity te = world.func_175625_s(this.corePos);
        if (!(te instanceof TileEntityInfoPanel)) {
            return null;
        }
        return (TileEntityInfoPanel)te;
    }
    
    public boolean isBlockNearby(final TileEntity tileEntity) {
        final BlockPos pos = tileEntity.func_174877_v();
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        return (x == this.minX - 1 && y >= this.minY && y <= this.maxY && z >= this.minZ && z <= this.maxZ) || (x == this.maxX + 1 && y >= this.minY && y <= this.maxY && z >= this.minZ && z <= this.maxZ) || (x >= this.minX && x <= this.maxX && y == this.minY - 1 && z >= this.minZ && z <= this.maxZ) || (x >= this.minX && x <= this.maxX && y == this.maxY + 1 && z >= this.minZ && z <= this.maxZ) || (x >= this.minX && x <= this.maxX && y >= this.minY && y <= this.maxY && z == this.minZ - 1) || (x >= this.minX && x <= this.maxX && y >= this.minY && y <= this.maxY && z == this.maxZ + 1);
    }
    
    public boolean isBlockPartOf(final TileEntity tileEntity) {
        final BlockPos pos = tileEntity.func_174877_v();
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        return x >= this.minX && x <= this.maxX && y >= this.minY && y <= this.maxY && z >= this.minZ && z <= this.maxZ;
    }
    
    public void init(final boolean force, final World world) {
        for (int x = this.minX; x <= this.maxX; ++x) {
            for (int y = this.minY; y <= this.maxY; ++y) {
                for (int z = this.minZ; z <= this.maxZ; ++z) {
                    final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
                    if (te != null) {
                        if (te instanceof IScreenPart) {
                            ((IScreenPart)te).setScreen(this);
                            if (this.powered || force) {
                                ((IScreenPart)te).updateTileEntity();
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void destroy(final boolean force, final World world) {
        for (int x = this.minX; x <= this.maxX; ++x) {
            for (int y = this.minY; y <= this.maxY; ++y) {
                for (int z = this.minZ; z <= this.maxZ; ++z) {
                    final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
                    if (te instanceof IScreenPart) {
                        final IScreenPart part = (IScreenPart)te;
                        final Screen targetScreen = part.getScreen();
                        if (targetScreen != null && targetScreen.equals(this)) {
                            part.setScreen(null);
                            part.updateData();
                        }
                        if (this.powered || force) {
                            part.updateTileEntity();
                        }
                    }
                }
            }
        }
    }
    
    private void markUpdate(final World world) {
        for (int x = this.minX; x <= this.maxX; ++x) {
            for (int y = this.minY; y <= this.maxY; ++y) {
                for (int z = this.minZ; z <= this.maxZ; ++z) {
                    final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
                    if (te instanceof IScreenPart) {
                        ((IScreenPart)te).updateTileEntity();
                    }
                }
            }
        }
    }
    
    public NBTTagCompound toTag() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("minX", this.minX);
        tag.func_74768_a("minY", this.minY);
        tag.func_74768_a("minZ", this.minZ);
        tag.func_74768_a("maxX", this.maxX);
        tag.func_74768_a("maxY", this.maxY);
        tag.func_74768_a("maxZ", this.maxZ);
        return tag;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + this.corePos.func_177958_n();
        result = 31 * result + this.corePos.func_177956_o();
        result = 31 * result + this.corePos.func_177952_p();
        result = 31 * result + this.maxX;
        result = 31 * result + this.maxY;
        result = 31 * result + this.maxZ;
        result = 31 * result + this.minX;
        result = 31 * result + this.minY;
        result = 31 * result + this.minZ;
        return result;
    }
    
    public boolean isCore(final int x, final int y, final int z) {
        return x == this.corePos.func_177958_n() && y == this.corePos.func_177956_o() && z == this.corePos.func_177952_p();
    }
    
    public int getDx() {
        return this.maxX - this.minX;
    }
    
    public int getDy() {
        return this.maxY - this.minY;
    }
    
    public int getDz() {
        return this.maxZ - this.minZ;
    }
    
    public boolean isOneBlock() {
        return this.minX == this.maxX && this.minY == this.maxY && this.minZ == this.maxZ;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final Screen other = (Screen)obj;
        return this.corePos.func_177958_n() == other.corePos.func_177958_n() && this.corePos.func_177956_o() == other.corePos.func_177956_o() && this.corePos.func_177952_p() == other.corePos.func_177952_p() && this.maxX == other.maxX && this.maxY == other.maxY && this.maxZ == other.maxZ && this.minX == other.minX && this.minY == other.minY && this.minZ == other.minZ;
    }
}
