// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.HashSet;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.machine.ItemBlockMachine;
import java.util.function.Function;
import mezz.jei.api.IItemListOverlay;
import com.rwtema.extrautils2.transfernodes.TileIndexer;
import mezz.jei.api.recipe.IFocus;
import com.rwtema.extrautils2.gui.backend.WidgetProgressArrowNetworkBase;
import com.google.common.collect.ImmutableList;
import mezz.jei.api.IJeiRuntime;
import net.minecraft.inventory.Container;
import com.rwtema.extrautils2.gui.backend.WidgetSlotGhost;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import com.rwtema.extrautils2.compatibility.StackHelper;
import mezz.jei.api.gui.IGuiIngredient;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import com.rwtema.extrautils2.tile.TileCrafter;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.client.gui.inventory.GuiContainer;
import com.rwtema.extrautils2.gui.backend.IWidgetCustomJEIIngredient;
import com.rwtema.extrautils2.gui.backend.IWidget;
import javax.annotation.Nullable;
import java.util.Iterator;
import com.rwtema.extrautils2.gui.backend.DynamicWindow;
import com.google.common.collect.Lists;
import java.awt.Rectangle;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import com.rwtema.extrautils2.items.ItemUnstableIngots;
import com.rwtema.extrautils2.api.recipes.IRecipeInfoWrapper;
import com.rwtema.extrautils2.crafting.EnchantRecipe;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import java.util.List;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;
import com.rwtema.extrautils2.machine.BlockMachine;
import com.rwtema.extrautils2.api.machine.Machine;
import com.rwtema.extrautils2.api.machine.MachineRegistry;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.tile.TileResonator;
import com.rwtema.extrautils2.items.itemmatching.IMatcherMaker;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;
import com.rwtema.extrautils2.tile.TileTerraformerClimograph;
import java.util.ArrayList;
import com.rwtema.extrautils2.tile.TileTerraformer;
import com.rwtema.extrautils2.blocks.BlockTerraformer;
import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.items.ItemFakeCopy;
import java.util.Collection;
import com.rwtema.extrautils2.structure.PatternRecipe;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.IModRegistry;
import org.apache.commons.lang3.Validate;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import javax.annotation.Nonnull;
import mezz.jei.api.ISubtypeRegistry;
import com.rwtema.extrautils2.utils.LogHelper;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.BlankModPlugin;

@JEIPlugin
public class XUJEIPlugin extends BlankModPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    public static IRecipeRegistry recipeRegistry;
    public static IGuiHelper guiHelper;
    
    public XUJEIPlugin() {
        LogHelper.info("Extra Utilities 2 JEI Plugin - ACTIVATE!", new Object[0]);
    }
    
    public void registerItemSubtypes(@Nonnull final ISubtypeRegistry subtypeRegistry) {
        if (XU2Entries.machineEntry.isActive()) {
            subtypeRegistry.registerSubtypeInterpreter((Item)Validate.notNull((Object)Item.func_150898_a((Block)XU2Entries.machineEntry.value)), (ISubtypeRegistry.ISubtypeInterpreter)new MachineSubtypeInterpreter());
        }
        if (XU2Entries.unstableIngots.isActive()) {
            subtypeRegistry.registerSubtypeInterpreter((Item)XU2Entries.unstableIngots.value, (ISubtypeRegistry.ISubtypeInterpreter)new UnstableIIngotInterpreter());
        }
    }
    
    public void register(@Nonnull final IModRegistry registry) {
        XUJEIPlugin.jeiHelpers = registry.getJeiHelpers();
        registry.addRecipeCategories(new IRecipeCategory[] { BlockPatternHandler.category });
        registry.addRecipeHandlers(new IRecipeHandler[] { BlockPatternHandler.handler });
        registry.addRecipes((Collection)PatternRecipe.recipeList);
        if (XU2Entries.itemFakeCopy.isActive() && !ItemFakeCopy.showAllItems()) {
            XUJEIPlugin.jeiHelpers.getItemBlacklist().addItemToBlacklist(XU2Entries.itemFakeCopy.newStack(1, 32767));
        }
        if (XU2Entries.blockSpotlight.isActive()) {
            XUJEIPlugin.jeiHelpers.getItemBlacklist().addItemToBlacklist(XU2Entries.blockSpotlight.newStack(1, 32767));
        }
        if (XU2Entries.snowGlobe.isActive()) {
            registry.addDescription(XU2Entries.snowGlobe.newStack(1, 1), new String[] { Lang.translate("Craft a regular magic snow globe and take it on a world tour to special biomes to activate it.") });
        }
        if (XU2Entries.sunCrystal.isActive()) {
            registry.addDescription(XU2Entries.sunCrystal.newStack(1), new String[] { Lang.translate("Craft an empty Sun Crystal first, then throw the crystal on the ground in direct sunlight.") });
        }
        if (XU2Entries.blockEnderLilly.isActive()) {
            registry.addDescription(XU2Entries.blockEnderLilly.newStack(1), new String[] { Lang.translate("Found in dungeon chests.") });
        }
        if (XU2Entries.blockRedOrchid.isActive()) {
            registry.addDescription(XU2Entries.blockRedOrchid.newStack(1), new String[] { Lang.translate("Found in dungeon chests.") });
        }
        if (XU2Entries.itemIngredients.isActive()) {
            registry.addDescription(ItemIngredients.Type.EVIL_DROP.newStack(), new String[] { Lang.translate("Rare drop from wither skeletons") });
            registry.addDescription(ItemIngredients.Type.DEMON_INGOT.newStack(), new String[] { Lang.translate("extrautils2.text.demon_ingot_lore", "Legends tell of ancient creatures from before the dawn of humans, whose bodies were deformed by the heavens. They fled to a strange realm beneath the earth and built elaborate temples of worship to their new homeland. They infused the bones of their dead with dark energy and weaved constructs of living flame. But their most powerful creations were lava wells where they would throw special metals, hoping that their tribute would be answered with riches.") });
        }
        if (XU2Entries.cursedEarth.isActive()) {
            registry.addDescription(XU2Entries.cursedEarth.newStack(), new String[] { Lang.translate("Right click soil with a drop of evil.") });
        }
        if (XU2Entries.terraformer.isActive()) {
            final JEITerraformerHandler terraformer = new JEITerraformerHandler();
            registry.addRecipeCategoryCraftingItem(TileTerraformer.getStack(BlockTerraformer.Type.CONTROLLER), new String[] { "extrautils2.terraformer" });
            registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)terraformer });
            registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)terraformer });
            final List<JEITerraformerHandler.Holder> list = new ArrayList<JEITerraformerHandler.Holder>();
            for (final Map.Entry<BlockTerraformer.Type, Pair<IMatcherMaker, Integer>> entry : TileTerraformerClimograph.inputTypes.entries()) {
                list.add(new JEITerraformerHandler.Holder(entry.getKey(), (IMatcherMaker)entry.getValue().getKey(), 40 * (int)entry.getValue().getValue()));
            }
            registry.addRecipes((Collection)list);
        }
        if (XU2Entries.resonator.isActive()) {
            final JEIResonatorHandler resonator = new JEIResonatorHandler();
            registry.addRecipeCategoryCraftingItem(XU2Entries.resonator.newStack(), new String[] { "extrautils2.resonator" });
            registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)resonator });
            registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)resonator });
            registry.addRecipes((Collection)TileResonator.resonatorRecipes);
        }
        if (XU2Entries.machineEntry.isActive()) {
            JEIMachine.helper = (IIngredientHelper<ItemStack>)registry.getIngredientRegistry().getIngredientHelper((Class)ItemStack.class);
            JEIMachine.renderer = (IIngredientRenderer<ItemStack>)registry.getIngredientRegistry().getIngredientRenderer((Class)ItemStack.class);
            registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)JEIMachine.Handler.INSTANCE });
            for (final Machine machine : MachineRegistry.getMachineValues()) {
                final JEIMachine handler = new JEIMachine(machine);
                registry.addRecipeCategoryCraftingItem(XU2Entries.machineEntry.value.createStack(machine), new String[] { handler.getUid() });
                registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)handler });
                for (final IMachineRecipe recipe : machine.recipes_registry) {
                    final List<Pair<Map<MachineSlotItem, List<ItemStack>>, Map<MachineSlotFluid, List<FluidStack>>>> jeiInputItemExamples = recipe.getJEIInputItemExamples();
                    final List<JEIMachine.JEIMachineRecipe> collect = jeiInputItemExamples.stream().map(mapMapPair -> new JEIMachine.JEIMachineRecipe(machine, recipe, (Map<MachineSlotItem, List<ItemStack>>)mapMapPair.getLeft(), (Map<MachineSlotFluid, List<FluidStack>>)mapMapPair.getRight())).collect((Collector<? super Object, ?, List<JEIMachine.JEIMachineRecipe>>)Collectors.toList());
                    if (!collect.isEmpty()) {
                        registry.addRecipes((Collection)collect);
                    }
                }
            }
        }
        registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)new JEIVanillaCraftingRecipeHandler((Class<IRecipeInfoWrapper>)EnchantRecipe.class) });
        if (XU2Entries.unstableIngots.isActive()) {
            registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)new JEIVanillaCraftingRecipeHandler((Class<IRecipeInfoWrapper>)ItemUnstableIngots.UnstableIngotRecipe.class) });
        }
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new IAdvancedGuiHandler<DynamicGui>() {
                @Nonnull
                public Class<DynamicGui> getGuiContainerClass() {
                    return DynamicGui.class;
                }
                
                @Nullable
                public List<Rectangle> getGuiExtraAreas(@Nonnull final DynamicGui gui) {
                    final ArrayList<Rectangle> rectangles = Lists.newArrayList();
                    for (final DynamicWindow window : gui.container.getWindows()) {
                        rectangles.add(new Rectangle(gui.field_147003_i + window.x, gui.field_147009_r + window.y, window.w, window.h));
                    }
                    return rectangles;
                }
                
                @Nullable
                public Object getIngredientUnderMouse(@Nonnull final DynamicGui guiContainer, final int mouseX, final int mouseY) {
                    for (final IWidget widget : guiContainer.container.getWidgets()) {
                        if (widget instanceof IWidgetCustomJEIIngredient && guiContainer.isInArea(mouseX, mouseY, widget)) {
                            final Object currentHeldStack = ((IWidgetCustomJEIIngredient)widget).getJEIIngredient();
                            if (currentHeldStack != null) {
                                return currentHeldStack;
                            }
                            continue;
                        }
                    }
                    return null;
                }
            } });
        if (XU2Entries.indexer.enabled) {
            JEIIndexerTransfer.init(registry, registry.getRecipeTransferRegistry());
        }
        if (XU2Entries.blockCrafter.enabled) {
            registry.addRecipeCategoryCraftingItem(XU2Entries.blockCrafter.newStack(), new String[] { "minecraft.crafting" });
            final IRecipeTransferHandler<TileCrafter.CrafterContainer> handler2 = (IRecipeTransferHandler<TileCrafter.CrafterContainer>)new IRecipeTransferHandler<TileCrafter.CrafterContainer>() {
                @Nonnull
                public Class<TileCrafter.CrafterContainer> getContainerClass() {
                    return TileCrafter.CrafterContainer.class;
                }
                
                @Nonnull
                public String getRecipeCategoryUid() {
                    return "minecraft.crafting";
                }
                
                @Nullable
                public IRecipeTransferError transferRecipe(@Nonnull final TileCrafter.CrafterContainer container, @Nonnull final IRecipeLayout recipeLayout, @Nonnull final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
                    if (!doTransfer) {
                        return null;
                    }
                    final Map<Integer, ? extends IGuiIngredient<ItemStack>> guiIngredients = recipeLayout.getItemStacks().getGuiIngredients();
                    for (int i = 0; i < 9; ++i) {
                        final IGuiIngredient<ItemStack> value = (IGuiIngredient<ItemStack>)guiIngredients.get(1 + i);
                        ItemStack stack;
                        if (value != null) {
                            final List<ItemStack> allIngredients = value.getAllIngredients();
                            if (!allIngredients.isEmpty()) {
                                stack = allIngredients.get(0);
                            }
                            else {
                                stack = StackHelper.empty();
                            }
                        }
                        else {
                            stack = StackHelper.empty();
                        }
                        final WidgetSlotGhost ghostSlot = container.ghostSlots[i];
                        final int widgetID = container.getWidgets().indexOf(ghostSlot);
                        NetworkHandler.sendPacketToServer(new DynamicContainer.PacketSetGhost(container.field_75152_c, widgetID, stack));
                    }
                    return null;
                }
            };
            registry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferHandler)handler2, "minecraft.crafting");
            XUJEIPlugin.guiHelper = registry.getJeiHelpers().getGuiHelper();
        }
    }
    
    public void onRuntimeAvailable(@Nonnull final IJeiRuntime jeiRuntime) {
        WidgetProgressArrowNetworkBase.setCategory = (t -> jeiRuntime.getRecipesGui().showCategories((List)ImmutableList.of((Object)t)));
        TileTerraformerClimograph.lookUpRecipes = (t -> jeiRuntime.getRecipesGui().show(jeiRuntime.getRecipeRegistry().createFocus(IFocus.Mode.INPUT, (Object)t)));
        final IItemListOverlay itemListOverlay = jeiRuntime.getItemListOverlay();
        if (XU2Entries.indexer.enabled) {
            TileIndexer.ContainerIndexer.textInterface = new TileIndexer.ContainerIndexer.JeiTextInterface() {
                @Nonnull
                @Override
                public String getFilterText() {
                    return itemListOverlay.getFilterText();
                }
                
                @Override
                public void setFilterText(@Nonnull final String text) {
                    itemListOverlay.setFilterText(text);
                }
            };
        }
        XUJEIPlugin.recipeRegistry = jeiRuntime.getRecipeRegistry();
    }
    
    private static class MachineSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter, Function<ItemStack, String>
    {
        @Nonnull
        public String apply(@Nonnull final ItemStack itemStack) {
            final String subtypeInfo = this.getSubtypeInfo(itemStack);
            return (subtypeInfo == null) ? "" : subtypeInfo;
        }
        
        @Nullable
        public String getSubtypeInfo(@Nonnull final ItemStack itemStack) {
            if (!itemStack.func_77942_o()) {
                return "machine[blank]";
            }
            final Machine machineType = ItemBlockMachine.getMachineType(itemStack);
            return "machine[" + ((machineType != null) ? machineType.name : "unknown") + "]";
        }
    }
    
    private static class UnstableIIngotInterpreter implements ISubtypeRegistry.ISubtypeInterpreter, Function<ItemStack, String>
    {
        @Nonnull
        public String apply(@Nonnull final ItemStack itemStack) {
            final String subtypeInfo = this.getSubtypeInfo(itemStack);
            return (subtypeInfo == null) ? "" : subtypeInfo;
        }
        
        @Nullable
        public String getSubtypeInfo(@Nonnull final ItemStack itemStack) {
            final NBTTagCompound tagCompound = itemStack.func_77978_p();
            if (tagCompound != null && tagCompound.func_150297_b("time", 99)) {
                return "primed";
            }
            return "";
        }
    }
    
    public class SubType implements ISubtypeRegistry.ISubtypeInterpreter, Function<ItemStack, String>
    {
        HashSet<String> types;
        
        @Nonnull
        public String apply(@Nonnull final ItemStack itemStack) {
            final String subtypeInfo = this.getSubtypeInfo(itemStack);
            return (subtypeInfo == null) ? "" : subtypeInfo;
        }
        
        @Nullable
        public String getSubtypeInfo(@Nonnull final ItemStack itemStack) {
            final NBTTagCompound tagCompound = itemStack.func_77978_p();
            if (tagCompound == null) {
                return null;
            }
            return null;
        }
    }
}
