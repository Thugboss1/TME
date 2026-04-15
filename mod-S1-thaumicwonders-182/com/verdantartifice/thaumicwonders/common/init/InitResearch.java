// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.init;

import thaumcraft.api.research.ScanEntity;
import com.verdantartifice.thaumicwonders.common.entities.monsters.EntityCorruptionAvatar;
import thaumcraft.api.research.IScanThing;
import thaumcraft.api.research.ScanningManager;
import thaumcraft.api.research.ScanItem;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import com.verdantartifice.thaumicwonders.common.research.theorycraft.CardInducedMadness;
import com.verdantartifice.thaumicwonders.common.research.theorycraft.CardInducedInspiration;
import com.verdantartifice.thaumicwonders.common.research.theorycraft.AidMadnessEngine;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;
import thaumcraft.api.research.theorycraft.TheorycraftManager;
import com.verdantartifice.thaumicwonders.common.research.theorycraft.AidInspirationEngine;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.research.ResearchCategories;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.aspects.AspectList;

public class InitResearch
{
    public static void initResearch() {
        initCategories();
        initResearchLocations();
        initTheorycraft();
        initScannables();
    }
    
    private static void initCategories() {
        ResearchCategories.registerCategory("THAUMIC_WONDERS", "FIRSTSTEPS", new AspectList(), new ResourceLocation("thaumicwonders", "textures/gui/wonder_chest.png"), new ResourceLocation("thaumicwonders", "textures/gui/gui_research_back.jpg"), new ResourceLocation("thaumcraft", "textures/gui/gui_research_back_over.png"));
    }
    
    private static void initResearchLocations() {
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicwonders", "research/misc"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicwonders", "research/alchemy"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicwonders", "research/artifice"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicwonders", "research/infusion"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicwonders", "research/eldritch"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicwonders", "research/scans"));
    }
    
    private static void initTheorycraft() {
        TheorycraftManager.registerAid((ITheorycraftAid)new AidInspirationEngine());
        TheorycraftManager.registerAid((ITheorycraftAid)new AidMadnessEngine());
        TheorycraftManager.registerCard((Class)CardInducedInspiration.class);
        TheorycraftManager.registerCard((Class)CardInducedMadness.class);
    }
    
    private static void initScannables() {
        ScanningManager.addScannableThing((IScanThing)new ScanItem("!TWOND_PRIMORDIAL_GRAIN", new ItemStack(ItemsTW.PRIMORDIAL_GRAIN)));
        ScanningManager.addScannableThing((IScanThing)new ScanEntity("!TWOND_CORRUPTION_AVATAR", (Class)EntityCorruptionAvatar.class, true));
    }
}
