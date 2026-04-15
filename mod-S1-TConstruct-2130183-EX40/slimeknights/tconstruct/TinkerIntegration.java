// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct;

import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import com.google.common.eventbus.Subscribe;
import java.util.Iterator;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.MaterialIntegration;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.shared.TinkerFluids;
import slimeknights.tconstruct.tools.TinkerMaterials;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import slimeknights.mantle.pulsar.pulse.Pulse;
import slimeknights.tconstruct.common.TinkerPulse;

@Pulse(id = "TinkerIntegration", forced = true)
public class TinkerIntegration extends TinkerPulse
{
    public static final String PulseId = "TinkerIntegration";
    static final Logger log;
    
    @Subscribe
    public void preInit(final FMLPreInitializationEvent event) {
        integrate(TinkerMaterials.wood, "plankWood");
        integrate(TinkerMaterials.stone);
        integrate(TinkerMaterials.flint);
        integrate(TinkerMaterials.cactus);
        integrate(TinkerMaterials.bone);
        integrate(TinkerMaterials.obsidian, TinkerFluids.obsidian);
        integrate(TinkerMaterials.prismarine);
        integrate(TinkerMaterials.endstone);
        integrate(TinkerMaterials.paper);
        integrate(TinkerMaterials.sponge);
        integrate(TinkerMaterials.firewood);
        integrate(TinkerMaterials.iron, TinkerFluids.iron, "Iron").toolforge();
        integrate(TinkerMaterials.pigiron, TinkerFluids.pigIron, "Pigiron").toolforge();
        integrate(TinkerMaterials.knightslime, TinkerFluids.knightslime, "Knightslime").toolforge();
        integrate(TinkerMaterials.slime, "slimecrystalGreen");
        integrate(TinkerMaterials.blueslime, "slimecrystalBlue");
        integrate(TinkerMaterials.magmaslime, "slimecrystalMagma");
        TinkerRegistry.integrate(new MaterialIntegration(null, TinkerFluids.alubrass, "Alubrass", new String[] { "ingotCopper", "ingotAluminum" })).toolforge();
        integrate(TinkerMaterials.netherrack);
        integrate(TinkerMaterials.cobalt, TinkerFluids.cobalt, "Cobalt").toolforge();
        integrate(TinkerMaterials.ardite, TinkerFluids.ardite, "Ardite").toolforge();
        integrate(TinkerMaterials.manyullyn, TinkerFluids.manyullyn, "Manyullyn").toolforge();
        integrate(TinkerMaterials.copper, TinkerFluids.copper, "Copper").toolforge();
        integrate(TinkerMaterials.bronze, TinkerFluids.bronze, "Bronze").toolforge();
        integrate(TinkerMaterials.lead, TinkerFluids.lead, "Lead").toolforge();
        integrate(TinkerMaterials.silver, TinkerFluids.silver, "Silver").toolforge();
        integrate(TinkerMaterials.electrum, TinkerFluids.electrum, "Electrum").toolforge();
        integrate(TinkerMaterials.steel, TinkerFluids.steel, "Steel").toolforge();
        integrate(TinkerFluids.gold, "Gold").toolforge();
        integrate(TinkerFluids.brass, "Brass").toolforge();
        integrate(TinkerFluids.tin, "Tin").toolforge();
        integrate(TinkerFluids.nickel, "Nickel").toolforge();
        integrate(TinkerFluids.zinc, "Zinc").toolforge();
        integrate(TinkerFluids.aluminum, "Aluminum").toolforge();
        integrate(TinkerMaterials.string);
        integrate(TinkerMaterials.slimevine_blue);
        integrate(TinkerMaterials.slimevine_purple);
        integrate(TinkerMaterials.vine);
        integrate(TinkerMaterials.blaze);
        integrate(TinkerMaterials.reed);
        integrate(TinkerMaterials.ice);
        integrate(TinkerMaterials.endrod);
        integrate(TinkerMaterials.feather);
        integrate(TinkerMaterials.slimeleaf_blue);
        integrate(TinkerMaterials.slimeleaf_orange);
        integrate(TinkerMaterials.slimeleaf_purple);
        integrate(TinkerMaterials.leaf);
        for (final MaterialIntegration integration : TinkerRegistry.getMaterialIntegrations()) {
            integration.preInit();
        }
    }
    
    @SubscribeEvent
    public void registerBlocks(final RegistryEvent.Register<Block> event) {
        final IForgeRegistry<Block> registry = (IForgeRegistry<Block>)event.getRegistry();
        for (final MaterialIntegration integration : TinkerRegistry.getMaterialIntegrations()) {
            integration.registerFluidBlock(registry);
        }
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        final IForgeRegistry<IRecipe> registry = (IForgeRegistry<IRecipe>)event.getRegistry();
        IMCIntegration.integrateSmeltery();
        if (isToolsLoaded()) {
            for (final MaterialIntegration integration : TinkerRegistry.getMaterialIntegrations()) {
                integration.registerToolForgeRecipe(registry);
            }
        }
    }
    
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent event) {
        for (final MaterialIntegration integration : TinkerRegistry.getMaterialIntegrations()) {
            integration.registerFluidModel();
        }
    }
    
    public static boolean isIntegrated(final Fluid fluid) {
        final String name = FluidRegistry.getFluidName(fluid);
        if (name != null) {
            for (final MaterialIntegration integration : TinkerRegistry.getMaterialIntegrations()) {
                if (integration.isIntegrated() && integration.fluid != null && name.equals(integration.fluid.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Subscribe
    public static void handleIMC(final FMLInterModComms.IMCEvent event) {
        IMCIntegration.handleIMC(event);
    }
    
    @Subscribe
    public void postInit(final FMLPostInitializationEvent event) {
        for (final MaterialIntegration integration : TinkerRegistry.getMaterialIntegrations()) {
            integration.integrate();
        }
        TinkerSmeltery.registerAlloys();
        TinkerSmeltery.registerRecipeOredictMelting();
        TinkerRegistry.removeHiddenMaterials();
    }
    
    private static MaterialIntegration integrate(final Material material) {
        return add(new MaterialIntegration(material));
    }
    
    private static MaterialIntegration integrate(final Material material, final Fluid fluid) {
        return add(new MaterialIntegration(material, fluid));
    }
    
    private static MaterialIntegration integrate(final Material material, final String oreRequirement) {
        final MaterialIntegration materialIntegration = new MaterialIntegration(oreRequirement, material, null, null);
        materialIntegration.setRepresentativeItem(oreRequirement);
        return add(materialIntegration);
    }
    
    private static MaterialIntegration integrate(final Material material, final Fluid fluid, final String oreSuffix) {
        return add(new MaterialIntegration(material, fluid, oreSuffix));
    }
    
    private static MaterialIntegration integrate(final Fluid fluid, final String oreSuffix) {
        return add(new MaterialIntegration(null, fluid, oreSuffix));
    }
    
    private static MaterialIntegration add(final MaterialIntegration integration) {
        return TinkerRegistry.integrate(integration);
    }
    
    static {
        log = Util.getLogger("TinkerIntegration");
    }
}
