// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.entity.Entity;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import blusunrize.immersiveengineering.api.energy.wires.WireApi;
import blusunrize.immersiveengineering.api.TargetingInfo;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityFeedthrough extends TileEntityImmersiveConnectable implements IEBlockInterfaces.ITileDrop, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IPropertyPassthrough, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.ICacheData
{
    public static final String WIRE = "wire";
    private static final String POSITIVE_CON_X = "posConnX";
    private static final String POSITIVE_CON_Y = "posConnY";
    private static final String POSITIVE_CON_Z = "posConnZ";
    private static final String HAS_NEGATIVE = "hasNeg";
    private static final String FACING = "facing";
    private static final String OFFSET = "offset";
    public static final String MIDDLE_STATE = "middle";
    @Nonnull
    public WireType reference;
    @Nonnull
    public IBlockState stateForMiddle;
    @Nonnull
    EnumFacing facing;
    public int offset;
    @Nullable
    public BlockPos connPositive;
    public boolean hasNegative;
    private boolean formed;
    private static float[] FULL_BLOCK;
    private float[] aabb;
    
    public TileEntityFeedthrough() {
        this.reference = WireType.COPPER;
        this.stateForMiddle = Blocks.field_150346_d.func_176223_P();
        this.facing = EnumFacing.NORTH;
        this.offset = 0;
        this.connPositive = null;
        this.hasNegative = false;
        this.formed = true;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74778_a("wire", this.reference.getUniqueName());
        if (this.connPositive != null) {
            nbt.func_74768_a("posConnX", this.connPositive.func_177958_n());
            nbt.func_74768_a("posConnY", this.connPositive.func_177956_o());
            nbt.func_74768_a("posConnZ", this.connPositive.func_177952_p());
        }
        nbt.func_74757_a("hasNeg", this.hasNegative);
        nbt.func_74768_a("facing", this.facing.func_176745_a());
        nbt.func_74768_a("offset", this.offset);
        final NBTTagCompound stateNbt = new NBTTagCompound();
        Utils.stateToNBT(stateNbt, this.stateForMiddle);
        nbt.func_74782_a("middle", (NBTBase)stateNbt);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.reference = WireType.getValue(nbt.func_74779_i("wire"));
        if (nbt.func_74764_b("posConnX")) {
            this.connPositive = new BlockPos(nbt.func_74762_e("posConnX"), nbt.func_74762_e("posConnY"), nbt.func_74762_e("posConnZ"));
        }
        this.hasNegative = nbt.func_74767_n("hasNeg");
        this.facing = EnumFacing.field_82609_l[nbt.func_74762_e("facing")];
        this.offset = nbt.func_74762_e("offset");
        this.stateForMiddle = Utils.stateFromNBT(nbt.func_74775_l("middle"));
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        return this.getOffset(con.start.equals((Object)this.connPositive) || con.end.equals((Object)this.connPositive));
    }
    
    private boolean isPositive(final Vec3i offset) {
        return offset.func_177958_n() * this.facing.func_82601_c() + offset.func_177956_o() * this.facing.func_96559_d() + offset.func_177952_p() * this.facing.func_82599_e() > 0;
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con, final TargetingInfo target, final Vec3i offsetLink) {
        return this.getOffset(this.isPositive(offsetLink));
    }
    
    private Vec3d getOffset(final boolean positive) {
        final double l = WireApi.INFOS.get(this.reference).connOffset;
        final int factor = positive ? 1 : -1;
        return new Vec3d(0.5 + (0.5 + l) * this.facing.func_82601_c() * factor, 0.5 + (0.5 + l) * this.facing.func_96559_d() * factor, 0.5 + (0.5 + l) * this.facing.func_82599_e() * factor);
    }
    
    @Override
    public boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        if (!WireApi.canMix(this.reference, cableType)) {
            return false;
        }
        final boolean positive = this.isPositive(offset);
        if (positive) {
            return this.connPositive == null;
        }
        return !this.hasNegative;
    }
    
    @Override
    public void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other, @Nullable final Vec3i offset) {
        if (offset != null) {
            if (this.isPositive(offset)) {
                this.connPositive = ApiUtils.toBlockPos(other);
            }
            else {
                this.hasNegative = true;
            }
        }
    }
    
    @Override
    public void removeCable(final ImmersiveNetHandler.Connection connection) {
        if (connection == null) {
            this.connPositive = null;
            this.hasNegative = false;
        }
        else if (connection.end.equals((Object)this.connPositive) || connection.start.equals((Object)this.connPositive)) {
            this.connPositive = null;
        }
        else {
            this.hasNegative = false;
        }
    }
    
    @Override
    public WireType getCableLimiter(final TargetingInfo target) {
        return this.reference;
    }
    
    @Override
    public Set<BlockPos> getIgnored(final IImmersiveConnectable other) {
        return (Set<BlockPos>)ImmutableSet.of((Object)this.field_174879_c.func_177967_a(this.facing, 1), (Object)this.field_174879_c.func_177967_a(this.facing, -1));
    }
    
    @Override
    public BlockPos getConnectionMaster(final WireType cableType, final TargetingInfo target) {
        return this.field_174879_c.func_177967_a(this.facing, -this.offset);
    }
    
    @Override
    public NonNullList<ItemStack> getTileDrops(@Nullable final EntityPlayer player, final IBlockState state) {
        final WireApi.FeedthroughModelInfo info = WireApi.INFOS.get(this.reference);
        if (!info.canReplace()) {
            final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
            stack.func_77983_a("wire", (NBTBase)new NBTTagString(this.reference.getUniqueName()));
            final NBTTagCompound stateNbt = new NBTTagCompound();
            Utils.stateToNBT(stateNbt, this.stateForMiddle);
            stack.func_77983_a("middle", (NBTBase)stateNbt);
            return (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])new ItemStack[] { stack });
        }
        if (this.offset == 0) {
            return Utils.getDrops(this.stateForMiddle);
        }
        assert info.conn != null;
        return (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])new ItemStack[] { new ItemStack(info.conn.func_177230_c(), 1, info.conn.func_177230_c().func_176201_c(info.conn)) });
    }
    
    @Override
    public ItemStack getPickBlock(@Nullable final EntityPlayer player, final IBlockState state, final RayTraceResult rayRes) {
        final WireApi.FeedthroughModelInfo info = WireApi.INFOS.get(this.reference);
        if (info.canReplace() && this.offset == 0) {
            try {
                return this.stateForMiddle.func_177230_c().getPickBlock(this.stateForMiddle, rayRes, this.field_145850_b, this.field_174879_c, player);
            }
            catch (final Exception ex) {}
        }
        return this.getTileDrop(player, state);
    }
    
    @Override
    public void readOnPlacement(@Nullable final EntityLivingBase placer, final ItemStack stack) {
        this.reference = WireType.getValue(ItemNBTHelper.getString(stack, "wire"));
        this.stateForMiddle = Utils.stateFromNBT(ItemNBTHelper.getTagCompound(stack, "middle"));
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
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        for (int i = -1; i <= 1; i += 2) {
            final BlockPos tmp = pos.func_177967_a(this.facing, i);
            this.field_145850_b.func_175656_a(tmp, state);
            final TileEntity te = this.field_145850_b.func_175625_s(tmp);
            if (te instanceof TileEntityFeedthrough) {
                ((TileEntityFeedthrough)te).facing = this.facing;
                ((TileEntityFeedthrough)te).offset = i;
                ((TileEntityFeedthrough)te).reference = this.reference;
                ((TileEntityFeedthrough)te).stateForMiddle = this.stateForMiddle;
                this.field_145850_b.func_175664_x(tmp);
            }
        }
    }
    
    @Override
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        if (!this.formed) {
            return;
        }
        final BlockPos masterPos = pos.func_177967_a(this.facing, -this.offset);
        final TileEntity tmp = this.field_145850_b.func_175625_s(masterPos);
        TileEntityFeedthrough master;
        if (tmp instanceof TileEntityFeedthrough) {
            master = (TileEntityFeedthrough)tmp;
        }
        else {
            master = null;
        }
        this.disassembleBlock(-1);
        this.disassembleBlock(1);
        final Set<ImmersiveNetHandler.Connection> conns = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, masterPos);
        if (conns != null && master != null) {
            for (final ImmersiveNetHandler.Connection c : conns) {
                BlockPos newPos = null;
                if (c.end.equals((Object)master.connPositive)) {
                    if (this.offset != 1) {
                        newPos = masterPos.func_177972_a(this.facing);
                    }
                }
                else if (this.offset != -1) {
                    newPos = masterPos.func_177967_a(this.facing, -1);
                }
                if (newPos != null) {
                    final ImmersiveNetHandler.Connection reverse = ImmersiveNetHandler.INSTANCE.getReverseConnection(this.field_145850_b.field_73011_w.getDimension(), c);
                    ApiUtils.moveConnectionEnd(reverse, newPos, this.field_145850_b);
                    final IImmersiveConnectable connector = ApiUtils.toIIC(newPos, this.field_145850_b);
                    final IImmersiveConnectable otherEnd = ApiUtils.toIIC(reverse.start, this.field_145850_b);
                    if (connector == null) {
                        continue;
                    }
                    try {
                        connector.connectCable(reverse.cableType, null, otherEnd);
                    }
                    catch (final Exception x) {
                        IELogger.logger.info("Failed to fully move connection", (Throwable)x);
                    }
                }
            }
        }
        this.disassembleBlock(0);
    }
    
    private void disassembleBlock(final int toBreak) {
        final WireApi.FeedthroughModelInfo info = WireApi.INFOS.get(this.reference);
        final int offsetLocal = toBreak - this.offset;
        final BlockPos replacePos = this.field_174879_c.func_177967_a(this.facing, offsetLocal);
        if (!info.canReplace()) {
            this.field_145850_b.func_175698_g(replacePos);
        }
        else if (toBreak != this.offset) {
            final TileEntity te = this.field_145850_b.func_175625_s(replacePos);
            if (te instanceof TileEntityFeedthrough) {
                ((TileEntityFeedthrough)te).formed = false;
            }
            IBlockState newState = Blocks.field_150350_a.func_176223_P();
            switch (toBreak) {
                case -1: {
                    newState = info.conn.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)this.facing);
                    break;
                }
                case 0: {
                    newState = this.stateForMiddle;
                    break;
                }
                case 1: {
                    newState = info.conn.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)this.facing.func_176734_d());
                    break;
                }
            }
            this.field_145850_b.func_175656_a(replacePos, newState);
        }
    }
    
    @Override
    public boolean isDummy() {
        return false;
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.offset == 0) {
            return TileEntityFeedthrough.FULL_BLOCK;
        }
        if (this.aabb == null) {
            final float[] tmp = { 0.3125f, 0.0f, 0.3125f, 0.6875f, (float)WireApi.INFOS.get(this.reference).connLength, 0.6875f };
            this.aabb = Utils.rotateToFacing(tmp, (this.offset > 0) ? this.facing : this.facing.func_176734_d());
        }
        return this.aabb;
    }
    
    @Override
    public Object[] getCacheData() {
        return new Object[] { this.stateForMiddle, this.reference, this.facing };
    }
    
    @Override
    public float getDamageAmount(final Entity e, final ImmersiveNetHandler.Connection c) {
        return WireApi.INFOS.get(this.reference).postProcessDmg.apply(super.getDamageAmount(e, c));
    }
    
    @Override
    protected float getBaseDamage(final ImmersiveNetHandler.Connection c) {
        return WireApi.INFOS.get(this.reference).dmgPerEnergy;
    }
    
    @Override
    protected float getMaxDamage(final ImmersiveNetHandler.Connection c) {
        return WireApi.INFOS.get(this.reference).maxDmg;
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 253) {
            this.field_145850_b.func_175664_x(this.field_174879_c);
            return true;
        }
        return super.func_145842_c(id, arg);
    }
    
    @Override
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        if (c.end.equals((Object)this.connPositive)) {
            this.connPositive = newEnd;
        }
        return true;
    }
    
    static {
        TileEntityFeedthrough.FULL_BLOCK = new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
}
