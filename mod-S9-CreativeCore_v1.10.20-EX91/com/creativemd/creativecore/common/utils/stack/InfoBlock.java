// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;

public class InfoBlock extends InfoStack
{
    public Block block;
    
    public InfoBlock(final Block block, final int stackSize) {
        super(stackSize);
        this.block = block;
    }
    
    public InfoBlock(final Block block) {
        this(block, 1);
    }
    
    public InfoBlock() {
    }
    
    @Override
    protected void writeToNBTExtra(final NBTTagCompound nbt) {
        final ResourceLocation location = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)this.block);
        if (location != null) {
            nbt.func_74778_a("block", location.toString());
        }
        else {
            System.out.println("Invalid InfoBlock entry. Block does not exists");
        }
    }
    
    @Override
    protected void loadFromNBTExtra(final NBTTagCompound nbt) {
        this.block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(nbt.func_74779_i("block")));
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        if (info instanceof InfoBlock) {
            return ((InfoBlock)info).block == this.block;
        }
        return info instanceof InfoItemStack && this.block == Block.func_149634_a(((InfoItemStack)info).stack.func_77973_b());
    }
    
    @Override
    public InfoStack copy() {
        return new InfoBlock(this.block, this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        return new ItemStack(this.block, stacksize);
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        return this.block == Block.func_149634_a(stack.func_77973_b());
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoBlock && ((InfoBlock)object).block == this.block;
    }
    
    @Override
    public ArrayList<ItemStack> getAllPossibleItemStacks() {
        final ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        stacks.add(new ItemStack(this.block, 1, 32767));
        return stacks;
    }
}
