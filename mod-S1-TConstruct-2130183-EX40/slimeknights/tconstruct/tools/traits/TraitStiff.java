// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitStiff extends AbstractTrait
{
    public TraitStiff() {
        super("stiff", 16777215);
    }
    
    @Override
    public void onBlock(final ItemStack tool, final EntityPlayer player, final LivingHurtEvent event) {
        event.setAmount(Math.max(1.0f, event.getAmount() - 1.0f));
    }
}
