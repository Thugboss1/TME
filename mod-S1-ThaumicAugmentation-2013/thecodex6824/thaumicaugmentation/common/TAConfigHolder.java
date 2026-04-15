// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common;

import thecodex6824.thaumicaugmentation.api.config.ConfigOptionIntSet;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionFloat;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionLong;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionIntList;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionStringList;
import io.netty.buffer.ByteBuf;
import thecodex6824.thaumicaugmentation.api.config.IEnumSerializer;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionEnum;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionBoolean;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionDouble;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionInt;
import thecodex6824.thaumicaugmentation.api.config.ConfigOptionDoubleList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketConfigSync;
import thecodex6824.thaumicaugmentation.api.config.TAConfigManager;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.config.ConfigManager;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.config.Config;

@Config(modid = "thaumicaugmentation", category = "")
@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public final class TAConfigHolder
{
    @Config.LangKey("thaumicaugmentation.text.config.general")
    public static GeneralOptions general;
    @Config.LangKey("thaumicaugmentation.text.config.gameplay")
    public static GameplayOptions gameplay;
    @Config.LangKey("thaumicaugmentation.text.config.world")
    public static WorldOptions world;
    @Config.LangKey("thaumicaugmentation.text.config.client")
    public static ClientOptions client;
    private static ArrayList<Runnable> listeners;
    
    private TAConfigHolder() {
    }
    
    public static void addListener(final Runnable r) {
        TAConfigHolder.listeners.add(r);
    }
    
    public static boolean removeListener(final Runnable r) {
        return TAConfigHolder.listeners.remove(r);
    }
    
    public static Collection<Runnable> getListeners() {
        return TAConfigHolder.listeners;
    }
    
    public static void loadConfigValues(final Side side) {
        TAConfig.gauntletVisDiscounts.setValue(TAConfigHolder.gameplay.gauntletVisDiscounts, side);
        TAConfig.gauntletCooldownModifiers.setValue(TAConfigHolder.gameplay.gauntletCooldownModifiers, side);
        TAConfig.voidseerArea.setValue(TAConfigHolder.gameplay.voidseerArea, side);
        TAConfig.voidBootsLandSpeedBoost.setValue(TAConfigHolder.gameplay.voidBootsLandSpeedBoost, side);
        TAConfig.voidBootsWaterSpeedBoost.setValue(TAConfigHolder.gameplay.voidBootsWaterSpeedBoost, side);
        TAConfig.voidBootsJumpBoost.setValue(TAConfigHolder.gameplay.voidBootsJumpBoost, side);
        TAConfig.voidBootsJumpFactor.setValue(TAConfigHolder.gameplay.voidBootsJumpFactor, side);
        TAConfig.voidBootsStepHeight.setValue(TAConfigHolder.gameplay.voidBootsStepHeight, side);
        TAConfig.voidBootsSneakReduction.setValue(TAConfigHolder.gameplay.voidBootsSneakReduction, side);
        TAConfig.serverMovementCalculation.setValue(TAConfigHolder.gameplay.serverMovementCalculation, side);
        TAConfig.opWardOverride.setValue(TAConfigHolder.gameplay.ward.opWardOverride, side);
        TAConfig.singlePlayerWardOverride.setValue(TAConfigHolder.gameplay.ward.singlePlayerWardOverride, side);
        TAConfig.tileWardMode.setValue(TAConfigHolder.gameplay.ward.tileWardMode, side);
        TAConfig.reducedEffects.setValue(TAConfigHolder.client.reducedEffects, side);
        TAConfig.disableCreativeOnlyText.setValue(TAConfigHolder.client.disableCreativeOnlyText, side);
        TAConfig.defaultGauntletColors.setValue(TAConfigHolder.gameplay.defaultGauntletColors, side);
        TAConfig.defaultVoidBootsColor.setValue(TAConfigHolder.gameplay.defaultVoidBootsColor, side);
        TAConfig.emptinessMoveFactor.setValue(TAConfigHolder.world.emptinessMoveFactor, side);
        TAConfig.fractureGenChance.setValue(TAConfigHolder.world.fractureGenChance, side);
        TAConfig.fractureLocatorUpdateInterval.setValue(TAConfigHolder.world.fractureLocatorUpdateInterval, side);
        TAConfig.fracturesAlwaysTeleport.setValue(TAConfigHolder.world.fracturesAlwaysTeleport, side);
        TAConfig.gauntletCastAnimation.setValue(TAConfigHolder.client.gauntletCastAnimation, side);
        TAConfig.terraformerImpetusCost.setValue((long)TAConfigHolder.gameplay.impetus.terraformerCost);
        TAConfig.shieldFocusImpetusCost.setValue((long)TAConfigHolder.gameplay.impetus.shieldFocusCost);
        TAConfig.allowWussRiftSeed.setValue(TAConfigHolder.gameplay.allowWussRiftSeed);
        TAConfig.cannonBeamDamage.setValue(TAConfigHolder.gameplay.impetus.cannon.beamDamage);
        TAConfig.cannonBeamCost.setValue((long)TAConfigHolder.gameplay.impetus.cannon.beamCost);
        TAConfig.cannonBeamRange.setValue(TAConfigHolder.gameplay.impetus.cannon.beamRange);
        TAConfig.cannonRailgunDamage.setValue(TAConfigHolder.gameplay.impetus.cannon.railgunDamage);
        TAConfig.cannonRailgunCost.setValue((long)TAConfigHolder.gameplay.impetus.cannon.railgunCost);
        TAConfig.cannonRailgunCooldown.setValue(TAConfigHolder.gameplay.impetus.cannon.railgunCooldown);
        TAConfig.cannonRailgunRange.setValue(TAConfigHolder.gameplay.impetus.cannon.railgunRange);
        TAConfig.cannonBurstDamage.setValue(TAConfigHolder.gameplay.impetus.cannon.burstDamage);
        TAConfig.cannonBurstCost.setValue((long)TAConfigHolder.gameplay.impetus.cannon.burstCost);
        TAConfig.cannonBurstCooldown.setValue(TAConfigHolder.gameplay.impetus.cannon.burstCooldown);
        TAConfig.cannonBurstRange.setValue(TAConfigHolder.gameplay.impetus.cannon.burstRange);
        TAConfig.primalCutterDamage.setValue(TAConfigHolder.gameplay.primalCutterDamage);
        TAConfig.deniedCategories.setValue(TAConfigHolder.gameplay.deniedCategories);
        TAConfig.generateSpires.setValue(TAConfigHolder.world.generateSpires);
        TAConfig.spireMinDist.setValue(TAConfigHolder.world.spireMinDist);
        TAConfig.spireSpacing.setValue(TAConfigHolder.world.spireSpacing);
        TAConfig.experienceModifierCap.setValue(TAConfigHolder.gameplay.augment.experienceModifierCap);
        TAConfig.experienceModifierBase.setValue(TAConfigHolder.gameplay.augment.experienceModifierBase);
        TAConfig.experienceModifierScale.setValue(TAConfigHolder.gameplay.augment.experienceModifierScale);
        TAConfig.elementalModifierPositiveFactor.setValue(TAConfigHolder.gameplay.augment.elementalModifierPositiveFactor);
        TAConfig.elementalModifierNegativeFactor.setValue(TAConfigHolder.gameplay.augment.elementalModifierNegativeFactor);
        TAConfig.dimensionalModifierOverworldPostiveFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierOverworldPositiveFactor);
        TAConfig.dimensionalModifierOverworldNegativeFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierOverworldNegativeFactor);
        TAConfig.dimensionalModifierOverworldDims.setValue((Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierOverworldDims));
        TAConfig.dimensionalModifierNetherPostiveFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierNetherPositiveFactor);
        TAConfig.dimensionalModifierNetherNegativeFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierNetherNegativeFactor);
        TAConfig.dimensionalModifierNetherDims.setValue((Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierNetherDims));
        TAConfig.dimensionalModifierEndPostiveFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierEndPositiveFactor);
        TAConfig.dimensionalModifierEndNegativeFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierEndNegativeFactor);
        TAConfig.dimensionalModifierEndDims.setValue((Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierEndDims));
        TAConfig.dimensionalModifierEmptinessPostiveFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierEmptinessPositiveFactor);
        TAConfig.dimensionalModifierEmptinessNegativeFactor.setValue(TAConfigHolder.gameplay.augment.dimensionalModifierEmptinessNegativeFactor);
        TAConfig.dimensionalModifierEmptinessDims.setValue((Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierEmptinessDims));
        TAConfig.frenzyModifierScaleFactor.setValue(TAConfigHolder.gameplay.augment.frenzyModifierScale);
        TAConfig.frenzyModifierCooldown.setValue(TAConfigHolder.gameplay.augment.frenzyModifierCooldown);
        TAConfig.frenzyModifierMaxLevel.setValue(TAConfigHolder.gameplay.augment.frenzyModifierMaxLevel);
        TAConfig.impetusConductorFactor.setValue(TAConfigHolder.gameplay.augment.impetusConductorFactor);
    }
    
    public static void syncLocally() {
        ConfigManager.sync("thaumicaugmentation", Config.Type.INSTANCE);
    }
    
    public static void syncConfig() {
        for (final EntityPlayerMP player : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
            syncConfig(player);
        }
    }
    
    public static void syncConfig(final EntityPlayerMP target) {
        TANetwork.INSTANCE.sendTo((IMessage)new PacketConfigSync(TAConfigManager.createSyncBuffer(Side.CLIENT)), target);
    }
    
    public static void loadOrSyncConfig(final EntityPlayer player) {
        if (!player.field_70170_p.field_72995_K && player instanceof EntityPlayerMP) {
            loadConfigValues(Side.SERVER);
            syncConfig((EntityPlayerMP)player);
        }
        else if (!player.field_70170_p.field_72995_K) {
            loadConfigValues(Side.SERVER);
        }
        else {
            loadConfigValues(Side.CLIENT);
        }
    }
    
    public static void preInit() {
        TAConfig.gauntletVisDiscounts = TAConfigManager.addOption(new ConfigOptionDoubleList(false, TAConfigHolder.gameplay.gauntletVisDiscounts));
        TAConfig.gauntletCooldownModifiers = TAConfigManager.addOption(new ConfigOptionDoubleList(false, TAConfigHolder.gameplay.gauntletCooldownModifiers));
        TAConfig.voidseerArea = TAConfigManager.addOption(new ConfigOptionInt(false, TAConfigHolder.gameplay.voidseerArea));
        TAConfig.voidBootsLandSpeedBoost = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.voidBootsLandSpeedBoost));
        TAConfig.voidBootsWaterSpeedBoost = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.voidBootsWaterSpeedBoost));
        TAConfig.voidBootsJumpBoost = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.voidBootsJumpBoost));
        TAConfig.voidBootsJumpFactor = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.voidBootsJumpFactor));
        TAConfig.voidBootsStepHeight = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.voidBootsStepHeight));
        TAConfig.voidBootsSneakReduction = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.voidBootsSneakReduction));
        TAConfig.serverMovementCalculation = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.gameplay.serverMovementCalculation));
        TAConfig.opWardOverride = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.gameplay.ward.opWardOverride));
        TAConfig.singlePlayerWardOverride = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.gameplay.ward.singlePlayerWardOverride));
        TAConfig.disableWardFocus = TAConfigManager.addOption(new ConfigOptionBoolean(true, TAConfigHolder.gameplay.ward.disableWardFocus));
        TAConfig.tileWardMode = TAConfigManager.addOption(new ConfigOptionEnum<TAConfig.TileWardMode>(false, TAConfigHolder.gameplay.ward.tileWardMode, new IEnumSerializer<TAConfig.TileWardMode>() {
            @Override
            public void serialize(final TAConfig.TileWardMode value, final ByteBuf buf) {
                buf.writeInt(value.ordinal());
            }
            
            @Override
            public TAConfig.TileWardMode deserialize(final ByteBuf buf) {
                return TAConfig.TileWardMode.values()[Math.min(TAConfig.TileWardMode.values().length - 1, Math.max(buf.readInt(), 0))];
            }
        }));
        TAConfig.reducedEffects = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.client.reducedEffects));
        TAConfig.optimizedFluxRiftRenderer = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.client.optimizedFluxRiftRenderer));
        TAConfig.enableBoosterKeybind = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.client.enableBoosterKeybind));
        TAConfig.disableShaders = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.client.disableShaders));
        TAConfig.morphicArmorExclusions = TAConfigManager.addOption(new ConfigOptionStringList(false, TAConfigHolder.client.morphicArmorExclusions));
        TAConfig.disableCreativeOnlyText = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.client.disableCreativeOnlyText));
        TAConfig.defaultGauntletColors = TAConfigManager.addOption(new ConfigOptionIntList(true, TAConfigHolder.gameplay.defaultGauntletColors));
        TAConfig.defaultVoidBootsColor = TAConfigManager.addOption(new ConfigOptionInt(true, TAConfigHolder.gameplay.defaultVoidBootsColor));
        TAConfig.emptinessDimID = TAConfigManager.addOption(new ConfigOptionInt(true, TAConfigHolder.world.emptinessDimID));
        TAConfig.emptinessMoveFactor = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.world.emptinessMoveFactor));
        TAConfig.fractureGenChance = TAConfigManager.addOption(new ConfigOptionInt(false, TAConfigHolder.world.fractureGenChance));
        TAConfig.fractureDimList = TAConfigManager.addOption(new ConfigOptionStringList(false, TAConfigHolder.world.fractureDimList));
        TAConfig.fractureLocatorUpdateInterval = TAConfigManager.addOption(new ConfigOptionInt(false, TAConfigHolder.world.fractureLocatorUpdateInterval));
        TAConfig.fracturesAlwaysTeleport = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.world.fracturesAlwaysTeleport));
        TAConfig.disableEmptiness = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.world.disableEmptiness));
        TAConfig.disableCoremod = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.general.disableCoremod));
        TAConfig.disabledTransformers = TAConfigManager.addOption(new ConfigOptionStringList(false, TAConfigHolder.general.disabledTransformers));
        TAConfig.gauntletCastAnimation = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.client.gauntletCastAnimation));
        TAConfig.terraformerImpetusCost = TAConfigManager.addOption(new ConfigOptionLong(false, (long)TAConfigHolder.gameplay.impetus.terraformerCost));
        TAConfig.shieldFocusImpetusCost = TAConfigManager.addOption(new ConfigOptionLong(false, (long)TAConfigHolder.gameplay.impetus.shieldFocusCost));
        TAConfig.allowWussRiftSeed = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.gameplay.allowWussRiftSeed));
        TAConfig.cannonBeamDamage = TAConfigManager.addOption(new ConfigOptionFloat(false, TAConfigHolder.gameplay.impetus.cannon.beamDamage));
        TAConfig.cannonBeamCost = TAConfigManager.addOption(new ConfigOptionLong(true, (long)TAConfigHolder.gameplay.impetus.cannon.beamCost));
        TAConfig.cannonBeamRange = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.impetus.cannon.beamRange));
        TAConfig.cannonRailgunDamage = TAConfigManager.addOption(new ConfigOptionFloat(false, TAConfigHolder.gameplay.impetus.cannon.railgunDamage));
        TAConfig.cannonRailgunCost = TAConfigManager.addOption(new ConfigOptionLong(true, (long)TAConfigHolder.gameplay.impetus.cannon.railgunCost));
        TAConfig.cannonRailgunCooldown = TAConfigManager.addOption(new ConfigOptionInt(true, TAConfigHolder.gameplay.impetus.cannon.railgunCooldown));
        TAConfig.cannonRailgunRange = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.impetus.cannon.railgunRange));
        TAConfig.cannonBurstDamage = TAConfigManager.addOption(new ConfigOptionFloat(false, TAConfigHolder.gameplay.impetus.cannon.burstDamage));
        TAConfig.cannonBurstCost = TAConfigManager.addOption(new ConfigOptionLong(true, (long)TAConfigHolder.gameplay.impetus.cannon.burstCost));
        TAConfig.cannonBurstCooldown = TAConfigManager.addOption(new ConfigOptionInt(true, TAConfigHolder.gameplay.impetus.cannon.burstCooldown));
        TAConfig.cannonBurstRange = TAConfigManager.addOption(new ConfigOptionDouble(true, TAConfigHolder.gameplay.impetus.cannon.burstRange));
        TAConfig.primalCutterDamage = TAConfigManager.addOption(new ConfigOptionFloat(false, TAConfigHolder.gameplay.primalCutterDamage));
        TAConfig.deniedCategories = TAConfigManager.addOption(new ConfigOptionStringList(true, TAConfigHolder.gameplay.deniedCategories));
        TAConfig.generateSpires = TAConfigManager.addOption(new ConfigOptionBoolean(false, TAConfigHolder.world.generateSpires));
        TAConfig.spireMinDist = TAConfigManager.addOption(new ConfigOptionInt(false, TAConfigHolder.world.spireMinDist));
        TAConfig.spireSpacing = TAConfigManager.addOption(new ConfigOptionInt(false, TAConfigHolder.world.spireSpacing));
        TAConfig.experienceModifierCap = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.experienceModifierCap));
        TAConfig.experienceModifierBase = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.experienceModifierBase));
        TAConfig.experienceModifierScale = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.experienceModifierScale));
        TAConfig.elementalModifierPositiveFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.elementalModifierPositiveFactor));
        TAConfig.elementalModifierNegativeFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.elementalModifierNegativeFactor));
        TAConfig.dimensionalModifierOverworldPostiveFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierOverworldPositiveFactor));
        TAConfig.dimensionalModifierOverworldNegativeFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierOverworldNegativeFactor));
        TAConfig.dimensionalModifierOverworldDims = TAConfigManager.addOption(new ConfigOptionIntSet(false, (Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierOverworldDims)));
        TAConfig.dimensionalModifierNetherPostiveFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierNetherPositiveFactor));
        TAConfig.dimensionalModifierNetherNegativeFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierNetherNegativeFactor));
        TAConfig.dimensionalModifierNetherDims = TAConfigManager.addOption(new ConfigOptionIntSet(false, (Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierNetherDims)));
        TAConfig.dimensionalModifierEndPostiveFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierEndPositiveFactor));
        TAConfig.dimensionalModifierEndNegativeFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierEndNegativeFactor));
        TAConfig.dimensionalModifierEndDims = TAConfigManager.addOption(new ConfigOptionIntSet(false, (Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierEndDims)));
        TAConfig.dimensionalModifierEmptinessPostiveFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierEmptinessPositiveFactor));
        TAConfig.dimensionalModifierEmptinessNegativeFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.dimensionalModifierEmptinessNegativeFactor));
        TAConfig.dimensionalModifierEmptinessDims = TAConfigManager.addOption(new ConfigOptionIntSet(false, (Set<Integer>)ImmutableSet.copyOf((Object[])TAConfigHolder.gameplay.augment.dimensionalModifierEmptinessDims)));
        TAConfig.frenzyModifierScaleFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.frenzyModifierScale));
        TAConfig.frenzyModifierCooldown = TAConfigManager.addOption(new ConfigOptionInt(false, TAConfigHolder.gameplay.augment.frenzyModifierCooldown));
        TAConfig.frenzyModifierMaxLevel = TAConfigManager.addOption(new ConfigOptionInt(false, TAConfigHolder.gameplay.augment.frenzyModifierMaxLevel));
        TAConfig.impetusConductorFactor = TAConfigManager.addOption(new ConfigOptionDouble(false, TAConfigHolder.gameplay.augment.impetusConductorFactor));
    }
    
    static {
        TAConfigHolder.general = new GeneralOptions();
        TAConfigHolder.gameplay = new GameplayOptions();
        TAConfigHolder.world = new WorldOptions();
        TAConfigHolder.client = new ClientOptions();
        TAConfigHolder.listeners = new ArrayList<Runnable>();
    }
    
    public static class GeneralOptions
    {
        @Config.Name("DisableCoremod")
        @Config.Comment({ "Completely disables the Thaumic Augmentation coremod.", "It will still appear in the list of loaded coremods, but won't do anything.", "The coremod is a neccessary evil to get warded blocks to behave properly with other mods,", "as well as work around other vanilla and Thaumcraft issues." })
        @Config.RequiresMcRestart
        public boolean disableCoremod;
        @Config.Name("DisabledTransformers")
        @Config.Comment({ "An optional list of coremod class transformers to disable.", "For advanced users / modpack makers that encounter issues with only a subset of the coremod.", "This takes the fully qualified class name of THE TRANSFORMER CLASS ITSELF, and only does anything if the coremod itself is enabled.", "An example would be adding \"thecodex6824.thaumicaugmentation.core.transformer.TransformerBipedRotationCustomTCArmor\" without quotes", "to disable the modifications to Thaumcraft's ModelCustomArmor.", "If you do have to add exclusions here, reporting the issues as well would be greatly appreciated." })
        @Config.RequiresMcRestart
        public String[] disabledTransformers;
        
        public GeneralOptions() {
            this.disableCoremod = false;
            this.disabledTransformers = new String[0];
        }
    }
    
    public static class GameplayOptions
    {
        @Config.LangKey("thaumicaugmentation.text.config.ward")
        public WardOptions ward;
        @Config.LangKey("thaumicaugmentation.text.config.impetus")
        public Impetus impetus;
        @Config.LangKey("thaumicaugmentation.text.config.augment")
        public Augment augment;
        @Config.Name("GauntletVisDiscounts")
        @Config.Comment({ "The discounts that will be applied to the vis cost of foci used in the thaumium and void metal caster gauntlets." })
        @Config.RangeDouble(min = 0.0, max = 1.0)
        public double[] gauntletVisDiscounts;
        @Config.Name("GauntletCooldownModifiers")
        @Config.Comment({ "The multipliers that will be applied to the use cooldowns of the Thaumium and Void Metal caster gauntlets." })
        @Config.RangeDouble(min = 0.0, max = 1.0)
        public double[] gauntletCooldownModifiers;
        @Config.Name("VoidseerExtraArea")
        @Config.Comment({ "The extra square area for the voidseer gauntlet, in chunks.", "An area of 3, for example, will mean vis will be taken in a 3x3 chunk area around the caster.", "Note that chunks still need to be loaded to take Vis from them, so the chunk load distance for your", "singleplayer/server is another limiting factor." })
        @Config.RangeInt(min = 1, max = 32)
        public int voidseerArea;
        @Config.Name("VoidBootsLandSpeedBoost")
        @Config.Comment({ "The boost applied while the wearer is on the ground, and on dry land.", "This is added to the base movement of the player per tick." })
        @Config.RangeDouble(min = 0.0, max = 10.0)
        public double voidBootsLandSpeedBoost;
        @Config.Name("VoidBootsWaterSpeedBoost")
        @Config.Comment({ "The boost applied while the wearer is in water.", "This is added to the base movement of the player per tick." })
        @Config.RangeDouble(min = 0.0, max = 10.0)
        public double voidBootsWaterSpeedBoost;
        @Config.Name("VoidBootsJumpBoost")
        @Config.Comment({ "The boost applied when the wearer jumps.", "This is added to the base jump height of the player." })
        @Config.RangeDouble(min = 0.0, max = 10.0)
        public double voidBootsJumpBoost;
        @Config.Name("VoidBootsJumpFactor")
        @Config.Comment({ "The boost applied to player movement while in the air.", "This itself is a speed, so it can make movement faster in the air than on the ground.", "Note that sprinting's jump modifier uses this value as well." })
        @Config.RangeDouble(min = 0.0, max = 10.0)
        public double voidBootsJumpFactor;
        @Config.Name("VoidBootsStepHeight")
        @Config.Comment({ "The boost applied to the player's step height (while not sneaking).", "This is added to the vanilla default value of 0.6." })
        @Config.RangeDouble(min = 0.0, max = 10.0)
        public double voidBootsStepHeight;
        @Config.Name("VoidBootsSneakReduction")
        @Config.Comment({ "Any speed boosts (not jump) will be divided by this value while sneaking." })
        @Config.RangeDouble(min = 1.0, max = 10.0)
        public double voidBootsSneakReduction;
        @Config.Name("ServerSideMovementCalculation")
        @Config.Comment({ "Makes the server calculate positions and velocities from the Boots of the Riftstrider in addition to the client.", "Normally the client is left to update their position, and the server just takes it from the client.", "Unless your server needs accurate position/velocity info for some reason, don't enable this." })
        public boolean serverMovementCalculation;
        @Config.Name("DefaultCastingGauntletColors")
        @Config.Comment({ "The default dye colors for the thaumium and void gauntlets when crafted, in that order.", "The dyed color is multiplied with the color of the texture.", "This is a server-side setting." })
        public int[] defaultGauntletColors;
        @Config.Name("DefaultVoidBootsColor")
        @Config.Comment({ "The default dye color for the Boots of the Riftstrider when crafted.", "The dyed color is multiplied with the color of the texture.", "This is a server-side setting." })
        public int defaultVoidBootsColor;
        @Config.Name("PrimalCutterDamage")
        @Config.Comment({ "The damage done by the Primal Cutter's material, NOT including the base damage.", "In other words, its total damage will be this number + 4 (3 for being a \"sword\", and 1 as the minimum)" })
        @Config.RequiresMcRestart
        public float primalCutterDamage;
        @Config.Name("DeniedResearchCategories")
        @Config.Comment({ "The list of research categories that Thaumic Augmentation will never willingly give research in.", "Sadly Thaumcraft makes all addons have a research category, even if they don't intend on using it.", "This is why cards like \"experiment\" can give categories that never appear otherwise.", "If you are a TC addon author and you want your mod included/removed from this list, message TheCodex6824 or open an issue/PR on Github." })
        public String[] deniedCategories;
        @Config.Name("AllowWussRiftSeed")
        @Config.Comment({ "Allows rift seeds to create Flux Rifts, even if Thaumcraft's wuss mode is enabled." })
        public boolean allowWussRiftSeed;
        
        public GameplayOptions() {
            this.ward = new WardOptions();
            this.impetus = new Impetus();
            this.augment = new Augment();
            this.gauntletVisDiscounts = new double[] { 0.1, 0.3 };
            this.gauntletCooldownModifiers = new double[] { 0.8, 0.9 };
            this.voidseerArea = 3;
            this.voidBootsLandSpeedBoost = 0.09;
            this.voidBootsWaterSpeedBoost = 0.045;
            this.voidBootsJumpBoost = 0.4;
            this.voidBootsJumpFactor = 0.03;
            this.voidBootsStepHeight = 0.47;
            this.voidBootsSneakReduction = 4.0;
            this.serverMovementCalculation = false;
            this.defaultGauntletColors = new int[] { 8022208, 2498903 };
            this.defaultVoidBootsColor = 6961280;
            this.primalCutterDamage = 6.0f;
            this.deniedCategories = new String[] { "THAUMIC_AUGMENTATION", "THAUMIC_TINKERER", "THAUMIC_WONDERS", "RUSTIC_THAUMATURGY", "PERIPHERY", "ENGINEERED_GOLEMS", "EXPANDEDARCANUM", "MECHANICS" };
            this.allowWussRiftSeed = false;
        }
        
        public static class WardOptions
        {
            @Config.Name("AllowSingleplayerWardOverride")
            @Config.Comment({ "Allows you to always be able to interact with or destroy any warded block/tile while in singleplayer.", "For multiplayer see AllowOPWardOverride." })
            public boolean singlePlayerWardOverride;
            @Config.Name("AllowOPWardOverride")
            @Config.Comment({ "Allow server operators to always be able to interact with or destroy any warded block/tile.", "For singleplayer see AllowSingleplayerWardOverride." })
            public boolean opWardOverride;
            @Config.Name("DisableWardFocus")
            @Config.Comment({ "Disables the ward focus. This will remove the research entry, disable existing wards, and make existing foci do nothing.", "This is a server-side setting, although the ward research may not sync properly if the value is not the same on both sides." })
            @Config.RequiresMcRestart
            public boolean disableWardFocus;
            @Config.Name("WardTileMode")
            @Config.Comment({ "Optionally allows tile entities to be warded in addition to normal blocks.", "While \"all\" and \"none\" should be self explanatory, \"notick\" will", "only allow tiles that do not tick (aka do not implement ITickable).", "Allowing all tiles may be very overpowered - use at your own risk!" })
            public TAConfig.TileWardMode tileWardMode;
            
            public WardOptions() {
                this.singlePlayerWardOverride = false;
                this.opWardOverride = false;
                this.disableWardFocus = false;
                this.tileWardMode = TAConfig.TileWardMode.NOTICK;
            }
        }
        
        public static class Impetus
        {
            @Config.LangKey("thaumicaugmentation.text.config.impulse_cannon")
            public ImpulseCannon cannon;
            @Config.Name("TerraformerCost")
            @Config.Comment({ "The amount of Impetus the Arcane Terraformer consumes per block terraformed." })
            public int terraformerCost;
            @Config.Name("ShieldFocusCost")
            @Config.Comment({ "The amount of Impetus the Void Shield focus effect consumes to create the shield.", "Note that a proportion of this amount will be consumed to heal a damaged shield." })
            public int shieldFocusCost;
            
            public Impetus() {
                this.cannon = new ImpulseCannon();
                this.terraformerCost = 5;
                this.shieldFocusCost = 10;
            }
            
            public static class ImpulseCannon
            {
                @Config.Name("BeamDamage")
                @Config.Comment({ "The amount of damage that the Impulse Cannon's beam attack does.", "The beam attack is the default attack with no augments.", "The beam does not reset the damage cooldowns of entities damaged by it,", "so while this damage can theoretically be seen per tick, in practice this is", "extremely unlikely and would take a large crowd and good aim to achieve." })
                public float beamDamage;
                @Config.Name("BeamCost")
                @Config.Comment({ "The amount of Impetus used by the Impulse Cannon's beam attack per tick.", "This cost is paid even if nothing is being hit by the beam." })
                public int beamCost;
                @Config.Name("BeamRange")
                @Config.Comment({ "The range in meters of the Impulse Cannon's beam attack." })
                public double beamRange;
                @Config.Name("RailgunDamage")
                @Config.Comment({ "The amount of damage that the Impulse Cannon's railgun attack does.", "Note that the beam can pierce through multiple entities, but not blocks." })
                public float railgunDamage;
                @Config.Name("RailgunCost")
                @Config.Comment({ "The amount of Impetus used by the Impulse Cannon's railgun attack per shot.", "This cost is paid even if nothing is being hit by the shot." })
                public int railgunCost;
                @Config.Name("RailgunCooldown")
                @Config.Comment({ "The cooldown in ticks between shots of the Impulse Cannon in railgun mode.", "Note that this will lock the player out of all Impulse Cannons in their inventory for", "this duration." })
                public int railgunCooldown;
                @Config.Name("RailgunRange")
                @Config.Comment({ "The range in meters of the Impulse Cannon's railgun attack." })
                public double railgunRange;
                @Config.Name("BurstDamage")
                @Config.Comment({ "The amount of damage that the Impulse Cannon's burst attack does per shot.", "Note that the damage cooldown of an entity hit by the first 2 rounds of the burst is reset", "to allow the other rounds to do damage.", "Since there are three shots fired by the burst, the effective damage is three times this value." })
                public float burstDamage;
                @Config.Name("BurstCost")
                @Config.Comment({ "The amount of Impetus used by the Impulse Cannon's burst attack per burst.", "This cost is paid even if nothing is being hit by the shot." })
                public int burstCost;
                @Config.Name("BurstCooldown")
                @Config.Comment({ "The cooldown in ticks between shots of the Impulse Cannon in burst mode.", "Note that this will lock the player out of all Impulse Cannons in their inventory for", "this duration." })
                public int burstCooldown;
                @Config.Name("BurstRange")
                @Config.Comment({ "The range in meters of the Impulse Cannon's burst attack." })
                public double burstRange;
                
                public ImpulseCannon() {
                    this.beamDamage = 7.0f;
                    this.beamCost = 1;
                    this.beamRange = 32.0;
                    this.railgunDamage = 30.0f;
                    this.railgunCost = 5;
                    this.railgunCooldown = 100;
                    this.railgunRange = 64.0;
                    this.burstDamage = 8.0f;
                    this.burstCost = 4;
                    this.burstCooldown = 26;
                    this.burstRange = 24.0;
                }
            }
        }
        
        public static class Augment
        {
            @Config.Name("ExperienceModifierCap")
            @Config.Comment({ "The maximum benefit the Experience Modifier can provide." })
            public double experienceModifierCap;
            @Config.Name("ExperienceModifierBase")
            @Config.Comment({ "The minimum benefit the Experience Modifier can provide.", "1.0 is no benefit, and lower values will reduce effectiveness." })
            public double experienceModifierBase;
            @Config.Name("ExperienceModifierScaleFactor")
            @Config.Comment({ "The number the player's level is multiplied by, before being clamped.", "In other words, this controls how many levels it takes to reach the maximum value." })
            public double experienceModifierScale;
            @Config.Name("ElementalModifierPostiveFactor")
            @Config.Comment({ "The number to be multiplied into the total effectiveness of the Elemental Modifier for a postive aspect." })
            public double elementalModifierPositiveFactor;
            @Config.Name("ElementalModifierNegativeFactor")
            @Config.Comment({ "The number to be multiplied into the total effectiveness of the Elemental Modifier for a postive aspect." })
            public double elementalModifierNegativeFactor;
            @Config.Name("DimensionalModifierOverworldPostiveFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the correct dimension." })
            public double dimensionalModifierOverworldPositiveFactor;
            @Config.Name("DimensionalModifierOverworldNegativeFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the incorrect dimension." })
            public double dimensionalModifierOverworldNegativeFactor;
            @Config.Name("DimensionalModifierOverworldDims")
            @Config.Comment({ "The list of dimensions that should count as being in the Overworld for the overworld modifier." })
            public Integer[] dimensionalModifierOverworldDims;
            @Config.Name("DimensionalModifierNetherPostiveFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the correct dimension." })
            public double dimensionalModifierNetherPositiveFactor;
            @Config.Name("DimensionalModifierNetherNegativeFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the incorrect dimension." })
            public double dimensionalModifierNetherNegativeFactor;
            @Config.Name("DimensionalModifierNetherDims")
            @Config.Comment({ "The list of dimensions that should count as being in the Nether for the overworld modifier." })
            public Integer[] dimensionalModifierNetherDims;
            @Config.Name("DimensionalModifierEndPostiveFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the correct dimension." })
            public double dimensionalModifierEndPositiveFactor;
            @Config.Name("DimensionalModifierEndNegativeFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the incorrect dimension." })
            public double dimensionalModifierEndNegativeFactor;
            @Config.Name("DimensionalModifierEndDims")
            @Config.Comment({ "The list of dimensions that should count as being in the End for the overworld modifier." })
            public Integer[] dimensionalModifierEndDims;
            @Config.Name("DimensionalModifierEmptinessPostiveFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the correct dimension." })
            public double dimensionalModifierEmptinessPositiveFactor;
            @Config.Name("DimensionalModifierEmptinessNegativeFactor")
            @Config.Comment({ "The strength of the dimensional modifier in the incorrect dimension." })
            public double dimensionalModifierEmptinessNegativeFactor;
            @Config.Name("DimensionalModifierEmptinessDims")
            @Config.Comment({ "The list of dimensions that should count as being in the Emptiness for the overworld modifier.", "If the game automatically changes the Emptiness dim ID, it will be updated here,", "otherwise, you will need to specify it manually if changed." })
            public Integer[] dimensionalModifierEmptinessDims;
            @Config.Name("FrenzyModifierCooldown")
            @Config.Comment({ "The amount of ticks without hurting things until the frenzy boost wears off." })
            public int frenzyModifierCooldown;
            @Config.Name("FrenzyModifierScaleFactor")
            @Config.Comment({ "The number the player's frenzy level is multiplied by, before being clamped.", "In other words, this controls how many levels it takes to reach the maximum value,", "and what that maximum value is." })
            public double frenzyModifierScale;
            @Config.Name("FrenzyModifierMaxLevel")
            @Config.Comment({ "The maximum frenzy level allowed." })
            public int frenzyModifierMaxLevel;
            @Config.Name("ImpetusConductorFactor")
            @Config.Comment({ "The amount the focus power is multiplied by when the gauntlet has a charged Impetus Conductor." })
            public double impetusConductorFactor;
            
            public Augment() {
                this.experienceModifierCap = 2.0;
                this.experienceModifierBase = 1.0;
                this.experienceModifierScale = 0.04;
                this.elementalModifierPositiveFactor = 1.75;
                this.elementalModifierNegativeFactor = 0.75;
                this.dimensionalModifierOverworldPositiveFactor = 1.25;
                this.dimensionalModifierOverworldNegativeFactor = 1.0;
                this.dimensionalModifierOverworldDims = new Integer[] { 0 };
                this.dimensionalModifierNetherPositiveFactor = 1.5;
                this.dimensionalModifierNetherNegativeFactor = 1.0;
                this.dimensionalModifierNetherDims = new Integer[] { -1 };
                this.dimensionalModifierEndPositiveFactor = 1.5;
                this.dimensionalModifierEndNegativeFactor = 1.0;
                this.dimensionalModifierEndDims = new Integer[] { 1 };
                this.dimensionalModifierEmptinessPositiveFactor = 1.5;
                this.dimensionalModifierEmptinessNegativeFactor = 1.0;
                this.dimensionalModifierEmptinessDims = new Integer[] { 14676 };
                this.frenzyModifierCooldown = 100;
                this.frenzyModifierScale = 0.05;
                this.frenzyModifierMaxLevel = 15;
                this.impetusConductorFactor = 1.1;
            }
        }
    }
    
    public static class WorldOptions
    {
        @Config.Name("EmptinessDimID")
        @Config.Comment({ "The dimension ID to use for the Emptiness dimension.", "If this ID is already taken, a new one will automatically be assigned." })
        @Config.RequiresMcRestart
        public int emptinessDimID;
        @Config.Name("EmptinessMoveFactor")
        @Config.Comment({ "The scaling factor applied to distances in the Emptiness dimension.", "For example, the nether has a value of 8 since it multiplies coords by 8.", "Note that move factors for the Emptiness are calculated based on chunk rather than position, so final values", "may be slightly different than expected." })
        public double emptinessMoveFactor;
        @Config.Name("FractureGenChance")
        @Config.Comment({ "The chance for a fracture to generate in a chunk in the Emptiness dimension.", "The approximate chance will be 1 / chance (assuming the chunk meets all other conditions).", "Set this to 0 to stop fractures from spawning completely, but be warned that there is no", "other way in Thaumic Augmentation to access the Emptiness in survival." })
        public int fractureGenChance;
        @Config.Name("FractureDimList")
        @Config.Comment({ "Lists the whitelisted dimensions for fractures (not including the Emptiness dim), and their associated weights.", "The format for each line is dim=weight, with higher weights (compared to lower weights) being more likely to spawn.", "This WILL affect worldgen, so use with caution on existing worlds.", "Default dimensions: 0 = Overworld, -1 = Nether, 1 = End, 7 = Twilight Forest, 17 = Atum 2,", "20 = Betweenlands, 111 = Lost Cities, 66 = Erebus, 33 = Wizardry (Underworld)" })
        public String[] fractureDimList;
        @Config.Name("FractureLocatorUpdateInterval")
        @Config.Comment({ "How often the location pointed to by the Fracture Locator should be updated, in milliseconds.", "This is a server-side setting." })
        public int fractureLocatorUpdateInterval;
        @Config.Name("ValidFracturesAlwaysTeleport")
        @Config.Comment({ "If this is set, fractures that previously found a valid location will always teleport the player, even if it is now invalid.", "Normally, fractures check if there is a fracture at the destination to make sure players can get back.", "This is a server-side setting." })
        public boolean fracturesAlwaysTeleport;
        @Config.Name("DisableEmptinessDimension")
        @Config.Comment({ "Completely disables the Emptiness dimension, *including* all fracture generation.", "This is not the intended way to experience the mod but is included here for modpack authors.", "This is a server-side setting, but will probably cause problems if the client does not have the same value." })
        @Config.RequiresMcRestart
        public boolean disableEmptiness;
        @Config.Name("GenerateEldritchSpires")
        @Config.Comment({ "Allows the Eldritch Spire structure to generate in the Emptiness.", "The spire is intended to be a part of the research progression, so removing it is not recommended.", "The structure will never generate if the Emptiness itself is disabled, or if the structure generation world option is disabled." })
        public boolean generateSpires;
        @Config.Name("SpireMinDist")
        @Config.Comment({ "The absolute minimum distance, in chunks, between generated Eldritch Spires." })
        public int spireMinDist;
        @Config.Name("SpireSpacing")
        @Config.Comment({ "The approximate distance, in chunks, between generated Eldritch Spires." })
        public int spireSpacing;
        
        public WorldOptions() {
            this.emptinessDimID = 14676;
            this.emptinessMoveFactor = 16.0;
            this.fractureGenChance = 35;
            this.fractureDimList = new String[] { "0=35", "-1=15", "1=10", "7=5", "17=5", "20=5", "111=5", "66=5" };
            this.fractureLocatorUpdateInterval = 2000;
            this.fracturesAlwaysTeleport = false;
            this.disableEmptiness = false;
            this.generateSpires = true;
            this.spireMinDist = 10;
            this.spireSpacing = 30;
        }
    }
    
    public static class ClientOptions
    {
        @Config.Name("ReducedEffects")
        @Config.Comment({ "Disables some unneccessary particle effects.", "This includes the special effect of the casted light, as well as most of the particles on the Metaspatial Accumulator/Extruder" })
        public boolean reducedEffects;
        @Config.Name("OptimizedFluxRiftRenderer")
        @Config.Comment({ "Overrides Thaumcraft's Flux Rift renderer to use one that is slightly better for performance.", "It probably won't make a major difference as of now, but can help.", "Further work may make this option more useful." })
        @Config.RequiresMcRestart
        public boolean optimizedFluxRiftRenderer;
        @Config.Name("GauntletCastAnimation")
        @Config.Comment({ "Enables a simple animation where an entity holds their arm out after casting.", "This is a client-side setting." })
        public boolean gauntletCastAnimation;
        @Config.Name("EnableImpetusThrusterKeybind")
        @Config.Comment({ "Allows the Impetus Thruster boost key to be rebindable (with caveats).", "By default, the Impetus Thruster requires holding the jump key to activate it, and is not rebindable.", "This is required to not mess with other mods/content that checks for the jump key, as a normal keybind would conflict.", "However, if you'd rather not use jump for that, enabling this and restarting will make it appear as a normal keybind.", "To properly set it to jump again, you will need to disable this option and restart the game." })
        @Config.RequiresMcRestart
        public boolean enableBoosterKeybind;
        @Config.Name("DisableShaders")
        @Config.Comment({ "Disables all shaders used by TA for rendering.", "This will make certain things look ugly, but should prevent issues with shader mods.", "This does not change things for vanilla TC, except for flux rifts if \"OptimizedFluxRiftRenderer\" is enabled." })
        @Config.RequiresMcRestart
        public boolean disableShaders;
        @Config.Name("MorphicArmorExclusions")
        @Config.Comment({ "Due to the way Morphic Armor works, some armor items may not play nicely with it.", "This most commonly appears as the armor being invisible in the inventory.", "If that occurs, add its model name here (including variant names, if needed).", "Regular expressions are supported." })
        @Config.RequiresMcRestart
        public String[] morphicArmorExclusions;
        @Config.Name("DisableCreativeOnlyText")
        @Config.Comment({ "Removes the \"Creative Only\" text on items that are creative-only normally.", "This is for modpack authors that might want to make these items obtainable." })
        public boolean disableCreativeOnlyText;
        
        public ClientOptions() {
            this.reducedEffects = false;
            this.optimizedFluxRiftRenderer = false;
            this.gauntletCastAnimation = true;
            this.enableBoosterKeybind = false;
            this.disableShaders = false;
            this.morphicArmorExclusions = new String[] { "extrabitmanipulation:moving_part*" };
            this.disableCreativeOnlyText = false;
        }
    }
}
