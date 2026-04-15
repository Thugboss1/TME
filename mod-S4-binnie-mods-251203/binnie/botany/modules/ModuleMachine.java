// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.modules;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import binnie.core.Mods;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import binnie.core.util.RecipeUtil;
import forestry.api.core.Tabs;
import binnie.core.machines.IMachineType;
import binnie.core.AbstractMod;
import binnie.core.machines.MachineGroup;
import binnie.botany.machines.BotanyMachine;
import binnie.botany.Botany;
import net.minecraft.block.Block;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "botany.machines", containerID = "botany", name = "Machines", unlocalizedDescription = "botany.module.machines")
public class ModuleMachine extends BlankModule
{
    public static Block blockMachine;
    
    public ModuleMachine() {
        super("botany", "botany.core");
    }
    
    public void registerItemsAndBlocks() {
        final MachineGroup machineGroup = new MachineGroup(Botany.instance, "machine", "machine", BotanyMachine.values());
        machineGroup.setCreativeTab(Tabs.tabArboriculture);
        ModuleMachine.blockMachine = machineGroup.getBlock();
    }
    
    public void doInit() {
        final RecipeUtil recipeUtil = new RecipeUtil("botany");
        final Item provenGear = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("extratrees", "proven_gear"));
        ItemStack tileworkerBase;
        if (provenGear != null) {
            tileworkerBase = new ItemStack(provenGear);
        }
        else {
            tileworkerBase = Mods.Forestry.stack("oak_stick");
        }
        recipeUtil.addRecipe("tileworker", BotanyMachine.Tileworker.get(1), "wGw", "GsG", "ggg", 'G', Blocks.field_150359_w, 'g', tileworkerBase, 'w', Items.field_151119_aD, 's', Mods.Forestry.stack("impregnated_casing"));
    }
}
