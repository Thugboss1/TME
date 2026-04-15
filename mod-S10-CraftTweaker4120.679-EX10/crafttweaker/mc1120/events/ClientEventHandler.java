// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import crafttweaker.api.item.IItemStack;
import org.lwjgl.input.Keyboard;
import crafttweaker.api.tooltip.ITooltipFunction;
import crafttweaker.mc1120.formatting.IMCFormattedString;
import crafttweaker.api.formatting.IFormattedText;
import stanhebben.zenscript.util.Pair;
import java.util.Collection;
import java.util.regex.Pattern;
import java.util.ArrayList;
import crafttweaker.api.tooltip.IngredientTooltips;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

public class ClientEventHandler
{
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onItemTooltip(final ItemTooltipEvent ev) {
        if (!ev.getItemStack().func_190926_b()) {
            final IItemStack itemStack = CraftTweakerMC.getIItemStack(ev.getItemStack());
            if (IngredientTooltips.shouldClearToolTip(itemStack)) {
                ev.getToolTip().clear();
            }
            final List<String> toRemove = new ArrayList<String>();
            for (final Pattern regex : IngredientTooltips.getTooltipsToRemove(itemStack)) {
                for (final String s : ev.getToolTip()) {
                    if (regex.matcher(s).find()) {
                        toRemove.add(s);
                    }
                }
            }
            ev.getToolTip().removeAll(toRemove);
            for (final Pair<IFormattedText, IFormattedText> tooltip : IngredientTooltips.getTooltips(itemStack)) {
                ev.getToolTip().add(tooltip.getKey().getTooltipString());
            }
            for (final Pair<ITooltipFunction, ITooltipFunction> tooltip2 : IngredientTooltips.getAdvancedTooltips(itemStack)) {
                ev.getToolTip().add(tooltip2.getKey().process(itemStack));
            }
            final boolean pressed = Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
            for (final Pair<IFormattedText, IFormattedText> tooltip3 : IngredientTooltips.getShiftTooltips(itemStack)) {
                if (pressed) {
                    ev.getToolTip().add(tooltip3.getKey().getTooltipString());
                }
                else {
                    if (tooltip3.getValue() == null) {
                        continue;
                    }
                    ev.getToolTip().add(tooltip3.getValue().getTooltipString());
                }
            }
            for (final Pair<ITooltipFunction, ITooltipFunction> tooltip4 : IngredientTooltips.getAdvancedShiftTooltips(itemStack)) {
                if (pressed) {
                    ev.getToolTip().add(tooltip4.getKey().process(itemStack));
                }
                else {
                    if (tooltip4.getValue() == null) {
                        continue;
                    }
                    ev.getToolTip().add(tooltip4.getValue().process(itemStack));
                }
            }
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onGuiOpenEvent(final GuiOpenEvent ev) {
    }
}
