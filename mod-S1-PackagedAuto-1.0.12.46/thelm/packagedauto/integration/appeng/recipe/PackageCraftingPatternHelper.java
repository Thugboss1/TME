// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.appeng.recipe;

import java.util.Objects;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.world.World;
import thelm.packagedauto.integration.appeng.AppEngUtil;
import java.util.function.Function;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IAEItemStack;
import thelm.packagedauto.api.IPackagePattern;
import net.minecraft.item.ItemStack;
import appeng.api.networking.crafting.ICraftingPatternDetails;

public class PackageCraftingPatternHelper implements ICraftingPatternDetails
{
    public final ItemStack recipeHolder;
    public final IPackagePattern pattern;
    public final IAEItemStack[] inputs;
    public final IAEItemStack[] outputs;
    public final IAEItemStack[] condensedInputs;
    public final IAEItemStack[] condensedOutputs;
    
    public PackageCraftingPatternHelper(final ItemStack recipeHolder, final IPackagePattern pattern) {
        this.recipeHolder = recipeHolder;
        this.pattern = pattern;
        final IItemStorageChannel storageChannel = (IItemStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class);
        this.inputs = pattern.getInputs().stream().map((Function<? super Object, ?>)storageChannel::createStack).toArray(IAEItemStack[]::new);
        this.outputs = new IAEItemStack[] { (IAEItemStack)storageChannel.createStack((Object)pattern.getOutput()) };
        this.condensedInputs = AppEngUtil.condenseStacks(this.inputs);
        this.condensedOutputs = this.outputs.clone();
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
        return true;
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
        if (obj instanceof PackageCraftingPatternHelper) {
            final PackageCraftingPatternHelper other = (PackageCraftingPatternHelper)obj;
            return this.pattern.getIndex() == other.pattern.getIndex() && this.pattern.getRecipeInfo().equals(other.pattern.getRecipeInfo());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pattern.getIndex(), this.pattern.getRecipeInfo());
    }
}
