// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.event;

import java.util.Iterator;
import com.buuz135.thaumicjei.category.IHasResearch;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import com.buuz135.thaumicjei.ThaumcraftJEIPlugin;
import com.buuz135.thaumicjei.config.ThaumicConfig;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import thaumcraft.api.research.ResearchEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicjei", value = { Side.CLIENT })
public class ResearchManager
{
    private static int timeToSync;
    
    @SubscribeEvent
    public static void onResearch(final ResearchEvent.Research event) {
        Minecraft.func_71410_x().func_152344_a(() -> sync(event.getResearchKey()));
    }
    
    @SubscribeEvent
    public static void onJoin(final WorldEvent.Load event) {
        if (event.getWorld() instanceof WorldClient) {
            ResearchManager.timeToSync = 20;
        }
    }
    
    @SubscribeEvent
    public static void onTick(final TickEvent.ClientTickEvent event) {
        if (ResearchManager.timeToSync >= 0 && event.phase == TickEvent.Phase.END) {
            if (ResearchManager.timeToSync == 0) {
                sync("");
            }
            --ResearchManager.timeToSync;
        }
    }
    
    private static void sync(final String current) {
        if (!ThaumicConfig.hideRecipesIfMissingResearch) {
            return;
        }
        if (Minecraft.func_71410_x().field_71439_g == null || ThaumcraftJEIPlugin.runtime == null) {
            ResearchManager.timeToSync = 20;
            return;
        }
        if (Minecraft.func_71410_x().field_71439_g.hasCapability(ThaumcraftCapabilities.KNOWLEDGE, (EnumFacing)null)) {
            for (final String uuid : new String[] { ThaumcraftJEIPlugin.arcaneWorkbenchCategory.getUid(), ThaumcraftJEIPlugin.crucibleCategory.getUid(), ThaumcraftJEIPlugin.infusionCategory.getUid() }) {
                if (ThaumcraftJEIPlugin.runtime.getRecipeRegistry().getRecipeCategory(uuid) != null) {
                    for (final Object o : ThaumcraftJEIPlugin.runtime.getRecipeRegistry().getRecipeWrappers(ThaumcraftJEIPlugin.runtime.getRecipeRegistry().getRecipeCategory(uuid))) {
                        if (o != null) {
                            ThaumcraftJEIPlugin.runtime.getRecipeRegistry().hideRecipe((IRecipeWrapper)o, uuid);
                        }
                    }
                }
            }
            final IPlayerKnowledge knowledge = (IPlayerKnowledge)Minecraft.func_71410_x().field_71439_g.getCapability(ThaumcraftCapabilities.KNOWLEDGE, (EnumFacing)null);
            if (knowledge == null) {
                ResearchManager.timeToSync = 100;
                return;
            }
            for (final IRecipeWrapper recipeWrapper : ThaumcraftJEIPlugin.recipes.keySet()) {
                if (recipeWrapper instanceof IHasResearch) {
                    boolean hasAll = true;
                    for (final String research : ((IHasResearch)recipeWrapper).getResearch()) {
                        for (final String subResearch : research.split("&&")) {
                            if (!current.equalsIgnoreCase(subResearch)) {
                                if (!knowledge.isResearchComplete(subResearch)) {
                                    hasAll = false;
                                    break;
                                }
                            }
                        }
                    }
                    if (!hasAll) {
                        continue;
                    }
                    ThaumcraftJEIPlugin.runtime.getRecipeRegistry().unhideRecipe(recipeWrapper, (String)ThaumcraftJEIPlugin.recipes.get(recipeWrapper));
                }
            }
        }
    }
    
    static {
        ResearchManager.timeToSync = -1;
    }
}
