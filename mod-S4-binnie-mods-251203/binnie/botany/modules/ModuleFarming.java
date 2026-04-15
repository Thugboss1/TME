// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.modules;

import binnie.core.Mods;
import binnie.botany.items.EnumTubeInsulate;
import binnie.core.util.RecipeUtil;
import binnie.botany.items.EnumTubeMaterial;
import binnie.botany.api.gardening.EnumAcidity;
import binnie.botany.farming.CircuitGarden;
import binnie.botany.api.gardening.EnumMoisture;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import binnie.botany.Botany;
import binnie.botany.items.ItemInsulatedTube;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "botany.farming", containerID = "botany", name = "Farming", unlocalizedDescription = "botany.module.farming")
public class ModuleFarming extends BlankModule
{
    public ItemInsulatedTube insulatedTube;
    
    public ModuleFarming() {
        super("botany", "botany.flowers");
    }
    
    public void registerItemsAndBlocks() {
        this.insulatedTube = new ItemInsulatedTube();
        Botany.proxy.registerItem(this.insulatedTube);
    }
    
    public void doInit() {
        final ItemStack yellow = new ItemStack((Block)Blocks.field_150327_N, 1);
        final ItemStack red = new ItemStack((Block)Blocks.field_150328_O, 1);
        final ItemStack blue = new ItemStack((Block)Blocks.field_150328_O, 1, 7);
        for (final boolean manual : new boolean[] { true, false }) {
            for (final boolean fertilised : new boolean[] { true, false }) {
                for (final EnumMoisture moist : EnumMoisture.values()) {
                    ItemStack icon;
                    if (moist == EnumMoisture.DRY) {
                        icon = yellow;
                    }
                    else if (moist == EnumMoisture.NORMAL) {
                        icon = red;
                    }
                    else {
                        icon = blue;
                    }
                    int insulate = 2 - moist.ordinal();
                    if (fertilised) {
                        insulate += 3;
                    }
                    new CircuitGarden(moist, null, manual, fertilised, new ItemStack((Item)this.insulatedTube, 1, 128 * insulate), icon);
                    new CircuitGarden(moist, EnumAcidity.ACID, manual, fertilised, new ItemStack((Item)this.insulatedTube, 1, 1 + 128 * insulate), icon);
                    new CircuitGarden(moist, EnumAcidity.NEUTRAL, manual, fertilised, new ItemStack((Item)this.insulatedTube, 1, 2 + 128 * insulate), icon);
                    new CircuitGarden(moist, EnumAcidity.ALKALINE, manual, fertilised, new ItemStack((Item)this.insulatedTube, 1, 3 + 128 * insulate), icon);
                }
            }
        }
        for (final EnumTubeMaterial mat : EnumTubeMaterial.VALUES) {
            final RecipeUtil recipeUtil = new RecipeUtil("botany");
            for (final EnumTubeInsulate insulate2 : EnumTubeInsulate.VALUES) {
                final ItemStack tubes = new ItemStack((Item)this.insulatedTube, 2, mat.ordinal() + 128 * insulate2.ordinal());
                final ItemStack insulateStack = ItemInsulatedTube.getInsulateStack(tubes);
                final ItemStack forestryTube = new ItemStack(Mods.Forestry.item("thermionic_tubes"), 1, mat.ordinal());
                final String recipeName = "thermionic_tubes_" + insulate2.getUid() + '_' + mat.getUid();
                recipeUtil.addShapelessRecipe(recipeName, tubes, forestryTube, forestryTube, insulateStack);
            }
        }
    }
}
