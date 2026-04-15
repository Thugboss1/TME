// 
// Decompiled by Procyon v0.6.0
// 

package forestry.food.items;

import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import forestry.core.items.ItemForestryFood;

public class ItemAmbrosia extends ItemForestryFood
{
    public ItemAmbrosia() {
        super(8, 0.6f);
        this.func_77848_i();
        final PotionEffect potionEffect = new PotionEffect(MobEffects.field_76428_l, 40, 0);
        this.func_185070_a(potionEffect, 1.0f);
    }
    
    public boolean func_77636_d(final ItemStack itemstack) {
        return true;
    }
}
