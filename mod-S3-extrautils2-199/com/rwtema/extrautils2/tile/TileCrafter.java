// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.WidgetTextTranslate;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.gui.backend.WidgetSlotReadOnly;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetProgressArrowBase;
import com.rwtema.extrautils2.gui.backend.WidgetSlotGhost;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import javax.annotation.Nonnull;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.backend.ModifyingBakedModel;
import java.util.Arrays;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.rwtema.extrautils2.compatibility.ICompatPerspectiveAwareModel;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.items.itemmatching.Matchers;
import net.minecraftforge.oredict.OreDictionary;
import com.rwtema.extrautils2.compatibility.CraftingHelper112;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import java.util.Iterator;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import java.util.BitSet;
import net.minecraft.inventory.InventoryCrafting;
import com.rwtema.extrautils2.crafting.NullRecipe;
import com.rwtema.extrautils2.itemhandler.ConcatItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.itemhandler.PublicWrapper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import com.rwtema.extrautils2.utils.datastructures.ArrayAccess;
import com.google.common.util.concurrent.ListenableFutureTask;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.google.common.collect.Lists;
import java.util.List;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.XUCrafter;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import net.minecraft.item.crafting.IRecipe;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import com.rwtema.extrautils2.itemhandler.StackDump;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.oredict.ShapedOreRecipe;
import com.google.common.cache.LoadingCache;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;

public class TileCrafter extends TileAdvInteractor implements ITickable, IDynamicHandler, ITESRHook
{
    public static final LoadingCache<ShapedOreRecipe, Integer> SOR_WIDTH;
    public static final LoadingCache<ShapedOreRecipe, Integer> SOR_HEIGHT;
    private final ItemStackHandler recipeSlots;
    private final ItemStackHandler output;
    private final StackDump extraStacks;
    private final ItemStackHandler contents;
    private final SingleStackHandler ghostOutput;
    IRecipe curRecipe;
    Predicate<ItemStack>[] recipeMatchers;
    ItemStack[] genericStacks;
    XUCrafter crafter;
    IItemHandler publicOutputSlot;
    private NBTSerializable.NBTEnum<ContainerMode> mode;
    
    public TileCrafter() {
        this.recipeSlots = this.registerNBT("recipe", new XUTileItemStackHandler(9, this));
        this.output = this.registerNBT("output", new XUTileItemStackHandler(9, this));
        this.extraStacks = this.registerNBT("extrastacks", new StackDump());
        this.contents = this.registerNBT("contents", new XUTileItemStackHandler(9, (XUTile)this) {
            public void deserializeNBT(final NBTTagCompound nbt) {
                super.deserializeNBT(nbt);
                if (this.getSlots() == 27) {
                    final ArrayAccess<ItemStack> prevStacks = CompatHelper.getArray10List11((List<ItemStack>)this.stacks);
                    final ArrayList<ItemStack> dumpStacks = Lists.newArrayList();
                    for (int i = 9; i < 27; ++i) {
                        final ItemStack stack = prevStacks.get(i);
                        if (StackHelper.isNonNull(stack)) {
                            dumpStacks.add(stack);
                        }
                    }
                    if (!dumpStacks.isEmpty()) {
                        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
                        if (server != null) {
                            synchronized (server.field_175589_i) {
                                server.field_175589_i.add(ListenableFutureTask.create(() -> dumpStacks.forEach(TileCrafter.this.extraStacks::addStack), (Object)Boolean.TRUE));
                            }
                        }
                    }
                    this.setSize(9);
                    for (int i = 0; i < 9; ++i) {
                        CompatHelper.getArray10List11((List<ItemStack>)this.stacks).set(i, prevStacks.get(i));
                    }
                }
            }
        });
        this.ghostOutput = new SingleStackHandler();
        this.recipeMatchers = null;
        this.crafter = new XUCrafter();
        this.publicOutputSlot = ConcatItemHandler.concatNonNull((IItemHandler)new PublicWrapper.Insert((IItemHandlerModifiable)this.contents), (IItemHandler)new PublicWrapper.Extract((IItemHandlerModifiable)this.output));
        this.mode = this.registerNBT("mode", new NBTSerializable.NBTEnum<ContainerMode>(ContainerMode.CONTAINER_ITEMS_STAY_IN_INPUT));
    }
    
    public static String errLog(final IRecipe recipe) {
        if (recipe == null) {
            return "[null recipe]";
        }
        try {
            return "[" + recipe.getClass() + "=" + recipe.func_77571_b() + "]";
        }
        catch (final Exception err) {
            return "[" + recipe.getClass() + "=ERROR_GETTING_RECIPE_OUTPUT]";
        }
    }
    
    @Override
    protected boolean operate() {
        if (this.field_145850_b.field_72995_K) {
            return true;
        }
        if (this.extraStacks.hasStacks()) {
            this.extraStacks.attemptDump((IItemHandler)this.output);
        }
        if (this.curRecipe == NullRecipe.INSTANCE) {
            return false;
        }
        if (this.genericStacks == null) {
            return false;
        }
        final List<IItemHandler> adjHandlers = this.getAdjacentHandlers();
        this.crafter.loadStacks(this.genericStacks);
        if (!this.curRecipe.func_77569_a((InventoryCrafting)this.crafter, this.field_145850_b)) {
            return false;
        }
        final BitSet matched = new BitSet(9);
        for (int i = 0; i < this.genericStacks.length; ++i) {
            if (StackHelper.isNull(this.genericStacks[i])) {
                matched.set(i);
            }
        }
        if (matched.cardinality() == 9) {
            return false;
        }
        final IItemHandler copyContents = InventoryHelper.copyHandler((IItemHandler)this.contents);
        final IItemHandler copyOutput = InventoryHelper.copyHandler((IItemHandler)this.output);
        for (int j = 0; j < 9; ++j) {
            if (!matched.get(j)) {
                final ItemStack take = this.takeItem(j, this.recipeMatchers[j], copyContents, false, this.crafter);
                if (StackHelper.isNonNull(take)) {
                    matched.set(j);
                }
            }
        }
        if (matched.cardinality() < 9 && !adjHandlers.isEmpty()) {
            final BitSet clone = (BitSet)matched.clone();
            final ArrayList<IItemHandler> adjHandlersCopy = new ArrayList<IItemHandler>(adjHandlers.size());
            for (final IItemHandler adjHandler : adjHandlers) {
                adjHandlersCopy.add(InventoryHelper.copyHandler(adjHandler));
            }
            final XUCrafter crafterCopy = new XUCrafter();
            crafterCopy.loadStacks(this.crafter);
            final IItemHandler copy2 = InventoryHelper.copyHandler((IItemHandler)this.contents);
            for (int k = 0; k < 9; ++k) {
                if (!clone.get(k)) {
                    for (final IItemHandler adjHandler2 : adjHandlersCopy) {
                        ItemStack take2 = this.takeItem(k, this.recipeMatchers[k], adjHandler2, true, crafterCopy);
                        if (StackHelper.isNonNull(take2) && StackHelper.isNull(InventoryHelper.insert(copy2, take2, true))) {
                            take2 = this.takeItem(k, this.recipeMatchers[k], adjHandler2, false, this.crafter);
                            InventoryHelper.insert(copy2, take2, false);
                            clone.set(k);
                            break;
                        }
                    }
                }
            }
            if (clone.cardinality() < 9) {
                return false;
            }
            for (int k = 0; k < 9; ++k) {
                if (!matched.get(k)) {
                    for (final IItemHandler adjHandler2 : adjHandlers) {
                        ItemStack take2 = this.takeItem(k, this.recipeMatchers[k], adjHandler2, true, this.crafter);
                        if (StackHelper.isNonNull(take2) && StackHelper.isNull(InventoryHelper.insert((IItemHandler)this.contents, take2, true))) {
                            take2 = this.takeItem(k, this.recipeMatchers[k], adjHandler2, false, this.crafter);
                            InventoryHelper.insert((IItemHandler)this.contents, take2, false);
                            matched.set(k);
                            break;
                        }
                    }
                }
            }
        }
        if (matched.cardinality() < 9) {
            return false;
        }
        if (!this.curRecipe.func_77569_a((InventoryCrafting)this.crafter, this.field_145850_b)) {
            return false;
        }
        ItemStack outputStack = this.curRecipe.func_77572_b((InventoryCrafting)this.crafter);
        if (StackHelper.isNull(outputStack)) {
            return false;
        }
        if (StackHelper.isNonNull(InventoryHelper.insert(copyOutput, outputStack, false))) {
            return false;
        }
        for (final ItemStack stack : this.curRecipe.func_179532_b((InventoryCrafting)this.crafter)) {
            if (StackHelper.isNonNull(stack) && StackHelper.isNonNull(InventoryHelper.insert((this.mode.value == ContainerMode.CONTAINER_ITEMS_STAY_IN_INPUT) ? copyContents : copyOutput, stack, false))) {
                return false;
            }
        }
        for (int l = 0; l < 9; ++l) {
            if (this.recipeMatchers[l] != null) {
                this.takeItem(l, this.recipeMatchers[l], (IItemHandler)this.contents, false, this.crafter);
            }
        }
        outputStack = this.curRecipe.func_77572_b((InventoryCrafting)this.crafter);
        InventoryHelper.insert((IItemHandler)this.output, outputStack, false);
        for (final ItemStack stack : this.curRecipe.func_179532_b((InventoryCrafting)this.crafter)) {
            if (StackHelper.isNonNull(stack)) {
                InventoryHelper.insert((IItemHandler)((this.mode.value == ContainerMode.CONTAINER_ITEMS_STAY_IN_INPUT) ? this.contents : this.output), stack, false);
            }
        }
        return true;
    }
    
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeItemStack(this.ghostOutput.getStack());
    }
    
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.ghostOutput.setStack(packet.readItemStack());
    }
    
    @Override
    public boolean preOperate() {
        if (this.curRecipe == null) {
            this.crafter.loadStacks((IItemHandler)this.recipeSlots);
            final List<IRecipe> recipes = CraftingHelper112.getRecipeList();
            for (final IRecipe recipe : recipes) {
                try {
                    if (recipe.func_77569_a((InventoryCrafting)this.crafter, this.field_145850_b) && StackHelper.isNonNull(recipe.func_77572_b((InventoryCrafting)this.crafter))) {
                        this.curRecipe = recipe;
                        break;
                    }
                    continue;
                }
                catch (final Exception err) {
                    throw new RuntimeException("Caught exception while querying recipe " + errLog(recipe), err);
                }
            }
            if (this.curRecipe == null) {
                this.curRecipe = (IRecipe)NullRecipe.INSTANCE;
                if (StackHelper.isNonNull(this.ghostOutput.getStack())) {
                    this.markForUpdate();
                }
                this.ghostOutput.setStack(StackHelper.empty());
            }
            this.ghostOutput.setStack(this.curRecipe.func_77572_b((InventoryCrafting)this.crafter));
            this.markForUpdate();
            this.genericStacks = new ItemStack[9];
            for (int i = 0; i < this.genericStacks.length; ++i) {
                this.genericStacks[i] = StackHelper.empty();
            }
            this.recipeMatchers = new Predicate[9];
            for (int i = 0; i < this.recipeMatchers.length; ++i) {
                this.recipeMatchers[i] = StackHelper::isNull;
            }
            final List<Object> input = CraftingHelper112.getRecipeInputs(this.curRecipe);
            if (input.isEmpty()) {
                this.curRecipe = (IRecipe)NullRecipe.INSTANCE;
                if (StackHelper.isNonNull(this.ghostOutput.getStack())) {
                    this.markForUpdate();
                }
                this.ghostOutput.setStack(StackHelper.empty());
            }
            for (int j = 0; j < input.size(); ++j) {
                this.genericStacks[j] = StackHelper.empty();
                Object o = input.get(j);
                o = CraftingHelper112.unwrapIngredients(o);
                if (o instanceof List) {
                    final List o2 = (List)o;
                    if (!o2.isEmpty()) {
                    Label_0472:
                        for (final Object o3 : o2) {
                            final ItemStack o4 = (ItemStack)o3;
                            for (int k = 0; k < this.recipeSlots.getSlots(); ++k) {
                                final ItemStack a = this.recipeSlots.getStackInSlot(k);
                                if (OreDictionary.itemMatches(a, o4, false)) {
                                    this.genericStacks[j] = a;
                                    break Label_0472;
                                }
                            }
                        }
                        if (StackHelper.isNull(this.genericStacks[j])) {
                            this.genericStacks[j] = o2.iterator().next();
                        }
                    }
                }
                else if (o instanceof ItemStack) {
                    this.genericStacks[j] = (ItemStack)o;
                }
                if (input.get(j) instanceof Predicate) {
                    this.recipeMatchers[j] = input.get(j);
                }
                else {
                    this.recipeMatchers[j] = Matchers.createMatcher(o, true);
                }
            }
        }
        return this.curRecipe != NullRecipe.INSTANCE;
    }
    
    private List<IItemHandler> getAdjacentHandlers() {
        final List<IItemHandler> adjHandlers = new ArrayList<IItemHandler>();
        for (final EnumFacing facing : EnumFacing.values()) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (tile != null) {
                final IItemHandler handler = CapGetter.ItemHandler.getInterface((ICapabilityProvider)tile, facing.func_176734_d());
                if (handler != null) {
                    adjHandlers.add(handler);
                }
            }
        }
        return adjHandlers;
    }
    
    public ItemStack takeItem(final int slot, final Predicate<ItemStack> matcher, final IItemHandler handler, final boolean simulate, final XUCrafter crafter) {
        for (int i = 0; i < handler.getSlots(); ++i) {
            final ItemStack stack = handler.getStackInSlot(i);
            if (StackHelper.isNonNull(stack) && matcher.test(stack)) {
                final ItemStack take = handler.extractItem(i, 1, simulate);
                if (StackHelper.isNonNull(take)) {
                    crafter.func_70299_a(slot, take);
                    if (this.curRecipe.func_77569_a((InventoryCrafting)crafter, this.field_145850_b) && StackHelper.isNonNull(this.curRecipe.func_77572_b((InventoryCrafting)crafter))) {
                        return take;
                    }
                    crafter.func_70299_a(slot, this.genericStacks[slot]);
                }
            }
        }
        return StackHelper.empty();
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return InventoryHelper.getItemHandlerIterator((IItemHandler)this.contents, (IItemHandler)this.upgrades);
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.publicOutputSlot;
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new CrafterContainer(this, player);
    }
    
    @SideOnly(Side.CLIENT)
    public void render(final IBlockAccess world, final BlockPos pos, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer, final BlockRendererDispatcher blockRenderer) {
        final ItemStack stack = this.ghostOutput.getStack();
        if (StackHelper.isNull(stack)) {
            return;
        }
        final IBakedModel duplicateModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(stack);
        IBakedModel finalModel = duplicateModel.func_188617_f().handleItemState(duplicateModel, stack, this.field_145850_b, (EntityLivingBase)null);
        if (finalModel instanceof ICompatPerspectiveAwareModel) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)((ICompatPerspectiveAwareModel)finalModel).handlePerspective(ItemCameraTransforms.TransformType.GROUND);
            if (pair.getLeft() != null) {
                finalModel = (IBakedModel)pair.getLeft();
            }
        }
        finalModel = (IBakedModel)ModifyingBakedModel.create(finalModel, (original, base, state1, side, rand) -> {
            final float t = MCTimer.renderTimer / 64.0f;
            final float c = MathHelper.func_76134_b(t);
            final float s = MathHelper.func_76126_a(t);
            final ArrayList<BakedQuad> list = Lists.newArrayListWithExpectedSize(original.size());
            original.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final BakedQuad bakedQuad = iterator.next();
                final int[] data = Arrays.copyOf(bakedQuad.func_178209_a(), 28);
                for (int i = 0; i < 28; i += 7) {
                    final float ax = Float.intBitsToFloat(data[i]) - 0.5f;
                    final float ay = Float.intBitsToFloat(data[i + 1]);
                    final float az = Float.intBitsToFloat(data[i + 2]) - 0.5f;
                    data[i] = Float.floatToRawIntBits(0.5f + (ax * c - az * s) * 0.25f);
                    data[i + 1] = Float.floatToRawIntBits(0.05f + ay * 0.25f);
                    data[i + 2] = Float.floatToRawIntBits(0.5f + (ax * s + az * c) * 0.25f);
                }
                list.add(new BakedQuad(data, bakedQuad.func_178211_c(), bakedQuad.func_178210_d(), bakedQuad.func_187508_a(), bakedQuad.shouldApplyDiffuseLighting(), bakedQuad.getFormat()));
            }
            return list;
        });
        blockRenderer.func_175019_b().func_178267_a(world, finalModel, Blocks.field_150350_a.func_176223_P(), this.func_174877_v().func_177984_a(), CompatClientHelper.unwrap(renderer), false);
    }
    
    public void preRender(final int destroyStage) {
        GlStateManager.func_179112_b(770, 1);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.4f);
    }
    
    public void postRender(final int destroyStage) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179112_b(770, 771);
    }
    
    static {
        SOR_WIDTH = CacheBuilder.newBuilder().weakKeys().build((CacheLoader)new CacheLoader<ShapedOreRecipe, Integer>() {
            public Integer load(@Nonnull final ShapedOreRecipe key) throws Exception {
                return (Integer)ObfuscationReflectionHelper.getPrivateValue((Class)ShapedOreRecipe.class, (Object)key, new String[] { "width" });
            }
        });
        SOR_HEIGHT = CacheBuilder.newBuilder().weakKeys().build((CacheLoader)new CacheLoader<ShapedOreRecipe, Integer>() {
            public Integer load(@Nonnull final ShapedOreRecipe key) throws Exception {
                return (Integer)ObfuscationReflectionHelper.getPrivateValue((Class)ShapedOreRecipe.class, (Object)key, new String[] { "height" });
            }
        });
    }
    
    public enum ContainerMode
    {
        CONTAINER_ITEMS_TO_OUTPUT, 
        CONTAINER_ITEMS_STAY_IN_INPUT;
    }
    
    public static class CrafterContainer extends DynamicContainerTile
    {
        public WidgetSlotGhost[] ghostSlots;
        
        public CrafterContainer(final TileCrafter tileCrafter, final EntityPlayer player) {
            super(tileCrafter);
            this.ghostSlots = new WidgetSlotGhost[9];
            tileCrafter.curRecipe = null;
            this.addTitle("AutoCrafter");
            this.crop();
            this.height -= 8;
            final int u = this.height;
            final int l = 140;
            final int l2 = (l - 102) / 2;
            this.addWidget(new WidgetProgressArrowBase(l2 + 54 + 4, u + 18));
            this.addWidget(TileAdvInteractor.getRSWidget(l, u, tileCrafter.redstone_state, tileCrafter.pulses));
            this.addWidget(tileCrafter.upgrades.getSpeedUpgradeSlot(l, u + 36));
            this.addWidget(new WidgetSlotReadOnly(tileCrafter.ghostOutput, 0, l2 + 54 + 22 + 8, u + 18) {
                @SideOnly(Side.CLIENT)
                @Override
                public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                }
            });
            this.addWidget(new WidgetClickMCButtonChoices<ContainerMode>(l, u + 18) {
                @Override
                protected void onSelectedServer(final ContainerMode marker) {
                    tileCrafter.mode.value = marker;
                }
                
                @Override
                public ContainerMode getSelectedValue() {
                    return tileCrafter.mode.value;
                }
            }.addChoice(ContainerMode.CONTAINER_ITEMS_TO_OUTPUT, new ItemStack(Items.field_151133_ar), Lang.translate("Move Ancillary Items To Output")).addChoice(ContainerMode.CONTAINER_ITEMS_STAY_IN_INPUT, new ItemStack((Block)Blocks.field_150486_ae), Lang.translate("Keep Ancillary Items In Input")));
            for (int y = 0; y < 3; ++y) {
                for (int x = 0; x < 3; ++x) {
                    final int i = x + y * 3;
                    this.addWidget(this.ghostSlots[i] = new WidgetSlotGhost(tileCrafter.recipeSlots, i, l2 + x * 18, u + y * 18) {
                        @Override
                        public void func_75215_d(final ItemStack stack) {
                            tileCrafter.curRecipe = null;
                            super.func_75215_d(stack);
                        }
                    });
                }
            }
            this.crop();
            this.height -= 2;
            this.addWidget(new WidgetTextTranslate(4, this.height, Lang.getKey("Input Inventory"), 162));
            this.crop();
            this.height -= 4;
            for (int y = 0; y < 1; ++y) {
                for (int x = 0; x < 9; ++x) {
                    this.addWidget(new WidgetSlotItemHandler((IItemHandler)tileCrafter.contents, x + y * 9, 4 + x * 18, this.height + y * 18));
                }
            }
            this.crop();
            this.addWidget(new WidgetTextTranslate(4, this.height, Lang.getKey("Output Inventory"), 162));
            this.crop();
            this.height -= 4;
            for (int j = 0; j < 9; ++j) {
                this.addWidget(new WidgetSlotItemHandler((IItemHandler)tileCrafter.output, j, 4 + j * 18, this.height));
            }
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
