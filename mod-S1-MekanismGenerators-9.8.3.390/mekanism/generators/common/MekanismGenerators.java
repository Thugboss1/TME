// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common;

import mekanism.api.MekanismAPI;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import io.netty.buffer.ByteBuf;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.util.StackUtils;
import mekanism.api.infuse.InfuseRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import mekanism.common.config.MekanismConfig;
import net.minecraft.item.crafting.IRecipe;
import java.util.Iterator;
import mekanism.common.integration.redstoneflux.RFIntegration;
import buildcraft.api.mj.MjAPI;
import mekanism.common.MekanismFluids;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasRegistry;
import buildcraft.api.fuels.IFuel;
import buildcraft.api.fuels.BuildcraftFuelRegistry;
import mekanism.common.FuelHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.common.util.ModFixs;
import net.minecraftforge.common.util.CompoundDataFixer;
import net.minecraft.util.datafix.IFixableData;
import net.minecraft.util.datafix.IFixType;
import mekanism.generators.common.fixers.GeneratorTEFixer;
import mekanism.common.fixers.MekanismDataFixers;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import mekanism.common.network.PacketSimpleGui;
import mekanism.common.Mekanism;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.common.Version;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;
import mekanism.common.base.IModule;

@Mod(modid = "mekanismgenerators", useMetadata = true, guiFactory = "mekanism.generators.client.gui.GeneratorsGuiFactory", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber
public class MekanismGenerators implements IModule
{
    public static final String MODID = "mekanismgenerators";
    @SidedProxy(clientSide = "mekanism.generators.client.GeneratorsClientProxy", serverSide = "mekanism.generators.common.GeneratorsCommonProxy")
    public static GeneratorsCommonProxy proxy;
    @Mod.Instance("mekanismgenerators")
    public static MekanismGenerators instance;
    public static Version versionNumber;
    public static final int DATA_VERSION = 1;
    public static MultiblockManager<SynchronizedTurbineData> turbineManager;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        GeneratorsBlocks.registerBlocks((IForgeRegistry<Block>)event.getRegistry());
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        GeneratorsItems.registerItems((IForgeRegistry<Item>)event.getRegistry());
        GeneratorsBlocks.registerItemBlocks((IForgeRegistry<Item>)event.getRegistry());
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        MekanismGenerators.proxy.registerBlockRenders();
        MekanismGenerators.proxy.registerItemRenders();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        MekanismGenerators.proxy.preInit();
        MekanismGenerators.proxy.loadConfiguration();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        Mekanism.modulesLoaded.add(this);
        PacketSimpleGui.handlers.add(1, MekanismGenerators.proxy);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new GeneratorsGuiHandler());
        MinecraftForge.EVENT_BUS.register((Object)this);
        MekanismGenerators.proxy.registerTileEntities();
        MekanismGenerators.proxy.registerTESRs();
        final CompoundDataFixer fixer = FMLCommonHandler.instance().getDataFixer();
        final ModFixs fixes = fixer.init("mekanismgenerators", 1);
        fixes.registerFix((IFixType)FixTypes.BLOCK_ENTITY, (IFixableData)new GeneratorTEFixer(MekanismDataFixers.MekFixers.TILE_ENTITIES));
        Mekanism.logger.info("Loaded MekanismGenerators module.");
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        if (FuelHandler.BCPresent() && BuildcraftFuelRegistry.fuel != null) {
            for (final IFuel s : BuildcraftFuelRegistry.fuel.getFuels()) {
                if (s.getFluid() != null && !GasRegistry.containsGas(s.getFluid().getFluid().getName())) {
                    GasRegistry.register(new Gas(s.getFluid().getFluid()));
                }
            }
            BuildcraftFuelRegistry.fuel.addFuel(MekanismFluids.Ethene.getFluid(), RFIntegration.toRFAsLong((double)(12L * MjAPI.MJ)), 40000);
        }
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        FuelHandler.addGas(MekanismFluids.Ethene, MekanismConfig.current().general.ETHENE_BURN_TIME.val(), MekanismConfig.current().general.FROM_H2.val() + MekanismConfig.current().generators.bioGeneration.val() * 2.0 * MekanismConfig.current().general.ETHENE_BURN_TIME.val());
        for (final ItemStack ore : OreDictionary.getOres("dustGold", false)) {
            RecipeHandler.addMetallurgicInfuserRecipe(InfuseRegistry.get("CARBON"), 10, StackUtils.size(ore, 4), GeneratorsItems.Hohlraum.getEmptyItem());
        }
    }
    
    public Version getVersion() {
        return MekanismGenerators.versionNumber;
    }
    
    public String getName() {
        return "Generators";
    }
    
    public void writeConfig(final ByteBuf dataStream, final MekanismConfig config) {
        config.generators.write(dataStream);
    }
    
    public void readConfig(final ByteBuf dataStream, final MekanismConfig destConfig) {
        destConfig.generators.read(dataStream);
    }
    
    public void resetClient() {
        SynchronizedTurbineData.clientRotationMap.clear();
        MekanismGenerators.proxy.setGasGeneratorMaxEnergy();
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("mekanismgenerators") || event.getModID().equals("mekanism")) {
            MekanismGenerators.proxy.loadConfiguration();
        }
    }
    
    @SubscribeEvent
    public void onBlacklistUpdate(final MekanismAPI.BoxBlacklistEvent event) {
        MekanismAPI.addBoxBlacklist(GeneratorsBlocks.Generator, 5);
        MekanismAPI.addBoxBlacklist(GeneratorsBlocks.Generator, 6);
    }
    
    static {
        MekanismGenerators.versionNumber = new Version(9, 8, 3);
        MekanismGenerators.turbineManager = (MultiblockManager<SynchronizedTurbineData>)new MultiblockManager("industrialTurbine");
    }
}
