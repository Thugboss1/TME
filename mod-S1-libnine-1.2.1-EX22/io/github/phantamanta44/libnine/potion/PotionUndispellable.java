// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.potion;

import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.potion.Potion;

public class PotionUndispellable extends Potion
{
    public PotionUndispellable(final boolean debuff, final int colour) {
        super(debuff, colour);
    }
    
    public List<ItemStack> getCurativeItems() {
        return Collections.emptyList();
    }
}
