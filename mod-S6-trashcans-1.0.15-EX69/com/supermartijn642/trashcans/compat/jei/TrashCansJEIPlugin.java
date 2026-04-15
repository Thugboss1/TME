// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.compat.jei;

import mezz.jei.api.gui.IGhostIngredientHandler;
import com.supermartijn642.trashcans.screen.TrashCanScreen;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class TrashCansJEIPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        registry.addGhostIngredientHandler((Class)TrashCanScreen.class, (IGhostIngredientHandler)new GhostIngredientHandler());
    }
}
