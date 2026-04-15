// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.integration.jei;

import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.Collection;
import me.bob302.modulardecorations.common.integration.jei.render.FakeIngredientRenderer;
import me.bob302.modulardecorations.common.integration.jei.helper.AnimationHelper;
import com.google.common.collect.Lists;
import me.bob302.modulardecorations.common.integration.jei.ingredient.Animation;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JeiPlugin implements IModPlugin
{
    public static IGuiHelper GUI_HELPER;
    
    public void register(final IModRegistry registry) {
        JeiPlugin.GUI_HELPER = registry.getJeiHelpers().getGuiHelper();
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
        registry.register((Class)Animation.class, (Collection)Lists.newArrayList(), (IIngredientHelper)new AnimationHelper(), (IIngredientRenderer)new FakeIngredientRenderer());
    }
}
