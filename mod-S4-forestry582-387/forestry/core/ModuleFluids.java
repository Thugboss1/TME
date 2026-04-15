// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.client.event.TextureStitchEvent;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import forestry.core.items.EnumContainerType;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.items.ItemRegistryCore;
import forestry.api.fuels.FuelManager;
import forestry.api.fuels.GeneratorFuel;
import forestry.api.core.ForestryAPI;
import forestry.api.recipes.RecipeManagers;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.Block;
import forestry.core.utils.Log;
import forestry.core.proxy.Proxies;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.google.common.base.Preconditions;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.core.config.Config;
import forestry.core.fluids.Fluids;
import javax.annotation.Nullable;
import forestry.core.items.ItemRegistryFluids;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "fluids", name = "Fluids", author = "mezz", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.fluids.description")
public class ModuleFluids extends BlankForestryModule
{
    @Nullable
    private static ItemRegistryFluids items;
    
    private static void createFluid(final Fluids fluidDefinition) {
        if (fluidDefinition.getFluid() == null && Config.isFluidEnabled(fluidDefinition)) {
            final String fluidName = fluidDefinition.getTag();
            if (!FluidRegistry.isFluidRegistered(fluidName)) {
                final ResourceLocation[] resources = fluidDefinition.getResources();
                final Fluid fluid = new Fluid(fluidName, resources[0], fluidDefinition.flowTextureExists() ? resources[1] : resources[0]);
                fluid.setDensity(fluidDefinition.getDensity());
                fluid.setViscosity(fluidDefinition.getViscosity());
                fluid.setTemperature(fluidDefinition.getTemperature());
                FluidRegistry.registerFluid(fluid);
                createBlock(fluidDefinition);
            }
        }
    }
    
    private static void createBlock(final Fluids forestryFluid) {
        final Fluid fluid = forestryFluid.getFluid();
        Preconditions.checkNotNull((Object)fluid);
        Block fluidBlock = fluid.getBlock();
        if (Config.isBlockEnabled(forestryFluid.getTag())) {
            if (fluidBlock == null) {
                fluidBlock = forestryFluid.makeBlock();
                if (fluidBlock != null) {
                    final String name = "fluid." + forestryFluid.getTag();
                    fluidBlock.func_149663_c("forestry." + name);
                    fluidBlock.setRegistryName(name);
                    ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)fluidBlock);
                    final ItemBlock itemBlock = new ItemBlock(fluidBlock);
                    itemBlock.setRegistryName(name);
                    ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
                    Proxies.render.registerFluidStateMapper(fluidBlock, forestryFluid);
                    if (forestryFluid.getOtherContainers().isEmpty()) {
                        FluidRegistry.addBucketForFluid(fluid);
                    }
                }
            }
            else {
                final ResourceLocation resourceLocation = ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)fluidBlock);
                Log.warning("Pre-existing {} fluid block detected, deferring to {}:{}, this may cause issues if the server/client have different mod load orders, recommended that you disable all but one instance of {} fluid blocks via your configs.", fluid.getName(), resourceLocation.func_110624_b(), resourceLocation.func_110623_a(), fluid.getName());
            }
        }
    }
    
    public static ItemRegistryFluids getItems() {
        Preconditions.checkNotNull((Object)ModuleFluids.items);
        return ModuleFluids.items;
    }
    
    @Override
    public boolean canBeDisabled() {
        return false;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        for (final Fluids fluidType : Fluids.values()) {
            createFluid(fluidType);
        }
        ModuleFluids.items = new ItemRegistryFluids();
    }
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void doInit() {
        if (RecipeManagers.squeezerManager != null) {
            final ItemRegistryCore itemRegistryCore = ModuleCore.getItems();
            RecipeManagers.squeezerManager.addContainerRecipe(10, getItems().canEmpty.getItemStack(), itemRegistryCore.ingotTin.func_77946_l(), 0.05f);
            RecipeManagers.squeezerManager.addContainerRecipe(10, getItems().waxCapsuleEmpty.getItemStack(), itemRegistryCore.beeswax.getItemStack(), 0.1f);
            RecipeManagers.squeezerManager.addContainerRecipe(10, getItems().refractoryEmpty.getItemStack(), itemRegistryCore.refractoryWax.getItemStack(), 0.1f);
        }
        final FluidStack ethanol = Fluids.BIO_ETHANOL.getFluid(1);
        if (ethanol != null) {
            final GeneratorFuel ethanolFuel = new GeneratorFuel(ethanol, (int)(32.0f * ForestryAPI.activeMode.getFloatSetting("fuel.ethanol.generator")), 4);
            FuelManager.generatorFuel.put(ethanol.getFluid(), ethanolFuel);
        }
        final FluidStack biomass = Fluids.BIOMASS.getFluid(1);
        if (biomass != null) {
            final GeneratorFuel biomassFuel = new GeneratorFuel(biomass, (int)(8.0f * ForestryAPI.activeMode.getFloatSetting("fuel.biomass.generator")), 1);
            FuelManager.generatorFuel.put(biomass.getFluid(), biomassFuel);
        }
    }
    
    @Override
    public void registerRecipes() {
        final Fluid milk = Fluids.MILK.getFluid();
        if (milk == null) {
            return;
        }
        for (final EnumContainerType containerType : EnumContainerType.values()) {
            if (containerType != EnumContainerType.JAR) {
                if (containerType != EnumContainerType.GLASS) {
                    RecipeUtil.addRecipe("cake_" + containerType.getName(), new ItemStack(Items.field_151105_aU), "AAA", "BEB", "CCC", 'A', ModuleFluids.items.getContainer(containerType, milk), 'B', Items.field_151102_aT, 'C', Items.field_151015_O, 'E', Items.field_151110_aK);
                }
            }
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void registerTextures(final TextureStitchEvent.Pre event) {
        final TextureMap map = event.getMap();
        for (final Fluids fluids : Fluids.values()) {
            final Fluid fluid = fluids.getFluid();
            if (fluid != null) {
                map.func_174942_a(fluid.getStill());
                map.func_174942_a(fluid.getFlowing());
            }
        }
    }
}
