// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.liquid.ILiquidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import stanhebben.zenscript.annotations.ZenMethod;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;
import com.rwtema.extrautils2.api.machine.MachineSlot;

@ZenRegister
@ZenClass("extrautilities2.Tweaker.IMachineSlot")
public class IMachineSlot extends ObjWrapper<MachineSlot<?>>
{
    public IMachineSlot(final MachineSlot<?> object) {
        super(object);
    }
    
    @ZenMethod
    public static IMachineSlot newItemStackSlot(final String name) {
        return new IMachineSlot(new MachineSlotItem(name));
    }
    
    @ZenMethod
    public static IMachineSlot newItemStackSlot(final String name, final int stackCapacity) {
        return new IMachineSlot(new MachineSlotItem(name, stackCapacity));
    }
    
    @ZenMethod
    public static IMachineSlot newItemStackSlot(final String name, final boolean optional) {
        return new IMachineSlot(new MachineSlotItem(name, optional, 64));
    }
    
    @ZenMethod
    public static IMachineSlot newItemStackSlot(final String name, final boolean optional, final int stackCapacity) {
        return new IMachineSlot(new MachineSlotItem(name, optional, stackCapacity));
    }
    
    @ZenMethod
    public static IMachineSlot newItemStackSlot(final String name, final int color, final boolean optional, final String backgroundTexture, final int stackCapacity) {
        return new IMachineSlot(new MachineSlotItem(name, color, optional, backgroundTexture, stackCapacity));
    }
    
    @ZenMethod
    public static IMachineSlot newFluidSlot(final String name) {
        return new IMachineSlot(new MachineSlotFluid(name));
    }
    
    @ZenMethod
    public static IMachineSlot newFluidSlot(final String name, final int stackCapacity, final ILiquidStack filterStack) {
        return new IMachineSlot(new MachineSlotFluid(name, stackCapacity, XUTweaker.createFluidStack(filterStack)));
    }
    
    @ZenMethod
    public static IMachineSlot newFluidSlot(final String name, final int stackCapacity, final boolean optional, final ILiquidStack filterStack) {
        return new IMachineSlot(new MachineSlotFluid(name, stackCapacity, optional, XUTweaker.createFluidStack(filterStack)));
    }
    
    @ZenMethod
    public static IMachineSlot newFluidSlot(final String name, final int stackCapacity, final int color, final boolean optional, final ILiquidStack filterStack) {
        return new IMachineSlot(new MachineSlotFluid(name, stackCapacity, color, optional, XUTweaker.createFluidStack(filterStack)));
    }
    
    @ZenMethod
    public static IMachineSlot newFluidSlot(final String name, final int stackCapacity) {
        return new IMachineSlot(new MachineSlotFluid(name, stackCapacity));
    }
    
    @ZenGetter("name")
    public String getName() {
        return ((MachineSlot)this.object).name;
    }
    
    @ZenGetter("optional")
    public boolean isOptional() {
        return ((MachineSlot)this.object).optional;
    }
    
    @ZenGetter("capacity")
    public int getCapacity() {
        return ((MachineSlot)this.object).stackCapacity;
    }
}
