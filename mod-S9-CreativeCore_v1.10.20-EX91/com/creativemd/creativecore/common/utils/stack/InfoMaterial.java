// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.ArrayList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import com.creativemd.creativecore.common.utils.mc.BlockUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.material.Material;

public class InfoMaterial extends InfoStack
{
    public Material material;
    
    public InfoMaterial(final Material material, final int stackSize) {
        super(stackSize);
        this.material = material;
    }
    
    public InfoMaterial(final Material material) {
        this(material, 1);
    }
    
    public InfoMaterial() {
    }
    
    @Override
    protected void writeToNBTExtra(final NBTTagCompound nbt) {
        ResourceLocation blockName = null;
        for (final Block block : Block.field_149771_c) {
            if (block != null && block.func_176223_P().func_185904_a() == this.material) {
                blockName = block.getRegistryName();
                break;
            }
        }
        if (blockName != null) {
            nbt.func_74778_a("material", blockName.toString());
        }
    }
    
    @Override
    protected void loadFromNBTExtra(final NBTTagCompound nbt) {
        final Block block = Block.func_149684_b(nbt.func_74779_i("material"));
        if (block != null) {
            this.material = block.func_176223_P().func_185904_a();
        }
    }
    
    public IBlockState getBlockState(final ItemStack stack) {
        return BlockUtils.getState(stack);
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        if (info instanceof InfoMaterial) {
            return ((InfoMaterial)info).material == this.material;
        }
        if (info instanceof InfoBlock) {
            return ((InfoBlock)info).block.func_176223_P().func_185904_a() == this.material;
        }
        return info instanceof InfoItemStack && this.getBlockState(((InfoItemStack)info).stack).func_185904_a() == this.material;
    }
    
    @Override
    public InfoStack copy() {
        return new InfoMaterial(this.material, this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        for (final Block block : Block.field_149771_c) {
            if (block != null && block.func_176223_P().func_185904_a() == this.material) {
                final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                try {
                    block.func_149666_a((CreativeTabs)InfoMaterial.displayOnCreativeTab.get(block), (NonNullList)stacks);
                    if (!stacks.isEmpty() && !((ItemStack)stacks.get(0)).func_190926_b()) {
                        return ((ItemStack)stacks.get(0)).func_77946_l();
                    }
                    continue;
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        return this.getBlockState(stack).func_185904_a() == this.material;
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoMaterial && ((InfoMaterial)object).material == this.material;
    }
    
    @Override
    public ArrayList<ItemStack> getAllPossibleItemStacks() {
        final ArrayList<ItemStack> result = new ArrayList<ItemStack>();
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Block block : Block.field_149771_c) {
            try {
                block.func_149666_a((CreativeTabs)InfoMaterial.displayOnCreativeTab.get(block), (NonNullList)stacks);
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        for (int i = 0; i < stacks.size(); ++i) {
            if (this.isInstanceIgnoreSize((ItemStack)stacks.get(i))) {
                result.add((ItemStack)stacks.get(i));
            }
        }
        return result;
    }
}
