// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import mekanism.api.TileNetworkList;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.Mekanism;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.base.IBoundingBlock;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.base.IActiveState;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public class TileEntitySeismicVibrator extends TileEntityElectricBlock implements IActiveState, IRedstoneControl, ISecurityTile, IBoundingBlock
{
    private static final int[] SLOTS;
    public boolean isActive;
    public boolean clientActive;
    public int updateDelay;
    public int clientPiston;
    public double BASE_ENERGY_PER_TICK;
    public RedstoneControl controlType;
    public TileComponentSecurity securityComponent;
    
    public TileEntitySeismicVibrator() {
        super("SeismicVibrator", BlockStateMachine.MachineType.SEISMIC_VIBRATOR.getStorage());
        this.BASE_ENERGY_PER_TICK = BlockStateMachine.MachineType.SEISMIC_VIBRATOR.getUsage();
        this.controlType = RedstoneControl.DISABLED;
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(TileEntitySeismicVibrator.SLOTS.length, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.field_145850_b.field_72995_K) {
            if (this.isActive) {
                ++this.clientPiston;
            }
            if (this.updateDelay > 0) {
                --this.updateDelay;
                if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                    this.isActive = this.clientActive;
                    MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
                }
            }
        }
        else {
            if (this.updateDelay > 0) {
                --this.updateDelay;
                if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                    Mekanism.packetHandler.sendUpdatePacket(this);
                }
            }
            ChargeUtils.discharge(0, this);
            if (MekanismUtils.canFunction(this) && this.getEnergy() >= this.BASE_ENERGY_PER_TICK) {
                this.setActive(true);
                this.setEnergy(this.getEnergy() - this.BASE_ENERGY_PER_TICK);
            }
            else {
                this.setActive(false);
            }
        }
        if (this.getActive()) {
            Mekanism.activeVibrators.add(Coord4D.get(this));
        }
        else {
            Mekanism.activeVibrators.remove(Coord4D.get(this));
        }
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        Mekanism.activeVibrators.remove(Coord4D.get(this));
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74757_a("isActive", this.isActive);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        return nbtTags;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        final boolean func_74767_n = nbtTags.func_74767_n("isActive");
        this.isActive = func_74767_n;
        this.clientActive = func_74767_n;
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.clientActive = dataStream.readBoolean();
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                this.updateDelay = MekanismConfig.current().general.UPDATE_DELAY.val();
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.isActive);
        data.add((Object)this.controlType.ordinal());
        return data;
    }
    
    @Override
    public boolean getActive() {
        return this.isActive;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.isActive = active;
        if (this.clientActive != active && this.updateDelay == 0) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.updateDelay = 10;
            this.clientActive = active;
        }
    }
    
    @Override
    public boolean renderUpdate() {
        return false;
    }
    
    @Override
    public boolean lightUpdate() {
        return true;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(final RedstoneControl type) {
        this.controlType = type;
        MekanismUtils.saveChunk(this);
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return side == this.facing.func_176734_d();
    }
    
    @Override
    public boolean canPulse() {
        return false;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public void onPlace() {
        MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177984_a(), Coord4D.get(this));
    }
    
    @Override
    public void onBreak() {
        this.field_145850_b.func_175698_g(this.func_174877_v().func_177984_a());
        this.field_145850_b.func_175698_g(this.func_174877_v());
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntitySeismicVibrator.INFINITE_EXTENT_AABB;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return TileEntitySeismicVibrator.SLOTS;
    }
    
    @Override
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        return ChargeUtils.canBeDischarged(stack);
    }
    
    @Nonnull
    @Override
    public BlockFaceShape getOffsetBlockFaceShape(@Nonnull final EnumFacing face, @Nonnull final Vec3i offset) {
        return BlockFaceShape.SOLID;
    }
    
    static {
        SLOTS = new int[] { 0 };
    }
}
