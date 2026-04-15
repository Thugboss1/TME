// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class SingleStackHandler extends SingleStackHandlerBase implements INBTSerializable<NBTTagCompound>
{
    @ItemStackNonNull
    protected ItemStack curStack;
    
    public SingleStackHandler() {
        this.curStack = StackHelper.empty();
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack getStack() {
        return this.curStack;
    }
    
    @Override
    public void setStack(@ItemStackNonNull final ItemStack stack) {
        this.curStack = stack;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        if (StackHelper.isNonNull(this.curStack)) {
            this.curStack.func_77955_b(tagCompound);
            if (StackHelper.getStacksize(this.curStack) > 64) {
                tagCompound.func_74768_a("ExtendedCount", StackHelper.getStacksize(this.curStack));
            }
        }
        return tagCompound;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.curStack = StackHelper.empty();
        if (nbt.func_74764_b("id")) {
            this.curStack = StackHelper.loadFromNBT(nbt);
            if (StackHelper.isNonNull(this.curStack) && nbt.func_74764_b("ExtendedCount")) {
                StackHelper.setStackSize(this.curStack, nbt.func_74762_e("ExtendedCount"));
            }
        }
    }
}
