// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import mekanism.common.base.target.Target;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashSet;
import mekanism.common.base.target.GasHandlerTarget;
import mekanism.api.gas.IGasItem;
import net.minecraft.item.ItemStack;
import mekanism.api.gas.GasStack;
import mekanism.common.config.MekanismConfig;
import mekanism.api.gas.Gas;
import java.util.function.Predicate;
import mekanism.api.gas.GasTank;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.tileentity.TileEntity;
import java.util.EnumSet;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.capabilities.Capabilities;
import mekanism.api.gas.IGasHandler;
import net.minecraft.util.EnumFacing;
import java.util.Set;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public final class GasUtils
{
    public static IGasHandler[] getConnectedAcceptors(final BlockPos pos, final World world, final Set<EnumFacing> sides) {
        final IGasHandler[] acceptors = { null, null, null, null, null, null };
        EmitUtils.forEachSide(world, pos, sides, (tile, side) -> acceptors[side.ordinal()] = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.GAS_HANDLER_CAPABILITY, side.func_176734_d()));
        return acceptors;
    }
    
    public static IGasHandler[] getConnectedAcceptors(final BlockPos pos, final World world) {
        return getConnectedAcceptors(pos, world, EnumSet.allOf(EnumFacing.class));
    }
    
    public static boolean isValidAcceptorOnSide(final TileEntity tile, final EnumFacing side) {
        return !CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d()) && CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GAS_HANDLER_CAPABILITY, side.func_176734_d());
    }
    
    public static void clearIfInvalid(final GasTank tank, final Predicate<Gas> isValid) {
        if (MekanismConfig.current().general.voidInvalidGases.val()) {
            final Gas gas = tank.getGasType();
            if (gas != null && !isValid.test(gas)) {
                tank.setGas(null);
            }
        }
    }
    
    public static GasStack removeGas(final ItemStack itemStack, final Gas type, final int amount) {
        if (itemStack.func_190926_b() || !(itemStack.func_77973_b() instanceof IGasItem)) {
            return null;
        }
        final IGasItem item = (IGasItem)itemStack.func_77973_b();
        if ((type != null && item.getGas(itemStack) != null && item.getGas(itemStack).getGas() != type) || !item.canProvideGas(itemStack, type)) {
            return null;
        }
        return item.removeGas(itemStack, amount);
    }
    
    public static int addGas(final ItemStack itemStack, final GasStack stack) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IGasItem && ((IGasItem)itemStack.func_77973_b()).canReceiveGas(itemStack, stack.getGas())) {
            return ((IGasItem)itemStack.func_77973_b()).addGas(itemStack, stack.copy());
        }
        return 0;
    }
    
    public static int emit(final GasStack stack, final TileEntity from, final Set<EnumFacing> sides) {
        if (stack == null || stack.amount == 0) {
            return 0;
        }
        final GasHandlerTarget target = new GasHandlerTarget(stack);
        EmitUtils.forEachSide(from.func_145831_w(), from.func_174877_v(), sides, (acceptor, side) -> {
            final EnumFacing accessSide = side.func_176734_d();
            CapabilityUtils.runIfCap((ICapabilityProvider)acceptor, Capabilities.GAS_HANDLER_CAPABILITY, accessSide, handler -> {
                if (handler.canReceiveGas(accessSide, stack.getGas())) {
                    ((Target<IGasHandler, TYPE, EXTRA>)target).addHandler(accessSide, handler);
                }
            });
            return;
        });
        final int curHandlers = ((Target<IGasHandler, TYPE, EXTRA>)target).getHandlers().size();
        if (curHandlers > 0) {
            final Set<GasHandlerTarget> targets = new HashSet<GasHandlerTarget>();
            targets.add(target);
            return EmitUtils.sendToAcceptors(targets, curHandlers, stack.amount, stack);
        }
        return 0;
    }
    
    public static void writeSustainedData(final GasTank gasTank, final ItemStack itemStack) {
        if (gasTank.stored != null && gasTank.stored.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "gasStored", gasTank.stored.write(new NBTTagCompound()));
        }
    }
    
    public static void readSustainedData(final GasTank gasTank, final ItemStack itemStack) {
        if (ItemDataUtils.hasData(itemStack, "gasStored")) {
            gasTank.stored = GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "gasStored"));
        }
        else {
            gasTank.stored = null;
        }
    }
}
