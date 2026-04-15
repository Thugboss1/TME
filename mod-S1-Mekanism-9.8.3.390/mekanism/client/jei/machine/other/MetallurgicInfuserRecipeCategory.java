// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.machines.MachineRecipe;
import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.InfusionInput;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiSlot;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import mekanism.api.infuse.InfuseObject;
import mekanism.api.infuse.InfuseRegistry;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.api.infuse.InfuseType;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.BaseRecipeCategory;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;

public class MetallurgicInfuserRecipeCategory<WRAPPER extends MetallurgicInfuserRecipeWrapper<MetallurgicInfuserRecipe>> extends BaseRecipeCategory<WRAPPER>
{
    public MetallurgicInfuserRecipeCategory(final IGuiHelper helper) {
        super(helper, "mekanism:gui/GuiMetallurgicInfuser.png", RecipeHandler.Recipe.METALLURGIC_INFUSER.getJEICategory(), "tile.MachineBlock.MetallurgicInfuser.name", GuiProgress.ProgressBar.MEDIUM, 5, 16, 166, 54);
    }
    
    public static List<ItemStack> getInfuseStacks(final InfuseType type) {
        return InfuseRegistry.getObjectMap().entrySet().stream().filter(obj -> obj.getValue().type == type).map((Function<? super Object, ?>)Map.Entry::getKey).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    @Override
    protected void addGuiElements() {
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.EXTRA, this, this.guiLocation, 16, 34));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.INPUT, this, this.guiLocation, 50, 42));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.POWER, this, this.guiLocation, 142, 34).with(GuiSlot.SlotOverlay.POWER));
        this.guiElements.add(new GuiSlot(GuiSlot.SlotType.OUTPUT, this, this.guiLocation, 108, 42));
        this.guiElements.add(new GuiPowerBar(this, new GuiPowerBar.IPowerInfoHandler() {
            @Override
            public double getLevel() {
                return 1.0;
            }
        }, this.guiLocation, 164, 15));
        this.guiElements.add(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return MetallurgicInfuserRecipeCategory.this.timer.getValue() / 20.0;
            }
        }, GuiProgress.ProgressBar.MEDIUM, this, this.guiLocation, 70, 46));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final WRAPPER recipeWrapper, final IIngredients ingredients) {
        final MetallurgicInfuserRecipe tempRecipe = recipeWrapper.getRecipe();
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 45, 26);
        itemStacks.init(1, false, 103, 26);
        itemStacks.init(2, true, 11, 18);
        itemStacks.set(0, ((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)tempRecipe).getInput().inputStack);
        itemStacks.set(1, ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)tempRecipe).getOutput().output);
        itemStacks.set(2, (List)getInfuseStacks(((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)tempRecipe).getInput().infuse.getType()));
    }
}
