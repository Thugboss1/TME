// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book;

import forestry.modules.ModuleManager;
import forestry.lepidopterology.items.ItemRegistryLepidopterology;
import forestry.lepidopterology.ModuleLepidopterology;
import forestry.modules.ModuleHelper;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.book.items.ItemRegistryBook;
import net.minecraftforge.fml.common.SidedProxy;
import forestry.book.proxy.ProxyBook;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "book", name = "Book", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.book.description")
public class ModuleBook extends BlankForestryModule
{
    @SidedProxy(clientSide = "forestry.book.proxy.ProxyBookClient", serverSide = "forestry.book.proxy.ProxyBook")
    public static ProxyBook proxy;
    @Nullable
    private static ItemRegistryBook items;
    
    public static ItemRegistryBook getItems() {
        Preconditions.checkNotNull((Object)ModuleBook.items);
        return ModuleBook.items;
    }
    
    @Override
    public void setupAPI() {
        ModuleBook.proxy.setupAPI();
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleBook.items = new ItemRegistryBook();
    }
    
    @Override
    public void preInit() {
        ModuleBook.proxy.preInit();
        MinecraftForge.EVENT_BUS.register((Object)new EventHandlerBook());
    }
    
    @Override
    public void registerRecipes() {
        RecipeUtil.addShapelessRecipe("book_honey", new ItemStack((Item)getItems().book), Items.field_151122_aG, "dropHoney");
        RecipeUtil.addShapelessRecipe("book_tree", new ItemStack((Item)getItems().book), Items.field_151122_aG, "treeSapling");
        if (ModuleHelper.isEnabled("lepidopterology")) {
            final ItemRegistryLepidopterology itemsLepi = ModuleLepidopterology.getItems();
            RecipeUtil.addShapelessRecipe("book_butterfly", new ItemStack((Item)getItems().book), Items.field_151122_aG, itemsLepi.butterflyGE);
        }
    }
    
    @Override
    public void postInit() {
        ModuleManager.getInternalHandler().runBookInit();
    }
}
