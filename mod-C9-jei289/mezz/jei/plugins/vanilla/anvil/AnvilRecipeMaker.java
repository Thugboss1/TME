// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.anvil;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import com.google.common.collect.Maps;
import net.minecraft.item.Item;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.Collection;
import mezz.jei.util.ErrorUtil;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.util.Log;
import com.google.common.base.Stopwatch;
import java.util.ArrayList;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.recipe.IVanillaRecipeFactory;
import net.minecraft.item.ItemStack;

public final class AnvilRecipeMaker
{
    private static final ItemStack ENCHANTED_BOOK;
    
    private AnvilRecipeMaker() {
    }
    
    public static List<IRecipeWrapper> getAnvilRecipes(final IVanillaRecipeFactory vanillaRecipeFactory, final IIngredientRegistry ingredientRegistry) {
        final List<IRecipeWrapper> recipes = new ArrayList<IRecipeWrapper>();
        final Stopwatch sw = Stopwatch.createStarted();
        try {
            getRepairRecipes(recipes, vanillaRecipeFactory);
        }
        catch (final RuntimeException e) {
            Log.get().error("Failed to create repair recipes.", (Throwable)e);
        }
        sw.stop();
        Log.get().debug("Registered vanilla repair recipes in {}", (Object)sw);
        sw.reset();
        sw.start();
        try {
            getBookEnchantmentRecipes(recipes, vanillaRecipeFactory, ingredientRegistry);
        }
        catch (final RuntimeException e) {
            Log.get().error("Failed to create enchantment recipes.", (Throwable)e);
        }
        sw.stop();
        Log.get().debug("Registered enchantment recipes in {}", (Object)sw);
        return recipes;
    }
    
    private static void getBookEnchantmentRecipes(final List<IRecipeWrapper> recipes, final IVanillaRecipeFactory vanillaRecipeFactory, final IIngredientRegistry ingredientRegistry) {
        final Collection<ItemStack> ingredients = ingredientRegistry.getAllIngredients(VanillaTypes.ITEM);
        final Collection<Enchantment> enchantments = ForgeRegistries.ENCHANTMENTS.getValuesCollection();
        for (final ItemStack ingredient : ingredients) {
            if (ingredient.func_77956_u()) {
                for (final Enchantment enchantment : enchantments) {
                    if (enchantment.func_92089_a(ingredient)) {
                        try {
                            getBookEnchantmentRecipes(recipes, vanillaRecipeFactory, enchantment, ingredient);
                        }
                        catch (final RuntimeException e) {
                            final String ingredientInfo = ErrorUtil.getIngredientInfo(ingredient);
                            Log.get().error("Failed to register book enchantment recipes for ingredient: {}", (Object)ingredientInfo, (Object)e);
                        }
                    }
                }
            }
        }
    }
    
    private static void getBookEnchantmentRecipes(final List<IRecipeWrapper> recipes, final IVanillaRecipeFactory vanillaRecipeFactory, final Enchantment enchantment, final ItemStack ingredient) {
        final Item item = ingredient.func_77973_b();
        final List<ItemStack> perLevelBooks = Lists.newArrayList();
        final List<ItemStack> perLevelOutputs = Lists.newArrayList();
        for (int level = 1; level <= enchantment.func_77325_b(); ++level) {
            final Map<Enchantment, Integer> enchMap = Collections.singletonMap(enchantment, level);
            final ItemStack bookEnchant = AnvilRecipeMaker.ENCHANTED_BOOK.func_77946_l();
            EnchantmentHelper.func_82782_a((Map)enchMap, bookEnchant);
            if (item.isBookEnchantable(ingredient, bookEnchant)) {
                perLevelBooks.add(bookEnchant);
                final ItemStack withEnchant = ingredient.func_77946_l();
                EnchantmentHelper.func_82782_a((Map)enchMap, withEnchant);
                perLevelOutputs.add(withEnchant);
            }
        }
        if (!perLevelBooks.isEmpty() && !perLevelOutputs.isEmpty()) {
            final IRecipeWrapper anvilRecipe = vanillaRecipeFactory.createAnvilRecipe(ingredient, perLevelBooks, perLevelOutputs);
            recipes.add(anvilRecipe);
        }
    }
    
    private static void getRepairRecipes(final List<IRecipeWrapper> recipes, final IVanillaRecipeFactory vanillaRecipeFactory) {
        final Map<ItemStack, List<ItemStack>> items = Maps.newHashMap();
        final ItemStack repairWood = new ItemStack(Blocks.field_150344_f, 1, 32767);
        items.put(repairWood, Lists.newArrayList((Object[])new ItemStack[] { new ItemStack(Items.field_151041_m), new ItemStack(Items.field_151039_o), new ItemStack(Items.field_151053_p), new ItemStack(Items.field_151038_n), new ItemStack(Items.field_151017_I), new ItemStack(Items.field_185159_cQ) }));
        final ItemStack repairStone = new ItemStack(Blocks.field_150347_e);
        items.put(repairStone, Lists.newArrayList((Object[])new ItemStack[] { new ItemStack(Items.field_151052_q), new ItemStack(Items.field_151050_s), new ItemStack(Items.field_151049_t), new ItemStack(Items.field_151051_r), new ItemStack(Items.field_151018_J) }));
        final ItemStack repairLeather = new ItemStack(Items.field_151116_aA);
        items.put(repairLeather, Lists.newArrayList((Object[])new ItemStack[] { new ItemStack((Item)Items.field_151024_Q), new ItemStack((Item)Items.field_151027_R), new ItemStack((Item)Items.field_151026_S), new ItemStack((Item)Items.field_151021_T), new ItemStack(Items.field_185160_cR) }));
        final ItemStack repairIron = new ItemStack(Items.field_151042_j);
        items.put(repairIron, Lists.newArrayList((Object[])new ItemStack[] { new ItemStack(Items.field_151040_l), new ItemStack(Items.field_151035_b), new ItemStack(Items.field_151036_c), new ItemStack(Items.field_151037_a), new ItemStack(Items.field_151019_K), new ItemStack((Item)Items.field_151028_Y), new ItemStack((Item)Items.field_151030_Z), new ItemStack((Item)Items.field_151165_aa), new ItemStack((Item)Items.field_151167_ab), new ItemStack((Item)Items.field_151020_U), new ItemStack((Item)Items.field_151023_V), new ItemStack((Item)Items.field_151022_W), new ItemStack((Item)Items.field_151029_X) }));
        final ItemStack repairGold = new ItemStack(Items.field_151043_k);
        items.put(repairGold, Lists.newArrayList((Object[])new ItemStack[] { new ItemStack(Items.field_151010_B), new ItemStack(Items.field_151005_D), new ItemStack(Items.field_151006_E), new ItemStack(Items.field_151011_C), new ItemStack(Items.field_151013_M), new ItemStack((Item)Items.field_151169_ag), new ItemStack((Item)Items.field_151171_ah), new ItemStack((Item)Items.field_151149_ai), new ItemStack((Item)Items.field_151151_aj) }));
        final ItemStack repairDiamond = new ItemStack(Items.field_151045_i);
        items.put(repairDiamond, Lists.newArrayList((Object[])new ItemStack[] { new ItemStack(Items.field_151048_u), new ItemStack(Items.field_151046_w), new ItemStack(Items.field_151056_x), new ItemStack(Items.field_151047_v), new ItemStack(Items.field_151012_L), new ItemStack((Item)Items.field_151161_ac), new ItemStack((Item)Items.field_151163_ad), new ItemStack((Item)Items.field_151173_ae), new ItemStack((Item)Items.field_151175_af) }));
        for (final Map.Entry<ItemStack, List<ItemStack>> entry : items.entrySet()) {
            final ItemStack repairMaterial = entry.getKey();
            for (final ItemStack ingredient : entry.getValue()) {
                final ItemStack damaged1 = ingredient.func_77946_l();
                damaged1.func_77964_b(damaged1.func_77958_k());
                final ItemStack damaged2 = ingredient.func_77946_l();
                damaged2.func_77964_b(damaged2.func_77958_k() * 3 / 4);
                final ItemStack damaged3 = ingredient.func_77946_l();
                damaged3.func_77964_b(damaged3.func_77958_k() * 2 / 4);
                final IRecipeWrapper repairWithMaterial = vanillaRecipeFactory.createAnvilRecipe(damaged1, Collections.singletonList(repairMaterial), Collections.singletonList(damaged2));
                final IRecipeWrapper repairWithSame = vanillaRecipeFactory.createAnvilRecipe(damaged2, Collections.singletonList(damaged2), Collections.singletonList(damaged3));
                recipes.add(repairWithMaterial);
                recipes.add(repairWithSame);
            }
        }
    }
    
    public static int findLevelsCost(final ItemStack leftStack, final ItemStack rightStack) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return -1;
        }
        final InventoryPlayer fakeInventory = new InventoryPlayer(player);
        try {
            final ContainerRepair repair = new ContainerRepair(fakeInventory, player.field_70170_p, player);
            repair.field_75151_b.get(0).func_75215_d(leftStack);
            repair.field_75151_b.get(1).func_75215_d(rightStack);
            return repair.field_82854_e;
        }
        catch (final RuntimeException e) {
            final String left = ErrorUtil.getItemStackInfo(leftStack);
            final String right = ErrorUtil.getItemStackInfo(rightStack);
            Log.get().error("Could not get anvil level cost for: ({} and {}).", (Object)left, (Object)right, (Object)e);
            return -1;
        }
    }
    
    static {
        ENCHANTED_BOOK = new ItemStack(Items.field_151134_bR);
    }
}
