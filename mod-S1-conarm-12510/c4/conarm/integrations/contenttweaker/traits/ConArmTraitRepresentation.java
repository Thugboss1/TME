// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.traits;

import slimeknights.tconstruct.library.modifiers.ModifierTrait;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import java.util.Iterator;
import crafttweaker.api.oredict.IOreDictEntry;
import c4.conarm.lib.utils.RecipeMatchHolder;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.CraftTweakerAPI;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.traits.ITrait;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.contenttweaker.conarm.ArmorTrait")
@ZenRegister
@ModOnly("contenttweaker")
public class ConArmTraitRepresentation
{
    private final ITrait trait;
    
    public ConArmTraitRepresentation(final ITrait trait) {
        this.trait = trait;
    }
    
    public static ConArmTraitRepresentation getFromString(final String identifier) {
        final ITrait trait = TinkerRegistry.getTrait(identifier);
        if (trait == null) {
            CraftTweakerAPI.logError("Cannot identify trait <conarmtrait:" + identifier + ">");
            return null;
        }
        return new ConArmTraitRepresentation(trait);
    }
    
    @ZenMethod
    public void addItem(final IIngredient item, @Optional(valueLong = 1L) final int amountNeeded, @Optional(valueLong = 1L) final int amountMatched) {
        if (!(this.trait instanceof IModifier)) {
            CraftTweakerAPI.logError("Cannot add item " + item.toCommandString() + " to trait " + this.toCommandString());
            return;
        }
        final IModifier trait = (IModifier)this.trait;
        if (item instanceof IItemStack) {
            RecipeMatchHolder.addItem(trait, CraftTweakerMC.getItemStack(item), amountNeeded, amountMatched);
        }
        else if (item instanceof IOreDictEntry) {
            RecipeMatchHolder.addItem(trait, ((IOreDictEntry)item).getName(), amountNeeded, amountMatched);
        }
        else {
            for (final IItemStack itemStack : item.getItems()) {
                this.addItem((IIngredient)itemStack, amountNeeded, amountMatched);
            }
        }
    }
    
    @ZenGetter("identifier")
    public String getIdentifier() {
        return this.trait.getIdentifier();
    }
    
    @ZenGetter("commandString")
    public String toCommandString() {
        return "<conarmtrait:" + this.trait.getIdentifier() + ">";
    }
    
    @ZenMethod
    public ConArmTraitDataRepresentation getData(final IItemStack itemStack) {
        if (this.trait instanceof ModifierTrait) {
            return new ConArmTraitDataRepresentation(((ModifierTrait)this.trait).getData(CraftTweakerMC.getItemStack(itemStack)));
        }
        CraftTweakerAPI.logError("Trait " + this.trait.getIdentifier() + " is not applicable to the getData function!");
        return null;
    }
    
    public ITrait getTrait() {
        return this.trait;
    }
}
