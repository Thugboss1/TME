// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.contents;

import net.minecraft.item.ItemStack;
import appeng.api.implementations.guiobjects.IGuiItemObject;

public class QuartzKnifeObj implements IGuiItemObject
{
    private final ItemStack is;
    
    public QuartzKnifeObj(final ItemStack o) {
        this.is = o;
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.is;
    }
}
