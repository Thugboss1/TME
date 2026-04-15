// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraftforge.oredict.OreDictionary;
import binnie.core.util.RecipeUtil;
import net.minecraft.creativetab.CreativeTabs;
import binnie.core.machines.IMachineType;
import binnie.core.AbstractMod;
import binnie.core.machines.MachineGroup;
import binnie.core.BinnieCore;
import binnie.core.IInitializable;

public class ModuleStorage implements IInitializable
{
    @Override
    public void preInit() {
        final MachineGroup machineGroup = new MachineGroup(BinnieCore.getInstance(), "machine.storage", "storage", Compartment.values());
        BinnieCore.setPackageCompartment(machineGroup);
        machineGroup.setCreativeTab(CreativeTabs.field_78030_b);
    }
    
    @Override
    public void init() {
        final RecipeUtil recipeUtil = new RecipeUtil("binniecore");
        final String ironGear = OreDictionary.getOres("gearIron").isEmpty() ? "ingotIron" : "gearIron";
        final String goldGear = OreDictionary.getOres("gearGold").isEmpty() ? "ingotGold" : "gearGold";
        final String diamondGear = "gemDiamond";
        recipeUtil.addRecipe("compartment", Compartment.Compartment.get(1), "pcp", "cbc", "pcp", 'b', Items.field_151122_aG, 'c', "chestWood", 'p', Blocks.field_150430_aB);
        recipeUtil.addRecipe("compartment_copper", Compartment.CompartmentCopper.get(1), "pcp", "cbc", "pcp", 'b', Compartment.Compartment.get(1), 'c', "gearCopper", 'p', Blocks.field_150430_aB);
        recipeUtil.addRecipe("compartment_bronze", Compartment.CompartmentBronze.get(1), "pcp", "cbc", "pcp", 'b', Compartment.CompartmentCopper.get(1), 'c', "gearBronze", 'p', Items.field_151074_bl);
        recipeUtil.addRecipe("compartment_iron", Compartment.CompartmentIron.get(1), "pcp", "cbc", "pcp", 'b', Compartment.CompartmentCopper.get(1), 'c', ironGear, 'p', Items.field_151074_bl);
        recipeUtil.addRecipe("compartment_gold", Compartment.CompartmentGold.get(1), "pcp", "cbc", "pcp", 'b', Compartment.CompartmentIron.get(1), 'c', goldGear, 'p', "gemEmerald");
        recipeUtil.addRecipe("compartment_diamond", Compartment.CompartmentDiamond.get(1), "pcp", "cbc", "pcp", 'b', Compartment.CompartmentGold.get(1), 'c', "gemDiamond", 'p', "gemEmerald");
    }
}
