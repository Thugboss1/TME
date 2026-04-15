// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.energy.IRotationAcceptor;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityWatermill extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IHasObjProperty
{
    public EnumFacing facing;
    public int[] offset;
    public float rotation;
    private Vec3d rotationVec;
    public boolean canTurn;
    public boolean multiblock;
    public float prevRotation;
    private boolean formed;
    public double perTick;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    static ArrayList<String> emptyDisplayList;
    
    public TileEntityWatermill() {
        this.facing = EnumFacing.NORTH;
        this.offset = new int[] { 0, 0 };
        this.rotation = 0.0f;
        this.rotationVec = null;
        this.canTurn = false;
        this.multiblock = false;
        this.prevRotation = 0.0f;
        this.formed = true;
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.offset[0] != 0 || this.offset[1] != 0 || this.field_145850_b == null) {
            return;
        }
        if (this.isBlocked()) {
            this.canTurn = false;
            return;
        }
        this.canTurn = (this.multiblock || this.getRotationVec().func_72433_c() != 0.0);
        if (this.field_145850_b.func_82737_E() % 64L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x3F)) {
            this.rotationVec = null;
        }
        this.prevRotation = this.rotation;
        final TileEntity acc = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(this.facing.func_176734_d()));
        if (!this.multiblock && acc instanceof IRotationAcceptor) {
            double power = this.getPower();
            int l = 1;
            for (TileEntity tileEntity = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177967_a(this.facing, l)); l < 3 && this.canUse(tileEntity); ++l, tileEntity = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177967_a(this.facing, l))) {
                power += ((TileEntityWatermill)tileEntity).getPower();
            }
            this.perTick = 6.944444612599909E-4 * power / l;
            this.canTurn = (this.perTick != 0.0);
            this.rotation += (float)this.perTick;
            this.rotation %= 1.0f;
            for (int l2 = 1; l2 < l; ++l2) {
                final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.func_174877_v().func_177967_a(this.facing, l2));
                if (tileEntity instanceof TileEntityWatermill) {
                    ((TileEntityWatermill)tileEntity).rotation = this.rotation;
                    ((TileEntityWatermill)tileEntity).canTurn = this.canTurn;
                    ((TileEntityWatermill)tileEntity).perTick = this.perTick;
                    ((TileEntityWatermill)tileEntity).multiblock = true;
                }
            }
            if (!this.field_145850_b.field_72995_K) {
                final IRotationAcceptor dynamo = (IRotationAcceptor)acc;
                dynamo.inputRotation(Math.abs(power * 0.75), this.facing.func_176734_d());
            }
        }
        else if (!this.multiblock) {
            this.perTick = 6.944444612599909E-4 * this.getPower();
            this.canTurn = (this.perTick != 0.0);
            this.rotation += (float)this.perTick;
            this.rotation %= 1.0f;
        }
        if (this.multiblock) {
            this.multiblock = false;
        }
    }
    
    private boolean canUse(@Nullable final TileEntity tileEntity) {
        return tileEntity instanceof TileEntityWatermill && ((TileEntityWatermill)tileEntity).offset[0] == 0 && ((TileEntityWatermill)tileEntity).offset[1] == 0 && (((TileEntityWatermill)tileEntity).facing == this.facing || ((TileEntityWatermill)tileEntity).facing == this.facing.func_176734_d()) && !((TileEntityWatermill)tileEntity).isBlocked() && !((TileEntityWatermill)tileEntity).multiblock;
    }
    
    public boolean isBlocked() {
        if (this.field_145850_b == null) {
            return true;
        }
        for (final EnumFacing fdY : new EnumFacing[] { EnumFacing.UP, EnumFacing.DOWN }) {
            for (final EnumFacing fdW : (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? new EnumFacing[] { EnumFacing.EAST, EnumFacing.WEST } : new EnumFacing[] { EnumFacing.SOUTH, EnumFacing.NORTH }) {
                final BlockPos pos = this.func_174877_v().func_177967_a(fdW, 2).func_177967_a(fdY, 2);
                final IBlockState state = this.field_145850_b.func_180495_p(pos);
                if (state == null) {
                    return false;
                }
                if (state.isSideSolid((IBlockAccess)this.field_145850_b, pos, fdW.func_176734_d())) {
                    return true;
                }
                if (state.isSideSolid((IBlockAccess)this.field_145850_b, pos, fdY.func_176734_d())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public double getPower() {
        return (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? (-this.getRotationVec().field_72450_a) : this.getRotationVec().field_72449_c;
    }
    
    public void resetRotationVec() {
        this.rotationVec = null;
    }
    
    public Vec3d getRotationVec() {
        if (this.rotationVec == null) {
            this.rotationVec = new Vec3d(0.0, 0.0, 0.0);
            final Vec3d dirHoz = this.getHorizontalVec();
            final Vec3d dirVer = this.getVerticalVec();
            this.rotationVec = Utils.addVectors(this.rotationVec, dirHoz);
            this.rotationVec = Utils.addVectors(this.rotationVec, dirVer);
        }
        return this.rotationVec;
    }
    
    Vec3d getHorizontalVec() {
        Vec3d dir = new Vec3d(0.0, 0.0, 0.0);
        final boolean faceZ = this.facing.ordinal() <= 3;
        dir = Utils.addVectors(dir, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((int)((-faceZ) ? 1 : 0), 3, (int)((-(!faceZ)) ? 1 : 0))));
        dir = Utils.addVectors(dir, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(0, 3, 0)));
        dir = Utils.addVectors(dir, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((int)(faceZ ? 1 : 0), 3, (int)(faceZ ? 0 : 1))));
        dir = Utils.addVectors(dir, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(-(faceZ ? 2 : 0), 2, -(faceZ ? 0 : 2))));
        dir = Utils.addVectors(dir, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(faceZ ? 2 : 0, 2, faceZ ? 0 : 2)));
        dir = dir.func_178788_d(Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(-(faceZ ? 2 : 0), -2, -(faceZ ? 0 : 2))));
        dir = dir.func_178788_d(Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(faceZ ? 2 : 0, -2, faceZ ? 0 : 2)));
        dir = dir.func_178788_d(Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((int)((-faceZ) ? 1 : 0), -3, (int)((-(!faceZ)) ? 1 : 0))));
        dir = dir.func_178788_d(Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(0, -3, 0)));
        dir = dir.func_178788_d(Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((int)(faceZ ? 1 : 0), -3, (int)(faceZ ? 0 : 1))));
        return dir;
    }
    
    Vec3d getVerticalVec() {
        Vec3d dir = new Vec3d(0.0, 0.0, 0.0);
        Vec3d dirNeg = new Vec3d(0.0, 0.0, 0.0);
        dirNeg = Utils.addVectors(dirNeg, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(-((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 2 : 0), 2, -((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 2))));
        dirNeg = Utils.addVectors(dirNeg, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(-((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0), 1, -((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 3))));
        dirNeg = Utils.addVectors(dirNeg, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(-((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0), 0, -((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 3))));
        dirNeg = Utils.addVectors(dirNeg, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(-((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0), -1, -((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 3))));
        dirNeg = Utils.addVectors(dirNeg, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a(-((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 2 : 0), -2, -((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 2))));
        Vec3d dirPos = new Vec3d(0.0, 0.0, 0.0);
        dirPos = Utils.addVectors(dirPos, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 2 : 0, 2, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 2)));
        dirPos = Utils.addVectors(dirPos, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0, 1, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 3)));
        dirPos = Utils.addVectors(dirPos, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0, 0, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 3)));
        dirPos = Utils.addVectors(dirPos, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0, -1, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 3)));
        dirPos = Utils.addVectors(dirPos, Utils.getFlowVector(this.field_145850_b, this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 2 : 0, -2, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 2)));
        if (this.facing.func_176740_k() == EnumFacing.Axis.Z) {
            dir = dir.func_72441_c(dirNeg.field_72448_b - dirPos.field_72448_b, 0.0, 0.0);
        }
        else {
            dir = dir.func_72441_c(0.0, 0.0, dirNeg.field_72448_b - dirPos.field_72448_b);
        }
        return dir;
    }
    
    public static boolean _Immovable() {
        return true;
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        this.rotationVec = new Vec3d((double)(id / 10000.0f), 0.0, (double)(arg / 10000.0f));
        return true;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.prevRotation = nbt.func_74760_g("prevRotation");
        this.offset = nbt.func_74759_k("offset");
        this.rotation = nbt.func_74760_g("rotation");
        if (this.offset == null || this.offset.length < 2) {
            this.offset = new int[] { 0, 0 };
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74776_a("prevRotation", this.prevRotation);
        nbt.func_74783_a("offset", this.offset);
        nbt.func_74776_a("rotation", this.rotation);
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            if (this.offset[0] == 0 && this.offset[1] == 0) {
                this.renderAABB = new AxisAlignedBB((double)(this.func_174877_v().func_177958_n() - ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 2 : 0)), (double)(this.func_174877_v().func_177956_o() - 2), (double)(this.func_174877_v().func_177952_p() - ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 2)), (double)(this.func_174877_v().func_177958_n() + ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0)), (double)(this.func_174877_v().func_177956_o() + 3), (double)(this.func_174877_v().func_177952_p() + ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 3)));
            }
            else {
                this.renderAABB = new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), (double)(this.func_174877_v().func_177956_o() + 1), (double)(this.func_174877_v().func_177952_p() + 1));
            }
        }
        return this.renderAABB;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 6;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return true;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    public boolean isDummy() {
        return this.offset[0] != 0 || this.offset[1] != 0;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        for (int hh = -2; hh <= 2; ++hh) {
            for (int ww = -2; ww <= 2; ++ww) {
                if ((hh > -2 && hh < 2) || (ww > -2 && ww < 2)) {
                    final BlockPos pos2 = pos.func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? ww : 0, hh, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : ww);
                    this.field_145850_b.func_175656_a(pos2, state);
                    final TileEntityWatermill dummy = (TileEntityWatermill)this.field_145850_b.func_175625_s(pos2);
                    dummy.facing = this.facing;
                    dummy.offset = new int[] { ww, hh };
                }
            }
        }
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        if (!this.formed) {
            return;
        }
        final BlockPos initPos = pos.func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? (-this.offset[0]) : 0, -this.offset[1], (this.facing.func_176740_k() == EnumFacing.Axis.X) ? (-this.offset[0]) : 0);
        for (int hh = -2; hh <= 2; ++hh) {
            for (int ww = -2; ww <= 2; ++ww) {
                if ((hh > -2 && hh < 2) || (ww > -2 && ww < 2)) {
                    final BlockPos pos2 = initPos.func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? ww : 0, hh, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? ww : 0);
                    final TileEntity te = this.field_145850_b.func_175625_s(pos2);
                    if (te instanceof TileEntityWatermill) {
                        ((TileEntityWatermill)te).formed = false;
                        this.field_145850_b.func_175698_g(pos2);
                    }
                }
            }
        }
    }
    
    public ArrayList<String> compileDisplayList() {
        return TileEntityWatermill.emptyDisplayList;
    }
    
    static {
        TileEntityWatermill.emptyDisplayList = new ArrayList<String>();
    }
}
