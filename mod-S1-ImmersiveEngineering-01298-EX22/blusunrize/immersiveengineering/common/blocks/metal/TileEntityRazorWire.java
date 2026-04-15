// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityRazorWire extends TileEntityImmersiveConnectable implements IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IAdvancedCollisionBounds, IOBJModelCallback<IBlockState>
{
    public EnumFacing facing;
    
    public TileEntityRazorWire() {
        this.facing = EnumFacing.NORTH;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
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
        return 2;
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
    public void onEntityCollision(final World world, final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            entity.field_70159_w *= 0.2;
            entity.field_70179_y *= 0.2;
            applyDamage((EntityLivingBase)entity);
        }
    }
    
    public static void applyDamage(final EntityLivingBase entity) {
        final int protection = (!entity.func_184582_a(EntityEquipmentSlot.FEET).func_190926_b() + !entity.func_184582_a(EntityEquipmentSlot.LEGS).func_190926_b()) ? 1 : 0;
        final float dmg = (protection == 2) ? 0.5f : ((protection == 1) ? 1.0f : 1.5f);
        entity.func_70097_a(IEDamageSources.razorWire, dmg);
    }
    
    @Override
    public float[] getBlockBounds() {
        return null;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        final boolean wallL = this.renderWall(true);
        final boolean wallR = this.renderWall(false);
        if ((!this.isOnGround() && !this.isStacked()) || (!wallL && !wallR)) {
            return Collections.singletonList((AxisAlignedBB)null);
        }
        final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>((wallL && wallR) ? 2 : 1);
        if (wallL) {
            list.add(new AxisAlignedBB((this.facing == EnumFacing.SOUTH) ? 0.8125 : 0.0, 0.0, (this.facing == EnumFacing.WEST) ? 0.8125 : 0.0, (this.facing == EnumFacing.NORTH) ? 0.1875 : 1.0, 1.0, (this.facing == EnumFacing.EAST) ? 0.1875 : 1.0).func_186670_a(this.func_174877_v()));
        }
        if (wallR) {
            list.add(new AxisAlignedBB((this.facing == EnumFacing.NORTH) ? 0.8125 : 0.0, 0.0, (this.facing == EnumFacing.EAST) ? 0.8125 : 0.0, (this.facing == EnumFacing.SOUTH) ? 0.1875 : 1.0, 1.0, (this.facing == EnumFacing.WEST) ? 0.1875 : 1.0).func_186670_a(this.func_174877_v()));
        }
        return list;
    }
    
    private boolean renderWall(final boolean left) {
        final EnumFacing dir = left ? this.facing.func_176746_e() : this.facing.func_176735_f();
        final BlockPos neighbourPos = this.func_174877_v().func_177967_a(dir, -1);
        if (!this.field_145850_b.func_175667_e(neighbourPos)) {
            return true;
        }
        if (this.field_145850_b.func_175625_s(neighbourPos) instanceof TileEntityRazorWire) {
            return false;
        }
        final IBlockState neighbour = this.field_145850_b.func_180495_p(neighbourPos);
        return !neighbour.isSideSolid((IBlockAccess)this.field_145850_b, neighbourPos, dir);
    }
    
    private boolean isOnGround() {
        final BlockPos down = this.func_174877_v().func_177977_b();
        return this.field_145850_b.func_180495_p(down).isSideSolid((IBlockAccess)this.field_145850_b, down, EnumFacing.UP);
    }
    
    private boolean isStacked() {
        final BlockPos down = this.func_174877_v().func_177977_b();
        final TileEntity te = this.field_145850_b.func_175625_s(down);
        return te instanceof TileEntityRazorWire && ((TileEntityRazorWire)te).isOnGround();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldRenderGroup(final IBlockState object, final String group) {
        if (group == null) {
            return false;
        }
        final boolean stack = this.isStacked();
        if (!stack && !this.isOnGround()) {
            return !group.startsWith("wood");
        }
        if (group.startsWith("wood") && group.endsWith("inverted") != stack) {
            return false;
        }
        if (group.startsWith("wood_left")) {
            return this.renderWall(true);
        }
        if ("wire_left".equals(group) || "barbs_left".equals(group)) {
            return !this.renderWall(true);
        }
        if (group.startsWith("wood_right")) {
            return this.renderWall(false);
        }
        return (!"wire_right".equals(group) && !"barbs_right".equals(group)) || !this.renderWall(false);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getCacheKey(final IBlockState object) {
        final boolean stack = this.isStacked();
        if (!stack && !this.isOnGround()) {
            return "default";
        }
        return (this.renderWall(true) ? "L" : " ") + (this.renderWall(false) ? "R" : " ") + (stack ? "_stack" : "");
    }
    
    @Override
    protected boolean canTakeLV() {
        return true;
    }
    
    @Override
    public boolean isEnergyOutput() {
        return true;
    }
    
    @Override
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        if (amount > 0) {
            if (!simulate) {
                final int maxReach = amount / 8;
                int widthP = 0;
                boolean connectP = true;
                int widthN = 0;
                boolean connectN = true;
                EnumFacing dir = this.facing.func_176746_e();
                if (dir.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) {
                    dir = dir.func_176734_d();
                }
                for (int i = 1; i <= maxReach; ++i) {
                    final BlockPos posP = this.func_174877_v().func_177967_a(dir, i);
                    if (connectP && this.field_145850_b.func_175667_e(posP) && this.field_145850_b.func_175625_s(posP) instanceof TileEntityRazorWire) {
                        ++widthP;
                    }
                    else {
                        connectP = false;
                    }
                    final BlockPos posN = this.func_174877_v().func_177967_a(dir, -i);
                    if (connectN && this.field_145850_b.func_175667_e(posN) && this.field_145850_b.func_175625_s(posN) instanceof TileEntityRazorWire) {
                        ++widthN;
                    }
                    else {
                        connectN = false;
                    }
                }
                final AxisAlignedBB aabb = new AxisAlignedBB(this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? (-widthN) : 0, 0, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? (-widthN) : 0), this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? (1 + widthP) : 1, 1, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? (1 + widthP) : 1));
                final List<EntityLivingBase> entities = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, aabb);
                for (final EntityLivingBase ent : entities) {
                    ent.func_70097_a(IEDamageSources.razorShock, 2.0f);
                }
            }
            return 64;
        }
        return 0;
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final int xDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177958_n() - this.func_174877_v().func_177958_n()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177958_n() - this.func_174877_v().func_177958_n()) : 0));
        final int yDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177956_o() - this.func_174877_v().func_177956_o()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177956_o() - this.func_174877_v().func_177956_o()) : 0));
        final int zDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177952_p() - this.func_174877_v().func_177952_p()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177952_p() - this.func_174877_v().func_177952_p()) : 0));
        final boolean wallL = this.renderWall(true);
        final boolean wallR = this.renderWall(false);
        if (this.isOnGround() && (wallL || wallR)) {
            final boolean wallN = (this.facing == EnumFacing.NORTH || this.facing == EnumFacing.EAST) ? wallL : wallR;
            return new Vec3d((this.facing.func_82601_c() != 0) ? 0.5 : ((xDif < 0 && wallN) ? 0.125 : 0.875), 0.9375, (this.facing.func_82599_e() != 0) ? 0.5 : ((zDif < 0 && wallN) ? 0.125 : 0.875));
        }
        if (yDif > 0) {
            return new Vec3d((this.facing.func_82601_c() != 0) ? 0.5 : ((xDif < 0) ? 0.40625 : 0.59375), 0.9375, (this.facing.func_82599_e() != 0) ? 0.5 : ((zDif < 0) ? 0.40625 : 0.59375));
        }
        final boolean right = this.facing.func_176746_e().func_176743_c().func_179524_a() == Math.copySign(1.0f, (this.facing.func_82601_c() != 0) ? ((float)zDif) : ((float)xDif));
        final int faceX = this.facing.func_82601_c();
        final int faceZ = this.facing.func_82599_e();
        return new Vec3d((faceX != 0) ? (0.5 + (right ? 0.0 : (faceX * 0.1875))) : ((double)((xDif >= 0) ? 1 : 0)), 0.046875, (faceZ != 0) ? (0.5 + (right ? 0.0 : (faceZ * 0.1875))) : ((double)((zDif >= 0) ? 1 : 0)));
    }
    
    @Override
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return true;
    }
}
