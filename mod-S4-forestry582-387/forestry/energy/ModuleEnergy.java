// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy;

import net.minecraft.init.Items;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.api.core.ForestryAPI;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.energy.blocks.BlockRegistryEnergy;
import net.minecraftforge.fml.common.SidedProxy;
import forestry.energy.proxy.ProxyEnergy;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "energy", name = "Energy", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.energy.description")
public class ModuleEnergy extends BlankForestryModule
{
    @SidedProxy(clientSide = "forestry.energy.proxy.ProxyEnergyClient", serverSide = "forestry.energy.proxy.ProxyEnergy")
    public static ProxyEnergy proxy;
    @Nullable
    public static BlockRegistryEnergy blocks;
    
    public static BlockRegistryEnergy getBlocks() {
        Preconditions.checkNotNull((Object)ModuleEnergy.blocks);
        return ModuleEnergy.blocks;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleEnergy.blocks = new BlockRegistryEnergy();
    }
    
    @Override
    public void doInit() {
        final BlockRegistryEnergy blocks = getBlocks();
        blocks.peatEngine.init();
        blocks.biogasEngine.init();
        if (ForestryAPI.activeMode.getBooleanSetting("energy.engine.clockwork")) {
            blocks.clockworkEngine.init();
        }
    }
    
    @Override
    public void registerRecipes() {
        final BlockRegistryEnergy blocks = getBlocks();
        RecipeUtil.addRecipe("peat_engine", new ItemStack((Block)blocks.peatEngine), "###", " X ", "YVY", '#', "ingotCopper", 'X', "blockGlass", 'Y', "gearCopper", 'V', Blocks.field_150331_J);
        RecipeUtil.addRecipe("biogas_engine", new ItemStack((Block)blocks.biogasEngine), "###", " X ", "YVY", '#', "ingotBronze", 'X', "blockGlass", 'Y', "gearBronze", 'V', Blocks.field_150331_J);
        if (ForestryAPI.activeMode.getBooleanSetting("energy.engine.clockwork")) {
            RecipeUtil.addRecipe("clockwork_engine", new ItemStack((Block)blocks.clockworkEngine), "###", " X ", "ZVY", '#', "plankWood", 'X', "blockGlass", 'Y', Items.field_151113_aN, 'Z', "gearCopper", 'V', Blocks.field_150331_J);
        }
    }
}
