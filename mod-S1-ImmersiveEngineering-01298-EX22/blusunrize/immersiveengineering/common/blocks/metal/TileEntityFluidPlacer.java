// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.IEEnums;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.IFluidBlock;
import java.util.Iterator;
import java.util.Set;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import net.minecraft.util.SoundEvent;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.util.SoundCategory;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import java.util.Queue;
import java.util.TreeMap;
import net.minecraft.util.math.BlockPos;
import java.util.HashSet;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityFluidPlacer extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IConfigurableSides, IEBlockInterfaces.IBlockOverlayText
{
    public int[] sideConfig;
    public FluidTank tank;
    private int tickCount;
    HashSet<BlockPos> checkedPositions;
    TreeMap<Integer, Queue<BlockPos>> layeredPlacementQueue;
    HashSet<BlockPos> tempFluids;
    
    public TileEntityFluidPlacer() {
        this.sideConfig = new int[] { 1, 0, 1, 1, 1, 1 };
        this.tank = new FluidTank(4000);
        this.tickCount = 0;
        this.checkedPositions = new HashSet<BlockPos>();
        this.layeredPlacementQueue = new TreeMap<Integer, Queue<BlockPos>>();
        this.tempFluids = new HashSet<BlockPos>();
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K || this.func_145831_w().func_175687_A(this.func_174877_v()) != 0) {
            return;
        }
        if (this.tickCount % 16 == 0) {
            if (this.tickCount % 512 == 0) {
                this.prepareAreaCheck();
            }
            if (this.tank.getFluidAmount() >= 1000 && this.tank.getFluid().getFluid().getBlock() != null && !this.layeredPlacementQueue.isEmpty()) {
                final Queue<BlockPos> lowestLayer = this.layeredPlacementQueue.firstEntry().getValue();
                if (lowestLayer == null || lowestLayer.isEmpty()) {
                    this.layeredPlacementQueue.pollFirstEntry();
                }
                else {
                    final BlockPos targetPos = lowestLayer.poll();
                    final IBlockState state = this.func_145831_w().func_180495_p(targetPos);
                    if ((state.func_177230_c().isAir(state, (IBlockAccess)this.func_145831_w(), targetPos) || !state.func_185904_a().func_76220_a()) && !this.isFullFluidBlock(targetPos, state) && tryPlaceFluid(null, this.func_145831_w(), this.tank.getFluid(), targetPos)) {
                        this.tank.drain(1000, true);
                        this.addConnectedSpaces(targetPos);
                        this.handleTempFluids();
                    }
                }
            }
        }
        ++this.tickCount;
    }
    
    public static boolean tryPlaceFluid(@Nullable final EntityPlayer player, final World worldIn, final FluidStack fluidStack, final BlockPos pos) {
        if (worldIn == null || fluidStack == null || pos == null) {
            return false;
        }
        final Fluid fluid = fluidStack.getFluid();
        if (fluid == null || !fluid.canBePlacedInWorld()) {
            return false;
        }
        final IBlockState destBlockState = worldIn.func_180495_p(pos);
        final Material destMaterial = destBlockState.func_185904_a();
        final boolean isDestNonSolid = !destMaterial.func_76220_a();
        final boolean isDestReplaceable = destBlockState.func_177230_c().func_176200_f((IBlockAccess)worldIn, pos);
        if (!worldIn.func_175623_d(pos) && !isDestNonSolid && !isDestReplaceable) {
            return false;
        }
        if (worldIn.field_73011_w.func_177500_n() && fluid.doesVaporize(fluidStack)) {
            fluid.vaporize(player, worldIn, pos, fluidStack);
        }
        else {
            if (!worldIn.field_72995_K && (isDestNonSolid || isDestReplaceable) && !destMaterial.func_76224_d()) {
                worldIn.func_175655_b(pos, true);
            }
            final SoundEvent soundevent = fluid.getEmptySound(fluidStack);
            worldIn.func_184133_a(player, pos, soundevent, SoundCategory.BLOCKS, 1.0f, 1.0f);
            final IBlockState fluidBlockState = fluid.getBlock().func_176223_P();
            worldIn.func_180501_a(pos, fluidBlockState, 11);
        }
        return true;
    }
    
    private void prepareAreaCheck() {
        this.checkedPositions.clear();
        this.layeredPlacementQueue.clear();
        this.tempFluids.clear();
        this.addConnectedSpaces(this.func_174877_v());
        this.handleTempFluids();
    }
    
    private Queue<BlockPos> getQueueForYLevel(final int yLevel) {
        Queue<BlockPos> queue = this.layeredPlacementQueue.get(yLevel);
        if (queue == null) {
            queue = new LinkedList<BlockPos>();
            this.layeredPlacementQueue.put(yLevel, queue);
        }
        return queue;
    }
    
    private void addConnectedSpaces(final BlockPos pos) {
        for (final EnumFacing facing : EnumFacing.values()) {
            if (facing != EnumFacing.UP && (pos != this.func_174877_v() || this.sideConfig[facing.ordinal()] == 1)) {
                this.addToQueue(pos.func_177972_a(facing));
            }
        }
    }
    
    private void addToQueue(final BlockPos pos) {
        if (pos.func_177956_o() >= 0 && pos.func_177956_o() <= 255 && this.checkedPositions.add(pos) && pos.func_177951_i((Vec3i)this.func_174877_v()) < 4096.0 && this.func_145831_w().func_175667_e(pos)) {
            final IBlockState state = this.func_145831_w().func_180495_p(pos);
            if (this.tank.getFluid() != null && this.tank.getFluid().getFluid() == FluidRegistry.lookupFluidForBlock(state.func_177230_c())) {
                this.tempFluids.add(pos);
            }
            if ((state.func_177230_c().isAir(state, (IBlockAccess)this.func_145831_w(), pos) || !state.func_185904_a().func_76220_a()) && !this.isFullFluidBlock(pos, state)) {
                this.getQueueForYLevel(pos.func_177956_o()).add(pos);
            }
        }
    }
    
    private void handleTempFluids() {
        final Set<BlockPos> tempFluidsCopy = this.tempFluids;
        this.tempFluids = new HashSet<BlockPos>();
        for (final BlockPos pos : tempFluidsCopy) {
            this.addConnectedSpaces(pos);
        }
    }
    
    private boolean isFullFluidBlock(final BlockPos pos, final IBlockState state) {
        if (state.func_177230_c() instanceof IFluidBlock) {
            return Math.abs(((IFluidBlock)state.func_177230_c()).getFilledPercentage(this.func_145831_w(), pos)) == 1.0f;
        }
        return state.func_177230_c() instanceof BlockLiquid && state.func_177230_c().func_176201_c(state) == 0;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.sideConfig = nbt.func_74759_k("sideConfig");
        if (this.sideConfig == null || this.sideConfig.length != 6) {
            this.sideConfig = new int[] { 1, 0, 1, 1, 1, 1 };
        }
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        if (descPacket) {
            this.markContainingBlockForUpdate(null);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74783_a("sideConfig", this.sideConfig);
        nbt.func_74782_a("tank", (NBTBase)this.tank.writeToNBT(new NBTTagCompound()));
    }
    
    public IEEnums.SideConfig getSideConfig(final int side) {
        return (side >= 0 && side < 6) ? IEEnums.SideConfig.values()[this.sideConfig[side] + 1] : IEEnums.SideConfig.NONE;
    }
    
    public boolean toggleSide(final int side, final EntityPlayer p) {
        final int[] sideConfig = this.sideConfig;
        ++sideConfig[side];
        if (this.sideConfig[side] > 1) {
            this.sideConfig[side] = -1;
        }
        this.prepareAreaCheck();
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
        this.func_145831_w().func_175641_c(this.func_174877_v(), this.func_145838_q(), 0, 0);
        return true;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && (facing == null || this.sideConfig[facing.ordinal()] == 0)) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && (facing == null || this.sideConfig[facing.ordinal()] == 0)) {
            return (T)this.tank;
        }
        return super.getCapability(capability, facing);
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (hammer && Config.IEConfig.colourblindSupport) {
            final int i = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.ordinal())];
            final int j = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.func_176734_d().ordinal())];
            return new String[] { I18n.func_135052_a("desc.immersiveengineering.info.blockSide.facing", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectFluid." + i, new Object[0]), I18n.func_135052_a("desc.immersiveengineering.info.blockSide.opposite", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectFluid." + j, new Object[0]) };
        }
        return null;
    }
    
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
}
