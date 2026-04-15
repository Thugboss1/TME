// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.recipe;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiIngredientGroup;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import java.util.List;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.tooltip.RequirementTip;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import net.minecraft.client.Minecraft;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.Map;
import hellfirepvp.modularmachinery.common.machine.IOType;
import java.util.HashMap;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import hellfirepvp.modularmachinery.common.integration.ModIntegrationJEI;
import com.google.common.collect.Lists;
import java.awt.Rectangle;
import java.awt.Point;
import java.util.LinkedList;
import mezz.jei.api.gui.IDrawable;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import mezz.jei.api.recipe.IRecipeCategory;

public class CategoryDynamicRecipe implements IRecipeCategory<DynamicRecipeWrapper>
{
    private final DynamicMachine machine;
    private final String category;
    private final String title;
    private final IDrawable sizeEmptyDrawable;
    final int realHeight;
    LinkedList<RecipeLayoutPart<?>> inputComponents;
    LinkedList<RecipeLayoutPart<?>> outputComponents;
    private Point offsetProcessArrow;
    Rectangle rectangleProcessArrow;
    
    public CategoryDynamicRecipe(final DynamicMachine machine) {
        this.inputComponents = Lists.newLinkedList();
        this.outputComponents = Lists.newLinkedList();
        this.machine = machine;
        this.category = ModIntegrationJEI.getCategoryStringFor(machine);
        this.title = machine.getLocalizedName();
        final Point maxPoint = this.buildRecipeComponents();
        this.realHeight = maxPoint.y;
        this.sizeEmptyDrawable = (IDrawable)ModIntegrationJEI.jeiHelpers.getGuiHelper().createBlankDrawable(maxPoint.x, this.realHeight);
    }
    
    private Point buildRecipeComponents() {
        final Iterable<MachineRecipe> recipes = RecipeRegistry.getRegistry().getRecipesFor(this.machine);
        final Map<IOType, Map<Class<?>, Integer>> componentCounts = new HashMap<IOType, Map<Class<?>, Integer>>();
        final Map<Class<?>, ComponentRequirement.JEIComponent<?>> componentsFound = new HashMap<Class<?>, ComponentRequirement.JEIComponent<?>>();
        final FontRenderer fr = Minecraft.func_71410_x().field_71466_p;
        int offsetX = 8;
        final int offsetY = 0;
        int highestY = 0;
        int longestTooltip = 0;
        int widestTooltip = 0;
        for (final MachineRecipe recipe : recipes) {
            final Map<IOType, Map<Class<?>, Integer>> tempComp = new HashMap<IOType, Map<Class<?>, Integer>>();
            for (final ComponentRequirement<?, ?> req : recipe.getCraftingRequirements()) {
                final ComponentRequirement.JEIComponent<?> jeiComp = req.provideJEIComponent();
                int amt = tempComp.computeIfAbsent(req.getActionType(), ioType -> new HashMap()).computeIfAbsent(jeiComp.getJEIRequirementClass(), clazz -> 0);
                ++amt;
                tempComp.get(req.getActionType()).put(jeiComp.getJEIRequirementClass(), amt);
                if (!componentsFound.containsKey(jeiComp.getJEIRequirementClass())) {
                    componentsFound.put(jeiComp.getJEIRequirementClass(), jeiComp);
                }
            }
            for (final Map.Entry<IOType, Map<Class<?>, Integer>> cmpEntry : tempComp.entrySet()) {
                for (final Map.Entry<Class<?>, Integer> cntEntry : cmpEntry.getValue().entrySet()) {
                    final int current = componentCounts.computeIfAbsent(cmpEntry.getKey(), ioType -> new HashMap()).computeIfAbsent(cntEntry.getKey(), clazz -> 0);
                    if (cntEntry.getValue() > current) {
                        componentCounts.get(cmpEntry.getKey()).put(cntEntry.getKey(), cntEntry.getValue());
                    }
                }
            }
            int tipLength = 0;
            for (final RequirementTip tip : RegistriesMM.REQUIREMENT_TIPS_REGISTRY) {
                final Collection<ComponentRequirement<?, ?>> requirements = tip.filterRequirements(recipe, recipe.getCraftingRequirements());
                if (!requirements.isEmpty()) {
                    final List<String> tooltip = tip.buildTooltip(recipe, requirements);
                    if (tooltip.isEmpty()) {
                        continue;
                    }
                    for (final String tipString : tooltip) {
                        final int length = fr.func_78256_a(tipString);
                        if (length > widestTooltip) {
                            widestTooltip = length;
                        }
                    }
                    tipLength += 9 * tooltip.size();
                    tipLength += 2;
                }
            }
            if (tipLength > longestTooltip) {
                longestTooltip = tipLength;
            }
        }
        List<Class<?>> classes = Lists.newLinkedList((Iterable)componentsFound.keySet());
        classes.sort((o1, o2) -> {
            final RecipeLayoutPart<?> part1 = componentsFound.get(o1).getTemplateLayout();
            final RecipeLayoutPart<?> part2 = componentsFound.get(o2).getTemplateLayout();
            return part2.getComponentHorizontalSortingOrder() - part1.getComponentHorizontalSortingOrder();
        });
        for (final Class<?> clazz : classes) {
            final Map<Class<?>, Integer> compMap = componentCounts.get(IOType.INPUT);
            if (compMap != null && compMap.containsKey(clazz)) {
                final ComponentRequirement.JEIComponent<?> component = componentsFound.get(clazz);
                final RecipeLayoutPart<?> layoutHelper = component.getTemplateLayout();
                final int amt = compMap.get(clazz);
                int partOffsetX = offsetX;
                final int originalOffsetX = offsetX;
                int partOffsetY = offsetY;
                for (int i = 0; i < amt; ++i) {
                    if (i > 0 && i % layoutHelper.getMaxHorizontalCount() == 0) {
                        partOffsetY += layoutHelper.getComponentHeight() + layoutHelper.getComponentVerticalGap();
                        partOffsetX = originalOffsetX;
                    }
                    this.inputComponents.add(component.getLayoutPart(new Point(partOffsetX, partOffsetY)));
                    partOffsetX += layoutHelper.getComponentWidth() + layoutHelper.getComponentHorizontalGap();
                    if (partOffsetX > offsetX) {
                        offsetX = partOffsetX;
                    }
                    if (partOffsetY + layoutHelper.getComponentHeight() > highestY) {
                        highestY = partOffsetY + layoutHelper.getComponentHeight();
                    }
                }
            }
        }
        offsetX += 4;
        final int tempArrowOffsetX = offsetX;
        offsetX += RecipeLayoutHelper.PART_PROCESS_ARROW.xSize;
        offsetX += 4;
        classes = Lists.newLinkedList((Iterable)componentsFound.keySet());
        classes.sort((o1, o2) -> {
            final RecipeLayoutPart<?> part3 = componentsFound.get(o1).getTemplateLayout();
            final RecipeLayoutPart<?> part4 = componentsFound.get(o2).getTemplateLayout();
            return part3.getComponentHorizontalSortingOrder() - part4.getComponentHorizontalSortingOrder();
        });
        for (final Class<?> clazz2 : classes) {
            final Map<Class<?>, Integer> compMap2 = componentCounts.get(IOType.OUTPUT);
            if (compMap2 != null && compMap2.containsKey(clazz2)) {
                final ComponentRequirement.JEIComponent<?> component2 = componentsFound.get(clazz2);
                final RecipeLayoutPart<?> layoutHelper2 = component2.getTemplateLayout();
                final int amt2 = compMap2.get(clazz2);
                int partOffsetX2 = offsetX;
                final int originalOffsetX2 = offsetX;
                int partOffsetY2 = offsetY;
                for (int j = 0; j < amt2; ++j) {
                    if (j > 0 && j % layoutHelper2.getMaxHorizontalCount() == 0) {
                        partOffsetY2 += layoutHelper2.getComponentHeight() + layoutHelper2.getComponentVerticalGap();
                        partOffsetX2 = originalOffsetX2;
                    }
                    this.outputComponents.add(component2.getLayoutPart(new Point(partOffsetX2, partOffsetY2)));
                    partOffsetX2 += layoutHelper2.getComponentWidth() + layoutHelper2.getComponentHorizontalGap();
                    if (partOffsetX2 > offsetX) {
                        offsetX = partOffsetX2;
                    }
                    if (partOffsetY2 + layoutHelper2.getComponentHeight() > highestY) {
                        highestY = partOffsetY2 + layoutHelper2.getComponentHeight();
                    }
                }
            }
        }
        final int halfY = highestY / 2;
        this.offsetProcessArrow = new Point(tempArrowOffsetX, halfY / 2);
        this.rectangleProcessArrow = new Rectangle(this.offsetProcessArrow.x, this.offsetProcessArrow.y, RecipeLayoutHelper.PART_PROCESS_ARROW.xSize, RecipeLayoutHelper.PART_PROCESS_ARROW.zSize);
        highestY += longestTooltip;
        widestTooltip += 8;
        if (widestTooltip > offsetX) {
            offsetX = widestTooltip;
        }
        return new Point(offsetX, highestY);
    }
    
    public String getUid() {
        return this.category;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getModName() {
        return "Modular Machinery";
    }
    
    public IDrawable getBackground() {
        return this.sizeEmptyDrawable;
    }
    
    public void drawExtras(final Minecraft minecraft) {
        RecipeLayoutHelper.PART_PROCESS_ARROW.drawable.draw(minecraft, this.offsetProcessArrow.x, this.offsetProcessArrow.y);
        for (final RecipeLayoutPart slot : this.inputComponents) {
            slot.drawBackground(minecraft);
        }
        for (final RecipeLayoutPart slot : this.outputComponents) {
            slot.drawBackground(minecraft);
        }
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final DynamicRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final List<Class<?>> foundClasses = new LinkedList<Class<?>>();
        Class<?> clazz = null;
        for (final IOType type : IOType.values()) {
            final Iterator iterator = recipeWrapper.finalOrderedComponents.get(type).keySet().iterator();
            while (iterator.hasNext()) {
                clazz = (Class<?>)iterator.next();
                if (clazz.equals(Long.class)) {
                    continue;
                }
                if (foundClasses.contains(clazz)) {
                    continue;
                }
                foundClasses.add(clazz);
            }
        }
        for (final Class<?> clazz2 : foundClasses) {
            int amtCompInputs = 0;
            final IGuiIngredientGroup<?> clazzGroup = (IGuiIngredientGroup<?>)recipeLayout.getIngredientsGroup((Class)clazz2);
            int compSlotIndex = 0;
            for (final RecipeLayoutPart slot : this.inputComponents.stream().filter(c -> clazz.isAssignableFrom(c.getLayoutTypeClass())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())) {
                clazzGroup.init(compSlotIndex, true, slot.provideIngredientRenderer(), slot.getOffset().x, slot.getOffset().y, slot.getComponentWidth(), slot.getComponentHeight(), slot.getRendererPaddingX(), slot.getRendererPaddingY());
                ++compSlotIndex;
                ++amtCompInputs;
            }
            for (final RecipeLayoutPart slot : this.outputComponents.stream().filter(c -> clazz.isAssignableFrom(c.getLayoutTypeClass())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())) {
                clazzGroup.init(compSlotIndex, false, slot.provideIngredientRenderer(), slot.getOffset().x, slot.getOffset().y, slot.getComponentWidth(), slot.getComponentHeight(), slot.getRendererPaddingX(), slot.getRendererPaddingY());
                ++compSlotIndex;
            }
            clazzGroup.set(ingredients);
            final int finalAmtInputs = amtCompInputs;
            clazzGroup.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
                final Map<Class<?>, List<ComponentRequirement<?, ?>>> components = recipeWrapper.finalOrderedComponents.get(input ? IOType.INPUT : IOType.OUTPUT);
                if (components != null) {
                    final List<ComponentRequirement<?, ?>> compList = components.get(clazz2);
                    final int index = input ? slotIndex : (slotIndex - finalAmtInputs);
                    if (index < 0 || index >= compList.size()) {
                        return;
                    }
                    final ComponentRequirement.JEIComponent jeiComp = compList.get(index).provideJEIComponent();
                    jeiComp.onJEIHoverTooltip(index, input, ingredient, tooltip);
                }
            });
        }
    }
}
