// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.lumbermill.recipes;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import com.google.common.collect.ArrayListMultimap;
import binnie.core.api.IBinnieRecipe;
import java.util.Collection;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import javax.annotation.Nullable;
import java.util.Iterator;
import binnie.core.util.OreDictionaryUtil;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.InventoryCrafting;
import binnie.extratrees.api.recipes.ILumbermillRecipe;
import net.minecraft.item.Item;
import com.google.common.collect.Multimap;
import binnie.extratrees.api.recipes.ILumbermillManager;

public class LumbermillRecipeManager implements ILumbermillManager
{
    private static final Multimap<Item, ILumbermillRecipe> recipes;
    private static final InventoryCrafting FAKE_CRAFT_INV;
    
    public static ItemStack getPlankProduct(final ItemStack logStack, final World world) {
        final Item logItem = logStack.func_77973_b();
        for (final ILumbermillRecipe recipe : LumbermillRecipeManager.recipes.get((Object)logItem)) {
            if (recipe.getInput().func_77969_a(logStack)) {
                return recipe.getOutput().func_77946_l();
            }
        }
        if (OreDictionaryUtil.hasOreName(logStack, "logWood")) {
            return getRecipeWithPlanksOutput(logStack.func_77946_l(), world);
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack getRecipeWithPlanksOutput(final ItemStack logStack, @Nullable final World world) {
        LumbermillRecipeManager.FAKE_CRAFT_INV.func_174888_l();
        LumbermillRecipeManager.FAKE_CRAFT_INV.func_70299_a(0, logStack);
        for (final IRecipe recipe : ForgeRegistries.RECIPES.getValuesCollection()) {
            try {
                if (!recipe.func_77569_a(LumbermillRecipeManager.FAKE_CRAFT_INV, world)) {
                    continue;
                }
                final ItemStack recipeOutput = recipe.func_77572_b(LumbermillRecipeManager.FAKE_CRAFT_INV);
                if (!recipeOutput.func_190926_b() && OreDictionaryUtil.hasOreName(recipeOutput, "plankWood")) {
                    return recipeOutput;
                }
                continue;
            }
            catch (final RuntimeException | LinkageError runtimeException | LinkageError) {}
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void addRecipe(final ItemStack input, final ItemStack output) {
        final Item logItem = input.func_77973_b();
        LumbermillRecipeManager.recipes.put((Object)logItem, (Object)new LumbermillRecipe(input, output));
    }
    
    @Override
    public boolean addRecipe(final ILumbermillRecipe recipe) {
        final Item item = recipe.getInput().func_77973_b();
        return LumbermillRecipeManager.recipes.put((Object)item, (Object)recipe);
    }
    
    @Override
    public boolean removeRecipe(final ILumbermillRecipe recipe) {
        final Item item = recipe.getInput().func_77973_b();
        return LumbermillRecipeManager.recipes.get((Object)item).remove(recipe);
    }
    
    @Override
    public Collection<ILumbermillRecipe> recipes() {
        return LumbermillRecipeManager.recipes.values();
    }
    
    static {
        recipes = (Multimap)ArrayListMultimap.create();
        FAKE_CRAFT_INV = new FakeInventoryCrafting();
    }
    
    private static class FakeCraftingHandler extends Container
    {
        public void func_75130_a(final IInventory inventoryIn) {
        }
        
        public boolean func_75145_c(final EntityPlayer playerIn) {
            return false;
        }
    }
    
    private static class FakeInventoryCrafting extends InventoryCrafting
    {
        public FakeInventoryCrafting() {
            super((Container)new FakeCraftingHandler(), 3, 3);
        }
    }
}
