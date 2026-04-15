// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

import java.util.HashMap;
import com.brandon3055.brandonscore.utils.DataUtils;
import net.minecraft.item.ItemStack;
import java.util.function.Consumer;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.lang.reflect.Constructor;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.common.config.Property;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraftforge.common.config.Configuration;
import java.lang.reflect.Field;
import java.util.Iterator;
import com.google.common.base.Throwables;
import java.lang.annotation.Annotation;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.util.ArrayList;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.List;
import java.util.Map;

public class ModFeatureParser
{
    public static final String CATEGORY_BLOCKS = "|Mod Items/Blocks.Blocks";
    public static final String CATEGORY_ITEMS = "|Mod Items/Blocks.Items";
    public static final String CATEGORY_INFO = "These settings allow you to disable Blocks and Items added by this mod.\nBy default disabling a block or item will not remove it completely.\nBut its recipe will be removed and it will be hidden from JEI\nIf you want to completely remove items or blocks you can set hardDisableMode to true.\nThis is not recommended unless you know what you are doing.";
    private static final Map<Object, Boolean> featureStates;
    private static final Map<Feature, Object> allModFeatures;
    private static final Map<String, List<Feature>> modFeatureMap;
    private static final Map<String, IModFeatures> iModFeaturesMap;
    private static final Map<String, Boolean> hardDisableModeMap;
    
    public static void parseASMData(final ASMDataTable table) {
        String modid = "unknown";
        for (final ASMDataTable.ASMData data : table.getAll(ModFeatures.class.getName())) {
            try {
                final Class clazz = Class.forName(data.getClassName());
                final ModFeatures features = clazz.getAnnotation(ModFeatures.class);
                modid = features.modid();
                final List<Feature> modFeatures = ModFeatureParser.modFeatureMap.computeIfAbsent(modid, s -> new ArrayList());
                if (IModFeatures.class.isAssignableFrom(clazz)) {
                    if (ModFeatureParser.iModFeaturesMap.containsKey(modid)) {
                        throw new RuntimeException("Mod: " + modid + " Attempted to register more than 1 IModFeatures class. THERE CAN ONLY BE ONE!!!");
                    }
                    ModFeatureParser.iModFeaturesMap.put(modid, clazz.newInstance());
                }
                LogHelperBC.info((Object)("Found mod feature container for mod: " + modid));
                for (final Field field : clazz.getFields()) {
                    try {
                        if (field.isAnnotationPresent(ModFeature.class)) {
                            final Object featureObj = field.get(null);
                            final Feature feature = Feature.extract(modid, field.getAnnotation(ModFeature.class));
                            if (featureObj instanceof IRegistryListener && !((IRegistryListener)featureObj).featureParsed(feature)) {
                                LogHelperBC.dev((Object)("Skipping Mod Feature: " + feature.getRegistryName() + " Disabled via IRegistryListener annotation on feature."));
                            }
                            else {
                                ModFeatureParser.allModFeatures.put(feature, featureObj);
                                ModFeatureParser.featureStates.put(featureObj, feature.isActive());
                                modFeatures.add(feature);
                                LogHelperBC.dev((Object)("Loaded Mod Feature: " + feature.getRegistryName()));
                            }
                        }
                    }
                    catch (final Throwable e) {
                        LogHelperBC.error((Object)("An error occurred while attempting to parse feature " + field.getName() + " from mod " + modid));
                        e.printStackTrace();
                    }
                }
            }
            catch (final Throwable e2) {
                LogHelperBC.error((Object)("An error occurred while attempting to load mod features for mod " + modid));
                Throwables.propagate(e2);
            }
        }
    }
    
    public static void loadModFeatureConfig(final String modid, final Configuration configuration) {
        if (ModFeatureParser.modFeatureMap.containsKey(modid)) {
            configuration.setCategoryComment("|Mod Items/Blocks", "These settings allow you to disable Blocks and Items added by this mod.\nBy default disabling a block or item will not remove it completely.\nBut its recipe will be removed and it will be hidden from JEI\nIf you want to completely remove items or blocks you can set hardDisableMode to true.\nThis is not recommended unless you know what you are doing.");
            LogHelperBC.dev((Object)("Loading Item/Block config for: " + modid));
            final boolean[] comments = { false, false };
            ModFeatureParser.modFeatureMap.get(modid).forEach(feature -> {
                final Object featureObj = ModFeatureParser.allModFeatures.get(feature);
                try {
                    if (!feature.canBeDisabled()) {
                        ModFeatureParser.featureStates.put(featureObj, true);
                    }
                    else {
                        final String category = (featureObj instanceof Block) ? "|Mod Items/Blocks.Blocks" : "|Mod Items/Blocks.Items";
                        final Property prop = configuration.get(category, feature.getName(), feature.isActive()).setRequiresMcRestart(true);
                        feature.setActive(prop.getBoolean(feature.isActive()));
                        ModFeatureParser.featureStates.put(featureObj, feature.isActive());
                        ModConfigParser.addFeatureProperty(modid, prop, category);
                        if (!comments[0] && featureObj instanceof Item) {
                            configuration.setCategoryComment(category, "This section allows you to disable/enable items from this mod.");
                            comments[0] = true;
                        }
                        else if (!comments[1] && featureObj instanceof Block) {
                            configuration.setCategoryComment(category, "This section allows you to disable/enable blocks from this mod.");
                            comments[1] = true;
                        }
                    }
                }
                catch (final Exception e) {
                    LogHelperBC.error((Object)("Error Loading Block/Item Config - " + featureObj + " for " + modid));
                    Throwables.propagate((Throwable)e);
                }
                return;
            });
            ModFeatureParser.hardDisableModeMap.put(modid, configuration.get("|Mod Items/Blocks.Loader Settings", "hardDisableMode", false, "If set to true blocks and items will be completely removed from the game when disabled.\nWhen set to softDisableMode they will just have their recipes removed and will not show up in NEI/JEI or the Creative Inventory.\nSoft mode is recommended. Only use hard mode if you know what you are doing.").setRequiresMcRestart(true).getBoolean(false));
            configuration.setCategoryComment("|Mod Items/Blocks.Loader Settings", "These are settings which define what happens when you disable a block or item.");
        }
        else {
            LogHelperBC.warn((Object)("No features were detected for mod: " + modid + ". This maybe an issue or maybe this mod just does not have any items or blocks."));
        }
        if (configuration.hasChanged()) {
            configuration.save();
        }
    }
    
    public static void registerModFeatures(final String modid) {
        BrandonsCore.proxy.registerModFeatures(modid);
    }
    
    public static void registerMod(final String modid) {
        LogHelperBC.info((Object)("Registering features for mod: " + modid));
        if (!ModFeatureParser.modFeatureMap.containsKey(modid)) {
            LogHelperBC.error((Object)("Mod " + modid + " Attempted to register features but has not provided any features to register!"));
            return;
        }
        for (final Feature feature : ModFeatureParser.modFeatureMap.get(modid)) {
            if (!feature.isActive() && ModFeatureParser.hardDisableModeMap.get(modid)) {
                LogHelperBC.dev((Object)("Skipping registration of disabled feature: " + feature.getRegistryName()));
            }
            else {
                LogHelperBC.dev((Object)("Registering feature: " + feature.getRegistryName()));
                final Object featureObj = ModFeatureParser.allModFeatures.get(feature);
                if (featureObj instanceof IRegistryOverride) {
                    ((IRegistryOverride)featureObj).handleCustomRegistration(feature);
                    if (!((IRegistryOverride)featureObj).enableDefaultRegistration(feature)) {
                        continue;
                    }
                }
                if (featureObj instanceof Block) {
                    registerFeatureBlock(feature, (Block)featureObj);
                }
                else if (featureObj instanceof Item) {
                    registerFeatureItem(feature, (Item)featureObj);
                }
                else {
                    LogHelperBC.error((Object)("Skipping registration of invalid/unsupported feature type: " + featureObj));
                }
            }
        }
    }
    
    private static void registerFeatureBlock(final Feature feature, final Block block) {
        block.setRegistryName(feature.getRegistryName());
        block.func_149663_c(feature.getRegistryName().toString());
        if (ModFeatureParser.iModFeaturesMap.containsKey(feature.getModid()) && feature.isActive()) {
            final CreativeTabs tab = ModFeatureParser.iModFeaturesMap.get(feature.getModid()).getCreativeTab(feature);
            if (tab != null) {
                block.func_149647_a(tab);
            }
        }
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)block);
        if (feature.hasItemBlock()) {
            try {
                final Constructor<? extends ItemBlock> constructor = feature.itemBlock().getConstructor(Block.class);
                final ItemBlock itemBlock = (ItemBlock)constructor.newInstance(block);
                itemBlock.setRegistryName(feature.getRegistryName());
                if (!(itemBlock instanceof IRegistryListener) || ((IRegistryListener)itemBlock).featureParsed(feature)) {
                    ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
                }
            }
            catch (final Throwable e) {
                LogHelperBC.error((Object)("An error occurred while trying to create the ItemBlock for feature: " + feature.getRegistryName()));
                Throwables.propagate(e);
            }
        }
        if (feature.tileEntity() != TileEntity.class) {
            GameRegistry.registerTileEntity((Class)feature.tileEntity(), feature.getRegistryName().toString());
        }
    }
    
    private static void registerFeatureItem(final Feature feature, final Item item) {
        item.setRegistryName(feature.getRegistryName());
        item.func_77655_b(feature.getRegistryName().toString());
        if (ModFeatureParser.iModFeaturesMap.containsKey(feature.getModid()) && feature.isActive()) {
            final CreativeTabs tab = ModFeatureParser.iModFeaturesMap.get(feature.getModid()).getCreativeTab(feature);
            if (tab != null) {
                item.func_77637_a(tab);
            }
        }
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)item);
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerModRendering(final String modid) {
        LogHelperBC.info((Object)("Registering feature renderers for mod: " + modid));
        if (!ModFeatureParser.modFeatureMap.containsKey(modid)) {
            LogHelperBC.error((Object)("Mod " + modid + " Attempted to register feature renderers but has not provided any feature renderers to register!"));
            return;
        }
        for (final Feature feature : ModFeatureParser.modFeatureMap.get(modid)) {
            if (!feature.isActive() && ModFeatureParser.hardDisableModeMap.get(modid)) {
                continue;
            }
            final Object featureObj = ModFeatureParser.allModFeatures.get(feature);
            if (featureObj instanceof IRenderOverride) {
                ((IRenderOverride)featureObj).registerRenderer(feature);
                if (!((IRenderOverride)featureObj).registerNormal(feature)) {
                    continue;
                }
            }
            if (featureObj instanceof Block) {
                registerBlockRendering(feature, (Block)featureObj);
            }
            else if (featureObj instanceof Item) {
                registerItemVariants(feature, (Item)featureObj);
            }
            else {
                LogHelperBC.error((Object)("Skipping registration of invalid/unsupported feature type: " + featureObj));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void registerBlockRendering(final Feature feature, final Block block) {
        if (feature.variantMap().size() > 0) {
            registerItemVariants(feature, Item.func_150898_a(block));
        }
        else {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(block), 0, new ModelResourceLocation(feature.getRegistryName().toString()));
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void registerItemVariants(final Feature feature, final Item item) {
        if (feature.variantMap().isEmpty() && feature.stateOverride().isEmpty()) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(feature.getRegistryName().toString()));
        }
        else if (feature.variantMap().isEmpty() && !feature.stateOverride().isEmpty()) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(feature.getModid() + ":" + feature.stateOverride()));
        }
        else if (!feature.variantMap().isEmpty()) {
            final String location = feature.stateOverride().isEmpty() ? feature.getName() : feature.stateOverride();
            feature.variantMap().keySet().forEach(meta -> {
                meta.intValue();
                new ModelResourceLocation(feature.getModid() + ":" + location, (String)feature.variantMap().get(meta));
                final ModelResourceLocation modelResourceLocation;
                final Object o;
                ModelLoader.setCustomModelResourceLocation(item, (int)o, modelResourceLocation);
            });
        }
    }
    
    public static boolean isFeature(final Object object) {
        return ModFeatureParser.featureStates.containsKey(object);
    }
    
    public static boolean isEnabled(final Object feature) {
        return ModFeatureParser.featureStates.getOrDefault(feature, false);
    }
    
    public static void getFeaturesToHide(final Consumer<ItemStack> consumer) {
        DataUtils.forEachMatch(ModFeatureParser.allModFeatures.keySet(), fe -> !fe.isActive() && !ModFeatureParser.hardDisableModeMap.containsKey(fe.getModid()), fe -> {
            final Object feature = ModFeatureParser.allModFeatures.get(fe);
            ItemStack stack;
            if (feature instanceof Item) {
                stack = new ItemStack((Item)feature);
            }
            else if (feature instanceof Block) {
                stack = new ItemStack((Block)feature);
            }
            else {
                new RuntimeException("WTF is this? " + feature + " Only Items and Blocks are valid features m8");
                throw;
            }
            consumer.accept(stack);
        });
    }
    
    static {
        featureStates = new HashMap<Object, Boolean>();
        allModFeatures = new HashMap<Feature, Object>();
        modFeatureMap = new HashMap<String, List<Feature>>();
        iModFeaturesMap = new HashMap<String, IModFeatures>();
        hardDisableModeMap = new HashMap<String, Boolean>();
    }
}
