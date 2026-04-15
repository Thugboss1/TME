// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.recipe;

import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.client.gui.FontRenderer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.tooltip.RequirementTip;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import java.util.ArrayList;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.model.animation.Animation;
import hellfirepvp.modularmachinery.client.ClientScheduler;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.I18n;
import hellfirepvp.modularmachinery.common.integration.ModIntegrationJEI;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.HashMap;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.List;
import hellfirepvp.modularmachinery.common.machine.IOType;
import java.util.Map;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;

public class DynamicRecipeWrapper implements IRecipeWrapper
{
    private final MachineRecipe recipe;
    public final Map<IOType, Map<Class<?>, List<ComponentRequirement<?, ?>>>> finalOrderedComponents;
    
    public DynamicRecipeWrapper(final MachineRecipe recipe) {
        this.finalOrderedComponents = new HashMap<IOType, Map<Class<?>, List<ComponentRequirement<?, ?>>>>();
        this.recipe = recipe;
        for (final IOType type : IOType.values()) {
            this.finalOrderedComponents.put(type, new HashMap<Class<?>, List<ComponentRequirement<?, ?>>>());
        }
        for (final ComponentRequirement<?, ?> req : recipe.getCraftingRequirements()) {
            final ComponentRequirement.JEIComponent<?> comp = req.provideJEIComponent();
            this.finalOrderedComponents.get(req.getActionType()).computeIfAbsent(comp.getJEIRequirementClass(), clazz -> new LinkedList()).add(req);
        }
    }
    
    @Nonnull
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        final List<String> tooltips = Lists.newArrayList();
        final CategoryDynamicRecipe recipeCategory = ModIntegrationJEI.getCategory(this.recipe.getOwningMachine());
        if (recipeCategory != null && recipeCategory.rectangleProcessArrow.contains(mouseX, mouseY)) {
            tooltips.add(I18n.func_135052_a("tooltip.machinery.duration", new Object[] { this.recipe.getRecipeTotalTickTime() }));
        }
        return tooltips;
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final CategoryDynamicRecipe recipeCategory = ModIntegrationJEI.getCategory(this.recipe.getOwningMachine());
        if (recipeCategory == null) {
            return;
        }
        final int totalDur = this.recipe.getRecipeTotalTickTime();
        final int tick = (int)(ClientScheduler.getClientTick() % totalDur);
        final int pxPart = MathHelper.func_76123_f((tick + Animation.getPartialTickTime()) / totalDur * RecipeLayoutHelper.PART_PROCESS_ARROW_ACTIVE.xSize);
        ModIntegrationJEI.jeiHelpers.getGuiHelper().createDrawable(RecipeLayoutHelper.LOCATION_JEI_ICONS, 84, 15, pxPart, RecipeLayoutHelper.PART_PROCESS_ARROW_ACTIVE.zSize).draw(minecraft, recipeCategory.rectangleProcessArrow.x, recipeCategory.rectangleProcessArrow.y);
        int offsetY = recipeCategory.realHeight;
        final int lineHeight = 9;
        final int splitHeight = 2;
        final List<List<String>> tooltips = new ArrayList<List<String>>();
        for (final RequirementTip tip : RegistriesMM.REQUIREMENT_TIPS_REGISTRY) {
            final Collection<ComponentRequirement<?, ?>> requirements = tip.filterRequirements(this.recipe, this.recipe.getCraftingRequirements());
            if (!requirements.isEmpty()) {
                tooltips.add(tip.buildTooltip(this.recipe, requirements));
            }
        }
        for (final List<String> tTip : tooltips) {
            offsetY -= lineHeight * tTip.size();
            offsetY -= splitHeight;
        }
        final FontRenderer fr = minecraft.field_71466_p;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (final List<String> tTip2 : tooltips) {
            for (final String tip2 : tTip2) {
                fr.func_78276_b(tip2, 8, offsetY, 2236962);
                offsetY += lineHeight;
            }
            offsetY += splitHeight;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        long totalEnergyIn = 0L;
        for (final ComponentRequirement req : this.recipe.getCraftingRequirements().stream().filter(r -> r instanceof RequirementEnergy).filter(r -> r.getActionType() == IOType.INPUT).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())) {
            totalEnergyIn += ((RequirementEnergy)req).getRequiredEnergyPerTick();
        }
        long totalEnergyOut = 0L;
        for (final ComponentRequirement req2 : this.recipe.getCraftingRequirements().stream().filter(r -> r instanceof RequirementEnergy).filter(r -> r.getActionType() == IOType.OUTPUT).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())) {
            totalEnergyOut += ((RequirementEnergy)req2).getRequiredEnergyPerTick();
        }
        final long finalTotalEnergyIn = totalEnergyIn;
        recipeCategory.inputComponents.stream().filter(r -> r instanceof RecipeLayoutPart.Energy).forEach(part -> ((RecipeLayoutPart.Energy)part).drawEnergy(minecraft, finalTotalEnergyIn));
        final long finalTotalEnergyOut = totalEnergyOut;
        recipeCategory.outputComponents.stream().filter(r -> r instanceof RecipeLayoutPart.Energy).forEach(part -> ((RecipeLayoutPart.Energy)part).drawEnergy(minecraft, finalTotalEnergyOut));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        final Map<IIngredientType, Map<IOType, List<ComponentRequirement>>> componentMap = new HashMap<IIngredientType, Map<IOType, List<ComponentRequirement>>>();
        for (final ComponentRequirement<?, ?> req : this.recipe.getCraftingRequirements()) {
            if (req instanceof RequirementEnergy) {
                continue;
            }
            final ComponentRequirement.JEIComponent<?> comp = req.provideJEIComponent();
            final IIngredientType type = ModIntegrationJEI.ingredientRegistry.getIngredientType((Class)comp.getJEIRequirementClass());
            ((List)componentMap.computeIfAbsent(type, t -> new HashMap()).computeIfAbsent((Object)req.getActionType(), tt -> new LinkedList())).add(req);
        }
        for (final IIngredientType type2 : componentMap.keySet()) {
            final Map<IOType, List<ComponentRequirement>> ioGroup = componentMap.get(type2);
            for (final IOType ioType : ioGroup.keySet()) {
                final List<ComponentRequirement> components = ioGroup.get(ioType);
                final List<List<Object>> componentObjects = new ArrayList<List<Object>>(components.size());
                for (final ComponentRequirement req2 : components) {
                    componentObjects.add(req2.provideJEIComponent().getJEIIORequirements());
                }
                switch (ioType) {
                    case INPUT: {
                        ingredients.setInputLists(type2, (List)componentObjects);
                        continue;
                    }
                    case OUTPUT: {
                        ingredients.setOutputLists(type2, (List)componentObjects);
                        continue;
                    }
                }
            }
        }
    }
}
