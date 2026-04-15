// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.filter;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.EntityList;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

public class ItemStackFilter extends AbstractFilter<Entity>
{
    public ItemStackFilter(final int locX, final int locY, final int sizeX, final int sizeY) {
        super(locX, locY, sizeX, sizeY);
    }
    
    @Override
    public boolean acceptsInput(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean matches(final Entity entity) {
        boolean isEmpty = true;
        for (final IFilter.GhostSlot stack : this.getFilter()) {
            if (!stack.getStack().func_190926_b()) {
                isEmpty = false;
            }
        }
        if (isEmpty) {
            return false;
        }
        for (final IFilter.GhostSlot stack : this.getFilter()) {
            if (entity instanceof EntityItem && stack.getStack().func_77969_a(((EntityItem)entity).func_92059_d())) {
                return true;
            }
            if (entity instanceof EntityLiving && stack.getStack().func_77973_b().equals(ItemRegistry.mobImprisonmentToolItem) && ItemRegistry.mobImprisonmentToolItem.containsEntity(stack.getStack()) && EntityList.func_191301_a(entity).toString().equalsIgnoreCase(ItemRegistry.mobImprisonmentToolItem.getID(stack.getStack()))) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean matches(final ItemStack itemStack) {
        boolean isEmpty = true;
        for (final IFilter.GhostSlot stack : this.getFilter()) {
            if (!stack.getStack().func_190926_b()) {
                isEmpty = false;
            }
        }
        if (isEmpty) {
            return false;
        }
        for (final IFilter.GhostSlot stack : this.getFilter()) {
            if (itemStack.func_77969_a(stack.getStack())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean matches(final FluidStack fluidStack) {
        boolean isEmpty = true;
        for (final IFilter.GhostSlot stack : this.getFilter()) {
            if (!stack.getStack().func_190926_b()) {
                isEmpty = false;
            }
        }
        if (isEmpty) {
            return false;
        }
        for (final IFilter.GhostSlot stack : this.getFilter()) {
            final FluidStack original = FluidUtil.getFluidContained(stack.getStack());
            if (original != null && original.isFluidEqual(fluidStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void setFilter(final int slot, final ItemStack stack) {
        if (slot >= 0 && slot < this.getFilter().length) {
            this.getFilter()[slot].setStack(stack);
        }
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        for (int i = 0; i < this.getFilter().length; ++i) {
            if (!this.getFilter()[i].getStack().func_190926_b()) {
                compound.func_74782_a(String.valueOf(i), (NBTBase)this.getFilter()[i].getStack().serializeNBT());
            }
        }
        return compound;
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        for (int i = 0; i < this.getFilter().length; ++i) {
            if (nbt.func_74764_b(String.valueOf(i))) {
                this.getFilter()[i].setStack(new ItemStack(nbt.func_74775_l(String.valueOf(i))));
            }
            else {
                this.getFilter()[i].setStack(ItemStack.field_190927_a);
            }
        }
    }
}
