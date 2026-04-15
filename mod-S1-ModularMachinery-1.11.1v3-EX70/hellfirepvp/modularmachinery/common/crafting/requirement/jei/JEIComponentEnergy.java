// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.jei;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutPart;
import java.awt.Point;
import com.google.common.collect.Lists;
import java.util.List;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementEnergy;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class JEIComponentEnergy extends ComponentRequirement.JEIComponent<Long>
{
    private final RequirementEnergy requirement;
    
    public JEIComponentEnergy(final RequirementEnergy requirement) {
        this.requirement = requirement;
    }
    
    @Override
    public Class<Long> getJEIRequirementClass() {
        return Long.class;
    }
    
    @Override
    public List<Long> getJEIIORequirements() {
        final long var = this.requirement.getRequiredEnergyPerTick();
        return Lists.newArrayList((Object[])new Long[] { var });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public RecipeLayoutPart<Long> getLayoutPart(final Point offset) {
        return new RecipeLayoutPart.Energy(offset);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onJEIHoverTooltip(final int slotIndex, final boolean input, final Long ingredient, final List<String> tooltip) {
    }
}
