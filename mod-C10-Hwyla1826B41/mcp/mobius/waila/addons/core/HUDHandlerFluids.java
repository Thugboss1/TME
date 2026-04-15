// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.core;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.block.state.IBlockState;
import mcp.mobius.waila.utils.ModIdentification;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import com.google.common.base.Strings;
import mcp.mobius.waila.api.impl.ConfigHandler;
import net.minecraftforge.fluids.FluidStack;
import mcp.mobius.waila.config.FormattingConfig;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;

public class HUDHandlerFluids implements IWailaDataProvider
{
    static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    @Override
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return getStackFromLiquid(accessor.getBlockState(), accessor);
    }
    
    @Nonnull
    @Override
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final Fluid fluid = getFluidFromBlock(accessor.getBlockState());
        if (fluid == null) {
            return currenttip;
        }
        String name = null;
        final String displayName = String.format(FormattingConfig.fluidFormat, fluid.getLocalizedName(new FluidStack(fluid, 1000)));
        if (displayName != null && !displayName.endsWith("Unnamed")) {
            name = displayName;
        }
        if (name != null) {
            currenttip.add("§r" + name);
        }
        if (currenttip.isEmpty()) {
            currenttip.add("§r" + String.format(FormattingConfig.fluidFormat, "< Unnamed >"));
        }
        else if (ConfigHandler.instance().getConfig("general", "waila.cfg.metadata", true) && !Strings.isNullOrEmpty(FormattingConfig.metaFormat)) {
            currenttip.add(String.format(FormattingConfig.metaFormat, accessor.getBlock().getRegistryName().toString(), accessor.getMetadata()));
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public List<String> getWailaTail(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final Fluid fluid = getFluidFromBlock(accessor.getBlockState());
        if (fluid == null) {
            return currenttip;
        }
        final String modName = ModIdentification.findModContainer(FluidRegistry.getDefaultFluidName(fluid).split(":")[0]).getName();
        if (!Strings.isNullOrEmpty(FormattingConfig.modNameFormat) && !Strings.isNullOrEmpty(modName)) {
            currenttip.add(String.format(FormattingConfig.modNameFormat, modName));
        }
        return currenttip;
    }
    
    @Nonnull
    private static ItemStack getStackFromLiquid(final IBlockState state, final IWailaDataAccessor accessor) {
        final IFluidHandler fluidHandler = FluidUtil.getFluidHandler(accessor.getWorld(), accessor.getPosition(), accessor.getSide());
        if (fluidHandler == null) {
            return ItemStack.field_190927_a;
        }
        final FluidStack stack = fluidHandler.drain(1000, false);
        if (stack == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack bucket = FluidUtil.getFilledBucket(stack);
        if (!bucket.func_190926_b()) {
            return bucket;
        }
        final FluidActionResult result = FluidUtil.tryFillContainer(new ItemStack(Items.field_151133_ar), fluidHandler, 1, (EntityPlayer)null, false);
        return result.isSuccess() ? result.getResult() : ItemStack.field_190927_a;
    }
    
    @Nullable
    private static Fluid getFluidFromBlock(final IBlockState state) {
        Fluid fluid = null;
        if (state.func_177230_c() instanceof BlockLiquid) {
            final Block fluidBlock = (Block)BlockLiquid.func_176363_b(state.func_185904_a());
            fluid = ((fluidBlock == Blocks.field_150355_j) ? FluidRegistry.WATER : FluidRegistry.LAVA);
        }
        else if (state.func_177230_c() instanceof IFluidBlock) {
            fluid = ((IFluidBlock)state.func_177230_c()).getFluid();
        }
        return fluid;
    }
    
    static {
        INSTANCE = new HUDHandlerFluids();
    }
}
