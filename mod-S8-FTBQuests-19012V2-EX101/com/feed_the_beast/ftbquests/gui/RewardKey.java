// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public class RewardKey
{
    public final String title;
    public final Icon icon;
    public ItemStack stack;
    
    public RewardKey(final String t, final Icon i) {
        this.title = t;
        this.icon = i;
        this.stack = ItemStack.field_190927_a;
    }
    
    public RewardKey setStack(final ItemStack is) {
        this.stack = is;
        return this;
    }
    
    @Override
    public int hashCode() {
        return this.title.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RewardKey)) {
            return false;
        }
        final RewardKey e = (RewardKey)o;
        if (!this.stack.func_190926_b()) {
            return ItemStack.areItemStacksEqualUsingNBTShareTag(this.stack, e.stack);
        }
        return this.title.equals(e.title) && this.icon.equals((Object)e.icon);
    }
}
