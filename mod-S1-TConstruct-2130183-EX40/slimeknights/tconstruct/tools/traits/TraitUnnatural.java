// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraft.block.Block;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitUnnatural extends AbstractTrait
{
    public TraitUnnatural() {
        super("unnatural", TextFormatting.LIGHT_PURPLE);
    }
    
    @Override
    public void miningSpeed(final ItemStack tool, final PlayerEvent.BreakSpeed event) {
        final Block block = event.getState().func_177230_c();
        final int hlvl = tool.func_77973_b().getHarvestLevel(tool, block.getHarvestTool(event.getState()), event.getEntityPlayer(), event.getState());
        final int dif = hlvl - block.getHarvestLevel(event.getState());
        if (dif > 0) {
            event.setNewSpeed(event.getNewSpeed() + dif);
        }
    }
}
