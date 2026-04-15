// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Set;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.api.TargetingInfo;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.energy.wires.IWireCoil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityEnergyMeter extends TileEntityImmersiveConnectable implements ITickable, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IComparatorOverride
{
    public EnumFacing facing;
    public double lastEnergyPassed;
    public final ArrayList<Double> lastPackets;
    public boolean lower;
    private int compVal;
    
    public TileEntityEnergyMeter() {
        this.facing = EnumFacing.NORTH;
        this.lastEnergyPassed = 0.0;
        this.lastPackets = new ArrayList<Double>(25);
        this.lower = true;
        this.compVal = -1;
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
    protected boolean canTakeHV() {
        return true;
    }
    
    @Override
    protected boolean isRelay() {
        return true;
    }
    
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (!heldItem.func_190926_b() && heldItem.func_77973_b() instanceof IWireCoil) {
            return false;
        }
        final int transfer = this.getAveragePower();
        int packets = this.lastPackets.size();
        if (this.lower) {
            final TileEntity above = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, 1, 0));
            if (above instanceof TileEntityEnergyMeter) {
                packets = ((TileEntityEnergyMeter)above).lastPackets.size();
            }
        }
        String transferred = "0";
        if (transfer > 0) {
            transferred = Utils.formatDouble(transfer, "0.###");
        }
        ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.energyTransfered", new Object[] { packets, transferred }));
        return true;
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.lower || this.field_145850_b.field_72995_K) {
            return;
        }
        if ((this.field_145850_b.func_82737_E() & 0x1FL) == (this.field_174879_c.func_177986_g() & 0x1FL) || this.compVal < 0) {
            this.updateComparatorValues();
        }
        this.lastPackets.add(this.lastEnergyPassed);
        if (this.lastPackets.size() > 20) {
            this.lastPackets.remove(0);
        }
        this.lastEnergyPassed = 0.0;
    }
    
    @Override
    public boolean canConnect() {
        return true;
    }
    
    public void onEnergyPassthrough(final double amount) {
        this.lastEnergyPassed += amount;
    }
    
    @Override
    public boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        if (this.lower) {
            final TileEntity above = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, 1, 0));
            return above instanceof TileEntityEnergyMeter && ((TileEntityEnergyMeter)above).canConnectCable(cableType, target, offset);
        }
        return super.canConnectCable(cableType, target, offset);
    }
    
    @Override
    public void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other) {
        if (this.lower) {
            final TileEntity above = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, 1, 0));
            if (above instanceof TileEntityEnergyMeter) {
                ((TileEntityEnergyMeter)above).connectCable(cableType, target, other);
            }
        }
        else {
            super.connectCable(cableType, target, other);
        }
    }
    
    @Override
    public BlockPos getConnectionMaster(final WireType cableType, final TargetingInfo target) {
        if (this.lower) {
            return this.field_174879_c.func_177984_a();
        }
        return this.field_174879_c;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("dummy", this.lower);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.facing = EnumFacing.values()[nbt.func_74762_e("facing")];
        this.lower = nbt.func_74767_n("dummy");
    }
    
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final int xDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177958_n() - this.func_174877_v().func_177958_n()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177958_n() - this.func_174877_v().func_177958_n()) : 0));
        final int zDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)Utils.toCC(this)) && con.end != null) ? (con.end.func_177952_p() - this.func_174877_v().func_177952_p()) : ((con.end.equals((Object)Utils.toCC(this)) && con.start != null) ? (con.start.func_177952_p() - this.func_174877_v().func_177952_p()) : 0));
        if (this.facing.func_176740_k() == EnumFacing.Axis.X) {
            return new Vec3d(0.5, 0.4375, (zDif > 0) ? 0.8125 : 0.1875);
        }
        return new Vec3d((xDif > 0) ? 0.8125 : 0.1875, 0.4375, 0.5);
    }
    
    public boolean isDummy() {
        return !this.lower;
    }
    
    public boolean isLogicDummy() {
        return this.lower;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        this.field_145850_b.func_175656_a(pos.func_177982_a(0, 1, 0), state);
        ((TileEntityEnergyMeter)this.field_145850_b.func_175625_s(pos.func_177982_a(0, 1, 0))).lower = false;
        ((TileEntityEnergyMeter)this.field_145850_b.func_175625_s(pos.func_177982_a(0, 1, 0))).facing = this.facing;
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        for (int i = 0; i <= 1; ++i) {
            if (this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, this.lower ? 0 : -1, 0).func_177982_a(0, i, 0)) instanceof TileEntityEnergyMeter) {
                this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, this.lower ? 0 : -1, 0).func_177982_a(0, i, 0));
            }
        }
    }
    
    public int getAveragePower() {
        TileEntityEnergyMeter te = this;
        if (te.lower) {
            final TileEntity tmp = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, 1, 0));
            if (!(tmp instanceof TileEntityEnergyMeter)) {
                return -1;
            }
            te = (TileEntityEnergyMeter)tmp;
        }
        if (te.lastPackets.size() == 0) {
            return 0;
        }
        double sum = 0.0;
        synchronized (te.lastPackets) {
            for (final double transfer : te.lastPackets) {
                sum += transfer;
            }
        }
        return (int)Math.round(sum / te.lastPackets.size());
    }
    
    public float[] getBlockBounds() {
        return null;
    }
    
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.1875, -0.625, 0.1875, 0.8125, 0.8125, 0.8125).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        if (this.lower) {
            list.set(0, list.get(0).func_72317_d(0.0, 1.0, 0.0));
            list.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.375, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
        }
        return list;
    }
    
    public boolean isOverrideBox(final AxisAlignedBB box, final EntityPlayer player, final RayTraceResult mop, final ArrayList<AxisAlignedBB> list) {
        return false;
    }
    
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        return this.getAdvancedSelectionBounds();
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
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    private void updateComparatorValues() {
        final int oldVal = this.compVal;
        int maxTrans = 0;
        final Set<ImmersiveNetHandler.Connection> conns = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, this.field_174879_c);
        if (conns == null) {
            this.compVal = 0;
        }
        else {
            for (final ImmersiveNetHandler.Connection c : conns) {
                maxTrans += c.cableType.getTransferRate();
            }
            maxTrans /= 2;
            final double val = this.getAveragePower() / (double)maxTrans;
            this.compVal = (int)Math.ceil(15.0 * val);
            final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177977_b());
            if (te instanceof TileEntityEnergyMeter) {
                ((TileEntityEnergyMeter)te).compVal = this.compVal;
            }
        }
        if (oldVal != this.compVal) {
            this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
            this.field_145850_b.func_175666_e(this.field_174879_c.func_177977_b(), this.func_145838_q());
        }
    }
    
    public int getComparatorInputOverride() {
        return this.compVal;
    }
    
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return true;
    }
}
