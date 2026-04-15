// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.compat.mekanism;

import mekanism.common.item.ItemBlockGasTank;
import mekanism.common.MekanismBlocks;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import net.minecraft.util.EnumFacing;
import mekanism.api.gas.IGasHandler;
import java.util.function.Supplier;
import com.supermartijn642.trashcans.filter.ItemFilter;
import java.util.ArrayList;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.IGasItem;
import net.minecraft.item.ItemStack;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import com.supermartijn642.trashcans.filter.IFilterManager;
import com.supermartijn642.trashcans.filter.LiquidTrashCanFilters;

public class MekanismCompatOn extends MekanismCompatOff
{
    public MekanismCompatOn() {
        LiquidTrashCanFilters.register(new GasFilterManager(), "gas");
    }
    
    @Override
    public boolean isInstalled() {
        return true;
    }
    
    @Override
    public Capability<?> getGasHandlerCapability() {
        return (Capability<?>)Capabilities.GAS_HANDLER_CAPABILITY;
    }
    
    @Override
    public boolean doesItemHaveGasStored(final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof IGasItem)) {
            return false;
        }
        final IGasItem item = (IGasItem)stack.func_77973_b();
        return item.getGas(stack) != null && item.getGas(stack).amount > 0;
    }
    
    @Override
    public boolean drainGasFromItem(final ItemStack stack) {
        if (stack.func_77973_b() instanceof IGasItem) {
            final IGasItem item = (IGasItem)stack.func_77973_b();
            item.setGas(stack, (GasStack)null);
        }
        return false;
    }
    
    @Override
    public <R> R getGasHandler(final ArrayList<ItemFilter> filters, final Supplier<Boolean> whitelist) {
        return (R)new IGasHandler() {
            public int receiveGas(final EnumFacing enumFacing, final GasStack gasStack, final boolean b) {
                return gasStack.amount;
            }
            
            public GasStack drawGas(final EnumFacing enumFacing, final int i, final boolean b) {
                return null;
            }
            
            public boolean canReceiveGas(final EnumFacing enumFacing, final Gas gas) {
                return true;
            }
            
            public boolean canDrawGas(final EnumFacing enumFacing, final Gas gas) {
                return false;
            }
            
            public GasTankInfo[] getTankInfo() {
                return new GasTankInfo[] { (GasTankInfo)new GasTankInfo() {
                        public GasStack getGas() {
                            return null;
                        }
                        
                        public int getStored() {
                            return 0;
                        }
                        
                        public int getMaxGas() {
                            return Integer.MAX_VALUE;
                        }
                    } };
            }
        };
    }
    
    @Override
    public boolean isGasStack(final Object obj) {
        return obj instanceof GasStack;
    }
    
    @Override
    public ItemStack getChemicalTankForGasStack(final Object gasStack) {
        final ItemStack stack = new ItemStack(MekanismBlocks.GasTank);
        if (stack.func_77973_b() instanceof IGasItem) {
            final IGasItem gasTank = (IGasItem)stack.func_77973_b();
            final GasStack gas = ((GasStack)gasStack).copy();
            gas.amount = gasTank.getMaxGas(stack);
            gasTank.setGas(stack, gas);
        }
        return stack;
    }
}
