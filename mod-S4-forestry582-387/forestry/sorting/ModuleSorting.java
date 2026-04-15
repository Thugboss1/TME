// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import net.minecraft.tileentity.TileEntity;
import forestry.core.tiles.TileUtil;
import forestry.sorting.tiles.TileGeneticFilter;
import forestry.lepidopterology.ModuleLepidopterology;
import forestry.core.recipes.RecipeUtil;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.modules.ModuleHelper;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.capabilities.NullStorage;
import forestry.api.genetics.IFilterLogic;
import net.minecraftforge.common.capabilities.CapabilityManager;
import forestry.api.genetics.AlleleManager;
import forestry.sorting.network.PacketRegistrySorting;
import forestry.core.network.IPacketRegistry;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.sorting.blocks.BlockRegistrySorting;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "sorting", name = "Sorting", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.sorting.description")
public class ModuleSorting extends BlankForestryModule
{
    @Nullable
    private static BlockRegistrySorting blocks;
    
    public static BlockRegistrySorting getBlocks() {
        Preconditions.checkNotNull((Object)ModuleSorting.blocks);
        return ModuleSorting.blocks;
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistrySorting();
    }
    
    @Override
    public void setupAPI() {
        AlleleManager.filterRegistry = new FilterRegistry();
        CapabilityManager.INSTANCE.register((Class)IFilterLogic.class, (Capability.IStorage)new NullStorage(), () -> FakeFilterLogic.INSTANCE);
    }
    
    @Override
    public void disabledSetupAPI() {
        AlleleManager.filterRegistry = new DummyFilterRegistry();
        CapabilityManager.INSTANCE.register((Class)IFilterLogic.class, (Capability.IStorage)new NullStorage(), () -> FakeFilterLogic.INSTANCE);
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleSorting.blocks = new BlockRegistrySorting();
    }
    
    @Override
    public void preInit() {
        DefaultFilterRuleType.init();
    }
    
    @Override
    public void registerRecipes() {
        if (ModuleHelper.isEnabled("apiculture")) {
            RecipeUtil.addRecipe("genetic_filter_api", new ItemStack((Block)getBlocks().filter, 2), "WDW", "PGP", "BDB", 'D', "gemDiamond", 'W', "plankWood", 'G', "blockGlass", 'B', "gearBronze", 'P', ModuleApiculture.getItems().propolis);
        }
        if (ModuleHelper.isEnabled("arboriculture")) {
            RecipeUtil.addRecipe("genetic_filter_arb", new ItemStack((Block)getBlocks().filter, 2), "WDW", "FGF", "BDB", 'D', "gemDiamond", 'W', "plankWood", 'G', "blockGlass", 'B', "gearBronze", 'F', "fruitForestry");
        }
        if (ModuleHelper.isEnabled("lepidopterology")) {
            RecipeUtil.addRecipe("genetic_filter_lep", new ItemStack((Block)getBlocks().filter, 2), "WDW", "FGF", "BDB", 'D', "gemDiamond", 'W', "plankWood", 'G', "blockGlass", 'B', "gearBronze", 'F', ModuleLepidopterology.getItems().caterpillarGE);
        }
    }
    
    @Override
    public void doInit() {
        TileUtil.registerTile(TileGeneticFilter.class, "genetic_filter");
        ((FilterRegistry)AlleleManager.filterRegistry).init();
    }
}
