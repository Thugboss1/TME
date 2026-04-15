// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.item.ItemStack;
import appeng.api.util.AEColor;
import net.minecraft.client.renderer.color.IItemColor;

public class StaticItemColor implements IItemColor
{
    private final AEColor color;
    
    public StaticItemColor(final AEColor color) {
        this.color = color;
    }
    
    public int func_186726_a(final ItemStack stack, final int tintIndex) {
        return this.color.getVariantByTintIndex(tintIndex);
    }
}
