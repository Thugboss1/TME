// 
// Decompiled by Procyon v0.6.0
// 

package com.mobiusflip.crimsonrevelations;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.research.ResearchCategories;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.aspects.AspectList;
import com.mobiusflip.crimsonrevelations.recipes.CrimsonRecipes;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "crimsonrevelations", name = "Crimson Revelations", version = "0.8", dependencies = "required-after:thaumcraft", acceptedMinecraftVersions = "[1.12.2]")
public class CrimsonRevelations
{
    public static final String MODID = "crimsonrevelations";
    public static final String NAME = "Crimson Revelations";
    public static final String VERSION = "0.8";
    public static final String DEPENDENCIES = "required-after:thaumcraft";
    private static Logger logger;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        CrimsonRevelations.logger = event.getModLog();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        CrimsonRecipes.initRecipes();
        ResearchCategories.registerCategory("CR", "CrimsonRites", new AspectList(), new ResourceLocation("thaumcraft", "textures/items/crimson_rites.png"), new ResourceLocation("thaumcraft", "textures/gui/gui_research_back_1.jpg"), new ResourceLocation("thaumcraft", "textures/gui/gui_research_back_over.png"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("crimsonrevelations", "research/revelations"));
    }
    
    @Mod.EventHandler
    public void postinit(final FMLPostInitializationEvent event) {
    }
}
