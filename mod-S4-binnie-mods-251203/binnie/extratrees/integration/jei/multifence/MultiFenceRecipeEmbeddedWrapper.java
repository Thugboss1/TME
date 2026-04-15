// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.multifence;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import binnie.extratrees.blocks.decor.FenceDescription;
import javax.annotation.Nullable;
import binnie.extratrees.wood.planks.IPlankType;
import binnie.extratrees.blocks.decor.FenceType;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;

public class MultiFenceRecipeEmbeddedWrapper implements IShapedCraftingRecipeWrapper
{
    private final FenceType fenceType;
    @Nullable
    private IPlankType plankType;
    @Nullable
    private IPlankType plankTypeSecondary;
    
    public MultiFenceRecipeEmbeddedWrapper(final FenceType fenceType) {
        this.fenceType = fenceType;
    }
    
    public MultiFenceRecipeEmbeddedWrapper(final IPlankType plankType, final FenceType fenceType) {
        this.plankType = plankType;
        this.fenceType = fenceType;
    }
    
    public MultiFenceRecipeEmbeddedWrapper(final FenceDescription fenceDesc) {
        this.plankType = fenceDesc.getPlankType();
        this.plankTypeSecondary = fenceDesc.getSecondaryPlankType();
        this.fenceType = fenceDesc.getFenceType();
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> fences = new ArrayList<ItemStack>();
        final List<ItemStack> planks = new ArrayList<ItemStack>();
        final List<ItemStack> outputFences = new ArrayList<ItemStack>();
        if (this.plankType != null) {
            if (this.plankTypeSecondary == null) {
                for (final Map.Entry<IPlankType, ItemStack> secondary : WoodManager.getAllPlankStacks().entrySet()) {
                    final IPlankType plankTypeSecondary = secondary.getKey();
                    if (this.plankType != plankTypeSecondary) {
                        planks.add(this.plankType.getStack(false));
                        fences.add(WoodManager.getFence(this.plankType, plankTypeSecondary, new FenceType(this.fenceType.getSize(), this.fenceType.isSolid(), false), 1));
                        outputFences.add(WoodManager.getFence(this.plankType, plankTypeSecondary, new FenceType(this.fenceType.getSize(), this.fenceType.isSolid(), true), 2));
                    }
                }
            }
            else {
                planks.add(this.plankType.getStack(false));
                fences.add(WoodManager.getFence(this.plankType, this.plankTypeSecondary, new FenceType(this.fenceType.getSize(), this.fenceType.isSolid(), false), 1));
                outputFences.add(WoodManager.getFence(this.plankType, this.plankTypeSecondary, new FenceType(this.fenceType.getSize(), this.fenceType.isSolid(), true), 2));
            }
        }
        else {
            for (final IPlankType plankTypeSecondary2 : WoodManager.getAllPlankTypes()) {
                for (final IPlankType plankType : WoodManager.getAllPlankTypes()) {
                    if (plankType != plankTypeSecondary2) {
                        planks.add(plankType.getStack(false));
                        fences.add(WoodManager.getFence(plankType, plankTypeSecondary2, new FenceType(this.fenceType.getSize(), this.fenceType.isSolid(), false), 1));
                        outputFences.add(WoodManager.getFence(plankType, plankTypeSecondary2, new FenceType(this.fenceType.getSize(), this.fenceType.isSolid(), true), 2));
                    }
                }
            }
        }
        final List<List<ItemStack>> itemInputs = new ArrayList<List<ItemStack>>();
        itemInputs.add(fences);
        itemInputs.add(planks);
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
