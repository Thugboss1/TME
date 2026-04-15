// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology;

import forestry.climatology.network.PacketRegistryClimatology;
import forestry.core.network.IPacketRegistry;
import forestry.core.items.ItemRegistryCore;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.api.recipes.RecipeManagers;
import forestry.modules.ModuleHelper;
import forestry.core.recipes.RecipeUtil;
import forestry.core.items.EnumElectronTube;
import forestry.core.circuits.EnumCircuitBoardType;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.core.ModuleCore;
import net.minecraft.tileentity.TileEntity;
import forestry.core.tiles.TileUtil;
import forestry.climatology.tiles.TileHabitatFormer;
import forestry.core.climate.FakeClimateTransformer;
import forestry.api.climate.IClimateTransformer;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.climate.FakeClimateListener;
import forestry.core.capabilities.NullStorage;
import forestry.api.climate.IClimateListener;
import net.minecraftforge.common.capabilities.CapabilityManager;
import com.google.common.base.Preconditions;
import forestry.climatology.items.ItemRegistryClimatology;
import javax.annotation.Nullable;
import forestry.climatology.blocks.BlockRegistryClimatology;
import net.minecraftforge.fml.common.SidedProxy;
import forestry.climatology.proxy.ProxyClimatology;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "climatology", name = "Climatology", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.greenhouse.description")
public class ModuleClimatology extends BlankForestryModule
{
    @SidedProxy(clientSide = "forestry.climatology.proxy.ProxyClimatologyClient", serverSide = "forestry.climatology.proxy.ProxyClimatology")
    public static ProxyClimatology proxy;
    @Nullable
    private static BlockRegistryClimatology blocks;
    @Nullable
    private static ItemRegistryClimatology items;
    
    public static BlockRegistryClimatology getBlocks() {
        Preconditions.checkNotNull((Object)ModuleClimatology.blocks);
        return ModuleClimatology.blocks;
    }
    
    public static ItemRegistryClimatology getItems() {
        Preconditions.checkNotNull((Object)ModuleClimatology.items);
        return ModuleClimatology.items;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleClimatology.blocks = new BlockRegistryClimatology();
        ModuleClimatology.items = new ItemRegistryClimatology();
    }
    
    @Override
    public void preInit() {
        ModuleClimatology.proxy.preInit();
        CapabilityManager.INSTANCE.register((Class)IClimateListener.class, (Capability.IStorage)new NullStorage(), () -> FakeClimateListener.INSTANCE);
        CapabilityManager.INSTANCE.register((Class)IClimateTransformer.class, (Capability.IStorage)new NullStorage(), () -> FakeClimateTransformer.INSTANCE);
    }
    
    @Override
    public void doInit() {
        TileUtil.registerTile(TileHabitatFormer.class, "habitat_former");
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final BlockRegistryClimatology blockRegistry = getBlocks();
        RecipeUtil.addRecipe("habitat_former", new ItemStack((Block)blockRegistry.habitatformer), "GRG", "TST", "BCB", 'S', coreItems.sturdyCasing, 'G', "blockGlass", 'B', "gearBronze", 'R', "dustRedstone", 'C', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC), 'T', coreItems.tubes.get(EnumElectronTube.IRON, 1));
        if (ModuleHelper.isEnabled("factory")) {
            RecipeManagers.carpenterManager.addRecipe(100, new FluidStack(FluidRegistry.WATER, 2000), ItemStack.field_190927_a, getItems().habitatScreen.getItemStack(), "IPI", "IPI", "GDG", 'G', "gearBronze", 'P', "paneGlass", 'I', "ingotBronze", 'D', "gemDiamond");
        }
        else {
            RecipeUtil.addRecipe("habitat_screen", getItems().habitatScreen.getItemStack(), "IPI", "IPI", "GDG", 'G', "gearBronze", 'P', "paneGlass", 'I', "ingotBronze", 'D', "gemDiamond");
        }
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryClimatology();
    }
}
