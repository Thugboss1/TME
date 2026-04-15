// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile.tiledata;

import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityController;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;

public class ControllerData extends TileDataShim
{
    private BlockPos controllerCoord;
    
    public void readFromNBT(final NBTTagCompound tag) {
        this.controllerCoord = null;
        if (tag.func_150297_b("Controller", 10)) {
            final NBTTagCompound ctag = tag.func_74775_l("Controller");
            this.controllerCoord = new BlockPos(ctag.func_74762_e("x"), ctag.func_74762_e("y"), ctag.func_74762_e("z"));
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        if (this.controllerCoord != null) {
            final NBTTagCompound ctag = new NBTTagCompound();
            ctag.func_74768_a("x", this.controllerCoord.func_177958_n());
            ctag.func_74768_a("y", this.controllerCoord.func_177956_o());
            ctag.func_74768_a("z", this.controllerCoord.func_177952_p());
            tag.func_74782_a("Controller", (NBTBase)ctag);
        }
        return tag;
    }
    
    public BlockPos getCoord() {
        return this.controllerCoord;
    }
    
    public TileEntityController getController(final TileEntity host) {
        if (this.controllerCoord == null) {
            return null;
        }
        final TileEntity te = host.func_145831_w().func_175625_s(this.controllerCoord);
        if (!(te instanceof TileEntityController)) {
            this.controllerCoord = null;
            host.func_70296_d();
            return null;
        }
        return (TileEntityController)te;
    }
    
    public boolean bindCoord(final BlockPos pos) {
        if (this.controllerCoord == null || !this.controllerCoord.equals((Object)pos)) {
            this.controllerCoord = pos;
            return true;
        }
        return false;
    }
}
