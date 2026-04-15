// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitDepthdigger extends AbstractTrait
{
    public TraitDepthdigger() {
        super("depthdigger", 16777215);
    }
    
    @Override
    public void miningSpeed(final ItemStack tool, final PlayerEvent.BreakSpeed event) {
        int y = event.getPos().func_177956_o();
        y = 72 - y;
        if (y > 0) {
            event.setNewSpeed(event.getNewSpeed() + y / 30.0f);
        }
    }
}
