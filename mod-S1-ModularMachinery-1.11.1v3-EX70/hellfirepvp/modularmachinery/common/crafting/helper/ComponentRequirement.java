// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.helper;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutPart;
import java.awt.Point;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import javax.annotation.Nonnull;
import hellfirepvp.modularmachinery.common.util.ResultChance;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;

public abstract class ComponentRequirement<T, V extends RequirementType<T, ? extends ComponentRequirement<T, V>>>
{
    public static final int PRIORITY_WEIGHT_ENERGY = 50000000;
    public static final int PRIORITY_WEIGHT_FLUID = 100;
    public static final int PRIORITY_WEIGHT_ITEM = 50000;
    private final IOType actionType;
    private final V requirementType;
    private ComponentSelectorTag tag;
    
    public ComponentRequirement(final V requirementType, final IOType actionType) {
        this.tag = null;
        this.requirementType = requirementType;
        this.actionType = actionType;
    }
    
    public final V getRequirementType() {
        return this.requirementType;
    }
    
    public final IOType getActionType() {
        return this.actionType;
    }
    
    public final void setTag(final ComponentSelectorTag tag) {
        this.tag = tag;
    }
    
    public final ComponentSelectorTag getTag() {
        return this.tag;
    }
    
    public int getSortingWeight() {
        return 0;
    }
    
    public abstract boolean isValidComponent(final ProcessingComponent<?> p0, final RecipeCraftingContext p1);
    
    public abstract boolean startCrafting(final ProcessingComponent<?> p0, final RecipeCraftingContext p1, final ResultChance p2);
    
    @Nonnull
    public abstract CraftCheck finishCrafting(final ProcessingComponent<?> p0, final RecipeCraftingContext p1, final ResultChance p2);
    
    @Nonnull
    public abstract CraftCheck canStartCrafting(final ProcessingComponent<?> p0, final RecipeCraftingContext p1, final List<ComponentOutputRestrictor> p2);
    
    public abstract ComponentRequirement<T, V> deepCopy();
    
    public abstract ComponentRequirement<T, V> deepCopyModified(final List<RecipeModifier> p0);
    
    public abstract void startRequirementCheck(final ResultChance p0, final RecipeCraftingContext p1);
    
    public abstract void endRequirementCheck();
    
    @Nonnull
    public abstract String getMissingComponentErrorMessage(final IOType p0);
    
    public abstract JEIComponent<T> provideJEIComponent();
    
    public abstract static class JEIComponent<T>
    {
        public abstract Class<T> getJEIRequirementClass();
        
        public abstract List<T> getJEIIORequirements();
        
        @SideOnly(Side.CLIENT)
        public abstract RecipeLayoutPart<T> getLayoutPart(final Point p0);
        
        @SideOnly(Side.CLIENT)
        public RecipeLayoutPart<T> getTemplateLayout() {
            return this.getLayoutPart(new Point(0, 0));
        }
        
        @SideOnly(Side.CLIENT)
        public abstract void onJEIHoverTooltip(final int p0, final boolean p1, final T p2, final List<String> p3);
    }
    
    public abstract static class PerTick<T, V extends RequirementType<T, ? extends PerTick<T, V>>> extends ComponentRequirement<T, V>
    {
        public PerTick(final V requirementType, final IOType actionType) {
            super(requirementType, actionType);
        }
        
        public abstract void startIOTick(final RecipeCraftingContext p0, final float p1);
        
        @Nonnull
        public abstract CraftCheck resetIOTick(final RecipeCraftingContext p0);
        
        @Nonnull
        public abstract CraftCheck doIOTick(final ProcessingComponent<?> p0, final RecipeCraftingContext p1);
    }
    
    public interface ChancedRequirement
    {
        void setChance(final float p0);
    }
}
