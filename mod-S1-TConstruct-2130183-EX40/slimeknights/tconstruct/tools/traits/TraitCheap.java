// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitCheap extends AbstractTrait
{
    public TraitCheap() {
        super("cheap", TextFormatting.DARK_GRAY);
    }
    
    @Override
    public int onToolHeal(final ItemStack tool, final int amount, final int newAmount, final EntityLivingBase entity) {
        return newAmount + amount * 5 / 100;
    }
}
