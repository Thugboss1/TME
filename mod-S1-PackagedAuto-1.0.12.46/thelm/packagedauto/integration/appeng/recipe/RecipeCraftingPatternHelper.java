// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.appeng.recipe;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.world.World;
import thelm.packagedauto.integration.appeng.AppEngUtil;
import java.util.function.Function;
import thelm.packagedauto.api.IPackagePattern;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IAEItemStack;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.item.ItemStack;
import appeng.api.networking.crafting.ICraftingPatternDetails;

public class RecipeCraftingPatternHelper implements ICraftingPatternDetails
{
    public final ItemStack recipeHolder;
    public final IRecipeInfo recipe;
    public final IAEItemStack[] inputs;
    public final IAEItemStack[] outputs;
    public final IAEItemStack[] condensedInputs;
    public final IAEItemStack[] condensedOutputs;
    
    public RecipeCraftingPatternHelper(final ItemStack recipeHolder, final IRecipeInfo recipe) {
        this.recipeHolder = recipeHolder;
        this.recipe = recipe;
        final IItemStorageChannel storageChannel = (IItemStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class);
        this.inputs = recipe.getPatterns().stream().map((Function<? super Object, ?>)IPackagePattern::getOutput).map((Function<? super Object, ?>)storageChannel::createStack).toArray(IAEItemStack[]::new);
        this.outputs = recipe.getOutputs().stream().map((Function<? super Object, ?>)storageChannel::createStack).toArray(IAEItemStack[]::new);
        this.condensedInputs = AppEngUtil.condenseStacks(this.inputs);
        this.condensedOutputs = AppEngUtil.condenseStacks(this.outputs);
    }
    
    public ItemStack getPattern() {
        return this.recipeHolder;
    }
    
    public boolean isValidItemForSlot(final int slotIndex, final ItemStack itemStack, final World world) {
        throw new IllegalStateException("Not supported.");
    }
    
    public boolean isCraftable() {
        return false;
    }
    
    public IAEItemStack[] getInputs() {
        return this.inputs;
    }
    
    public IAEItemStack[] getOutputs() {
        return this.outputs;
    }
    
    public IAEItemStack[] getCondensedInputs() {
        return this.condensedInputs;
    }
    
    public IAEItemStack[] getCondensedOutputs() {
        return this.condensedOutputs;
    }
    
    public boolean canSubstitute() {
        return false;
    }
    
    public ItemStack getOutput(final InventoryCrafting craftingInv, final World world) {
        throw new IllegalStateException("Not supported.");
    }
    
    public int getPriority() {
        return 0;
    }
    
    public void setPriority(final int priority) {
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof RecipeCraftingPatternHelper) {
            final RecipeCraftingPatternHelper other = (RecipeCraftingPatternHelper)obj;
            return this.recipe.equals(other.recipe);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.recipe.hashCode();
    }
}
