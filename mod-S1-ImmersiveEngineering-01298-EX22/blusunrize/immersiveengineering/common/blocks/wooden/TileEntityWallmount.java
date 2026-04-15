// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityWallmount extends TileEntityIEBase implements IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IAdvancedDirectionalTile, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IAttachedIntegerProperies
{
    public EnumFacing facing;
    public int orientation;
    
    public TileEntityWallmount() {
        this.facing = EnumFacing.NORTH;
        this.orientation = 0;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.orientation = nbt.func_74762_e("orientation");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74768_a("orientation", this.orientation);
    }
    
    @Override
    public String[] getIntPropertyNames() {
        return new String[] { "orientation" };
    }
    
    @Override
    public PropertyInteger getIntProperty(final String name) {
        return IEProperties.INT_4;
    }
    
    @Override
    public int getIntPropertyValue(final String name) {
        return this.orientation;
    }
    
    @Override
    public void setValue(final String name, final int value) {
        this.orientation = value;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 2;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return !entity.func_70093_af();
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            if (this.orientation == 0) {
                this.orientation = 1;
            }
            else if (this.orientation == 1) {
                this.orientation = 0;
            }
            else if (this.orientation == 2) {
                this.orientation = 3;
            }
            else if (this.orientation == 3) {
                this.orientation = 2;
            }
            return true;
        }
        return false;
    }
    
    @Override
    public void onDirectionalPlacement(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer) {
        if (side == EnumFacing.UP) {
            this.orientation = 3;
        }
        else if (side == EnumFacing.DOWN) {
            this.orientation = 2;
        }
        else if (hitY < 0.5) {
            this.orientation = 1;
        }
    }
    
    @Override
    public float[] getBlockBounds() {
        final EnumFacing towards = (this.orientation > 1) ? this.facing.func_176734_d() : this.facing;
        final float minX = (towards == EnumFacing.WEST) ? 0.0f : 0.3125f;
        final float minY = (this.orientation == 0) ? 0.375f : ((this.orientation == 2) ? 0.3125f : 0.0f);
        final float minZ = (towards == EnumFacing.NORTH) ? 0.0f : 0.3125f;
        final float maxX = (towards == EnumFacing.EAST) ? 1.0f : 0.6875f;
        final float maxY = (this.orientation == 1) ? 0.625f : ((this.orientation == 3) ? 0.6875f : 1.0f);
        final float maxZ = (towards == EnumFacing.SOUTH) ? 1.0f : 0.6875f;
        return new float[] { minX, minY, minZ, maxX, maxY, maxZ };
    }
}
