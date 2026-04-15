// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.util.ITickable;

public class TileEntityRedstoneBreaker extends TileEntityBreakerSwitch implements ITickable
{
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_175687_A(this.func_174877_v()) > 0 == this.active) {
            this.active = !this.active;
            ImmersiveNetHandler.INSTANCE.resetCachedIndirectConnections(this.field_145850_b, this.field_174879_c);
        }
    }
    
    @Override
    protected boolean canTakeHV() {
        return true;
    }
    
    @Override
    public boolean allowEnergyToPass(final ImmersiveNetHandler.Connection con) {
        return this.active ^ this.inverted;
    }
    
    @Override
    public float[] getBlockBounds() {
        Vec3d start = new Vec3d(0.0, 0.125, 0.0);
        Vec3d end = new Vec3d(1.0, 0.875, 1.0);
        final Matrix4 mat = new Matrix4(this.facing);
        mat.translate(0.5, 0.5, 0.0).rotate(1.5707963267948966 * this.rotation, 0.0, 0.0, 1.0).translate(-0.5, -0.5, 0.0);
        start = mat.apply(start);
        end = mat.apply(end);
        return new float[] { (float)start.field_72450_a, (float)start.field_72448_b, (float)start.field_72449_c, (float)end.field_72450_a, (float)end.field_72448_b, (float)end.field_72449_c };
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final Matrix4 mat = new Matrix4(this.facing);
        mat.translate(0.5, 0.5, 0.0).rotate(1.5707963267948966 * this.rotation, 0.0, 0.0, 1.0).translate(-0.5, -0.5, 0.0);
        if (this.endOfLeftConnection == null) {
            this.calculateLeftConn(mat);
        }
        final boolean isLeft = con.end.equals((Object)this.endOfLeftConnection) || con.start.equals((Object)this.endOfLeftConnection);
        final Vec3d ret = mat.apply(isLeft ? new Vec3d(0.125, 0.5, 1.0) : new Vec3d(0.875, 0.5, 1.0));
        return ret;
    }
    
    @Override
    public int getWeakRSOutput(final IBlockState state, final EnumFacing side) {
        return 0;
    }
    
    @Override
    public int getStrongRSOutput(final IBlockState state, final EnumFacing side) {
        return 0;
    }
    
    @Override
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    @Override
    public boolean canConnectRedstone(final IBlockState state, final EnumFacing side) {
        return false;
    }
}
