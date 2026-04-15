// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import WayofTime.bloodmagic.util.SigilFluidWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.capability.wrappers.BlockWrapper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.capability.wrappers.BlockLiquidWrapper;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.capability.wrappers.FluidBlockWrapper;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import WayofTime.bloodmagic.util.ISigilFluidItem;

public abstract class ItemSigilFluidBase extends ItemSigilBase implements ISigilFluidItem
{
    public final FluidStack sigilFluid;
    
    public ItemSigilFluidBase(final String name, final int lpUsed, final FluidStack fluid) {
        super(name, lpUsed);
        this.sigilFluid = fluid;
    }
    
    public ItemSigilFluidBase(final String name, final FluidStack fluid) {
        super(name);
        this.sigilFluid = fluid;
    }
    
    public ItemSigilFluidBase(final String name) {
        super(name);
        this.sigilFluid = null;
    }
    
    @Nullable
    protected IFluidHandler getFluidHandler(final World world, final BlockPos blockPos, @Nullable final EnumFacing side) {
        final IBlockState state = world.func_180495_p(blockPos);
        final Block block = state.func_177230_c();
        final TileEntity tile = world.func_175625_s(blockPos);
        if (tile != null) {
            final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side);
            if (handler != null) {
                return handler;
            }
        }
        if (block instanceof IFluidBlock) {
            return (IFluidHandler)new FluidBlockWrapper((IFluidBlock)block, world, blockPos);
        }
        if (block instanceof BlockLiquid) {
            return (IFluidHandler)new BlockLiquidWrapper((BlockLiquid)block, world, blockPos);
        }
        return null;
    }
    
    protected boolean tryInsertSigilFluid(final IFluidHandler destination, final boolean doTransfer) {
        return destination != null && destination.fill(this.sigilFluid, doTransfer) > 0;
    }
    
    protected boolean tryRemoveFluid(final IFluidHandler source, final int amount, final boolean doTransfer) {
        return source != null && source.drain(amount, doTransfer) != null;
    }
    
    protected boolean tryPlaceSigilFluid(final EntityPlayer player, final World world, final BlockPos blockPos) {
        if (world == null || blockPos == null) {
            return false;
        }
        final Fluid fluid = this.sigilFluid.getFluid();
        if (!fluid.canBePlacedInWorld()) {
            return false;
        }
        final IBlockState state = world.func_180495_p(blockPos);
        final Material mat = state.func_185904_a();
        final boolean isDestSolid = mat.func_76220_a();
        final boolean isDestReplaceable = state.func_177230_c().func_176200_f((IBlockAccess)world, blockPos);
        if (!world.func_175623_d(blockPos) && isDestSolid && !isDestReplaceable) {
            return false;
        }
        if (world.field_73011_w.func_177500_n() && fluid.doesVaporize(this.sigilFluid)) {
            fluid.vaporize(player, world, blockPos, this.sigilFluid);
            return true;
        }
        final Block block = fluid.getBlock();
        IFluidHandler handler;
        if (block instanceof IFluidBlock) {
            handler = (IFluidHandler)new FluidBlockWrapper((IFluidBlock)block, world, blockPos);
        }
        else if (block instanceof BlockLiquid) {
            handler = (IFluidHandler)new BlockLiquidWrapper((BlockLiquid)block, world, blockPos);
        }
        else {
            handler = (IFluidHandler)new BlockWrapper(block, world, blockPos);
        }
        return this.tryInsertSigilFluid(handler, true);
    }
    
    @Override
    public FluidStack getFluid(final ItemStack sigil) {
        return this.sigilFluid;
    }
    
    @Override
    public int getCapacity(final ItemStack sigil) {
        return 0;
    }
    
    @Override
    public FluidStack drain(final ItemStack sigil, final int maxDrain, final boolean doDrain) {
        final Binding binding = this.getBinding(sigil);
        if (binding == null) {
            return null;
        }
        final SoulNetwork network = NetworkHelper.getSoulNetwork(binding);
        if (network.getCurrentEssence() < this.getLpUsed()) {
            network.causeNausea();
            return null;
        }
        if (doDrain) {
            network.syphon(SoulTicket.item(sigil, this.getLpUsed()));
        }
        return this.sigilFluid;
    }
    
    @Override
    public int fill(final ItemStack sigil, final FluidStack resource, final boolean doFill) {
        return 0;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new SigilFluidWrapper(stack, this);
    }
}
