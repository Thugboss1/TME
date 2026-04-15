// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.traits;

import java.util.Iterator;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.mantle.util.RecipeMatch;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import java.util.ArrayList;
import com.teamacronymcoders.contenttweaker.modules.tinkers.utils.CoTRecipeMatch;
import java.util.List;
import c4.conarm.integrations.contenttweaker.utils.ArmorFunctions;
import stanhebben.zenscript.annotations.ZenProperty;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.contenttweaker.conarm.ArmorTraitBuilder")
@ZenRegister
@ModOnly("contenttweaker")
public class CoTArmorTraitBuilder
{
    @ZenProperty
    public String identifier;
    @ZenProperty
    public int color;
    @ZenProperty
    public int maxLevel;
    @ZenProperty
    public int countPerLevel;
    @ZenProperty
    public boolean hidden;
    @ZenProperty
    public ArmorFunctions.OnUpdate onUpdate;
    @ZenProperty
    public ArmorFunctions.OnArmorRepair onArmorRepair;
    @ZenProperty
    public ArmorFunctions.OnArmorTick onArmorTick;
    @ZenProperty
    public ArmorFunctions.GetModifications getModifications;
    @ZenProperty
    public ArmorFunctions.OnItemPickup onItemPickup;
    @ZenProperty
    public ArmorFunctions.OnHeal onHeal;
    @ZenProperty
    public ArmorFunctions.OnHurt onHurt;
    @ZenProperty
    public ArmorFunctions.OnDamaged onDamaged;
    @ZenProperty
    public ArmorFunctions.OnKnockback onKnockback;
    @ZenProperty
    public ArmorFunctions.OnFalling onFalling;
    @ZenProperty
    public ArmorFunctions.OnJumping onJumping;
    @ZenProperty
    public ArmorFunctions.OnAbility onAbility;
    @ZenProperty
    public ArmorFunctions.OnArmorEquip onArmorEquip;
    @ZenProperty
    public ArmorFunctions.OnArmorRemove onArmorRemove;
    @ZenProperty
    public ArmorFunctions.OnArmorDamaged onArmorDamaged;
    @ZenProperty
    public ArmorFunctions.OnArmorHealed onArmorHealed;
    @ZenProperty
    public ArmorFunctions.GetAbilityLevel getAbilityLevel;
    @ZenProperty
    public ArmorFunctions.CanApplyTogetherTrait canApplyTogetherTrait;
    @ZenProperty
    public ArmorFunctions.CanApplyTogetherEnchantment canApplyTogetherEnchantment;
    @ZenProperty
    public ArmorFunctions.ExtraInfo extraInfo;
    @ZenProperty
    public String localizedName;
    @ZenProperty
    public String localizedDescription;
    private List<CoTRecipeMatch> recipeMatches;
    
    public CoTArmorTraitBuilder(final String identifier) {
        this.color = 16777215;
        this.maxLevel = 0;
        this.countPerLevel = 0;
        this.hidden = false;
        this.onUpdate = null;
        this.onArmorRepair = null;
        this.onArmorTick = null;
        this.getModifications = null;
        this.onItemPickup = null;
        this.onHeal = null;
        this.onHurt = null;
        this.onDamaged = null;
        this.onKnockback = null;
        this.onFalling = null;
        this.onJumping = null;
        this.onAbility = null;
        this.onArmorEquip = null;
        this.onArmorRemove = null;
        this.onArmorDamaged = null;
        this.onArmorHealed = null;
        this.getAbilityLevel = null;
        this.canApplyTogetherTrait = null;
        this.canApplyTogetherEnchantment = null;
        this.extraInfo = null;
        this.localizedName = null;
        this.localizedDescription = null;
        this.recipeMatches = new ArrayList<CoTRecipeMatch>();
        this.identifier = identifier;
    }
    
    @ZenMethod
    public static CoTArmorTraitBuilder create(final String identifier) {
        return new CoTArmorTraitBuilder(identifier);
    }
    
    @ZenMethod
    public void addItem(final IIngredient ingredient, @Optional(valueLong = 1L) final int amountNeeded, @Optional(valueLong = 1L) final int amountMatched) {
        this.recipeMatches.add(new CoTRecipeMatch(ingredient, amountMatched, amountNeeded));
    }
    
    @ZenMethod
    public void removeItem(final IItemStack itemStack) {
        this.recipeMatches.removeIf(coTRecipeMatch -> coTRecipeMatch.matches(itemStack));
    }
    
    @ZenMethod
    public ConArmTraitRepresentation register() {
        final CoTArmorTrait trait = new CoTArmorTrait(this.identifier, this.color, this.maxLevel, this.countPerLevel);
        trait.onUpdate = this.onUpdate;
        trait.onArmorRepair = this.onArmorRepair;
        trait.onArmorTick = this.onArmorTick;
        trait.getModifications = this.getModifications;
        trait.onItemPickup = this.onItemPickup;
        trait.onHeal = this.onHeal;
        trait.onHurt = this.onHurt;
        trait.onDamaged = this.onDamaged;
        trait.onKnockback = this.onKnockback;
        trait.onFalling = this.onFalling;
        trait.onJumping = this.onJumping;
        trait.onAbility = this.onAbility;
        trait.onArmorEquip = this.onArmorEquip;
        trait.onArmorRemove = this.onArmorRemove;
        trait.onArmorDamaged = this.onArmorDamaged;
        trait.onArmorHealed = this.onArmorHealed;
        trait.getAbilityLevel = this.getAbilityLevel;
        trait.hidden = this.hidden;
        trait.canApplyTogetherTrait = this.canApplyTogetherTrait;
        trait.canApplyTogetherEnchantment = this.canApplyTogetherEnchantment;
        trait.extraInfo = this.extraInfo;
        trait.localizedName = this.localizedName;
        trait.localizedDescription = this.localizedDescription;
        for (final CoTRecipeMatch recipeMatch : this.recipeMatches) {
            trait.addItem((RecipeMatch)recipeMatch);
        }
        TinkerRegistry.addTrait((ITrait)trait);
        return new ConArmTraitRepresentation((ITrait)trait);
    }
}
