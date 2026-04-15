// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.item.ItemBlock;
import java.util.Locale;
import com.rwtema.extrautils2.backend.MultiBlockStateBuilder;
import com.rwtema.extrautils2.backend.XUItemBlock;
import java.util.List;
import com.rwtema.extrautils2.backend.XUBlock;

public class MultiBlockEntry<T extends XUBlock> extends Entry<List<T>>
{
    public Class<? extends XUItemBlock> xuItemBlockClass;
    MultiBlockStateBuilder<T> builder;
    T mainBlock;
    XUItemBlock mainItem;
    
    public MultiBlockEntry(final MultiBlockStateBuilder<T> builder, final String name) {
        super(name);
        this.xuItemBlockClass = XUItemBlock.class;
        this.builder = builder;
    }
    
    public <S extends MultiBlockEntry<T>> S setItemBlockClass(final Class<? extends XUItemBlock> xuItemBlockClass) {
        this.xuItemBlockClass = xuItemBlockClass;
        return (S)this;
    }
    
    public List<T> initValue() {
        return this.builder.createBlocks(null);
    }
    
    @Override
    public void preInitRegister() {
        for (int i = 0; i < ((List)this.value).size(); ++i) {
            final T t = ((List)this.value).get(i);
            if (i == 0) {
                t.setBlockName("extrautils2:" + this.name.toLowerCase(Locale.ENGLISH));
                final Pair<T, ItemBlock> tItemBlockPair = BlockEntry.registerBlockItemCombo(t, this.xuItemBlockClass, this.name);
                this.mainBlock = (T)tItemBlockPair.getLeft();
                this.mainItem = (XUItemBlock)tItemBlockPair.getRight();
            }
            else {
                t.setBlockName("extrautils2:" + this.name.toLowerCase(Locale.ENGLISH) + "." + i);
                this.xuItemBlockClass = XUItemBlock.class;
                BlockEntry.registerBlockItemCombo(t, null, this.name + "_" + i);
            }
        }
    }
    
    @Override
    public ItemStack newStack(final int amount, final int meta) {
        return new ItemStack((Item)this.mainItem, amount, meta);
    }
}
