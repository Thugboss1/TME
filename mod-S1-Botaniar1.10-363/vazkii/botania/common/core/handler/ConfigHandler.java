// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import vazkii.botania.common.Botania;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraftforge.common.config.Property;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public final class ConfigHandler
{
    public static Configuration config;
    public static ConfigAdaptor adaptor;
    public static boolean useAdaptativeConfig;
    public static boolean useShaders;
    public static boolean lexiconRotatingItems;
    public static boolean lexiconJustifiedText;
    public static boolean subtlePowerSystem;
    public static boolean staticWandBeam;
    public static boolean boundBlockWireframe;
    public static boolean lexicon3dModel;
    public static double flowerParticleFrequency;
    public static boolean blockBreakParticles;
    public static boolean blockBreakParticlesTool;
    public static boolean elfPortalParticlesEnabled;
    public static boolean chargingAnimationEnabled;
    public static boolean useVanillaParticleLimiter;
    public static boolean silentSpreaders;
    public static boolean renderBaubles;
    public static boolean enableSeasonalFeatures;
    public static boolean useShiftForQuickLookup;
    public static boolean lexicaOfflineMode;
    public static boolean enableArmorModels;
    public static boolean enableFancySkybox;
    public static boolean enableFancySkyboxInNormalWorlds;
    public static int manaBarHeight;
    public static int flightBarHeight;
    public static int flightBarBreathHeight;
    public static int glSecondaryTextureUnit;
    public static boolean altFlowerTextures;
    public static boolean staticFloaters;
    public static boolean debugInfo;
    public static boolean matrixMode;
    public static boolean referencesEnabled;
    public static int spreaderPositionShift;
    public static int spreaderTraceTime;
    public static boolean flowerForceCheck;
    public static boolean enderPickpocketEnabled;
    public static boolean fallenKanadeEnabled;
    public static boolean darkQuartzEnabled;
    public static boolean enchanterEnabled;
    public static boolean fluxfieldEnabled;
    public static boolean relicsEnabled;
    public static boolean ringOfOdinFireResist;
    public static boolean invertMagnetRing;
    public static boolean enableThaumcraftStablizers;
    public static boolean enableThaumcraftAspects;
    public static boolean enableAlbedo;
    public static boolean enableShedding;
    public static int harvestLevelWeight;
    public static int harvestLevelBore;
    public static int flowerQuantity;
    public static int flowerDensity;
    public static int flowerPatchSize;
    public static int flowerPatchChance;
    public static double flowerTallChance;
    public static int mushroomQuantity;
    
    public static void loadConfig(final File configFile) {
        (ConfigHandler.config = new Configuration(configFile)).load();
        load();
    }
    
    public static void load() {
        String desc = "Set this to false to disable the Adaptative Config. Adaptative Config changes any default config values from old versions to the new defaults to make sure you aren't missing out on changes because of old configs. It will not touch any values that were changed manually.";
        ConfigHandler.useAdaptativeConfig = loadPropBool("adaptativeConfig.enabled", desc, ConfigHandler.useAdaptativeConfig);
        ConfigHandler.adaptor = new ConfigAdaptor(ConfigHandler.useAdaptativeConfig);
        desc = "Set this to false to disable the use of shaders for some of the mod's renders.";
        ConfigHandler.useShaders = loadPropBool("shaders.enabled", desc, ConfigHandler.useShaders);
        desc = "Set this to false to disable the rotating items in the petal and rune entries in the Lexica Botania.";
        ConfigHandler.lexiconRotatingItems = loadPropBool("lexicon.enable.rotatingItems", desc, ConfigHandler.lexiconRotatingItems);
        desc = "Set this to true to enable justified text in the Lexica Botania's text pages.";
        ConfigHandler.lexiconJustifiedText = loadPropBool("lexicon.enable.justifiedText", desc, ConfigHandler.lexiconJustifiedText);
        desc = "Set this to true to set the power system's particles to be a lot more subtle. Good for low-end systems, if the particles are causing lag.";
        ConfigHandler.subtlePowerSystem = loadPropBool("powerSystem.subtle", desc, ConfigHandler.subtlePowerSystem);
        desc = "Set this to true to use a static wand beam that shows every single position of the burst, similar to the way it used to work on old Botania versions. Warning: Disabled by default because it may be laggy.";
        ConfigHandler.staticWandBeam = loadPropBool("wandBeam.static", desc, ConfigHandler.staticWandBeam);
        desc = "Set this to false to disable the wireframe when looking a block bound to something (spreaders, flowers, etc).";
        ConfigHandler.boundBlockWireframe = loadPropBool("boundBlock.wireframe.enabled", desc, ConfigHandler.boundBlockWireframe);
        desc = "Set this to false to disable the animated 3D render for the Lexica Botania.";
        ConfigHandler.lexicon3dModel = loadPropBool("lexicon.render.3D", desc, ConfigHandler.lexicon3dModel);
        desc = "The frequency in which particles spawn from normal (worldgen) mystical flowers";
        ConfigHandler.flowerParticleFrequency = loadPropDouble("flowerParticles.frequency", desc, ConfigHandler.flowerParticleFrequency);
        desc = "Set this to false to remove the block breaking particles from the flowers and other items in the mod.";
        ConfigHandler.blockBreakParticles = loadPropBool("blockBreakingParticles.enabled", desc, ConfigHandler.blockBreakParticles);
        desc = "Set this to false to remove the block breaking particles from the Mana Shatterer, as there can be a good amount in higher levels.";
        ConfigHandler.blockBreakParticlesTool = loadPropBool("blockBreakingParticlesTool.enabled", desc, ConfigHandler.blockBreakParticlesTool);
        desc = "Set this to false to disable the particles in the elven portal.";
        ConfigHandler.elfPortalParticlesEnabled = loadPropBool("elfPortal.particles.enabled", desc, ConfigHandler.elfPortalParticlesEnabled);
        desc = "Set this to false to disable the animation when an item is charging on top of a mana pool.";
        ConfigHandler.chargingAnimationEnabled = loadPropBool("chargeAnimation.enabled", desc, ConfigHandler.chargingAnimationEnabled);
        desc = "Set this to false to always display all particles regardless of the \"Particles\" setting in the Vanilla options menu.";
        ConfigHandler.useVanillaParticleLimiter = loadPropBool("vanillaParticleConfig.enabled", desc, ConfigHandler.useVanillaParticleLimiter);
        desc = "Set this to true to disable the mana spreader shooting sound.";
        ConfigHandler.silentSpreaders = loadPropBool("manaSpreaders.silent", desc, ConfigHandler.silentSpreaders);
        desc = "Set this to false to disable rendering of baubles in the player.";
        ConfigHandler.renderBaubles = loadPropBool("baubleRender.enabled", desc, ConfigHandler.renderBaubles);
        desc = "Set this to false to disable seasonal features, such as halloween and christmas.";
        ConfigHandler.enableSeasonalFeatures = loadPropBool("seasonalFeatures.enabled", desc, ConfigHandler.enableSeasonalFeatures);
        desc = "Set this to true to use Shift instead of Ctrl for the inventory lexica botania quick lookup feature.";
        ConfigHandler.useShiftForQuickLookup = loadPropBool("quickLookup.useShift", desc, ConfigHandler.useShiftForQuickLookup);
        desc = "Set this to true to disable the wiki lookup feature of the lexica, for offline usage.";
        ConfigHandler.lexicaOfflineMode = loadPropBool("quickLookup.lexicaOfflineMode", desc, ConfigHandler.lexicaOfflineMode);
        desc = "Set this to false to disable custom armor models.";
        ConfigHandler.enableArmorModels = loadPropBool("armorModels.enable", desc, ConfigHandler.enableArmorModels);
        desc = "Set this to false to disable the fancy skybox in Garden of Glass.";
        ConfigHandler.enableFancySkybox = loadPropBool("fancySkybox.enable", desc, ConfigHandler.enableFancySkybox);
        desc = "Set this to true to enable the fancy skybox in non Garden of Glass worlds. (Does not require Garden of Glass loaded to use, needs 'fancySkybox.enable' to be true as well)";
        ConfigHandler.enableFancySkyboxInNormalWorlds = loadPropBool("fancySkybox.normalWorlds", desc, ConfigHandler.enableFancySkyboxInNormalWorlds);
        desc = "The height of the mana display bar in above the XP bar. You can change this if you have a mod that changes where the XP bar is.";
        ConfigHandler.manaBarHeight = loadPropInt("manaBar.height", desc, ConfigHandler.manaBarHeight);
        desc = "The height of the Flugel Tiara flight bar. You can change this if you have a mod that adds a bar in that spot.";
        ConfigHandler.flightBarHeight = loadPropInt("flightBar.height", desc, ConfigHandler.flightBarHeight);
        desc = "The height of the Flugel Tiara flight bar if your breath bar is shown. You can change this if you have a mod that adds a bar in that spot.";
        ConfigHandler.flightBarBreathHeight = loadPropInt("flightBarBreath.height", desc, ConfigHandler.flightBarBreathHeight);
        desc = "The GL Texture Unit to use for the secondary sampler passed in to the Lexica Botania's category button shader. DO NOT TOUCH THIS IF YOU DON'T KNOW WHAT YOU'RE DOING";
        ConfigHandler.glSecondaryTextureUnit = loadPropInt("shaders.secondaryUnit", desc, ConfigHandler.glSecondaryTextureUnit);
        desc = "Set this to true if you use lots of floating flowers and are experiencing rendering lag. Will disable the floating flowers' animations and render them statically for a major performance boost. Hit F3+A in-world after toggling this.";
        ConfigHandler.staticFloaters = loadPropBool("staticFloaters.enabled", desc, ConfigHandler.staticFloaters);
        desc = "Set to false to disable Botania's messages in the F3 debug screen";
        ConfigHandler.debugInfo = loadPropBool("debugInfo.enabled", desc, ConfigHandler.debugInfo);
        desc = "Set this to true if you are the chosen one. For lovers of glitch art and just general mad people.";
        ConfigHandler.matrixMode = loadPropBool("matrixMode.enabled", desc, ConfigHandler.matrixMode);
        desc = "Set this to false to disable the references in the flower tooltips. (You monster D:)";
        ConfigHandler.referencesEnabled = loadPropBool("references.enabled", desc, ConfigHandler.referencesEnabled);
        desc = "Do not ever touch this value if not asked to. Possible symptoms of doing so include your head turning backwards, the appearance of Titans near the walls or you being trapped in a game of Sword Art Online.";
        ConfigHandler.spreaderPositionShift = loadPropInt("spreader.posShift", desc, ConfigHandler.spreaderPositionShift);
        desc = "How many ticks into the future will mana spreaders attempt to predict where mana bursts go? Setting this lower will improve spreader performance, but will cause them to not fire at targets that are too far away.";
        ConfigHandler.spreaderTraceTime = loadPropInt("spreader.traceTime", desc, ConfigHandler.spreaderTraceTime);
        desc = "Turn this off ONLY IF you're on an extremely large world with an exaggerated count of Mana Spreaders/Mana Pools and are experiencing TPS lag. This toggles whether flowers are strict with their checking for connecting to pools/spreaders or just check whenever possible.";
        ConfigHandler.flowerForceCheck = loadPropBool("flower.forceCheck", desc, ConfigHandler.flowerForceCheck);
        desc = "Set to false to disable the ability for the Hand of Ender to pickpocket other players' ender chests.";
        ConfigHandler.enderPickpocketEnabled = loadPropBool("enderPickpocket.enabled", desc, ConfigHandler.enderPickpocketEnabled);
        desc = "Set this to false to disable the Fallen Kanade flower (gives Regeneration). This config option is here for those using Blood Magic. Note: Turning this off will not remove ones already in the world, it'll simply prevent the crafting.";
        ConfigHandler.fallenKanadeEnabled = loadPropBool("fallenKanade.enabled", desc, ConfigHandler.fallenKanadeEnabled);
        desc = "Set this to false to disable the Smokey Quartz blocks. This config option is here for those using Thaumic Tinkerer";
        ConfigHandler.darkQuartzEnabled = loadPropBool("darkQuartz.enabled", desc, ConfigHandler.darkQuartzEnabled);
        desc = "Set this to false to disable the Mana Enchanter. Since some people find it OP or something. This only disables the entry and creation. Old ones that are already in the world will stay.";
        ConfigHandler.enchanterEnabled = loadPropBool("manaEnchanter.enabled", desc, ConfigHandler.enchanterEnabled);
        desc = "Set this to false to disable the Mana Fluxfield (generates RF from mana). This only disables the entry and creation. Old ones that are already in the world will stay.";
        ConfigHandler.fluxfieldEnabled = loadPropBool("manaFluxfield.enabled", desc, ConfigHandler.fluxfieldEnabled);
        desc = "Set this to false to disable the Relic System. This only disables the entries, drops and achievements. Old ones that are already in the world will stay.";
        ConfigHandler.relicsEnabled = loadPropBool("relics.enabled", desc, ConfigHandler.relicsEnabled);
        desc = "Set this to false to make the Ring of Odin not apply fire resistance. Mostly for people who use Witchery transformations.";
        ConfigHandler.ringOfOdinFireResist = loadPropBool("ringOfOdin.fireResist", desc, ConfigHandler.ringOfOdinFireResist);
        desc = "Set this to true to invert the Ring of Magnetization's controls (from shift to stop to shift to work)";
        ConfigHandler.invertMagnetRing = loadPropBool("magnetRing.invert", desc, ConfigHandler.invertMagnetRing);
        desc = "Set this to false to disable Thaumcraft Infusion Stabilizing in botania blocks";
        ConfigHandler.enableThaumcraftStablizers = loadPropBool("thaumraftStabilizers.enabled", desc, ConfigHandler.enableThaumcraftStablizers);
        desc = "Set this to false to disable Thaumcraft aspects on Botania items";
        ConfigHandler.enableThaumcraftAspects = loadPropBool("thaumcraftAspects.enabled", desc, ConfigHandler.enableThaumcraftAspects);
        desc = "Set this to false to disable Albedo compat for moving colored lights on some Botania entities";
        ConfigHandler.enableAlbedo = loadPropBool("albedoLights.enabled", desc, ConfigHandler.enableAlbedo);
        desc = "Set this to true to enable the Shedding feature from 1.7.10. You'll need to load the game to generate the options. No options are enabled by default. This increases load time.";
        ConfigHandler.enableShedding = loadPropBool("shedding.enable", desc, ConfigHandler.enableShedding);
        desc = "The harvest level of the Mana Lens: Weight. 3 is diamond level. Defaults to 2 (iron level)";
        ConfigHandler.harvestLevelWeight = loadPropInt("harvestLevel.weightLens", desc, ConfigHandler.harvestLevelWeight);
        desc = "The harvest level of the Mana Lens: Bore. 3 is diamond level. Defaults to 3";
        ConfigHandler.harvestLevelBore = loadPropInt("harvestLevel.boreLens", desc, ConfigHandler.harvestLevelBore);
        desc = "The quantity of Botania flower patches to generate in the world, defaults to 2, the lower the number the less patches generate.";
        ConfigHandler.flowerQuantity = loadPropInt("worldgen.flower.quantity", desc, ConfigHandler.flowerQuantity);
        desc = "The density of each Botania flower patch generated, defaults to 2, the lower the number, the less each patch will have.";
        ConfigHandler.adaptor.addMappingInt(0, "worldgen.flower.density", 16);
        ConfigHandler.adaptor.addMappingInt(238, "worldgen.flower.density", 2);
        ConfigHandler.flowerDensity = loadPropInt("worldgen.flower.density", desc, ConfigHandler.flowerDensity);
        desc = "The size of each Botania flower patch, defaults to 6. The larger this is the farther the each patch can spread";
        ConfigHandler.flowerPatchSize = loadPropInt("worldgen.flower.patchSize", desc, ConfigHandler.flowerPatchSize);
        desc = "The inverse chance for a Botania flower patch to be generated, defaults to 16. The higher this value is the less patches will exist and the more flower each will have.";
        ConfigHandler.adaptor.addMappingInt(0, "worldgen.flower.patchChance", 4);
        ConfigHandler.adaptor.addMappingInt(238, "worldgen.flower.patchChance", 16);
        ConfigHandler.flowerPatchChance = loadPropInt("worldgen.flower.patchChance", desc, ConfigHandler.flowerPatchChance);
        desc = "The chance for a Botania flower generated in a patch to be a tall flower. 0.1 is 10%, 1 is 100%. Defaults to 0.05";
        ConfigHandler.adaptor.addMappingDouble(0, "worldgen.flower.tallChance", 0.1);
        ConfigHandler.adaptor.addMappingDouble(238, "worldgen.flower.tallChance", 0.05);
        ConfigHandler.flowerTallChance = loadPropDouble("worldgen.flower.tallChance", desc, ConfigHandler.flowerTallChance);
        desc = "The quantity of Botania mushrooms to generate underground, in the world, defaults to 40, the lower the number the less patches generate.";
        ConfigHandler.mushroomQuantity = loadPropInt("worldgen.mushroom.quantity", desc, ConfigHandler.mushroomQuantity);
        if (ConfigHandler.config.hasChanged()) {
            ConfigHandler.config.save();
        }
    }
    
    public static void loadPostInit() {
        if (ConfigHandler.enableShedding) {
            SheddingHandler.loadFromConfig(ConfigHandler.config);
        }
        if (ConfigHandler.config.hasChanged()) {
            ConfigHandler.config.save();
        }
    }
    
    public static int loadPropInt(final String propName, final String desc, final int default_) {
        final Property prop = ConfigHandler.config.get("general", propName, default_);
        prop.setComment(desc);
        if (ConfigHandler.adaptor != null) {
            ConfigHandler.adaptor.adaptPropertyInt(prop, prop.getInt(default_));
        }
        return prop.getInt(default_);
    }
    
    public static double loadPropDouble(final String propName, final String desc, final double default_) {
        final Property prop = ConfigHandler.config.get("general", propName, default_);
        prop.setComment(desc);
        if (ConfigHandler.adaptor != null) {
            ConfigHandler.adaptor.adaptPropertyDouble(prop, prop.getDouble(default_));
        }
        return prop.getDouble(default_);
    }
    
    public static boolean loadPropBool(final String propName, final String desc, final boolean default_) {
        final Property prop = ConfigHandler.config.get("general", propName, default_);
        prop.setComment(desc);
        if (ConfigHandler.adaptor != null) {
            ConfigHandler.adaptor.adaptPropertyBool(prop, prop.getBoolean(default_));
        }
        return prop.getBoolean(default_);
    }
    
    static {
        ConfigHandler.useAdaptativeConfig = true;
        ConfigHandler.useShaders = true;
        ConfigHandler.lexiconRotatingItems = true;
        ConfigHandler.lexiconJustifiedText = false;
        ConfigHandler.subtlePowerSystem = false;
        ConfigHandler.staticWandBeam = false;
        ConfigHandler.boundBlockWireframe = true;
        ConfigHandler.lexicon3dModel = true;
        ConfigHandler.flowerParticleFrequency = 0.75;
        ConfigHandler.blockBreakParticles = true;
        ConfigHandler.blockBreakParticlesTool = true;
        ConfigHandler.elfPortalParticlesEnabled = true;
        ConfigHandler.chargingAnimationEnabled = true;
        ConfigHandler.useVanillaParticleLimiter = true;
        ConfigHandler.silentSpreaders = false;
        ConfigHandler.renderBaubles = true;
        ConfigHandler.enableSeasonalFeatures = true;
        ConfigHandler.useShiftForQuickLookup = false;
        ConfigHandler.lexicaOfflineMode = false;
        ConfigHandler.enableArmorModels = true;
        ConfigHandler.enableFancySkybox = true;
        ConfigHandler.enableFancySkyboxInNormalWorlds = false;
        ConfigHandler.manaBarHeight = 29;
        ConfigHandler.flightBarHeight = 49;
        ConfigHandler.flightBarBreathHeight = 59;
        ConfigHandler.glSecondaryTextureUnit = 7;
        ConfigHandler.altFlowerTextures = false;
        ConfigHandler.staticFloaters = false;
        ConfigHandler.debugInfo = true;
        ConfigHandler.matrixMode = false;
        ConfigHandler.referencesEnabled = true;
        ConfigHandler.spreaderPositionShift = 1;
        ConfigHandler.spreaderTraceTime = 400;
        ConfigHandler.flowerForceCheck = true;
        ConfigHandler.enderPickpocketEnabled = true;
        ConfigHandler.fallenKanadeEnabled = true;
        ConfigHandler.darkQuartzEnabled = true;
        ConfigHandler.enchanterEnabled = true;
        ConfigHandler.fluxfieldEnabled = true;
        ConfigHandler.relicsEnabled = true;
        ConfigHandler.ringOfOdinFireResist = true;
        ConfigHandler.invertMagnetRing = false;
        ConfigHandler.enableThaumcraftStablizers = true;
        ConfigHandler.enableThaumcraftAspects = true;
        ConfigHandler.enableAlbedo = true;
        ConfigHandler.enableShedding = false;
        ConfigHandler.harvestLevelWeight = 2;
        ConfigHandler.harvestLevelBore = 3;
        ConfigHandler.flowerQuantity = 2;
        ConfigHandler.flowerDensity = 2;
        ConfigHandler.flowerPatchSize = 6;
        ConfigHandler.flowerPatchChance = 16;
        ConfigHandler.flowerTallChance = 0.05;
        ConfigHandler.mushroomQuantity = 40;
    }
    
    public static class ConfigAdaptor
    {
        private boolean enabled;
        private int lastBuild;
        private int currentBuild;
        private final Map<String, List<AdaptableValue>> adaptableValues;
        private final List<String> changes;
        
        public ConfigAdaptor(final boolean enabled) {
            this.adaptableValues = new HashMap<String, List<AdaptableValue>>();
            this.changes = new ArrayList<String>();
            this.enabled = enabled;
            final String lastVersion = Botania.proxy.getLastVersion();
            try {
                this.lastBuild = Integer.parseInt(lastVersion);
                this.currentBuild = Integer.parseInt("363");
            }
            catch (final NumberFormatException e) {
                this.enabled = false;
            }
        }
        
        public <T> void adaptProperty(final Property prop, final T val) {
            if (!this.enabled) {
                return;
            }
            final String name = prop.getName();
            if (!this.adaptableValues.containsKey(name)) {
                return;
            }
            AdaptableValue<T> bestValue = null;
            for (final AdaptableValue<T> value : this.adaptableValues.get(name)) {
                if (value.version >= this.lastBuild) {
                    continue;
                }
                if (bestValue != null && value.version <= bestValue.version) {
                    continue;
                }
                bestValue = value;
            }
            if (bestValue != null) {
                final T expected = bestValue.value;
                final T def = (T)prop.getDefault();
                if (this.areEqualNumbers(val, expected) && !this.areEqualNumbers(val, def)) {
                    prop.setValue(def.toString());
                    this.changes.add(" " + prop.getName() + ": " + val + " -> " + def);
                }
            }
        }
        
        public <T> void addMapping(final int version, final String key, final T val) {
            if (!this.enabled) {
                return;
            }
            final AdaptableValue<T> adapt = new AdaptableValue<T>(version, val);
            if (!this.adaptableValues.containsKey(key)) {
                this.adaptableValues.put(key, new ArrayList<AdaptableValue>());
            }
            final List<AdaptableValue> list = this.adaptableValues.get(key);
            list.add(adapt);
        }
        
        public boolean areEqualNumbers(final Object v1, final Object v2) {
            final double epsilon = 1.0E-6;
            final float v1f = ((Number)v1).floatValue();
            float v2f;
            if (v2 instanceof String) {
                v2f = Float.parseFloat((String)v2);
            }
            else {
                v2f = ((Number)v2).floatValue();
            }
            return Math.abs(v1f - v2f) < epsilon;
        }
        
        public void tellChanges(final EntityPlayer player) {
            if (this.changes.size() == 0) {
                return;
            }
            player.func_145747_a(new TextComponentTranslation("botaniamisc.adaptativeConfigChanges", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.GOLD)));
            for (final String change : this.changes) {
                player.func_145747_a(new TextComponentString(change).func_150255_a(new Style().func_150238_a(TextFormatting.LIGHT_PURPLE)));
            }
        }
        
        public void addMappingInt(final int version, final String key, final int val) {
            this.addMapping(version, key, val);
        }
        
        public void addMappingDouble(final int version, final String key, final double val) {
            this.addMapping(version, key, val);
        }
        
        public void addMappingBool(final int version, final String key, final boolean val) {
            this.addMapping(version, key, val);
        }
        
        public void adaptPropertyInt(final Property prop, final int val) {
            this.adaptProperty(prop, val);
        }
        
        public void adaptPropertyDouble(final Property prop, final double val) {
            this.adaptProperty(prop, val);
        }
        
        public void adaptPropertyBool(final Property prop, final boolean val) {
            this.adaptProperty(prop, val);
        }
        
        public static class AdaptableValue<T>
        {
            public final int version;
            public final T value;
            public final Class<? extends T> valueType;
            
            public AdaptableValue(final int version, final T value) {
                this.version = version;
                this.value = value;
                this.valueType = (Class<? extends T>)value.getClass();
            }
        }
    }
    
    @Mod.EventBusSubscriber(modid = "botania")
    public static class ChangeListener
    {
        @SubscribeEvent
        public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent eventArgs) {
            if (eventArgs.getModID().equals("botania")) {
                ConfigHandler.load();
            }
        }
    }
}
