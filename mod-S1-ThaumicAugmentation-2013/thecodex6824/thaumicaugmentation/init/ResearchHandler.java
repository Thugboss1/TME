// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import thecodex6824.thaumicaugmentation.common.research.theorycraft.ResearchAidRiftMonitor;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;
import thecodex6824.thaumicaugmentation.common.research.theorycraft.ResearchAidRiftJar;
import thecodex6824.thaumicaugmentation.common.research.theorycraft.ResearchCardRiftMonitor;
import thaumcraft.api.research.theorycraft.TheorycraftManager;
import thecodex6824.thaumicaugmentation.common.research.theorycraft.ResearchCardRiftJar;
import thecodex6824.thaumicaugmentation.common.entity.EntityPrimalWisp;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocasterBase;
import thecodex6824.thaumicaugmentation.common.research.ScanEntityWithPeacefulFallback;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.init.Items;
import thecodex6824.thaumicaugmentation.common.research.ScanTool;
import thaumcraft.api.research.ScanBlockState;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thaumcraft.api.research.ScanEntity;
import thecodex6824.thaumicaugmentation.common.entity.EntityDimensionalFracture;
import thaumcraft.api.research.ScanItem;
import net.minecraft.item.ItemStack;
import thaumcraft.api.research.IScanThing;
import thaumcraft.api.research.ScanningManager;
import thaumcraft.api.research.ScanBlock;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.api.ThaumicAugmentationAPI;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.research.ResearchCategories;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.aspects.AspectList;

public final class ResearchHandler
{
    private ResearchHandler() {
    }
    
    public static void init() {
        ResearchCategories.registerCategory("THAUMIC_AUGMENTATION", "FIRSTSTEPS", new AspectList(), new ResourceLocation("thaumicaugmentation", "textures/gui/base_research_icon.png"), new ResourceLocation("thaumicaugmentation", "textures/gui/research_background.jpg"), new ResourceLocation("thaumcraft", "textures/gui/gui_research_back_over.png"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/misc.json"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/foci.json"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/gauntlets.json"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/warded.json"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/void.json"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/construct.json"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/baubles.json"));
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/impetus.json"));
        if (!TAConfig.disableWardFocus.getValue()) {
            if (ThaumicAugmentationAPI.isCoremodAvailable()) {
                ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/ward_foci_coremod.json"));
            }
            else {
                ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicaugmentation", "research/ward_foci_no_coremod.json"));
            }
        }
        ScanningManager.addScannableThing((IScanThing)new ScanBlock("f_LEAFSILVERWOOD", new Block[] { BlocksTC.leafSilverwood }));
        ScanningManager.addScannableThing((IScanThing)new ScanItem("f_LEAFSILVERWOOD", new ItemStack(BlocksTC.leafSilverwood)));
        ScanningManager.addScannableThing((IScanThing)new ScanEntity("m_DIMENSIONALFRACTURE", (Class)EntityDimensionalFracture.class, false));
        ScanningManager.addScannableThing((IScanThing)new ScanBlockState("!VOIDSTONE", TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_VOID)));
        ScanningManager.addScannableThing((IScanThing)new ScanBlockState("!VOIDSTONETAINTED", TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_TAINT_NODECAY)));
        ScanningManager.addScannableThing((IScanThing)new ScanBlockState("!VOIDSTONETAINTEDSOIL", TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.SOIL_STONE_TAINT_NODECAY)));
        ScanningManager.addScannableThing((IScanThing)new ScanItem("!VOIDSTONE", new ItemStack(TABlocks.STONE)));
        ScanningManager.addScannableThing((IScanThing)new ScanItem("!VOIDSTONETAINTED", new ItemStack(TABlocks.STONE, 1, ITAStoneType.StoneType.STONE_TAINT_NODECAY.getMeta())));
        ScanningManager.addScannableThing((IScanThing)new ScanItem("!VOIDSTONETAINTEDSOIL", new ItemStack(TABlocks.STONE, 1, ITAStoneType.StoneType.SOIL_STONE_TAINT_NODECAY.getMeta())));
        ScanningManager.addScannableThing((IScanThing)new ScanTool("f_STRONGPICKAXE", "pickaxe", 3));
        ScanningManager.addScannableThing((IScanThing)new ScanItem("f_FLINTANDSTEEL", new ItemStack(Items.field_151033_d, 1, 32767)));
        ScanningManager.addScannableThing((IScanThing)new ScanEntityWithPeacefulFallback("m_CREEPER", new ScanEntity("m_CREEPER", (Class)EntityCreeper.class, true), (IScanThing)new ScanItem("m_CREEPER", new ItemStack(Items.field_151016_H))));
        ScanningManager.addScannableThing((IScanThing)new ScanItem("!ELYTRA", new ItemStack(Items.field_185160_cR)));
        ScanningManager.addScannableThing((IScanThing)new ScanEntity("!AUTOCASTER", (Class)EntityAutocasterBase.class, true));
        ScanningManager.addScannableThing((IScanThing)new ScanItem("m_ELDRITCHBOSS", new ItemStack(TAItems.RESEARCH_NOTES, 1, 0)));
        ScanningManager.addScannableThing((IScanThing)new ScanEntity("!PRIMALWISP", (Class)EntityPrimalWisp.class, true));
        TheorycraftManager.registerCard((Class)ResearchCardRiftJar.class);
        TheorycraftManager.registerCard((Class)ResearchCardRiftMonitor.class);
        TheorycraftManager.registerAid((ITheorycraftAid)new ResearchAidRiftJar());
        TheorycraftManager.registerAid((ITheorycraftAid)new ResearchAidRiftMonitor());
    }
}
