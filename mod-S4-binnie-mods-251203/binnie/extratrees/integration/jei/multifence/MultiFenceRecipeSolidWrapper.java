// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.multifence;

import java.util.Iterator;
import java.util.List;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import binnie.extratrees.blocks.decor.FenceDescription;
import javax.annotation.Nullable;
import binnie.extratrees.wood.planks.IPlankType;
import binnie.extratrees.blocks.decor.FenceType;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;

public class MultiFenceRecipeSolidWrapper implements IShapedCraftingRecipeWrapper
{
    private final FenceType fenceType;
    @Nullable
    private final IPlankType plankType;
    @Nullable
    private final IPlankType plankTypeSecondary;
    
    public MultiFenceRecipeSolidWrapper(final FenceType fenceType) {
        this.fenceType = fenceType;
        this.plankType = null;
        this.plankTypeSecondary = null;
    }
    
    public MultiFenceRecipeSolidWrapper(final FenceDescription fenceDesc) {
        this.fenceType = fenceDesc.getFenceType();
        this.plankType = fenceDesc.getPlankType();
        this.plankTypeSecondary = fenceDesc.getSecondaryPlankType();
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> fences = new ArrayList<ItemStack>();
        final List<ItemStack> outputFences = new ArrayList<ItemStack>();
        if (this.plankType != null) {
            if (this.plankTypeSecondary == null) {
                for (final IPlankType secondary : WoodManager.getAllPlankTypes()) {
                    if (this.plankType != secondary) {
                        fences.add(WoodManager.getFence(this.plankType, secondary, new FenceType(this.fenceType.getSize(), false, this.fenceType.isEmbossed()), 1));
                        outputFences.add(WoodManager.getFence(this.plankType, secondary, new FenceType(this.fenceType.getSize(), true, this.fenceType.isEmbossed()), 2));
                    }
                }
            }
            else {
                fences.add(WoodManager.getFence(this.plankType, this.plankTypeSecondary, new FenceType(this.fenceType.getSize(), false, this.fenceType.isEmbossed()), 1));
                outputFences.add(WoodManager.getFence(this.plankType, this.plankTypeSecondary, new FenceType(this.fenceType.getSize(), true, this.fenceType.isEmbossed()), 2));
            }
        }
        else {
            for (final IPlankType secondary : WoodManager.getAllPlankTypes()) {
                for (final IPlankType primary : WoodManager.getAllPlankTypes()) {
                    if (primary != secondary) {
                        fences.add(WoodManager.getFence(primary, secondary, new FenceType(this.fenceType.getSize(), false, this.fenceType.isEmbossed()), 1));
                        outputFences.add(WoodManager.getFence(primary, secondary, new FenceType(this.fenceType.getSize(), true, this.fenceType.isEmbossed()), 2));
                    }
                }
            }
        }
        final List<List<ItemStack>> itemInputs = new ArrayList<List<ItemStack>>();
        itemInputs.add(fences);
        itemInputs.add(fences);
        itemInputs.add(fences);
        final List<List<ItemStack>> itemOutputs = new ArrayList<List<ItemStack>>();
        itemOutputs.add(outputFences);
        ingredients.setOutputLists((Class)ItemStack.class, (List)itemOutputs);
        ingredients.setInputLists((Class)ItemStack.class, (List)itemInputs);
    }
    
    public int getWidth() {
        return 3;
    }
    
    public int getHeight() {
        return 1;
    }
}
