// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.tile.TileBase;

public class TileProgressScreenPart extends TileBase implements IProgressScreen
{
    private byte offX;
    private byte offY;
    private byte offZ;
    private TileProgressScreenCore parent;
    
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        nbt.func_74774_a("OffsetX", this.offX);
        nbt.func_74774_a("OffsetY", this.offY);
        nbt.func_74774_a("OffsetZ", this.offZ);
    }
    
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        this.offX = nbt.func_74771_c("OffsetX");
        this.offY = nbt.func_74771_c("OffsetY");
        this.offZ = nbt.func_74771_c("OffsetZ");
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        final TileProgressScreenCore screen = this.getScreen();
        return (screen != null && screen.hasCapability(capability, facing)) || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        final TileProgressScreenCore screen = this.getScreen();
        final T object = (screen != null) ? screen.getCapability(capability, facing) : null;
        return (T)((object != null) ? object : super.getCapability((Capability)capability, facing));
    }
    
    public void func_70296_d() {
        this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
        this.parent = this.getScreen();
        if (this.parent != null) {
            this.parent.func_70296_d();
        }
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.parent = null;
    }
    
    protected boolean notifyBlock() {
        return !this.field_145850_b.field_72995_K;
    }
    
    public int getOffsetX() {
        return this.offX;
    }
    
    public int getOffsetY() {
        return this.offY;
    }
    
    public int getOffsetZ() {
        return this.offZ;
    }
    
    @Nullable
    public TileProgressScreenCore getScreen() {
        if (this.parent == null || this.parent.func_145837_r()) {
            this.parent = null;
            final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177982_a(-this.offX, -this.offY, -this.offZ));
            if (tileEntity instanceof TileProgressScreenCore) {
                this.parent = (TileProgressScreenCore)tileEntity;
            }
        }
        return this.parent;
    }
    
    public void setOffset(final int x, final int y, final int z) {
        this.offX = (byte)x;
        this.offY = (byte)y;
        this.offZ = (byte)z;
        this.parent = null;
        this.func_70296_d();
    }
}
