// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.integration.jei.component;

import me.bob302.modulardecorations.common.integration.jei.recipelayout.LayoutAnimation;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutPart;
import java.awt.Point;
import java.util.Collections;
import java.util.List;
import me.bob302.modulardecorations.common.crafting.requirment.RequirementAnimation;
import me.bob302.modulardecorations.common.integration.jei.ingredient.Animation;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class JEIComponentAnimation extends ComponentRequirement.JEIComponent<Animation>
{
    public JEIComponentAnimation(final RequirementAnimation requirementAnimation) {
    }
    
    public Class<Animation> getJEIRequirementClass() {
        return Animation.class;
    }
    
    public List<Animation> getJEIIORequirements() {
        final Animation animation = new Animation();
        return Collections.singletonList(animation);
    }
    
    public RecipeLayoutPart<Animation> getLayoutPart(final Point offset) {
        return new LayoutAnimation(offset);
    }
    
    public void onJEIHoverTooltip(final int slotIndex, final boolean input, final Animation ingredient, final List<String> tooltip) {
    }
}
