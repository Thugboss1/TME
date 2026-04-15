// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.items.ItemEnderShard;

public class ItemEnderShardEntry extends ItemClassEntry<ItemEnderShard>
{
    public ItemEnderShardEntry() {
        super(ItemEnderShard.class);
    }
    
    @Override
    public void addRecipes() {
        this.addShapeless("ender_shard", this.newStack(8), Items.field_151079_bi, XU2Entries.itemGlassCutter.newWildcardStack());
    }
    
    public List<ItemStack> anySizeStack() {
        final ItemStack[] stack = new ItemStack[8];
        for (int i = 0; i < 8; ++i) {
            stack[i] = this.newStack(i + 1);
            if (i != 0) {
                final NBTTagCompound tags = new NBTTagCompound();
                tags.func_74768_a("I", i);
                stack[i].func_77982_d(tags);
                ItemStackHelper.addLore(stack[i], Lang.translatePrefix("(Any size stack can be used.)"));
            }
        }
        return (List<ItemStack>)ImmutableList.copyOf((Object[])stack);
    }
}
