// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.api.recipe.IVanillaRecipeFactory;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.ContainerBrewingStand;
import net.minecraft.inventory.ContainerFurnace;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.transfer.PlayerRecipeTransferHandler;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.item.crafting.ShapelessRecipes;
import mezz.jei.plugins.vanilla.crafting.ShapelessRecipeWrapper;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import mezz.jei.plugins.vanilla.crafting.ShapedRecipesWrapper;
import net.minecraft.item.crafting.ShapedRecipes;
import mezz.jei.plugins.vanilla.crafting.ShapedOreRecipeWrapper;
import net.minecraftforge.oredict.ShapedOreRecipe;
import mezz.jei.plugins.vanilla.anvil.AnvilRecipeMaker;
import mezz.jei.plugins.vanilla.crafting.TippedArrowRecipeMaker;
import mezz.jei.plugins.vanilla.brewing.BrewingRecipeMaker;
import mezz.jei.plugins.vanilla.furnace.FuelRecipeMaker;
import mezz.jei.plugins.vanilla.furnace.SmeltingRecipeMaker;
import mezz.jei.plugins.vanilla.crafting.CraftingRecipeChecker;
import mezz.jei.api.IModRegistry;
import mezz.jei.gui.GuiHelper;
import mezz.jei.runtime.JeiHelpers;
import mezz.jei.plugins.vanilla.anvil.AnvilRecipeCategory;
import mezz.jei.plugins.vanilla.brewing.BrewingRecipeCategory;
import mezz.jei.plugins.vanilla.furnace.FurnaceSmeltingCategory;
import mezz.jei.plugins.vanilla.furnace.FurnaceFuelCategory;
import mezz.jei.api.IGuiHelper;
import mezz.jei.plugins.vanilla.crafting.CraftingRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import java.util.List;
import mezz.jei.startup.StackHelper;
import net.minecraft.enchantment.EnchantmentData;
import mezz.jei.plugins.vanilla.ingredients.enchant.EnchantDataRenderer;
import mezz.jei.plugins.vanilla.ingredients.enchant.EnchantDataHelper;
import net.minecraftforge.common.MinecraftForge;
import mezz.jei.plugins.vanilla.ingredients.enchant.EnchantedBookCache;
import mezz.jei.plugins.vanilla.ingredients.enchant.EnchantDataListFactory;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.plugins.vanilla.ingredients.fluid.FluidStackRenderer;
import mezz.jei.plugins.vanilla.ingredients.fluid.FluidStackHelper;
import mezz.jei.plugins.vanilla.ingredients.fluid.FluidStackListFactory;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.plugins.vanilla.ingredients.item.ItemStackRenderer;
import mezz.jei.plugins.vanilla.ingredients.item.ItemStackHelper;
import mezz.jei.plugins.vanilla.ingredients.item.ItemStackListFactory;
import mezz.jei.Internal;
import com.google.common.base.Preconditions;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.EnumDyeColor;
import java.util.Comparator;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemEnchantedBook;
import java.util.ArrayList;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemBanner;
import net.minecraft.item.Item;
import mezz.jei.plugins.vanilla.brewing.PotionSubtypeInterpreter;
import net.minecraft.init.Items;
import javax.annotation.Nullable;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class VanillaPlugin implements IModPlugin
{
    @Nullable
    private ISubtypeRegistry subtypeRegistry;
    
    @Override
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        (this.subtypeRegistry = subtypeRegistry).registerSubtypeInterpreter(Items.field_185167_i, PotionSubtypeInterpreter.INSTANCE);
        subtypeRegistry.registerSubtypeInterpreter((Item)Items.field_151068_bn, PotionSubtypeInterpreter.INSTANCE);
        subtypeRegistry.registerSubtypeInterpreter((Item)Items.field_185155_bH, PotionSubtypeInterpreter.INSTANCE);
        subtypeRegistry.registerSubtypeInterpreter((Item)Items.field_185156_bI, PotionSubtypeInterpreter.INSTANCE);
        subtypeRegistry.registerSubtypeInterpreter(Items.field_179564_cE, itemStack -> {
            final EnumDyeColor baseColor = ItemBanner.func_179225_h(itemStack);
            return baseColor.toString();
        });
        subtypeRegistry.registerSubtypeInterpreter(Items.field_151063_bx, itemStack -> {
            final ResourceLocation resourceLocation = ItemMonsterPlacer.func_190908_h(itemStack);
            return (resourceLocation == null) ? "" : resourceLocation.toString();
        });
        subtypeRegistry.registerSubtypeInterpreter(Items.field_151134_bR, itemStack -> {
            final ArrayList<String> enchantmentNames = new ArrayList<String>();
            final NBTTagList enchantments = ItemEnchantedBook.func_92110_g(itemStack);
            enchantments.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final NBTBase nbt = iterator.next();
                if (nbt instanceof NBTTagCompound) {
                    final NBTTagCompound nbttagcompound = (NBTTagCompound)nbt;
                    final int j = nbttagcompound.func_74765_d("id");
                    final Enchantment enchantment = Enchantment.func_185262_c(j);
                    if (enchantment != null) {
                        final String enchantmentUid = enchantment.func_77320_a() + ".lvl" + nbttagcompound.func_74765_d("lvl");
                        enchantmentNames.add(enchantmentUid);
                    }
                    else {
                        continue;
                    }
                }
            }
            enchantmentNames.sort(null);
            return enchantmentNames.toString();
        });
    }
    
    @Override
    public void registerIngredients(final IModIngredientRegistration ingredientRegistration) {
        Preconditions.checkState(this.subtypeRegistry != null);
        final StackHelper stackHelper = Internal.getStackHelper();
        final ItemStackListFactory itemStackListFactory = new ItemStackListFactory(this.subtypeRegistry);
        final List<ItemStack> itemStacks = itemStackListFactory.create(stackHelper);
        final ItemStackHelper itemStackHelper = new ItemStackHelper(stackHelper);
        final ItemStackRenderer itemStackRenderer = new ItemStackRenderer();
        ingredientRegistration.register(VanillaTypes.ITEM, itemStacks, itemStackHelper, itemStackRenderer);
        final List<FluidStack> fluidStacks = FluidStackListFactory.create();
        final FluidStackHelper fluidStackHelper = new FluidStackHelper();
        final FluidStackRenderer fluidStackRenderer = new FluidStackRenderer();
        ingredientRegistration.register(VanillaTypes.FLUID, fluidStacks, fluidStackHelper, fluidStackRenderer);
        final List<EnchantmentData> enchantments = EnchantDataListFactory.create();
        final EnchantedBookCache enchantedBookCache = new EnchantedBookCache();
        MinecraftForge.EVENT_BUS.register((Object)enchantedBookCache);
        final EnchantDataHelper enchantmentHelper = new EnchantDataHelper(enchantedBookCache, itemStackHelper);
        final EnchantDataRenderer enchantmentRenderer = new EnchantDataRenderer(itemStackRenderer, enchantedBookCache);
        ingredientRegistration.register(VanillaTypes.ENCHANT, enchantments, enchantmentHelper, enchantmentRenderer);
    }
    
    @Override
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        final JeiHelpers jeiHelpers = Internal.getHelpers();
        final GuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new CraftingRecipeCategory(guiHelper), new FurnaceFuelCategory(guiHelper), new FurnaceSmeltingCategory(guiHelper), new BrewingRecipeCategory(guiHelper), new AnvilRecipeCategory(guiHelper));
    }
    
    @Override
    public void register(final IModRegistry registry) {
        final IIngredientRegistry ingredientRegistry = registry.getIngredientRegistry();
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IVanillaRecipeFactory vanillaRecipeFactory = jeiHelpers.getVanillaRecipeFactory();
        registry.addRecipes(CraftingRecipeChecker.getValidRecipes(jeiHelpers), "minecraft.crafting");
        registry.addRecipes(SmeltingRecipeMaker.getFurnaceRecipes(jeiHelpers), "minecraft.smelting");
        registry.addRecipes(FuelRecipeMaker.getFuelRecipes(ingredientRegistry, jeiHelpers), "minecraft.fuel");
        registry.addRecipes(BrewingRecipeMaker.getBrewingRecipes(ingredientRegistry), "minecraft.brewing");
        registry.addRecipes(TippedArrowRecipeMaker.getTippedArrowRecipes(), "minecraft.crafting");
        registry.addRecipes(AnvilRecipeMaker.getAnvilRecipes(vanillaRecipeFactory, ingredientRegistry), "minecraft.anvil");
        registry.handleRecipes(ShapedOreRecipe.class, recipe -> new ShapedOreRecipeWrapper(jeiHelpers, recipe), "minecraft.crafting");
        registry.handleRecipes(ShapedRecipes.class, recipe -> new ShapedRecipesWrapper(jeiHelpers, recipe), "minecraft.crafting");
        registry.handleRecipes(ShapelessOreRecipe.class, recipe -> new ShapelessRecipeWrapper<Object>(jeiHelpers, recipe), "minecraft.crafting");
        registry.handleRecipes(ShapelessRecipes.class, recipe -> new ShapelessRecipeWrapper<Object>(jeiHelpers, recipe), "minecraft.crafting");
        registry.addRecipeClickArea((Class<? extends GuiContainer>)GuiCrafting.class, 88, 32, 28, 23, "minecraft.crafting");
        registry.addRecipeClickArea((Class<? extends GuiContainer>)GuiInventory.class, 137, 29, 10, 13, "minecraft.crafting");
        registry.addRecipeClickArea((Class<? extends GuiContainer>)GuiBrewingStand.class, 97, 16, 14, 30, "minecraft.brewing");
        registry.addRecipeClickArea((Class<? extends GuiContainer>)GuiFurnace.class, 78, 32, 28, 23, "minecraft.smelting", "minecraft.fuel");
        registry.addRecipeClickArea((Class<? extends GuiContainer>)GuiRepair.class, 102, 48, 22, 15, "minecraft.anvil");
        final IRecipeTransferRegistry recipeTransferRegistry = registry.getRecipeTransferRegistry();
        recipeTransferRegistry.addRecipeTransferHandler(ContainerWorkbench.class, "minecraft.crafting", 1, 9, 10, 36);
        recipeTransferRegistry.addRecipeTransferHandler(new PlayerRecipeTransferHandler(jeiHelpers.recipeTransferHandlerHelper()), "minecraft.crafting");
        recipeTransferRegistry.addRecipeTransferHandler(ContainerFurnace.class, "minecraft.smelting", 0, 1, 3, 36);
        recipeTransferRegistry.addRecipeTransferHandler(ContainerFurnace.class, "minecraft.fuel", 1, 1, 3, 36);
        recipeTransferRegistry.addRecipeTransferHandler(ContainerBrewingStand.class, "minecraft.brewing", 0, 4, 5, 36);
        recipeTransferRegistry.addRecipeTransferHandler(ContainerRepair.class, "minecraft.anvil", 0, 2, 3, 36);
        registry.addRecipeCatalyst(new ItemStack(Blocks.field_150462_ai), "minecraft.crafting");
        registry.addRecipeCatalyst(new ItemStack(Blocks.field_150460_al), "minecraft.smelting", "minecraft.fuel");
        registry.addRecipeCatalyst(new ItemStack(Items.field_151067_bt), "minecraft.brewing");
        registry.addRecipeCatalyst(new ItemStack(Blocks.field_150467_bQ), "minecraft.anvil");
        final IIngredientBlacklist ingredientBlacklist = registry.getJeiHelpers().getIngredientBlacklist();
        ingredientBlacklist.addIngredientToBlacklist(new ItemStack(Items.field_151144_bL, 1, 3));
        ingredientBlacklist.addIngredientToBlacklist(new ItemStack(Items.field_151134_bR, 1, 32767));
        registry.addAdvancedGuiHandlers(new InventoryEffectRendererGuiHandler());
        registry.addAdvancedGuiHandlers(new RecipeBookGuiHandler(GuiInventory.class));
        registry.addAdvancedGuiHandlers(new RecipeBookGuiHandler(GuiCrafting.class));
    }
}
