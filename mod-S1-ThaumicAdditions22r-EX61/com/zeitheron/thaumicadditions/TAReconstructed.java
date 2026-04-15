// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions;

import org.apache.logging.log4j.LogManager;
import com.zeitheron.thaumicadditions.api.ShadowEnchantment;
import net.minecraft.init.Enchantments;
import com.zeitheron.hammercore.utils.ReflectionUtil;
import java.lang.reflect.Modifier;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.thaumicadditions.api.AttributesTAR;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import java.util.Iterator;
import thaumcraft.api.research.theorycraft.TheorycraftManager;
import com.zeitheron.thaumicadditions.misc.theorycraft.CardThaumicAdditions;
import java.util.Arrays;
import thaumcraft.common.entities.monster.EntityPech;
import java.util.ArrayList;
import thaumcraft.api.internal.WeightedRandomLoot;
import com.zeitheron.thaumicadditions.init.SealsTAR;
import com.zeitheron.thaumicadditions.init.PotionsTAR;
import com.zeitheron.thaumicadditions.init.RecipesTAR;
import thaumcraft.api.research.ResearchCategories;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.ModMetadata;
import com.zeitheron.thaumicadditions.entity.EntityEssentiaShot;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import com.zeitheron.hammercore.internal.SimpleRegistration;
import com.zeitheron.thaumicadditions.init.GuisTAR;
import com.zeitheron.thaumicadditions.init.KnowledgeTAR;
import com.zeitheron.thaumicadditions.init.FluidsTAR;
import com.zeitheron.hammercore.mod.ModuleLister;
import com.zeitheron.hammercore.utils.HammerCoreUtils;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import java.lang.reflect.Field;
import com.zeitheron.thaumicadditions.compat.ITARC;
import java.util.List;
import thaumcraft.api.research.ResearchCategory;
import net.minecraftforge.fml.common.SidedProxy;
import com.zeitheron.thaumicadditions.proxy.CommonProxy;
import net.minecraft.creativetab.CreativeTabs;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thaumadditions", name = "Thaumic Additions: Reconstructed", version = "22r", certificateFingerprint = "4d7b29cd19124e986da685107d16ce4b49bc0a97", dependencies = "required-after:hammercore@[2.0.5.5,);required-after:thaumcraft@[6.1.BETA26,);before:iceandfire", updateJSON = "https://dccg.herokuapp.com/api/fmluc/232564", acceptedMinecraftVersions = "[1.12.2]")
public class TAReconstructed
{
    public static final Logger LOG;
    @Mod.Instance
    public static TAReconstructed instance;
    public static CreativeTabs tab;
    @SidedProxy(serverSide = "com.zeitheron.thaumicadditions.proxy.CommonProxy", clientSide = "com.zeitheron.thaumicadditions.proxy.ClientProxy")
    public static CommonProxy proxy;
    public static ResearchCategory RES_CAT;
    public static List<ITARC> arcs;
    static Field registryNameIMPL;
    
    @Mod.EventHandler
    public void certificateViolation(final FMLFingerprintViolationEvent e) {
        TAReconstructed.LOG.warn("*****************************");
        TAReconstructed.LOG.warn("WARNING: Somebody has been tampering with Thaumic Additions (Reconstructed) jar!");
        TAReconstructed.LOG.warn("It is highly recommended that you redownload mod from https://www.curseforge.com/projects/247401 !");
        TAReconstructed.LOG.warn("*****************************");
        HammerCore.invalidCertificates.put("thaumadditions", "https://www.curseforge.com/projects/232564");
    }
    
    @Mod.EventHandler
    public void construct(final FMLConstructionEvent e) {
        MinecraftForge.EVENT_BUS.register((Object)TAReconstructed.proxy);
        TAReconstructed.proxy.construct();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        TAReconstructed.tab = HammerCoreUtils.createStaticIconCreativeTab("thaumadditions", new ItemStack((Item)ItemsTAR.SEAL_GLOBE));
        TAReconstructed.arcs = ModuleLister.createModules((Class)ITARC.class, (String)null, e.getAsmData());
        FluidsTAR.init.call();
        MinecraftForge.EVENT_BUS.register((Object)this);
        MinecraftForge.EVENT_BUS.register((Object)TAReconstructed.proxy);
        final ModMetadata meta = e.getModMetadata();
        meta.autogenerated = false;
        meta.version = "22r";
        meta.modId = "thaumadditions";
        meta.name = "Thaumic Additions: Reconstructed";
        meta.authorList = HammerCore.AUTHORS;
        KnowledgeTAR.clInit.call();
        GuisTAR.register();
        SimpleRegistration.registerFieldItemsFrom((Class)ItemsTAR.class, "thaumadditions", TAReconstructed.tab);
        SimpleRegistration.registerFieldBlocksFrom((Class)BlocksTAR.class, "thaumadditions", TAReconstructed.tab);
        BlocksTAR.loadAspectBlocks();
        EntityRegistry.registerModEntity(new ResourceLocation("thaumadditions", "chester"), (Class)EntityChester.class, "thaumadditions.chester", 0, (Object)TAReconstructed.instance, 256, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumadditions", "essentia_shot"), (Class)EntityEssentiaShot.class, "thaumadditions.essentia_shot", 1, (Object)TAReconstructed.instance, 64, 1, true);
        TAReconstructed.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent e) {
        for (final ITARC a : TAReconstructed.arcs) {
            a.init();
        }
        TAReconstructed.proxy.init();
        TAReconstructed.RES_CAT = ResearchCategories.registerCategory("THAUMADDITIONS", "UNLOCKINFUSION", new AspectList().add(Aspect.ALCHEMY, 30).add(Aspect.FLUX, 10).add(Aspect.MAGIC, 10).add(Aspect.LIFE, 5).add(Aspect.AVERSION, 5).add(Aspect.DESIRE, 5).add(Aspect.WATER, 5), new ResourceLocation("thaumadditions", "textures/gui/thaumonomicon_icon.png"), CommonProxy.TEXTURE_THAUMONOMICON_BG, new ResourceLocation("thaumadditions", "textures/gui/gui_research_back_over.png"));
        RecipesTAR.init.call();
        PotionsTAR.register.call();
        SealsTAR.init();
        WeightedRandomLoot.lootBagRare.add(new WeightedRandomLoot(new ItemStack((Item)ItemsTAR.ZEITH_SCALES), 1));
        EntityPech.tradeInventory.get(2).add(Arrays.asList(5, new ItemStack((Item)ItemsTAR.ZEITH_SCALES)));
        TheorycraftManager.registerCard((Class)CardThaumicAdditions.class);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent e) {
        TAReconstructed.proxy.postInit();
        KnowledgeTAR.init.call();
        KnowledgeTAR.insertAspects.call();
        RecipesTAR.postInit.call();
        setupShadowEnchanting();
    }
    
    @SubscribeEvent
    public void entityInit(final EntityEvent.EntityConstructing e) {
        if (e.getEntity() instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)e.getEntity();
            p.func_110140_aT().func_111150_b(AttributesTAR.SOUND_SENSIVITY);
        }
    }
    
    public static void resetRegistryName(final IForgeRegistryEntry.Impl<?> impl) {
        if (TAReconstructed.registryNameIMPL == null) {
            TAReconstructed.registryNameIMPL = IForgeRegistryEntry.Impl.class.getDeclaredFields()[2];
        }
        try {
            if (Modifier.isFinal(TAReconstructed.registryNameIMPL.getModifiers())) {
                ReflectionUtil.setFinalField(TAReconstructed.registryNameIMPL, (Object)impl, (Object)null);
            }
            else {
                TAReconstructed.registryNameIMPL.setAccessible(true);
                TAReconstructed.registryNameIMPL.set(impl, null);
            }
        }
        catch (final ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
    
    public static void setupShadowEnchanting() {
        ShadowEnchantment.registerEnchantment(Enchantments.field_185307_s, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.TOOL, 16).multiplyByLvl(Aspect.PROTECT, 4), new ResourceLocation("thaumadditions", "textures/enchantments/unbreaking.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_92091_k, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.EXCHANGE, 20).multiplyByLvl(Aspect.PROTECT, 6), new ResourceLocation("thaumadditions", "textures/enchantments/thorns.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185302_k, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.AVERSION, 20).constant(KnowledgeTAR.EXITIUM, 20), new ResourceLocation("thaumadditions", "textures/enchantments/sharpness.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185310_v, ShadowEnchantment.aspectBuilder().constant(KnowledgeTAR.IMPERIUM, 5).multiplyByLvl(Aspect.EXCHANGE, 12), new ResourceLocation("thaumadditions", "textures/enchantments/punch.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_180310_c, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.PROTECT, 20), new ResourceLocation("thaumadditions", "textures/enchantments/protection.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_151369_A, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.DESIRE, 20), new ResourceLocation("thaumadditions", "textures/enchantments/lure.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185304_p, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.DESIRE, 20).constant(Aspect.EXCHANGE, 10), new ResourceLocation("thaumadditions", "textures/enchantments/looting.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_180313_o, ShadowEnchantment.aspectBuilder().multiplyByLvl(KnowledgeTAR.IMPERIUM, 5).multiplyByLvl(Aspect.EXCHANGE, 12), new ResourceLocation("thaumadditions", "textures/enchantments/knockback.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185312_x, ShadowEnchantment.aspectBuilder().constant(KnowledgeTAR.CAELES, 5), new ResourceLocation("thaumadditions", "textures/enchantments/infinity.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185308_t, ShadowEnchantment.aspectBuilder().constant(KnowledgeTAR.VISUM, 5).multiplyByLvl(Aspect.DESIRE, 20).multiplyByLvl(Aspect.ELDRITCH, 10).multiplyByLvl(Aspect.MIND, 5), new ResourceLocation("thaumadditions", "textures/enchantments/fortune.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_77329_d, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.PROTECT, 20).multiplyByLvl(Aspect.FIRE, 10), new ResourceLocation("thaumadditions", "textures/enchantments/fire_protection.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_180309_e, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.FLIGHT, 20).multiplyByLvl(Aspect.AIR, 10), new ResourceLocation("thaumadditions", "textures/enchantments/feather_falling.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185297_d, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.PROTECT, 20).multiplyByLvl(KnowledgeTAR.EXITIUM, 10), new ResourceLocation("thaumadditions", "textures/enchantments/blast_protection.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185306_r, ShadowEnchantment.aspectBuilder().constant(Aspect.ORDER, 100).constant(Aspect.DESIRE, 10).constant(KnowledgeTAR.FLUCTUS, 10), new ResourceLocation("thaumadditions", "textures/enchantments/silk_touch.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185303_l, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.AVERSION, 10), new ResourceLocation("thaumadditions", "textures/enchantments/smite.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_77334_n, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.AVERSION, 10).multiplyByLvl(Aspect.FIRE, 20), new ResourceLocation("thaumadditions", "textures/enchantments/fire_aspect.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_151370_z, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.WATER, 20).multiplyByLvl(Aspect.EXCHANGE, 15), new ResourceLocation("thaumadditions", "textures/enchantments/luck_of_the_sea.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185309_u, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.AVERSION, 15).multiplyByLvl(Aspect.FLIGHT, 10).multiplyByLvl(Aspect.AIR, 2), new ResourceLocation("thaumadditions", "textures/enchantments/power.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185305_q, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.ORDER, 5).multiplyByLvl(Aspect.EXCHANGE, 10).multiplyByLvl(Aspect.TOOL, 10), new ResourceLocation("thaumadditions", "textures/enchantments/efficiency.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185301_j, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.COLD, 20), new ResourceLocation("thaumadditions", "textures/enchantments/frost_walker.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185298_f, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.WATER, 20).multiplyByLvl(KnowledgeTAR.VENTUS, 20).multiplyByLvl(Aspect.EXCHANGE, 5), new ResourceLocation("thaumadditions", "textures/enchantments/respiration.png"), null);
        ShadowEnchantment.registerEnchantment(Enchantments.field_185296_A, ShadowEnchantment.aspectBuilder().multiplyByLvl(Aspect.DESIRE, 200).multiplyByLvl(KnowledgeTAR.IMPERIUM, 300).multiplyByLvl(Aspect.EXCHANGE, 500), new ResourceLocation("thaumadditions", "textures/enchantments/mending.png"), null);
    }
    
    static {
        LOG = LogManager.getLogger("thaumadditions");
    }
}
