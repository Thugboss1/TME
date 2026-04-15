// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockLightningrod;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;

public class TileEntityLightningrod extends TileEntityMultiblockPart<TileEntityLightningrod> implements EnergyHelper.IIEInternalFluxHandler
{
    FluxStorage energyStorage;
    @Nullable
    List<BlockPos> fenceNet;
    int height;
    private static final int[] size;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    EnergyHelper.IEForgeEnergyWrapper wrapper;
    
    public TileEntityLightningrod() {
        super(TileEntityLightningrod.size);
        this.energyStorage = new FluxStorage(Config.IEConfig.Machines.lightning_output);
        this.fenceNet = null;
        this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, null);
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (!this.field_145850_b.field_72995_K && this.formed && this.field_174879_c == 13) {
            if (this.energyStorage.getEnergyStored() > 0) {
                for (final EnumFacing f : EnumFacing.field_176754_o) {
                    final TileEntity tileEntity = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177967_a(f, 2));
                    int output = EnergyHelper.insertFlux(tileEntity, f.func_176734_d(), this.energyStorage.getLimitExtract(), true);
                    output = this.energyStorage.extractEnergy(output, false);
                    EnergyHelper.insertFlux(tileEntity, f.func_176734_d(), output, false);
                }
            }
            if (this.field_145850_b.func_82737_E() % 256L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0xFF)) {
                this.fenceNet = null;
            }
            if (this.fenceNet == null) {
                this.fenceNet = this.getFenceNet();
            }
            if (this.fenceNet != null && this.fenceNet.size() > 0 && this.field_145850_b.func_82737_E() % 128L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x7F) && (this.field_145850_b.func_72911_I() || (this.field_145850_b.func_72896_J() && Utils.RAND.nextInt(10) == 0))) {
                final int i = this.height + this.fenceNet.size();
                if (Utils.RAND.nextInt(4096 * this.field_145850_b.func_72800_K()) < i * (this.func_174877_v().func_177956_o() + i)) {
                    this.energyStorage.setEnergy(Config.IEConfig.Machines.lightning_output);
                    final BlockPos pos = this.fenceNet.get(Utils.RAND.nextInt(this.fenceNet.size()));
                    final EntityLightningBolt entityLightningBolt = new EntityLightningBolt(this.field_145850_b, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), true);
                    this.field_145850_b.func_72942_c((Entity)entityLightningBolt);
                    this.field_145850_b.func_72838_d((Entity)entityLightningBolt);
                }
            }
        }
    }
    
    @Nullable
    private List<BlockPos> getFenceNet() {
        this.height = 0;
        boolean broken = false;
        for (int i = this.func_174877_v().func_177956_o() + 2; i < this.field_145850_b.func_72800_K() - 1; ++i) {
            final BlockPos pos = new BlockPos(this.func_174877_v().func_177958_n(), i, this.func_174877_v().func_177952_p());
            if (!broken && this.isFence(pos)) {
                ++this.height;
            }
            else {
                if (!this.field_145850_b.func_175623_d(pos)) {
                    return null;
                }
                if (!broken) {
                    broken = true;
                }
            }
        }
        final ArrayList<BlockPos> openList = new ArrayList<BlockPos>();
        final ArrayList<BlockPos> closedList = new ArrayList<BlockPos>();
        openList.add(this.func_174877_v().func_177982_a(0, this.height, 0));
        while (!openList.isEmpty() && closedList.size() < 256) {
            final BlockPos next = openList.get(0);
            if (!closedList.contains(next) && this.isFence(next)) {
                closedList.add(next);
                openList.add(next.func_177972_a(EnumFacing.WEST));
                openList.add(next.func_177972_a(EnumFacing.EAST));
                openList.add(next.func_177972_a(EnumFacing.NORTH));
                openList.add(next.func_177972_a(EnumFacing.SOUTH));
                openList.add(next.func_177972_a(EnumFacing.UP));
            }
            openList.remove(0);
        }
        return closedList;
    }
    
    boolean isFence(final BlockPos pos) {
        return Utils.isBlockAt(this.field_145850_b, pos, IEContent.blockMetalDecoration1, BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta());
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.energyStorage.readFromNBT(nbt);
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        this.energyStorage.writeToNBT(nbt);
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c == 22) {
            return new float[] { -0.125f, 0.0f, -0.125f, 1.125f, 1.0f, 1.125f };
        }
        if (this.field_174879_c % 9 == 4 || (this.field_174879_c < 18 && this.field_174879_c % 9 % 2 == 1)) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
        }
        if (this.field_174879_c < 9) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        float xMin = 0.0f;
        float xMax = 1.0f;
        float yMin = 0.0f;
        float yMax = 1.0f;
        float zMin = 0.0f;
        float zMax = 1.0f;
        if (this.field_174879_c % 9 == 0 || this.field_174879_c % 9 == 2 || this.field_174879_c % 9 == 6 || this.field_174879_c % 9 == 8) {
            if (this.field_174879_c < 18) {
                yMin = -0.5f;
                yMax = 1.25f;
                xMin = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 9 > 2 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 3 == 2 ^ this.facing == EnumFacing.NORTH)) ? 0.8125f : 0.4375f);
                xMax = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 9 < 3 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 3 == 0 ^ this.facing == EnumFacing.NORTH)) ? 0.1875f : 0.5625f);
                zMin = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 3 == 2 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 9 < 3 ^ this.facing == EnumFacing.NORTH)) ? 0.8125f : 0.4375f);
                zMax = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 3 == 0 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 9 > 2 ^ this.facing == EnumFacing.NORTH)) ? 0.1875f : 0.5625f);
            }
            else {
                yMin = 0.25f;
                yMax = 0.75f;
                xMin = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 9 > 2 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 3 == 2 ^ this.facing == EnumFacing.NORTH)) ? 1.0f : 0.625f);
                xMax = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 9 < 3 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 3 == 0 ^ this.facing == EnumFacing.NORTH)) ? 0.0f : 0.375f);
                zMin = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 3 == 2 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 9 < 3 ^ this.facing == EnumFacing.NORTH)) ? 1.0f : 0.625f);
                zMax = (((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 3 == 0 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 9 > 2 ^ this.facing == EnumFacing.NORTH)) ? 0.0f : 0.375f);
            }
        }
        else if (this.field_174879_c > 17) {
            yMin = 0.25f;
            yMax = 0.75f;
            xMin = ((this.offset[0] < 0) ? 0.375f : 0.0f);
            xMax = ((this.offset[0] > 0) ? 0.625f : 1.0f);
            zMin = ((this.offset[2] < 0) ? 0.375f : 0.0f);
            zMax = ((this.offset[2] > 0) ? 0.625f : 1.0f);
        }
        return new float[] { xMin, yMin, zMin, xMax, yMax, zMax };
    }
    
    @Override
    public ItemStack getOriginalBlock() {
        if (this.field_174879_c < 0) {
            return ItemStack.field_190927_a;
        }
        ItemStack s = ItemStack.field_190927_a;
        try {
            s = MultiblockLightningrod.instance.getStructureManual()[this.field_174879_c / 9][this.field_174879_c % 9 / 3][this.field_174879_c % 3];
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return s.func_77946_l();
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return new IFluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            if (this.field_174879_c == 4) {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v().func_177982_a(-1, 0, -1), this.func_174877_v().func_177982_a(2, 5, 2));
            }
            else {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v(), this.func_174877_v());
            }
        }
        return this.renderAABB;
    }
    
    @Nonnull
    @Override
    public FluxStorage getFluxStorage() {
        final TileEntityLightningrod master = this.master();
        if (master != null) {
            return master.energyStorage;
        }
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(@Nullable final EnumFacing facing) {
        return (this.formed && this.isEnergyPos()) ? IEEnums.SideConfig.OUTPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (this.formed && this.isEnergyPos()) {
            return this.wrapper;
        }
        return null;
    }
    
    private boolean isEnergyPos() {
        return this.field_174879_c == 10 || this.field_174879_c == 12 || this.field_174879_c == 14 || this.field_174879_c == 16;
    }
    
    static {
        size = new int[] { 3, 3, 3 };
    }
}
