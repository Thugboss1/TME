// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.player.PlayerEvent;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitStonebound extends AbstractTrait
{
    public TraitStonebound() {
        super("stonebound", TextFormatting.DARK_GRAY);
    }
    
    private double calcBonus(final ItemStack tool) {
        final int durability = ToolHelper.getCurrentDurability(tool);
        final int maxDurability = ToolHelper.getMaxDurability(tool);
        return Math.log((maxDurability - durability) / 72.0 + 1.0) * 2.0;
    }
    
    @Override
    public void miningSpeed(final ItemStack tool, final PlayerEvent.BreakSpeed event) {
        if (ToolHelper.isToolEffective2(tool, event.getState())) {
            event.setNewSpeed((float)(event.getNewSpeed() + this.calcBonus(tool)));
        }
    }
    
    @Override
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getModifierIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, Util.df.format(this.calcBonus(tool))));
    }
}
