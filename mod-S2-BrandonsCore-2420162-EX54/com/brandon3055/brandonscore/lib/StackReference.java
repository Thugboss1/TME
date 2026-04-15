// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.nbt.JsonToNBT;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.google.common.base.Objects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;

public class StackReference
{
    private ResourceLocation stack;
    protected int metadata;
    protected int stackSize;
    protected NBTTagCompound nbt;
    
    public StackReference(final String stackRegName, final int stackSize, final int metadata, final NBTTagCompound nbt) {
        this.metadata = 0;
        this.stackSize = 0;
        this.nbt = null;
        this.stack = new ResourceLocation(stackRegName);
        this.metadata = metadata;
        this.stackSize = stackSize;
        this.nbt = nbt;
        if (stackSize <= 0) {
            this.stackSize = 1;
        }
    }
    
    public StackReference(final String stackRegName, final int stackSize, final int metadata) {
        this(stackRegName, stackSize, metadata, null);
    }
    
    public StackReference(final String stackRegName, final int stackSize) {
        this(stackRegName, stackSize, 0);
    }
    
    public StackReference(final String stackRegName) {
        this(stackRegName, 1);
    }
    
    public StackReference(final ItemStack stack) {
        this(stack.func_77973_b().getRegistryName().toString(), stack.func_190916_E(), stack.func_77952_i(), stack.func_77978_p());
    }
    
    private StackReference() {
        this.metadata = 0;
        this.stackSize = 0;
        this.nbt = null;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.stack, this.stackSize, this.metadata, this.nbt });
    }
    
    public ItemStack createStack() {
        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)this.stack);
        final Block block = (Block)Block.field_149771_c.func_82594_a((Object)this.stack);
        if (item == null && block == Blocks.field_150350_a) {
            return ItemStack.field_190927_a;
        }
        ItemStack itemStack;
        if (item != null) {
            itemStack = new ItemStack(item, this.stackSize, this.metadata);
        }
        else {
            itemStack = new ItemStack(block, this.stackSize, this.metadata);
        }
        if (this.nbt != null) {
            itemStack.func_77982_d(this.nbt.func_74737_b());
        }
        return itemStack;
    }
    
    @Override
    public String toString() {
        if (this.nbt != null) {
            return this.stack + "," + this.stackSize + "," + this.metadata + "," + this.nbt.toString();
        }
        if (this.metadata != 0) {
            return this.stack + "," + this.stackSize + "," + this.metadata;
        }
        if (this.stackSize == 1) {
            return this.stack.toString();
        }
        return this.stack + "," + this.stackSize;
    }
    
    public static String stackString(final ItemStack stack) {
        return new StackReference(stack).toString();
    }
    
    public NBTTagCompound getNbt() {
        return this.nbt;
    }
    
    public void setNbt(final NBTTagCompound nbt) {
        this.nbt = nbt;
    }
    
    public int getMetadata() {
        return this.metadata;
    }
    
    public void setMetadata(final int metadata) {
        this.metadata = metadata;
    }
    
    public int getStackSize() {
        return this.stackSize;
    }
    
    public void setStack(final ResourceLocation stack) {
        this.stack = stack;
    }
    
    public static StackReference fromString(final String string) {
        if (string.contains("name:") && string.contains("size:")) {
            return fromStringOld(string);
        }
        String workString = string;
        final String splitter = ",";
        String countString = "";
        String metaString = "";
        String nbt = "";
        String stackString;
        if (!workString.contains(splitter)) {
            stackString = workString;
            workString = "";
        }
        else {
            stackString = workString.substring(0, workString.indexOf(splitter));
            workString = workString.substring(workString.indexOf(splitter) + splitter.length());
        }
        if (!stackString.contains(":")) {
            LogHelperBC.warn((Object)("StackReference: Was given an invalid stack string. String did not contain \":\" - " + string));
            return null;
        }
        if (workString.length() > 0) {
            if (!workString.contains(splitter)) {
                countString = workString;
                workString = "";
            }
            else {
                countString = workString.substring(0, workString.indexOf(splitter));
                workString = workString.substring(workString.indexOf(splitter) + splitter.length());
            }
        }
        if (workString.length() > 0) {
            if (!workString.contains(splitter)) {
                metaString = workString;
                workString = "";
            }
            else {
                metaString = workString.substring(0, workString.indexOf(splitter));
                workString = workString.substring(workString.indexOf(splitter) + splitter.length());
            }
        }
        if (workString.length() > 0) {
            nbt = workString;
        }
        int count = 1;
        int meta = 0;
        NBTTagCompound compound = null;
        if (countString.length() > 0) {
            try {
                count = Integer.parseInt(countString);
            }
            catch (final Exception e) {
                LogHelperBC.warn((Object)("StackReference: Failed to parse stack size from string - " + countString + " error: " + e.getMessage()));
            }
        }
        if (metaString.length() > 0) {
            try {
                meta = Integer.parseInt(metaString);
            }
            catch (final Exception e) {
                LogHelperBC.warn((Object)("StackReference: Failed to parse stack meta from string - " + metaString + " error: " + e.getMessage()));
            }
        }
        if (nbt.length() > 0) {
            try {
                compound = JsonToNBT.func_180713_a(nbt);
            }
            catch (final Exception e) {
                LogHelperBC.warn((Object)("StackReference: Failed to parse stack nbt from string - " + nbt + " error: " + e.getMessage()));
            }
        }
        return new StackReference(stackString, count, meta, compound);
    }
    
    private static StackReference fromStringOld(final String string) {
        if (!string.contains("name:") || !string.contains("size:") || !string.contains(",meta:") || !string.contains(",nbt:")) {
            return null;
        }
        try {
            final String name = string.substring(5, string.indexOf(",size:"));
            final int size = Integer.parseInt(string.substring(string.indexOf(",size:") + 6, string.indexOf(",meta:")));
            final int meta = Integer.parseInt(string.substring(string.indexOf(",meta:") + 6, string.indexOf(",nbt:")));
            final NBTTagCompound compound = JsonToNBT.func_180713_a(string.substring(string.indexOf(",nbt:") + 5, string.length()));
            return new StackReference(name, size, meta, compound.func_82582_d() ? null : compound);
        }
        catch (final Exception e) {
            LogHelperBC.error((Object)"An error occurred while generating a StackReference from a string");
            e.printStackTrace();
            return null;
        }
    }
}
