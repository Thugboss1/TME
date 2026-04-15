// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import mekanism.common.base.IEnergyWrapper;
import mekanism.common.util.CableUtils;
import mekanism.common.util.MekanismUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.generators.common.block.states.BlockStateGenerator;
import mekanism.common.config.MekanismConfig;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.tile.prefab.TileEntityEffectsBlock;

public abstract class TileEntityGenerator extends TileEntityEffectsBlock implements IComputerIntegration, IRedstoneControl, ISecurityTile
{
    public double output;
    public IRedstoneControl.RedstoneControl controlType;
    public TileComponentSecurity securityComponent;
    
    public TileEntityGenerator(final String soundPath, final String name, final double maxEnergy, final double out) {
        super("gen." + soundPath, name, maxEnergy);
        this.securityComponent = new TileComponentSecurity((TileEntityContainerBlock)this);
        this.output = out;
        this.controlType = IRedstoneControl.RedstoneControl.DISABLED;
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            if (MekanismConfig.current().general.destroyDisabledBlocks.val()) {
                final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(this.func_145838_q(), this.func_145832_p());
                if (type != null && !type.isEnabled()) {
                    Mekanism.logger.info("Destroying generator of type '" + type.getBlockName() + "' at coords " + Coord4D.get((TileEntity)this) + " as according to config.");
                    this.field_145850_b.func_175698_g(this.func_174877_v());
                    return;
                }
            }
            if (MekanismUtils.canFunction((TileEntity)this)) {
                CableUtils.emit((IEnergyWrapper)this);
            }
        }
    }
    
    public double getMaxOutput() {
        return this.output;
    }
    
    public boolean sideIsConsumer(final EnumFacing side) {
        return false;
    }
    
    public boolean sideIsOutput(final EnumFacing side) {
        return side == this.facing;
    }
    
    public abstract boolean canOperate();
    
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.controlType = IRedstoneControl.RedstoneControl.values()[dataStream.readInt()];
        }
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.controlType.ordinal());
        return data;
    }
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.controlType = IRedstoneControl.RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        return nbtTags;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntityGenerator.INFINITE_EXTENT_AABB;
    }
    
    public boolean renderUpdate() {
        return true;
    }
    
    public boolean lightUpdate() {
        return true;
    }
    
    public IRedstoneControl.RedstoneControl getControlType() {
        return this.controlType;
    }
    
    public void setControlType(final IRedstoneControl.RedstoneControl type) {
        this.controlType = type;
        MekanismUtils.saveChunk((TileEntity)this);
    }
    
    public boolean canPulse() {
        return false;
    }
    
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
}
