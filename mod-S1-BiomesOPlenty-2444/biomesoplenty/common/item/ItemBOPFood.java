// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemFood;

public class ItemBOPFood extends ItemFood
{
    public int eatDuration;
    
    public ItemBOPFood(final int amount, final float saturation, final int eatDuration) {
        super(amount, saturation, false);
        this.eatDuration = eatDuration;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return this.eatDuration;
    }
}
