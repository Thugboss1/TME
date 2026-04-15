// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.jei;

import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutPart;
import java.awt.Point;
import com.google.common.collect.Lists;
import java.util.List;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementFluid;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluid;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class JEIComponentHybridFluid extends ComponentRequirement.JEIComponent<HybridFluid>
{
    private final RequirementFluid requirement;
    
    public JEIComponentHybridFluid(final RequirementFluid requirement) {
        this.requirement = requirement;
    }
    
    @Override
    public Class<HybridFluid> getJEIRequirementClass() {
        return HybridFluid.class;
    }
    
    @Override
    public List<HybridFluid> getJEIIORequirements() {
        return Lists.newArrayList((Object[])new HybridFluid[] { this.requirement.required });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public RecipeLayoutPart<HybridFluid> getLayoutPart(final Point offset) {
        return new RecipeLayoutPart.Tank(offset);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onJEIHoverTooltip(final int slotIndex, final boolean input, final HybridFluid ingredient, final List<String> tooltip) {
        if (this.requirement.chance < 1.0f && this.requirement.chance >= 0.0f) {
            final String keyNever = input ? "tooltip.machinery.chance.in.never" : "tooltip.machinery.chance.out.never";
            final String keyChance = input ? "tooltip.machinery.chance.in" : "tooltip.machinery.chance.out";
            String chanceStr = String.valueOf(MathHelper.func_76141_d(this.requirement.chance * 100.0f));
            if (this.requirement.chance == 0.0f) {
                tooltip.add(I18n.func_135052_a(keyNever, new Object[0]));
            }
            else {
                if (this.requirement.chance < 0.01f) {
                    chanceStr = "< 1";
                }
                chanceStr += "%";
                tooltip.add(I18n.func_135052_a(keyChance, new Object[] { chanceStr }));
            }
        }
    }
}
