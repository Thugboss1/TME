// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.integration;

import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.awt.Rectangle;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiContainer;
import com.brandon3055.brandonscore.api.IJEIClearance;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class BCJEIPlugin implements IModPlugin
{
    public static IJeiRuntime jeiRuntime;
    public static IIngredientRegistry ingredientRegistry;
    
    public void register(final IModRegistry registry) {
        ModFeatureParser.getFeaturesToHide(stack -> registry.getJeiHelpers().getIngredientBlacklist().addIngredientToBlacklist((Object)stack));
        BCJEIPlugin.ingredientRegistry = registry.getIngredientRegistry();
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new IAdvancedGuiHandler() {
                public Class getGuiContainerClass() {
                    return IJEIClearance.class;
                }
                
                @Nullable
                public List<Rectangle> getGuiExtraAreas(final GuiContainer guiContainer) {
                    if (guiContainer instanceof IJEIClearance) {
                        return ((IJEIClearance)guiContainer).getGuiExtraAreas();
                    }
                    return new ArrayList<Rectangle>();
                }
            } });
    }
    
    public void onRuntimeAvailable(final IJeiRuntime iJeiRuntime) {
        BCJEIPlugin.jeiRuntime = iJeiRuntime;
    }
    
    static {
        BCJEIPlugin.jeiRuntime = null;
        BCJEIPlugin.ingredientRegistry = null;
    }
}
