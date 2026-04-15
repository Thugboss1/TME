// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.Lists;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.api.TargetingInfo;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityTransformer extends TileEntityImmersiveConnectable implements IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IMirrorAble, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IDualState
{
    WireType secondCable;
    public EnumFacing facing;
    public int dummy;
    public boolean onPost;
    protected Set<String> acceptableLowerWires;
    boolean cachedMirrored;
    private List<AxisAlignedBB> advSelectionBoxes;
    
    public TileEntityTransformer() {
        this.facing = EnumFacing.NORTH;
        this.dummy = 0;
        this.onPost = false;
        this.acceptableLowerWires = (Set<String>)ImmutableSet.of((Object)"LV");
        this.cachedMirrored = false;
        this.advSelectionBoxes = null;
    }
    
    public static boolean _Immovable() {
        return true;
    }
    
    @Override
    protected boolean canTakeLV() {
        return true;
    }
    
    @Override
    protected boolean canTakeMV() {
        return true;
    }
    
    @Override
    public boolean canConnect() {
        return true;
    }
    
    @Override
    public boolean isEnergyOutput() {
        return false;
    }
    
    @Override
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        return 0;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("facing", this.facing.ordinal());
        if (this.secondCable != null) {
            nbt.func_74778_a("secondCable", this.secondCable.getUniqueName());
        }
        nbt.func_74768_a("dummy", this.dummy);
        nbt.func_74757_a("postAttached", this.onPost);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        if (nbt.func_74764_b("secondCable")) {
            this.secondCable = ApiUtils.getWireTypeFromNBT(nbt, "secondCable");
        }
        else {
            this.secondCable = null;
        }
        this.dummy = nbt.func_74762_e("dummy");
        this.onPost = nbt.func_74767_n("postAttached");
    }
    
    @Override
    public BlockPos getConnectionMaster(final WireType cableType, final TargetingInfo target) {
        return this.func_174877_v().func_177982_a(0, -this.dummy, 0);
    }
    
    @Override
    public boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        if (this.dummy == 2) {
            final TileEntity master = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            return master instanceof TileEntityTransformer && ((TileEntityTransformer)master).canConnectCable(cableType, target, new Vec3i(0, 2, 0));
        }
        if (this.dummy != 0 || (offset.func_177956_o() != 2 && !this.onPost)) {
            return false;
        }
        final int tc = this.getTargetedConnector(target);
        switch (tc) {
            case 0: {
                return this.canAttach(cableType, this.limitType, this.secondCable);
            }
            case 1: {
                return this.canAttach(cableType, this.secondCable, this.limitType);
            }
            default: {
                return false;
            }
        }
    }
    
    private boolean canAttach(final WireType toAttach, @Nullable final WireType atConn, @Nullable final WireType other) {
        if (atConn != null) {
            return false;
        }
        final String higherCat = this.getHigherWiretype();
        final String attachCat = toAttach.getCategory();
        if (other == null) {
            return higherCat.equals(attachCat) || this.acceptableLowerWires.contains(attachCat);
        }
        final boolean isHigher = higherCat.equals(toAttach.getCategory());
        final boolean isOtherHigher = higherCat.equals(other.getCategory());
        return (isHigher ^ isOtherHigher) && (isHigher || this.acceptableLowerWires.contains(attachCat));
    }
    
    @Override
    public void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other) {
        if (this.dummy != 0) {
            final TileEntity master = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            if (master instanceof TileEntityTransformer) {
                ((TileEntityTransformer)master).connectCable(cableType, target, other);
            }
            return;
        }
        switch (this.getTargetedConnector(target)) {
            case 0: {
                if (this.limitType == null) {
                    this.limitType = cableType;
                    break;
                }
                break;
            }
            case 1: {
                if (this.secondCable == null) {
                    this.secondCable = cableType;
                    break;
                }
                break;
            }
        }
    }
    
    @Override
    public WireType getCableLimiter(final TargetingInfo target) {
        switch (this.getTargetedConnector(target)) {
            case 0: {
                return this.limitType;
            }
            case 1: {
                return this.secondCable;
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public void removeCable(final ImmersiveNetHandler.Connection connection) {
        final WireType type = (connection != null) ? connection.cableType : null;
        if (type == null) {
            this.limitType = null;
            this.secondCable = null;
        }
        if (type == this.limitType) {
            this.limitType = null;
        }
        if (type == this.secondCable) {
            this.secondCable = null;
        }
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final boolean right = con.cableType == this.limitType;
        return this.getConnectionOffset(con, right);
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con, final TargetingInfo target, final Vec3i offsetLink) {
        return this.getConnectionOffset(con, this.getTargetedConnector(target) == 0);
    }
    
    private Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con, final boolean right) {
        if (this.onPost) {
            if (right) {
                return new Vec3d(0.5 + ((this.facing == EnumFacing.EAST) ? 0.4375 : ((this.facing == EnumFacing.WEST) ? -0.4375 : 0.0)), 1.4375, 0.5 + ((this.facing == EnumFacing.SOUTH) ? 0.4375 : ((this.facing == EnumFacing.NORTH) ? -0.4375 : 0.0)));
            }
            return new Vec3d(0.5 + ((this.facing == EnumFacing.EAST) ? -0.0625 : ((this.facing == EnumFacing.WEST) ? 0.0625 : 0.0)), 0.25, 0.5 + ((this.facing == EnumFacing.SOUTH) ? -0.0625 : ((this.facing == EnumFacing.NORTH) ? 0.0625 : 0.0)));
        }
        else {
            final double conRadius = con.cableType.getRenderDiameter() / 2.0;
            final double offset = this.getHigherWiretype().equals(con.cableType.getCategory()) ? this.getHigherOffset() : ((double)this.getLowerOffset());
            if (this.facing == EnumFacing.NORTH) {
                return new Vec3d(right ? 0.8125 : 0.1875, 2.0 + offset - conRadius, 0.5);
            }
            if (this.facing == EnumFacing.SOUTH) {
                return new Vec3d(right ? 0.1875 : 0.8125, 2.0 + offset - conRadius, 0.5);
            }
            if (this.facing == EnumFacing.WEST) {
                return new Vec3d(0.5, 2.0 + offset - conRadius, right ? 0.1875 : 0.8125);
            }
            if (this.facing == EnumFacing.EAST) {
                return new Vec3d(0.5, 2.0 + offset - conRadius, right ? 0.8125 : 0.1875);
            }
            return new Vec3d(0.5, 0.5, 0.5);
        }
    }
    
    public int getTargetedConnector(final TargetingInfo target) {
        if (this.onPost) {
            if (target.hitY >= 0.5) {
                return 0;
            }
            return 1;
        }
        else if (this.facing == EnumFacing.NORTH) {
            if (target.hitX < 0.5) {
                return 1;
            }
            return 0;
        }
        else if (this.facing == EnumFacing.SOUTH) {
            if (target.hitX < 0.5) {
                return 0;
            }
            return 1;
        }
        else if (this.facing == EnumFacing.WEST) {
            if (target.hitZ < 0.5) {
                return 0;
            }
            return 1;
        }
        else {
            if (this.facing != EnumFacing.EAST) {
                return -1;
            }
            if (target.hitZ < 0.5) {
                return 1;
            }
            return 0;
        }
    }
    
    public WireType getLimiter(final int side) {
        if (side == 0) {
            return this.limitType;
        }
        return this.secondCable;
    }
    
    @Override
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return (inf == IEBlockInterfaces.IMirrorAble.class) ? IEProperties.BOOLEANS[0] : ((inf == IEBlockInterfaces.IDualState.class) ? IEProperties.BOOLEANS[1] : null);
    }
    
    @Override
    public boolean getIsMirrored() {
        if (this.onPost) {
            return false;
        }
        if (this.dummy != 0) {
            final TileEntity master = this.field_145850_b.func_175625_s(this.field_174879_c.func_177979_c(this.dummy));
            return master instanceof TileEntityTransformer && ((TileEntityTransformer)master).getIsMirrored();
        }
        if (this.limitType == null && this.secondCable == null) {
            return true;
        }
        final String higher = this.getHigherWiretype();
        return (this.limitType != null && higher.equals(this.limitType.getCategory())) || (this.secondCable != null && !higher.equals(this.secondCable.getCategory()));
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
        return false;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    @Override
    public boolean isDummy() {
        return this.dummy != 0;
    }
    
    public boolean isOnPost() {
        return this.onPost;
    }
    
    @Override
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (state.func_177229_b((IProperty)IEProperties.BOOLEANS[1])) {
            this.onPost = true;
            this.facing = side.func_176734_d();
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
        else {
            for (int i = 1; i <= 2; ++i) {
                this.field_145850_b.func_175656_a(pos.func_177982_a(0, i, 0), state);
                ((TileEntityTransformer)this.field_145850_b.func_175625_s(pos.func_177982_a(0, i, 0))).dummy = i;
                ((TileEntityTransformer)this.field_145850_b.func_175625_s(pos.func_177982_a(0, i, 0))).facing = this.facing;
            }
        }
    }
    
    @Override
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        if (this.onPost) {
            return;
        }
        for (int i = 0; i <= 2; ++i) {
            this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0));
        }
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.dummy == 2) {
            return new float[] { (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.0f : 0.3125f, 0.0f, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.0f : 0.3125f, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 1.0f : 0.6875f, (this instanceof TileEntityTransformerHV) ? 0.75f : 0.5625f, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 1.0f : 0.6875f };
        }
        if (this.onPost) {
            return new float[] { (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.25f : ((this.facing == EnumFacing.WEST) ? -0.375f : 0.6875f), 0.0f, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.25f : ((this.facing == EnumFacing.NORTH) ? -0.375f : 0.6875f), (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.75f : ((this.facing == EnumFacing.EAST) ? 1.375f : 0.3125f), 1.0f, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.75f : ((this.facing == EnumFacing.SOUTH) ? 1.375f : 0.3125f) };
        }
        return null;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        final boolean mirrored = this.getIsMirrored();
        if (this.dummy == 2 && (this.advSelectionBoxes == null || this.cachedMirrored != mirrored)) {
            final double offsetA = mirrored ? this.getHigherOffset() : ((double)this.getLowerOffset());
            final double offsetB = mirrored ? this.getLowerOffset() : ((double)this.getHigherOffset());
            if (this.facing == EnumFacing.NORTH) {
                this.advSelectionBoxes = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.3125, 0.375, offsetB, 0.6875).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()), new AxisAlignedBB(0.625, 0.0, 0.3125, 1.0, offsetA, 0.6875).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            }
            if (this.facing == EnumFacing.SOUTH) {
                this.advSelectionBoxes = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.3125, 0.375, offsetA, 0.6875).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()), new AxisAlignedBB(0.625, 0.0, 0.3125, 1.0, offsetB, 0.6875).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            }
            if (this.facing == EnumFacing.WEST) {
                this.advSelectionBoxes = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.3125, 0.0, 0.0, 0.6875, offsetA, 0.375).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()), new AxisAlignedBB(0.3125, 0.0, 0.625, 0.6875, offsetB, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            }
            if (this.facing == EnumFacing.EAST) {
                this.advSelectionBoxes = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.3125, 0.0, 0.0, 0.6875, offsetB, 0.375).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()), new AxisAlignedBB(0.3125, 0.0, 0.625, 0.6875, offsetA, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            }
            this.cachedMirrored = mirrored;
        }
        else if (this.dummy != 2) {
            this.advSelectionBoxes = null;
        }
        return this.advSelectionBoxes;
    }
    
    @Override
    public boolean isOverrideBox(final AxisAlignedBB box, final EntityPlayer player, final RayTraceResult mop, final ArrayList<AxisAlignedBB> list) {
        return box.func_186662_g(0.002).func_72318_a(mop.field_72307_f);
    }
    
    @Override
    public Set<BlockPos> getIgnored(final IImmersiveConnectable other) {
        if (this.onPost) {
            return super.getIgnored(other);
        }
        return (Set<BlockPos>)ImmutableSet.of((Object)this.field_174879_c.func_177981_b(2));
    }
    
    @Override
    public boolean getIsSecondState() {
        return this.onPost;
    }
    
    protected float getLowerOffset() {
        return 0.5f;
    }
    
    protected float getHigherOffset() {
        return 0.5625f;
    }
    
    public String getHigherWiretype() {
        return "MV";
    }
    
    @Override
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return true;
    }
}
