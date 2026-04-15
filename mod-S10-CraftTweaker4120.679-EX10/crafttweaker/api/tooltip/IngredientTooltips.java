// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.tooltip;

import java.util.LinkedList;
import java.util.Iterator;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import java.util.regex.Pattern;
import crafttweaker.api.item.IIngredient;
import java.util.List;
import crafttweaker.api.formatting.IFormattedText;
import stanhebben.zenscript.util.Pair;
import crafttweaker.api.util.IngredientMap;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.item.IIngredient")
@ZenRegister
public class IngredientTooltips
{
    private static final IngredientMap<Pair<IFormattedText, IFormattedText>> TOOLTIPS;
    private static final IngredientMap<Pair<IFormattedText, IFormattedText>> SHIFT_TOOLTIPS;
    private static final List<IIngredient> CLEARED_TOOLTIPS;
    private static final IngredientMap<Pair<ITooltipFunction, ITooltipFunction>> TOOLTIP_FUNCTIONS;
    private static final IngredientMap<Pair<ITooltipFunction, ITooltipFunction>> SHIFT_TOOLTIP_FUNCTIONS;
    private static final IngredientMap<Pattern> REMOVED_TOOLTIPS;
    
    @ZenMethod
    public static void addTooltip(final IIngredient ingredient, final IFormattedText tooltip) {
        CraftTweakerAPI.apply(new AddTooltipAction(ingredient, tooltip, false, null));
    }
    
    @ZenMethod
    public static void addAdvancedTooltip(final IIngredient ingredient, final ITooltipFunction function) {
        CraftTweakerAPI.apply(new AddAdvancedTooltipAction(ingredient, function, false, null));
    }
    
    @ZenMethod
    public static void addShiftTooltip(final IIngredient ingredient, final IFormattedText tooltip, @Optional final IFormattedText showMessage) {
        CraftTweakerAPI.apply(new AddTooltipAction(ingredient, tooltip, true, showMessage));
    }
    
    @ZenMethod
    public static void addShiftTooltip(final IIngredient ingredient, final ITooltipFunction function, @Optional final ITooltipFunction showMessage) {
        CraftTweakerAPI.apply(new AddAdvancedTooltipAction(ingredient, function, true, showMessage));
    }
    
    @ZenMethod
    public static void clearTooltip(final IIngredient ingredient) {
        CraftTweakerAPI.apply(new ClearTooltipAction(ingredient));
    }
    
    @ZenMethod
    public static void removeTooltip(final IIngredient ingredient, final String regex) {
        CraftTweakerAPI.apply(new RemoveTooltipAction(ingredient, regex));
    }
    
    public static List<Pair<IFormattedText, IFormattedText>> getTooltips(final IItemStack item) {
        return IngredientTooltips.TOOLTIPS.getEntries(item);
    }
    
    public static List<Pair<IFormattedText, IFormattedText>> getShiftTooltips(final IItemStack item) {
        return IngredientTooltips.SHIFT_TOOLTIPS.getEntries(item);
    }
    
    public static List<Pair<ITooltipFunction, ITooltipFunction>> getAdvancedTooltips(final IItemStack item) {
        return IngredientTooltips.TOOLTIP_FUNCTIONS.getEntries(item);
    }
    
    public static List<Pair<ITooltipFunction, ITooltipFunction>> getAdvancedShiftTooltips(final IItemStack item) {
        return IngredientTooltips.SHIFT_TOOLTIP_FUNCTIONS.getEntries(item);
    }
    
    public static List<Pattern> getTooltipsToRemove(final IItemStack item) {
        return IngredientTooltips.REMOVED_TOOLTIPS.getEntries(item);
    }
    
    public static boolean shouldClearToolTip(final IItemStack item) {
        for (final IIngredient cleared : IngredientTooltips.CLEARED_TOOLTIPS) {
            if (cleared.matches(item)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        TOOLTIPS = new IngredientMap<Pair<IFormattedText, IFormattedText>>();
        SHIFT_TOOLTIPS = new IngredientMap<Pair<IFormattedText, IFormattedText>>();
        CLEARED_TOOLTIPS = new LinkedList<IIngredient>();
        TOOLTIP_FUNCTIONS = new IngredientMap<Pair<ITooltipFunction, ITooltipFunction>>();
        SHIFT_TOOLTIP_FUNCTIONS = new IngredientMap<Pair<ITooltipFunction, ITooltipFunction>>();
        REMOVED_TOOLTIPS = new IngredientMap<Pattern>();
    }
    
    private static class AddTooltipAction implements IAction
    {
        private final IIngredient ingredient;
        private final IFormattedText tooltip;
        private final boolean shift;
        private final IFormattedText showMessage;
        
        public AddTooltipAction(final IIngredient ingredient, final IFormattedText tooltip, final boolean shift, final IFormattedText showMessage) {
            this.ingredient = ingredient;
            this.tooltip = tooltip;
            this.shift = shift;
            this.showMessage = showMessage;
        }
        
        @Override
        public void apply() {
            (this.shift ? IngredientTooltips.SHIFT_TOOLTIPS : IngredientTooltips.TOOLTIPS).register(this.ingredient, new Pair(this.tooltip, this.showMessage));
        }
        
        @Override
        public String describe() {
            return "Adding tooltip for " + this.ingredient + ": \"" + this.tooltip.getText() + "\"";
        }
    }
    
    private static class RemoveTooltipAction implements IAction
    {
        private final IIngredient ingredient;
        private final String regex;
        
        public RemoveTooltipAction(final IIngredient ingredient, final String regex) {
            this.ingredient = ingredient;
            this.regex = regex;
        }
        
        @Override
        public void apply() {
            IngredientTooltips.REMOVED_TOOLTIPS.register(this.ingredient, Pattern.compile(this.regex));
        }
        
        @Override
        public String describe() {
            return "Removing tooltip for " + this.ingredient + ": \"" + this.regex + "\"";
        }
    }
    
    private static class AddAdvancedTooltipAction implements IAction
    {
        private final IIngredient ingredient;
        private final ITooltipFunction function;
        private final boolean shift;
        private final ITooltipFunction showMessage;
        
        public AddAdvancedTooltipAction(final IIngredient ingredient, final ITooltipFunction function, final boolean shift, final ITooltipFunction showMessage) {
            this.ingredient = ingredient;
            this.function = function;
            this.shift = shift;
            this.showMessage = showMessage;
        }
        
        @Override
        public void apply() {
            (this.shift ? IngredientTooltips.SHIFT_TOOLTIP_FUNCTIONS : IngredientTooltips.TOOLTIP_FUNCTIONS).register(this.ingredient, new Pair(this.function, this.showMessage));
        }
        
        @Override
        public String describe() {
            return "Adding advanced tooltip for " + this.ingredient;
        }
    }
    
    private static class ClearTooltipAction implements IAction
    {
        private final IIngredient ingredient;
        
        public ClearTooltipAction(final IIngredient ingredient) {
            this.ingredient = ingredient;
        }
        
        @Override
        public void apply() {
            this.ingredient.getItems().forEach(item -> IngredientTooltips.CLEARED_TOOLTIPS.add(item));
        }
        
        @Override
        public String describe() {
            return "Clearing tooltip for " + this.ingredient;
        }
    }
}
