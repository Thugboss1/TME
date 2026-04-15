// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.materials;

import slimeknights.tconstruct.library.MaterialIntegration;
import com.teamacronymcoders.contenttweaker.modules.tinkers.materials.CoTTConMaterialIntegration;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.util.function.Consumer;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import com.teamacronymcoders.contenttweaker.modules.tinkers.materials.TConMaterialRepresentation;
import c4.conarm.integrations.contenttweaker.traits.CoTArmorTraitBuilder;
import com.teamacronymcoders.contenttweaker.modules.tinkers.traits.CoTTraitBuilder;
import c4.conarm.integrations.contenttweaker.traits.ConArmTraitRepresentation;
import com.teamacronymcoders.contenttweaker.modules.tinkers.traits.TConTraitRepresentation;
import slimeknights.tconstruct.library.traits.ITrait;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import java.util.ArrayList;
import c4.conarm.lib.materials.TrimMaterialStats;
import c4.conarm.lib.materials.PlatesMaterialStats;
import c4.conarm.lib.materials.CoreMaterialStats;
import slimeknights.tconstruct.library.materials.ProjectileMaterialStats;
import slimeknights.tconstruct.library.materials.FletchingMaterialStats;
import slimeknights.tconstruct.library.materials.ArrowShaftMaterialStats;
import slimeknights.tconstruct.library.materials.BowStringMaterialStats;
import slimeknights.tconstruct.library.materials.BowMaterialStats;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import stanhebben.zenscript.util.Pair;
import com.teamacronymcoders.contenttweaker.modules.tinkers.utils.CoTRecipeMatch;
import com.teamacronymcoders.contenttweaker.modules.tinkers.utils.Functions;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenProperty;
import java.util.List;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.contenttweaker.conarm.ExtendedMaterialBuilder")
@ZenRegister
@ModOnly("contenttweaker")
public class CoTConArmMaterialBuilder
{
    public static List<CoTConArmMaterial> addedMaterials;
    @ZenProperty
    public String identifier;
    @ZenProperty
    public int color;
    @ZenProperty
    public boolean hidden;
    @ZenProperty
    public ILiquidStack liquid;
    @ZenProperty
    public boolean craftable;
    @ZenProperty
    public boolean castable;
    @ZenProperty
    public IItemStack representativeItem;
    @ZenProperty
    public IOreDictEntry representativeOre;
    @ZenProperty
    public IItemStack shard;
    @ZenProperty
    public String localizedName;
    @ZenProperty
    public Functions.ItemLocalizer itemLocalizer;
    private List<CoTRecipeMatch> itemMatches;
    private List<Pair<String, String>> materialTraits;
    private HeadMaterialStats headMaterialStats;
    private HandleMaterialStats handleMaterialStats;
    private ExtraMaterialStats extraMaterialStats;
    private BowMaterialStats bowMaterialStats;
    private BowStringMaterialStats bowStringMaterialStats;
    private ArrowShaftMaterialStats arrowShaftMaterialStats;
    private FletchingMaterialStats fletchingMaterialStats;
    private ProjectileMaterialStats projectileMaterialStats;
    private CoreMaterialStats coreMaterialStats;
    private PlatesMaterialStats platesMaterialStats;
    private TrimMaterialStats trimMaterialStats;
    
    public CoTConArmMaterialBuilder(final String identifier) {
        this.color = 16777215;
        this.hidden = false;
        this.liquid = null;
        this.craftable = false;
        this.castable = false;
        this.representativeItem = null;
        this.representativeOre = null;
        this.shard = null;
        this.localizedName = null;
        this.itemLocalizer = null;
        this.itemMatches = new ArrayList<CoTRecipeMatch>();
        this.materialTraits = new ArrayList<Pair<String, String>>();
        this.headMaterialStats = null;
        this.handleMaterialStats = null;
        this.extraMaterialStats = null;
        this.bowMaterialStats = null;
        this.bowStringMaterialStats = null;
        this.arrowShaftMaterialStats = null;
        this.fletchingMaterialStats = null;
        this.projectileMaterialStats = null;
        this.coreMaterialStats = null;
        this.platesMaterialStats = null;
        this.trimMaterialStats = null;
        this.identifier = identifier;
    }
    
    @ZenMethod
    public static CoTConArmMaterialBuilder create(final String identifier) {
        return new CoTConArmMaterialBuilder(identifier);
    }
    
    @ZenMethod
    public void addItem(final IIngredient ingredient, @Optional(valueLong = 1L) final int amountNeeded, @Optional(valueLong = 144L) final int amountMatched) {
        this.itemMatches.add(new CoTRecipeMatch(ingredient, amountMatched, amountNeeded));
    }
    
    @ZenMethod
    public void removeItem(final IItemStack itemStack) {
        this.itemMatches.removeIf(coTRecipeMatch -> coTRecipeMatch.matches(itemStack));
    }
    
    @ZenMethod
    public void addMaterialTrait(final ITrait trait, @Optional final String dependency) {
        this.addMaterialTrait(trait.getIdentifier(), dependency);
    }
    
    @ZenMethod
    public void addMaterialTrait(final TConTraitRepresentation trait, @Optional final String dependency) {
        this.addMaterialTrait(trait.getTrait(), dependency);
    }
    
    @ZenMethod
    public void addMaterialTrait(final ConArmTraitRepresentation trait, @Optional final String dependency) {
        this.addMaterialTrait(trait.getTrait(), dependency);
    }
    
    @ZenMethod
    public void addMaterialTrait(final CoTTraitBuilder traitBuilder, @Optional final String dependency) {
        this.addMaterialTrait(traitBuilder.identifier, dependency);
    }
    
    @ZenMethod
    public void addMaterialTrait(final CoTArmorTraitBuilder traitBuilder, @Optional final String dependency) {
        this.addMaterialTrait(traitBuilder.identifier, dependency);
    }
    
    @ZenMethod
    public void addMaterialTrait(final String identifier, @Optional final String dependency) {
        this.materialTraits.add((Pair<String, String>)new Pair((Object)identifier, (Object)dependency));
    }
    
    @ZenMethod
    public void removeMaterialTrait(final String identifier, @Optional final String dependency) {
        this.materialTraits.removeIf(traitPair -> identifier.equals(traitPair.getKey()) && (dependency == null || dependency.equals(traitPair.getValue())));
    }
    
    @ZenMethod
    public void addHeadMaterialStats(final int durability, final float miningSpeed, final float attackDamage, final int harvestLevel) {
        this.headMaterialStats = new HeadMaterialStats(durability, miningSpeed, attackDamage, harvestLevel);
    }
    
    @ZenMethod
    public void removeHeadMaterialStats() {
        this.headMaterialStats = null;
    }
    
    @ZenMethod
    public void addHandleMaterialStats(final float modifier, final int durability) {
        this.handleMaterialStats = new HandleMaterialStats(modifier, durability);
    }
    
    @ZenMethod
    public void removeHandleMaterialStats() {
        this.handleMaterialStats = null;
    }
    
    @ZenMethod
    public void addExtraMaterialStats(final int extraDurability) {
        this.extraMaterialStats = new ExtraMaterialStats(extraDurability);
    }
    
    @ZenMethod
    public void removeExtraMaterialStats() {
        this.extraMaterialStats = null;
    }
    
    @ZenMethod
    public void addBowMaterialStats(final float drawSpeed, final float range, final float bonusDamage) {
        this.bowMaterialStats = new BowMaterialStats(drawSpeed, range, bonusDamage);
    }
    
    @ZenMethod
    public void removeBowMaterialStats() {
        this.bowMaterialStats = null;
    }
    
    @ZenMethod
    public void addBowStringMaterialStats(final float modifier) {
        this.bowStringMaterialStats = new BowStringMaterialStats(modifier);
    }
    
    @ZenMethod
    public void removeBowStringMaterialStats() {
        this.bowStringMaterialStats = null;
    }
    
    @ZenMethod
    public void addArrowShaftMaterialStats(final float modifier, final int bonusAmmo) {
        this.arrowShaftMaterialStats = new ArrowShaftMaterialStats(modifier, bonusAmmo);
    }
    
    @ZenMethod
    public void removeArrowShaftMaterialStats() {
        this.arrowShaftMaterialStats = null;
    }
    
    @ZenMethod
    public void addFletchingMaterialStats(final float accuracy, final float modifier) {
        this.fletchingMaterialStats = new FletchingMaterialStats(accuracy, modifier);
    }
    
    @ZenMethod
    public void removeFletchingMaterialStats() {
        this.fletchingMaterialStats = null;
    }
    
    @ZenMethod
    public void addProjectileMaterialStats() {
        this.projectileMaterialStats = new ProjectileMaterialStats();
    }
    
    @ZenMethod
    public void removeProjectileMaterialStats() {
        this.projectileMaterialStats = null;
    }
    
    @ZenMethod
    public void addCoreMaterialStats(final float durability, final float defense) {
        this.coreMaterialStats = new CoreMaterialStats(durability, defense);
    }
    
    @ZenMethod
    public void removeCoreMaterialStats() {
        this.coreMaterialStats = null;
    }
    
    @ZenMethod
    public void addPlatesMaterialStats(final float modifier, final float durability, final float toughness) {
        this.platesMaterialStats = new PlatesMaterialStats(modifier, durability, toughness);
    }
    
    @ZenMethod
    public void removePlatesMaterialStats() {
        this.platesMaterialStats = null;
    }
    
    @ZenMethod
    public void addTrimMaterialStats(final float durability) {
        this.trimMaterialStats = new TrimMaterialStats(durability);
    }
    
    @ZenMethod
    public void removeTrimMaterialStats() {
        this.trimMaterialStats = null;
    }
    
    @ZenMethod
    public TConMaterialRepresentation register() {
        final CoTConArmMaterial material = new CoTConArmMaterial(this.identifier, this.color, this.materialTraits);
        CoTConArmMaterialBuilder.addedMaterials.add(material);
        if (this.headMaterialStats != null) {
            material.addStats((IMaterialStats)this.headMaterialStats);
        }
        if (this.handleMaterialStats != null) {
            material.addStats((IMaterialStats)this.handleMaterialStats);
        }
        if (this.extraMaterialStats != null) {
            material.addStats((IMaterialStats)this.extraMaterialStats);
        }
        if (this.bowMaterialStats != null) {
            material.addStats((IMaterialStats)this.bowMaterialStats);
        }
        if (this.bowStringMaterialStats != null) {
            material.addStats((IMaterialStats)this.bowStringMaterialStats);
        }
        if (this.arrowShaftMaterialStats != null) {
            material.addStats((IMaterialStats)this.arrowShaftMaterialStats);
        }
        if (this.fletchingMaterialStats != null) {
            material.addStats((IMaterialStats)this.fletchingMaterialStats);
        }
        if (this.projectileMaterialStats != null) {
            material.addStats((IMaterialStats)this.projectileMaterialStats);
        }
        if (this.coreMaterialStats != null) {
            material.addStats((IMaterialStats)this.coreMaterialStats);
        }
        if (this.platesMaterialStats != null) {
            material.addStats((IMaterialStats)this.platesMaterialStats);
        }
        if (this.trimMaterialStats != null) {
            material.addStats((IMaterialStats)this.trimMaterialStats);
        }
        if (this.liquid != null) {
            material.liquid = this.liquid;
        }
        material.setCastable(this.castable);
        material.setCraftable(this.craftable);
        material.hidden = this.hidden;
        this.itemMatches.forEach((Consumer<? super Object>)material::addItemMatch);
        if (this.representativeItem != null) {
            material.representativeItem = this.representativeItem;
        }
        if (this.representativeOre != null) {
            material.setRepresentativeItem(this.representativeOre.getName());
        }
        if (this.shard != null) {
            material.setShard(CraftTweakerMC.getItemStack(this.shard));
        }
        material.itemLocalizer = this.itemLocalizer;
        material.localizedName = this.localizedName;
        TinkerRegistry.addMaterial((Material)material);
        TinkerRegistry.integrate((MaterialIntegration)new CoTTConMaterialIntegration((Material)material));
        return material.thisMaterial;
    }
    
    static {
        CoTConArmMaterialBuilder.addedMaterials = new ArrayList<CoTConArmMaterial>();
    }
}
