// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import blusunrize.immersiveengineering.common.util.compat.waila.WailaHelper;
import blusunrize.immersiveengineering.common.util.compat.opencomputers.OCHelper;
import blusunrize.immersiveengineering.common.util.compat.crafttweaker.CraftTweakerHelper;
import java.util.HashSet;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fml.common.Loader;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;

public abstract class IECompatModule
{
    public static HashMap<String, Class<? extends IECompatModule>> moduleClasses;
    public static Set<IECompatModule> modules;
    public static boolean serverStartingDone;
    
    public static void doModulesPreInit() {
        for (final Map.Entry<String, Class<? extends IECompatModule>> e : IECompatModule.moduleClasses.entrySet()) {
            if (Loader.isModLoaded((String)e.getKey())) {
                try {
                    if ("ic2".equals(e.getKey()) && Loader.isModLoaded("ic2-classic-spmod")) {
                        continue;
                    }
                    final Boolean enabled = Config.IEConfig.compat.get(e.getKey());
                    if (enabled == null || !enabled) {
                        continue;
                    }
                    final IECompatModule m = e.getValue().newInstance();
                    IECompatModule.modules.add(m);
                    m.preInit();
                }
                catch (final Exception exception) {
                    IELogger.logger.error("Compat module for " + e.getKey() + " could not be preInitialized. Report this and include the error message below!", (Throwable)exception);
                }
            }
        }
    }
    
    public static void doModulesRecipes() {
        for (final IECompatModule compat : IECompatModule.modules) {
            try {
                compat.registerRecipes();
            }
            catch (final Exception exception) {
                IELogger.logger.error("Compat module for " + compat + " could not register recipes. Report this and include the error message below!", (Throwable)exception);
            }
        }
    }
    
    public static void doModulesInit() {
        for (final IECompatModule compat : IECompatModule.modules) {
            try {
                compat.init();
            }
            catch (final Exception exception) {
                IELogger.logger.error("Compat module for " + compat + " could not be initialized. Report this and include the error message below!", (Throwable)exception);
            }
        }
    }
    
    public static void doModulesPostInit() {
        for (final IECompatModule compat : IECompatModule.modules) {
            try {
                compat.postInit();
            }
            catch (final Exception exception) {
                IELogger.logger.error("Compat module for " + compat + " could not be postInitialized. Report this and include the error message below!", (Throwable)exception);
            }
        }
    }
    
    public static void doModulesLoadComplete() {
        if (!IECompatModule.serverStartingDone) {
            IECompatModule.serverStartingDone = true;
            for (final IECompatModule compat : IECompatModule.modules) {
                try {
                    compat.loadComplete();
                }
                catch (final Exception exception) {
                    IELogger.logger.error("Compat module for " + compat + " could not be initialized. Report this and include the error message below!", (Throwable)exception);
                }
            }
        }
    }
    
    public abstract void preInit();
    
    public abstract void registerRecipes();
    
    public abstract void init();
    
    public abstract void postInit();
    
    public void loadComplete() {
    }
    
    @SideOnly(Side.CLIENT)
    public void clientPreInit() {
    }
    
    @SideOnly(Side.CLIENT)
    public void clientInit() {
    }
    
    @SideOnly(Side.CLIENT)
    public void clientPostInit() {
    }
    
    static {
        IECompatModule.moduleClasses = new HashMap<String, Class<? extends IECompatModule>>();
        IECompatModule.modules = new HashSet<IECompatModule>();
        IECompatModule.moduleClasses.put("actuallyadditions", ActuallyAdditionsHelper.class);
        IECompatModule.moduleClasses.put("albedo", AlbedoHelper.class);
        IECompatModule.moduleClasses.put("attaineddrops2", AttainedDropsHelper.class);
        IECompatModule.moduleClasses.put("baubles", BaublesHelper.class);
        IECompatModule.moduleClasses.put("betterwithmods", BetterWithModsHelper.class);
        IECompatModule.moduleClasses.put("bloodmagic", BloodMagicHelper.class);
        IECompatModule.moduleClasses.put("botania", BotaniaHelper.class);
        IECompatModule.moduleClasses.put("chisel", ChiselHelper.class);
        IECompatModule.moduleClasses.put("chiselsandbits", ChiselsAndBitsHelper.class);
        IECompatModule.moduleClasses.put("cofhcore", CoFHHelper.class);
        IECompatModule.moduleClasses.put("crafttweaker", CraftTweakerHelper.class);
        IECompatModule.moduleClasses.put("denseores", DenseOresHelper.class);
        IECompatModule.moduleClasses.put("enderio", EnderIOHelper.class);
        IECompatModule.moduleClasses.put("extrautils2", ExtraUtilsHelper.class);
        IECompatModule.moduleClasses.put("forestry", ForestryHelper.class);
        IECompatModule.moduleClasses.put("foundry", FoundryHelper.class);
        IECompatModule.moduleClasses.put("harvestcraft", HarvestcraftHelper.class);
        IECompatModule.moduleClasses.put("ic2", IC2Helper.class);
        IECompatModule.moduleClasses.put("inspirations", InspirationsHelper.class);
        IECompatModule.moduleClasses.put("mysticalagriculture", MysticalAgricultureHelper.class);
        IECompatModule.moduleClasses.put("opencomputers", OCHelper.class);
        IECompatModule.moduleClasses.put("theoneprobe", OneProbeHelper.class);
        IECompatModule.moduleClasses.put("tconstruct", TConstructHelper.class);
        IECompatModule.moduleClasses.put("thermalfoundation", ThermalFoundationHelper.class);
        IECompatModule.moduleClasses.put("thaumcraft", ThaumcraftHelper.class);
        IECompatModule.moduleClasses.put("railcraft", RailcraftHelper.class);
        IECompatModule.moduleClasses.put("waila", WailaHelper.class);
        IECompatModule.moduleClasses.put("xlfoodmod", XLFoodHelper.class);
        IECompatModule.serverStartingDone = false;
    }
}
