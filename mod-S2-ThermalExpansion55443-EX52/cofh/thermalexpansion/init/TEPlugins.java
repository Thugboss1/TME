// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.init;

import java.util.Iterator;
import cofh.thermalexpansion.plugins.PluginUndergroundBiomes;
import cofh.thermalexpansion.plugins.PluginTwilightForest;
import cofh.thermalexpansion.plugins.PluginTropicraft;
import cofh.thermalexpansion.plugins.PluginTraverse;
import cofh.thermalexpansion.plugins.PluginThaumcraft;
import cofh.thermalexpansion.plugins.PluginTerraqueous;
import cofh.thermalexpansion.plugins.PluginTechReborn;
import cofh.thermalexpansion.plugins.PluginTConstruct;
import cofh.thermalexpansion.plugins.PluginRustic;
import cofh.thermalexpansion.plugins.PluginQuark;
import cofh.thermalexpansion.plugins.PluginPrimalCore;
import cofh.thermalexpansion.plugins.PluginPlants;
import cofh.thermalexpansion.plugins.PluginNatura;
import cofh.thermalexpansion.plugins.PluginMysticalWildlife;
import cofh.thermalexpansion.plugins.PluginMysticalAgriculture;
import cofh.thermalexpansion.plugins.PluginMowziesMobs;
import cofh.thermalexpansion.plugins.PluginIntegratedDynamics;
import cofh.thermalexpansion.plugins.PluginImmersiveEngineering;
import cofh.thermalexpansion.plugins.PluginIceAndFire;
import cofh.thermalexpansion.plugins.PluginIC2;
import cofh.thermalexpansion.plugins.PluginFamiliarFauna;
import cofh.thermalexpansion.plugins.PluginExU2;
import cofh.thermalexpansion.plugins.PluginExtraAlchemy;
import cofh.thermalexpansion.plugins.PluginEvilCraft;
import cofh.thermalexpansion.plugins.PluginEnderIO;
import cofh.thermalexpansion.plugins.PluginElementalDimensions;
import cofh.thermalexpansion.plugins.PluginComputronics;
import cofh.thermalexpansion.plugins.PluginChisel;
import cofh.thermalexpansion.plugins.PluginBiomesOPlenty;
import cofh.thermalexpansion.plugins.PluginBetweenlands;
import cofh.thermalexpansion.plugins.PluginAstralSorcery;
import cofh.thermalexpansion.plugins.PluginAppliedEnergistics2;
import cofh.thermalexpansion.plugins.PluginActuallyAdditions;
import cofh.thermalexpansion.plugins.PluginAbyssalCraft;
import cofh.thermalexpansion.plugins.pam.PluginSpookyTree;
import cofh.thermalexpansion.plugins.pam.PluginRedbudTree;
import cofh.thermalexpansion.plugins.pam.PluginBoneCraft;
import cofh.thermalexpansion.plugins.pam.PluginHarvestCraft;
import cofh.thermalexpansion.plugins.forestry.PluginMagicBees;
import cofh.thermalexpansion.plugins.forestry.PluginGendustry;
import cofh.thermalexpansion.plugins.forestry.PluginExtraTrees;
import cofh.thermalexpansion.plugins.forestry.PluginExtraBees;
import cofh.thermalexpansion.plugins.forestry.PluginForestry;
import cofh.thermalexpansion.plugins.top.PluginTOP;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TEPlugins
{
    private static ArrayList<IInitializer> initList;
    private static PluginTOP pluginTOP;
    private static PluginForestry pluginForestry;
    private static PluginExtraBees pluginExtraBees;
    private static PluginExtraTrees pluginExtraTrees;
    private static PluginGendustry pluginGendustry;
    private static PluginMagicBees pluginMagicBees;
    private static PluginHarvestCraft pluginHarvestCraft;
    private static PluginBoneCraft pluginBoneCraft;
    private static PluginRedbudTree pluginRedbudTree;
    private static PluginSpookyTree pluginSpookyTree;
    private static PluginAbyssalCraft pluginAbyssalCraft;
    private static PluginActuallyAdditions pluginActuallyAdditions;
    private static PluginAppliedEnergistics2 pluginAppliedEnergistics2;
    private static PluginAstralSorcery pluginAstralSorcery;
    private static PluginBetweenlands pluginBetweenlands;
    private static PluginBiomesOPlenty pluginBiomesOPlenty;
    private static PluginChisel pluginChisel;
    private static PluginComputronics pluginComputronics;
    private static PluginElementalDimensions pluginElementalDimensions;
    private static PluginEnderIO pluginEnderIO;
    private static PluginEvilCraft pluginEvilCraft;
    private static PluginExtraAlchemy pluginExtraAlchemy;
    private static PluginExU2 pluginExU2;
    private static PluginFamiliarFauna pluginFamiliarFauna;
    private static PluginIC2 pluginIC2;
    private static PluginIceAndFire pluginIceAndFire;
    private static PluginImmersiveEngineering pluginImmersiveEngineering;
    private static PluginIntegratedDynamics pluginIntegratedDynamics;
    private static PluginMowziesMobs pluginMowziesMobs;
    private static PluginMysticalAgriculture pluginMysticalAgriculture;
    private static PluginMysticalWildlife pluginMysticalWildlife;
    private static PluginNatura pluginNatura;
    private static PluginPlants pluginPlants;
    private static PluginPrimalCore pluginPrimalCore;
    private static PluginQuark pluginQuark;
    private static PluginRustic pluginRustic;
    private static PluginTConstruct pluginTConstruct;
    private static PluginTechReborn pluginTechReborn;
    private static PluginTerraqueous pluginTerraqueous;
    private static PluginThaumcraft pluginThaumcraft;
    private static PluginTraverse pluginTraverse;
    private static PluginTropicraft pluginTropicraft;
    private static PluginTwilightForest pluginTwilightForest;
    private static PluginUndergroundBiomes pluginUndergroundBiomes;
    
    private TEPlugins() {
    }
    
    public static void preInit() {
        TEPlugins.pluginTOP = new PluginTOP();
        TEPlugins.pluginForestry = new PluginForestry();
        TEPlugins.pluginExtraBees = new PluginExtraBees();
        TEPlugins.pluginExtraTrees = new PluginExtraTrees();
        TEPlugins.pluginGendustry = new PluginGendustry();
        TEPlugins.pluginMagicBees = new PluginMagicBees();
        TEPlugins.pluginHarvestCraft = new PluginHarvestCraft();
        TEPlugins.pluginBoneCraft = new PluginBoneCraft();
        TEPlugins.pluginRedbudTree = new PluginRedbudTree();
        TEPlugins.pluginSpookyTree = new PluginSpookyTree();
        TEPlugins.pluginAbyssalCraft = new PluginAbyssalCraft();
        TEPlugins.pluginActuallyAdditions = new PluginActuallyAdditions();
        TEPlugins.pluginAppliedEnergistics2 = new PluginAppliedEnergistics2();
        TEPlugins.pluginAstralSorcery = new PluginAstralSorcery();
        TEPlugins.pluginBetweenlands = new PluginBetweenlands();
        TEPlugins.pluginBiomesOPlenty = new PluginBiomesOPlenty();
        TEPlugins.pluginChisel = new PluginChisel();
        TEPlugins.pluginComputronics = new PluginComputronics();
        TEPlugins.pluginElementalDimensions = new PluginElementalDimensions();
        TEPlugins.pluginEnderIO = new PluginEnderIO();
        TEPlugins.pluginEvilCraft = new PluginEvilCraft();
        TEPlugins.pluginExtraAlchemy = new PluginExtraAlchemy();
        TEPlugins.pluginExU2 = new PluginExU2();
        TEPlugins.pluginFamiliarFauna = new PluginFamiliarFauna();
        TEPlugins.pluginIC2 = new PluginIC2();
        TEPlugins.pluginIceAndFire = new PluginIceAndFire();
        TEPlugins.pluginImmersiveEngineering = new PluginImmersiveEngineering();
        TEPlugins.pluginIntegratedDynamics = new PluginIntegratedDynamics();
        TEPlugins.pluginMowziesMobs = new PluginMowziesMobs();
        TEPlugins.pluginMysticalAgriculture = new PluginMysticalAgriculture();
        TEPlugins.pluginMysticalWildlife = new PluginMysticalWildlife();
        TEPlugins.pluginNatura = new PluginNatura();
        TEPlugins.pluginPlants = new PluginPlants();
        TEPlugins.pluginPrimalCore = new PluginPrimalCore();
        TEPlugins.pluginQuark = new PluginQuark();
        TEPlugins.pluginRustic = new PluginRustic();
        TEPlugins.pluginTConstruct = new PluginTConstruct();
        TEPlugins.pluginTechReborn = new PluginTechReborn();
        TEPlugins.pluginTerraqueous = new PluginTerraqueous();
        TEPlugins.pluginThaumcraft = new PluginThaumcraft();
        TEPlugins.pluginTraverse = new PluginTraverse();
        TEPlugins.pluginTropicraft = new PluginTropicraft();
        TEPlugins.pluginTwilightForest = new PluginTwilightForest();
        TEPlugins.pluginUndergroundBiomes = new PluginUndergroundBiomes();
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginTOP);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginForestry);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginExtraBees);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginExtraTrees);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginGendustry);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginMagicBees);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginHarvestCraft);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginBoneCraft);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginRedbudTree);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginSpookyTree);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginAbyssalCraft);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginActuallyAdditions);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginAppliedEnergistics2);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginAstralSorcery);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginBetweenlands);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginBiomesOPlenty);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginChisel);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginComputronics);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginElementalDimensions);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginEnderIO);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginEvilCraft);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginExtraAlchemy);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginExU2);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginFamiliarFauna);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginIC2);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginIceAndFire);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginImmersiveEngineering);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginIntegratedDynamics);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginMowziesMobs);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginMysticalAgriculture);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginMysticalWildlife);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginNatura);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginPlants);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginPrimalCore);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginQuark);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginRustic);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginTConstruct);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginTechReborn);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginTerraqueous);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginThaumcraft);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginTraverse);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginTropicraft);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginTwilightForest);
        TEPlugins.initList.add((IInitializer)TEPlugins.pluginUndergroundBiomes);
        for (final IInitializer init : TEPlugins.initList) {
            init.preInit();
        }
    }
    
    public static void initialize() {
        for (final IInitializer init : TEPlugins.initList) {
            init.initialize();
        }
    }
    
    static {
        TEPlugins.initList = new ArrayList<IInitializer>();
    }
}
