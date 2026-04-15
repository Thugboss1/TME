// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import com.google.common.collect.Lists;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityLantern extends TileEntityIEBase implements IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHasObjProperty, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.ILightValue
{
    public EnumFacing facing;
    static ArrayList[] displayList;
    
    public TileEntityLantern() {
        this.facing = EnumFacing.NORTH;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
    }
    
    @Override
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    @Override
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public int getFacingLimitation() {
        return 0;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    @Override
    public float[] getBlockBounds() {
        return new float[] { (this.facing == EnumFacing.EAST) ? 0.0f : 0.25f, (this.facing == EnumFacing.UP) ? 0.0f : ((this.facing == EnumFacing.DOWN) ? 0.125f : 0.0625f), (this.facing == EnumFacing.SOUTH) ? 0.0f : 0.25f, (this.facing == EnumFacing.WEST) ? 1.0f : 0.75f, (this.facing == EnumFacing.DOWN) ? 1.0f : 0.875f, (this.facing == EnumFacing.NORTH) ? 1.0f : 0.75f };
    }
    
    @Override
    public ArrayList<String> compileDisplayList() {
        if (this.facing == EnumFacing.UP) {
            return TileEntityLantern.displayList[1];
        }
        if (this.facing == EnumFacing.DOWN) {
            return TileEntityLantern.displayList[0];
        }
        return TileEntityLantern.displayList[3];
    }
    
    @Override
    public int getLightValue() {
        return 14;
    }
    
    static {
        TileEntityLantern.displayList = new ArrayList[] { Lists.newArrayList((Object[])new String[] { "base", "attach_t" }), Lists.newArrayList((Object[])new String[] { "base", "attach_b" }), Lists.newArrayList((Object[])new String[] { "base", "attach_n" }), Lists.newArrayList((Object[])new String[] { "base", "attach_s" }), Lists.newArrayList((Object[])new String[] { "base", "attach_w" }), Lists.newArrayList((Object[])new String[] { "base", "attach_e" }) };
    }
}
