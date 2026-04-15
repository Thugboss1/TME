// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.materials;

import slimeknights.tconstruct.library.traits.ITrait;
import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import slimeknights.tconstruct.library.TinkerRegistry;
import crafttweaker.mc1120.liquid.MCLiquidStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import javax.annotation.Nonnull;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import slimeknights.mantle.util.RecipeMatch;
import stanhebben.zenscript.util.Pair;
import java.util.List;
import com.teamacronymcoders.contenttweaker.modules.tinkers.materials.TConMaterialRepresentation;
import com.teamacronymcoders.contenttweaker.modules.tinkers.utils.Functions;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import slimeknights.tconstruct.library.materials.Material;

public class CoTConArmMaterial extends Material
{
    public boolean hidden;
    public IItemStack representativeItem;
    public IItemStack shard;
    public ILiquidStack liquid;
    public String localizedName;
    public Functions.ItemLocalizer itemLocalizer;
    final TConMaterialRepresentation thisMaterial;
    private final List<Pair<String, String>> traits;
    
    public CoTConArmMaterial(final String identifier, final int color, final List<Pair<String, String>> traits) {
        super(identifier, color);
        this.hidden = false;
        this.representativeItem = null;
        this.shard = null;
        this.liquid = null;
        this.localizedName = null;
        this.itemLocalizer = null;
        this.thisMaterial = new TConMaterialRepresentation((Material)this);
        this.traits = traits;
    }
    
    public void addItemMatch(final RecipeMatch recipeMatch) {
        this.items.add(recipeMatch);
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    public ItemStack getRepresentativeItem() {
        return CraftTweakerMC.getItemStack(this.representativeItem);
    }
    
    public void setRepresentativeItem(final ItemStack representativeItem) {
        this.representativeItem = CraftTweakerMC.getIItemStack(representativeItem);
    }
    
    public void setShard(@Nonnull final ItemStack stack) {
        this.shard = CraftTweakerMC.getIItemStack(stack);
    }
    
    public ItemStack getShard() {
        return CraftTweakerMC.getItemStack(this.shard);
    }
    
    public boolean hasFluid() {
        return this.liquid != null;
    }
    
    public CoTConArmMaterial setFluid(final Fluid liquid) {
        this.liquid = (ILiquidStack)new MCLiquidStack(new FluidStack(liquid, 1));
        return this;
    }
    
    public String getLocalizedName() {
        if (this.localizedName != null) {
            return this.localizedName;
        }
        return super.getLocalizedName();
    }
    
    public String getLocalizedItemName(final String itemName) {
        if (this.itemLocalizer != null) {
            return this.itemLocalizer.handle(this.thisMaterial, itemName);
        }
        return super.getLocalizedItemName(itemName);
    }
    
    public Fluid getFluid() {
        return (this.liquid == null) ? null : CraftTweakerMC.getFluid(this.liquid.getDefinition());
    }
    
    public void registerTraits() {
        for (final Pair<String, String> traitPair : this.traits) {
            final String traitName = (String)traitPair.getKey();
            final ITrait trait = TinkerRegistry.getTrait(traitName);
            if (trait != null) {
                this.addTrait(trait, (String)traitPair.getValue());
            }
            else {
                CraftTweakerAPI.logError("Could not identify Trait <conarmtrait:" + traitName + ">, it will not be added to material " + this.getIdentifier());
            }
        }
    }
    
    void addTrait(final String materialTrait, final String dependency) {
        this.traits.add((Pair<String, String>)new Pair((Object)materialTrait, (Object)dependency));
    }
}
