// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.RotationUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityTurntable extends TileEntityIEBase implements IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.INeighbourChangeTile, IEBlockInterfaces.IHammerInteraction
{
    private EnumFacing facing;
    private boolean redstone;
    public boolean invert;
    
    public TileEntityTurntable() {
        this.facing = EnumFacing.UP;
        this.redstone = false;
        this.invert = false;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.redstone = nbt.func_74767_n("redstone");
        this.invert = nbt.func_74767_n("invert");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("redstone", this.redstone);
        nbt.func_74757_a("invert", this.invert);
    }
    
    @Override
    public void onNeighborBlockChange(final BlockPos otherPos) {
        final boolean r = this.field_145850_b.func_175640_z(this.field_174879_c);
        if (r != this.redstone) {
            this.redstone = r;
            if (this.redstone) {
                final BlockPos target = this.field_174879_c.func_177972_a(this.facing);
                RotationUtil.rotateBlock(this.field_145850_b, target, this.invert ? this.facing : this.facing.func_176734_d());
            }
        }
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
        return 1;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return placer.func_70093_af();
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return !entity.func_70093_af();
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            this.invert = !this.invert;
            this.func_70296_d();
            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 254, 0);
            return true;
        }
        return false;
    }
}
