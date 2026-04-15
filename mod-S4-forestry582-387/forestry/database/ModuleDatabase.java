// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database;

import forestry.database.network.PacketRegistryDatabase;
import forestry.core.network.IPacketRegistry;
import forestry.core.items.ItemRegistryCore;
import java.util.Iterator;
import forestry.core.recipes.RecipeUtil;
import forestry.core.ModuleCore;
import java.util.List;
import forestry.lepidopterology.ModuleLepidopterology;
import forestry.core.items.ItemFruit;
import forestry.arboriculture.ModuleArboriculture;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.apiculture.ModuleApiculture;
import forestry.modules.ModuleHelper;
import java.util.LinkedList;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.database.blocks.BlockRegistryDatabase;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "database", name = "Database", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.database.description")
public class ModuleDatabase extends BlankForestryModule
{
    @Nullable
    private static BlockRegistryDatabase blocks;
    
    public static BlockRegistryDatabase getBlocks() {
        Preconditions.checkNotNull((Object)ModuleDatabase.blocks);
        return ModuleDatabase.blocks;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleDatabase.blocks = new BlockRegistryDatabase();
    }
    
    @Override
    public void doInit() {
        final BlockRegistryDatabase blocks = getBlocks();
        blocks.database.init();
    }
    
    @Override
    public void registerRecipes() {
        final List<Object> possibleChests = new LinkedList<Object>();
        final List<Object> possibleSpecial = new LinkedList<Object>();
        if (ModuleHelper.isEnabled("apiculture")) {
            possibleChests.add(new ItemStack((Block)ModuleApiculture.getBlocks().beeChest));
            possibleSpecial.add(new ItemStack((Item)ModuleApiculture.getItems().royalJelly));
        }
        if (ModuleHelper.isEnabled("arboriculture")) {
            possibleChests.add(new ItemStack((Block)ModuleArboriculture.getBlocks().treeChest));
            possibleSpecial.add(ItemFruit.EnumFruit.PLUM.getStack());
        }
        if (ModuleHelper.isEnabled("lepidopterology")) {
            possibleChests.add(new ItemStack((Block)ModuleLepidopterology.getBlocks().butterflyChest));
        }
        if (possibleChests.size() == 1) {
            this.addRecipe(possibleSpecial, "chestWood", possibleChests.get(0));
        }
        if (possibleSpecial.isEmpty()) {
            possibleSpecial.add("chestWood");
        }
        if (possibleChests.isEmpty()) {
            this.addRecipe(possibleSpecial, "chestWood", "chestWood");
        }
        else {
            for (int firstChest = 0; firstChest < possibleChests.size(); ++firstChest) {
                for (int secondChest = 0; secondChest < possibleChests.size(); ++secondChest) {
                    if (secondChest != firstChest) {
                        this.addRecipe(possibleSpecial, possibleChests.get(firstChest), possibleChests.get(secondChest));
                    }
                }
            }
        }
    }
    
    private void addRecipe(final List<Object> possibleSpecial, final Object firstChest, final Object secondChest) {
        for (final Object special : possibleSpecial) {
            final ItemRegistryCore coreItems = ModuleCore.getItems();
            RecipeUtil.addRecipe("database_" + this.getIngredientName(firstChest) + "_" + this.getIngredientName(secondChest) + "_" + this.getIngredientName(special), getBlocks().database, "I#I", "FYS", "WCW", '#', coreItems.portableAlyzer, 'I', "ingotBronze", 'W', "plankWood", 'C', special, 'Y', coreItems.sturdyCasing, 'F', firstChest, 'S', secondChest);
        }
    }
    
    private String getIngredientName(final Object o) {
        return (o instanceof ItemStack) ? ((ItemStack)o).func_77973_b().getRegistryName().func_110623_a() : o.toString();
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryDatabase();
    }
}
