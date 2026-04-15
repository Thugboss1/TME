// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei;

import javax.annotation.Nullable;
import slimeknights.tconstruct.smeltery.client.IGuiLiquidTank;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import slimeknights.tconstruct.shared.block.BlockTable;
import net.minecraft.init.Blocks;
import slimeknights.tconstruct.plugin.jei.drying.DryingRecipeChecker;
import slimeknights.tconstruct.plugin.jei.drying.DryingRecipeHandler;
import slimeknights.tconstruct.library.DryingRecipe;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.library.fluid.FluidColored;
import slimeknights.tconstruct.library.MaterialIntegration;
import slimeknights.tconstruct.smeltery.client.GuiSmeltery;
import net.minecraft.client.gui.inventory.GuiContainer;
import slimeknights.tconstruct.smeltery.client.GuiTinkerTank;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import slimeknights.tconstruct.plugin.jei.casting.CastingRecipeChecker;
import slimeknights.tconstruct.plugin.jei.alloy.AlloyRecipeChecker;
import java.util.Collection;
import slimeknights.tconstruct.plugin.jei.smelting.SmeltingRecipeChecker;
import slimeknights.tconstruct.smeltery.block.BlockCasting;
import slimeknights.tconstruct.plugin.jei.casting.CastingRecipeHandler;
import slimeknights.tconstruct.plugin.jei.casting.CastingRecipeWrapper;
import slimeknights.tconstruct.plugin.jei.smelting.SmeltingRecipeHandler;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;
import slimeknights.tconstruct.plugin.jei.alloy.AlloyRecipeHandler;
import slimeknights.tconstruct.library.smeltery.AlloyRecipe;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.tools.common.block.BlockToolTable;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import slimeknights.tconstruct.plugin.jei.table.TableRecipeHandler;
import slimeknights.tconstruct.tools.common.TableRecipeFactory;
import slimeknights.tconstruct.shared.TinkerCommons;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import slimeknights.tconstruct.plugin.jei.drying.DryingRecipeCategory;
import slimeknights.tconstruct.plugin.jei.alloy.AlloyRecipeCategory;
import slimeknights.tconstruct.plugin.jei.smelting.SmeltingRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import java.util.Iterator;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.plugin.jei.interpreter.ToolSubtypeInterpreter;
import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.plugin.jei.interpreter.ToolPartSubtypeInterpreter;
import slimeknights.tconstruct.tools.TinkerTools;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import slimeknights.tconstruct.gadgets.TinkerGadgets;
import slimeknights.tconstruct.TConstruct;
import slimeknights.tconstruct.plugin.jei.interpreter.PatternSubtypeInterpreter;
import slimeknights.tconstruct.plugin.jei.interpreter.TableSubtypeInterpreter;
import mezz.jei.api.ISubtypeRegistry;
import slimeknights.tconstruct.plugin.jei.casting.CastingRecipeCategory;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.gui.ICraftingGridHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.IModPlugin;

@mezz.jei.api.JEIPlugin
public class JEIPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    private static final int craftOutputSlot = 0;
    private static final int craftInputSlot1 = 1;
    public static ICraftingGridHelper craftingGridHelper;
    public static IRecipeRegistry recipeRegistry;
    public static CastingRecipeCategory castingCategory;
    
    public void registerItemSubtypes(final ISubtypeRegistry registry) {
        final TableSubtypeInterpreter tableInterpreter = new TableSubtypeInterpreter();
        final PatternSubtypeInterpreter patternInterpreter = new PatternSubtypeInterpreter();
        if (TConstruct.pulseManager.isPulseLoaded("TinkerGadgets")) {
            registry.registerSubtypeInterpreter(Item.func_150898_a((Block)TinkerGadgets.rack), (ISubtypeRegistry.ISubtypeInterpreter)tableInterpreter);
        }
        if (TConstruct.pulseManager.isPulseLoaded("TinkerTools")) {
            registry.registerSubtypeInterpreter(Item.func_150898_a((Block)TinkerTools.toolTables), (ISubtypeRegistry.ISubtypeInterpreter)tableInterpreter);
            registry.registerSubtypeInterpreter(Item.func_150898_a((Block)TinkerTools.toolForge), (ISubtypeRegistry.ISubtypeInterpreter)tableInterpreter);
            final ToolPartSubtypeInterpreter toolPartInterpreter = new ToolPartSubtypeInterpreter();
            for (final IToolPart part : TinkerRegistry.getToolParts()) {
                if (part instanceof Item) {
                    registry.registerSubtypeInterpreter((Item)part, (ISubtypeRegistry.ISubtypeInterpreter)toolPartInterpreter);
                }
            }
            final ToolSubtypeInterpreter toolInterpreter = new ToolSubtypeInterpreter();
            for (final ToolCore tool : TinkerRegistry.getTools()) {
                registry.registerSubtypeInterpreter((Item)tool, (ISubtypeRegistry.ISubtypeInterpreter)toolInterpreter);
            }
            registry.registerSubtypeInterpreter((Item)TinkerTools.pattern, (ISubtypeRegistry.ISubtypeInterpreter)patternInterpreter);
        }
        if (TConstruct.pulseManager.isPulseLoaded("TinkerSmeltery")) {
            registry.registerSubtypeInterpreter((Item)TinkerSmeltery.cast, (ISubtypeRegistry.ISubtypeInterpreter)patternInterpreter);
            registry.registerSubtypeInterpreter((Item)TinkerSmeltery.clayCast, (ISubtypeRegistry.ISubtypeInterpreter)patternInterpreter);
        }
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        if (TConstruct.pulseManager.isPulseLoaded("TinkerSmeltery")) {
            JEIPlugin.castingCategory = new CastingRecipeCategory(guiHelper);
            registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new SmeltingRecipeCategory(guiHelper), (IRecipeCategory)new AlloyRecipeCategory(guiHelper), (IRecipeCategory)JEIPlugin.castingCategory });
        }
        if (TConstruct.pulseManager.isPulseLoaded("TinkerGadgets")) {
            registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new DryingRecipeCategory(guiHelper) });
        }
    }
    
    public void register(@Nonnull final IModRegistry registry) {
        JEIPlugin.jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = JEIPlugin.jeiHelpers.getGuiHelper();
        final IIngredientBlacklist blacklist = registry.getJeiHelpers().getIngredientBlacklist();
        JEIPlugin.craftingGridHelper = guiHelper.createCraftingGridHelper(1, 0);
        blacklist.addIngredientToBlacklist((Object)TinkerCommons.matSlimeBallPink);
        if (TConstruct.pulseManager.isPulseLoaded("TinkerTools")) {
            registry.handleRecipes((Class)TableRecipeFactory.TableRecipe.class, (IRecipeWrapperFactory)new TableRecipeHandler(), "minecraft.crafting");
            registry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferInfo)new CraftingStationRecipeTransferInfo());
            registry.addRecipeCatalyst((Object)new ItemStack((Block)TinkerTools.toolTables, 1, BlockToolTable.TableTypes.CraftingStation.meta), new String[] { "minecraft.crafting" });
        }
        if (TConstruct.pulseManager.isPulseLoaded("TinkerSmeltery")) {
            registry.handleRecipes((Class)AlloyRecipe.class, (IRecipeWrapperFactory)new AlloyRecipeHandler(), AlloyRecipeCategory.CATEGORY);
            registry.handleRecipes((Class)MeltingRecipe.class, (IRecipeWrapperFactory)new SmeltingRecipeHandler(), SmeltingRecipeCategory.CATEGORY);
            registry.handleRecipes((Class)CastingRecipeWrapper.class, (IRecipeWrapperFactory)new CastingRecipeHandler(), CastingRecipeCategory.CATEGORY);
            registry.addRecipeCatalyst((Object)new ItemStack((Block)TinkerSmeltery.smelteryController), new String[] { SmeltingRecipeCategory.CATEGORY, AlloyRecipeCategory.CATEGORY });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)TinkerSmeltery.castingBlock, 1, BlockCasting.CastingType.TABLE.meta), new String[] { CastingRecipeCategory.CATEGORY });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)TinkerSmeltery.castingBlock, 1, BlockCasting.CastingType.BASIN.meta), new String[] { CastingRecipeCategory.CATEGORY });
            registry.addRecipeCatalyst((Object)new ItemStack(TinkerSmeltery.searedFurnaceController), new String[] { "minecraft.smelting" });
            registry.addRecipes((Collection)SmeltingRecipeChecker.getSmeltingRecipes(), SmeltingRecipeCategory.CATEGORY);
            registry.addRecipes((Collection)AlloyRecipeChecker.getAlloyRecipes(), AlloyRecipeCategory.CATEGORY);
            registry.addRecipes((Collection)CastingRecipeChecker.getCastingRecipes(), CastingRecipeCategory.CATEGORY);
            registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new TinkerGuiTankHandler((Class<GuiContainer>)GuiTinkerTank.class), (IAdvancedGuiHandler)new TinkerGuiTankHandler((Class<GuiContainer>)GuiSmeltery.class) });
            for (final MaterialIntegration integration : TinkerRegistry.getMaterialIntegrations()) {
                if (!integration.isIntegrated() && integration.fluid instanceof FluidColored) {
                    final FluidStack stack = new FluidStack(integration.fluid, 1000);
                    blacklist.addIngredientToBlacklist((Object)stack);
                    blacklist.addIngredientToBlacklist((Object)FluidUtil.getFilledBucket(stack));
                }
            }
        }
        if (TConstruct.pulseManager.isPulseLoaded("TinkerGadgets")) {
            registry.handleRecipes((Class)DryingRecipe.class, (IRecipeWrapperFactory)new DryingRecipeHandler(), DryingRecipeCategory.CATEGORY);
            registry.addRecipes((Collection)DryingRecipeChecker.getDryingRecipes(), DryingRecipeCategory.CATEGORY);
            registry.addRecipeCatalyst((Object)BlockTable.createItemstack(TinkerGadgets.rack, 1, (Block)Blocks.field_150376_bx, 0), new String[] { DryingRecipeCategory.CATEGORY });
        }
    }
    
    public void onRuntimeAvailable(@Nonnull final IJeiRuntime jeiRuntime) {
        JEIPlugin.recipeRegistry = jeiRuntime.getRecipeRegistry();
    }
    
    private static class TinkerGuiTankHandler<T extends GuiContainer & IGuiLiquidTank> implements IAdvancedGuiHandler<T>
    {
        private Class<T> clazz;
        
        public TinkerGuiTankHandler(final Class<T> clazz) {
            this.clazz = clazz;
        }
        
        @Nonnull
        public Class<T> getGuiContainerClass() {
            return this.clazz;
        }
        
        @Nullable
        public Object getIngredientUnderMouse(final T guiContainer, final int mouseX, final int mouseY) {
            return guiContainer.getFluidStackAtPosition(mouseX, mouseY);
        }
    }
}
