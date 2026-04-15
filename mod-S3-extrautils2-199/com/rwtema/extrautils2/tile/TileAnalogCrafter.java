// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonBoolean;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import java.util.Locale;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetRawData;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetProgressArrowTimer;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.tileentity.TileEntity;
import gnu.trove.map.hash.TByteObjectHashMap;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Set;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import com.google.common.collect.HashMultimap;
import com.rwtema.extrautils2.utils.datastructures.ArrayAccess;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import java.util.Iterator;
import java.util.List;
import com.rwtema.extrautils2.crafting.NullRecipe;
import net.minecraft.inventory.InventoryCrafting;
import com.rwtema.extrautils2.compatibility.CraftingHelper112;
import com.rwtema.extrautils2.itemhandler.ConcatItemHandler;
import com.rwtema.extrautils2.itemhandler.IItemHandlerModifiableCompat;
import gnu.trove.set.hash.TIntHashSet;
import com.rwtema.extrautils2.itemhandler.IItemHandlerCompat;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import com.rwtema.extrautils2.itemhandler.PublicWrapper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.item.crafting.IRecipe;
import com.rwtema.extrautils2.itemhandler.XUCrafter;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import com.rwtema.extrautils2.itemhandler.StackDump;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;

public class TileAnalogCrafter extends TilePower implements ITickable, IDynamicHandler
{
    private static final byte NO_FACE = -1;
    private static final byte ANY_FACE = 7;
    private static final int TICK_TIME = 4;
    private final SingleStackHandler output;
    private final StackDump extraStacks;
    private final SingleStackHandlerFilter.ItemFilter[] filters;
    private final NBTSerializable.Int progress;
    private final NBTSerializable.Int max_progress;
    private final NBTSerializable.NBTBoolean sticky;
    private final NBTSerializable.NBTBoolean spread;
    public NBTSerializable.NBTEnum<RedstoneState> redstone_state;
    public NBTSerializable.NBTBoolean powered;
    public NBTSerializable.Int pulses;
    NBTSerializable.NBTByteArray slot_sides;
    XUCrafter crafter;
    IRecipe curRecipe;
    private final ItemStackHandler contents;
    private IItemHandler[] sideHandlers;
    private PublicWrapper.Extract extractHandler;
    
    public TileAnalogCrafter() {
        this.output = this.registerNBT("output", new SingleStackHandler() {
            @Override
            protected void onContentsChanged() {
                TileAnalogCrafter.this.func_70296_d();
            }
        });
        this.extraStacks = this.registerNBT("extrastacks", new StackDump());
        this.progress = this.registerNBT("progress", new NBTSerializable.Int());
        this.max_progress = this.registerNBT("max_progress", new NBTSerializable.Int(-1));
        this.sticky = this.registerNBT("sticky", new NBTSerializable.NBTBoolean(false));
        this.spread = this.registerNBT("spread", new NBTSerializable.NBTBoolean(false));
        this.redstone_state = this.registerNBT("redstone", new NBTSerializable.NBTEnum<RedstoneState>(RedstoneState.OPERATE_ALWAYS));
        this.powered = this.registerNBT("powered", new NBTSerializable.NBTBoolean());
        this.pulses = this.registerNBT("pulses", new NBTSerializable.Int());
        this.slot_sides = this.registerNBT("slot_sides", new NBTSerializable.NBTByteArray(new byte[] { 7, 7, 7, 7, 7, 7, 7, 7, 7 }));
        this.crafter = new XUCrafter();
        this.contents = this.registerNBT("contents", new XUTileItemStackHandler(9, (XUTile)this) {
            protected int getStackLimit(final int slot, @ItemStackNonNull final ItemStack stack) {
                if (!TileAnalogCrafter.this.filters[slot].matches(stack) || TileAnalogCrafter.this.slot_sides.array[slot] == -1) {
                    return 0;
                }
                return super.getStackLimit(slot, stack);
            }
            
            public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
                super.setStackInSlot(slot, stack);
                TileAnalogCrafter.this.curRecipe = null;
            }
            
            @ItemStackNonNull
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                if (!simulate && StackHelper.isNonNull(stack) && StackHelper.isNull(this.getStackInSlot(slot))) {
                    TileAnalogCrafter.this.curRecipe = null;
                }
                return super.insertItem(slot, stack, simulate);
            }
            
            @ItemStackNonNull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                final ItemStack stack = super.extractItem(slot, amount, simulate);
                if (!simulate && StackHelper.isNonNull(stack) && StackHelper.isNull(this.getStackInSlot(slot))) {
                    TileAnalogCrafter.this.curRecipe = null;
                }
                return stack;
            }
        });
        this.extractHandler = new PublicWrapper.Extract((IItemHandlerModifiable)this.output);
        this.filters = new SingleStackHandlerFilter.ItemFilter[9];
        for (int i = 0; i < 9; ++i) {
            this.filters[i] = new SingleStackHandlerFilter.ItemFilter() {
                @Override
                protected void onContentsChanged() {
                    TileAnalogCrafter.this.func_70296_d();
                }
            };
        }
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        if (facing == null) {
            return (IItemHandler)this.contents;
        }
        return this.getSideHandler(facing.ordinal());
    }
    
    public IItemHandler getSideHandler(final int face) {
        IItemHandler[] sideHandlers = this.sideHandlers;
        if (sideHandlers == null) {
            sideHandlers = (this.sideHandlers = (IItemHandler[])new IItemHandlerCompat[6]);
        }
        IItemHandler sideHandler = sideHandlers[face];
        if (sideHandler == null) {
            final TIntHashSet slots = new TIntHashSet();
            for (int i = 0; i < 9; ++i) {
                final byte side = this.slot_sides.array[i];
                if (side == face || side == 7) {
                    slots.add(i);
                }
            }
            if (slots.isEmpty()) {
                sideHandlers[face] = (IItemHandler)this.extractHandler;
            }
            else {
                final int[] slotArray = slots.toArray();
                sideHandler = ConcatItemHandler.concatNonNull((IItemHandler)new IItemHandlerModifiableCompat() {
                    @Override
                    public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
                        TileAnalogCrafter.this.contents.setStackInSlot(slotArray[slot], stack);
                    }
                    
                    public int getSlots() {
                        return slotArray.length;
                    }
                    
                    @ItemStackNonNull
                    public ItemStack getStackInSlot(final int slot) {
                        return TileAnalogCrafter.this.contents.getStackInSlot(slotArray[slot]);
                    }
                    
                    @ItemStackNonNull
                    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                        return TileAnalogCrafter.this.contents.insertItem(slotArray[slot], stack, simulate);
                    }
                    
                    @ItemStackNonNull
                    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                        return StackHelper.empty();
                    }
                }, (IItemHandler)this.extractHandler);
            }
            sideHandlers[face] = sideHandler;
        }
        return sideHandler;
    }
    
    private IRecipe getRecipe() {
        if (this.curRecipe != null) {
            return this.curRecipe;
        }
        this.crafter.loadStacks((IItemHandler)this.contents);
        final List<IRecipe> recipes = CraftingHelper112.getRecipeList();
        for (final IRecipe recipe : recipes) {
            try {
                if (recipe.func_77569_a((InventoryCrafting)this.crafter, this.field_145850_b)) {
                    return this.curRecipe = recipe;
                }
                continue;
            }
            catch (final Exception err) {
                throw new RuntimeException("Caught exception while querying recipe " + TileCrafter.errLog(recipe), err);
            }
        }
        if (this.curRecipe == null) {
            this.curRecipe = (IRecipe)NullRecipe.INSTANCE;
        }
        return this.curRecipe;
    }
    
    public float getPower() {
        return Float.NaN;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.extraStacks.hasStacks()) {
            this.extraStacks.attemptDump((IItemHandler)this.output);
        }
        if (this.field_145850_b.func_82737_E() % 4L != 0L) {
            return;
        }
        final IRecipe recipe = this.getRecipe();
        if (recipe == NullRecipe.INSTANCE) {
            this.progress.value = 0;
            this.max_progress.value = -1;
            return;
        }
        if (this.spread.value) {
            this.trySpreadItems();
        }
        switch (this.redstone_state.value) {
            case OPERATE_REDSTONE_ON: {
                if (!this.powered.value) {
                    final NBTSerializable.Int progress = this.progress;
                    final NBTSerializable.Int max_progress = this.max_progress;
                    final int n = 0;
                    max_progress.value = n;
                    progress.value = n;
                    return;
                }
                break;
            }
            case OPERATE_REDSTONE_OFF: {
                if (this.powered.value) {
                    final NBTSerializable.Int progress2 = this.progress;
                    final NBTSerializable.Int max_progress2 = this.max_progress;
                    final int n2 = 0;
                    max_progress2.value = n2;
                    progress2.value = n2;
                    return;
                }
                break;
            }
            case OPERATE_REDSTONE_PULSE: {
                if (this.pulses.value == 0) {
                    final NBTSerializable.Int progress3 = this.progress;
                    final NBTSerializable.Int max_progress3 = this.max_progress;
                    final int n3 = 0;
                    max_progress3.value = n3;
                    progress3.value = n3;
                    return;
                }
                break;
            }
        }
        if (this.sticky.value) {
            for (int i = 0; i < this.contents.getSlots(); ++i) {
                final ItemStack stackInSlot = this.contents.getStackInSlot(i);
                if (StackHelper.isNonNull(stackInSlot) && StackHelper.getStacksize(stackInSlot) == 1 && stackInSlot.func_77976_d() > 1) {
                    this.progress.value = 0;
                    this.max_progress.value = 0;
                    return;
                }
            }
        }
        this.crafter.loadStacks((IItemHandler)this.contents);
        if (!recipe.func_77569_a((InventoryCrafting)this.crafter, this.field_145850_b)) {
            return;
        }
        final ItemStack craftingResult = recipe.func_77572_b((InventoryCrafting)this.crafter);
        if (StackHelper.isNull(craftingResult) || StackHelper.isNonNull(this.output.insertItem(0, craftingResult, true))) {
            this.max_progress.value = 0;
            this.progress.value = 0;
            return;
        }
        if (this.max_progress.value <= 0) {
            this.max_progress.value = StackHelper.getStacksize(craftingResult) * 4 * 5;
        }
        final NBTSerializable.Int progress4 = this.progress;
        progress4.value += 4;
        if (this.progress.value >= this.max_progress.value) {
            if (this.pulses.value > 0) {
                final NBTSerializable.Int pulses = this.pulses;
                --pulses.value;
            }
            this.progress.value = 0;
            this.output.insertItem(0, craftingResult, false);
            final ArrayAccess<ItemStack> remainingStacks = CompatHelper.getArray10List11(CompatHelper.getRemainingItems(this.crafter, this.field_145850_b));
            for (int j = 0; j < remainingStacks.length(); ++j) {
                final ItemStack curStack = this.crafter.func_70301_a(j);
                ItemStack remainStack = remainingStacks.get(j);
                if (StackHelper.isNonNull(curStack)) {
                    this.contents.extractItem(j, 1, false);
                }
                if (StackHelper.isNonNull(remainStack)) {
                    remainStack = this.contents.insertItem(j, remainStack, false);
                    if (StackHelper.isNonNull(remainStack)) {
                        this.extraStacks.addStack(remainStack);
                    }
                }
            }
        }
    }
    
    private void trySpreadItems() {
        final HashMultimap<ItemRef, Integer> slotMap = (HashMultimap<ItemRef, Integer>)HashMultimap.create();
        for (int i = 0; i < 9; ++i) {
            final ItemStack stackInSlot = this.contents.getStackInSlot(i);
            if (!StackHelper.isNull(stackInSlot)) {
                if (stackInSlot.func_77976_d() != 1) {
                    final ItemRef itemRef = ItemRef.wrap(stackInSlot);
                    if (itemRef != ItemRef.NULL) {
                        slotMap.put((Object)itemRef, (Object)i);
                    }
                }
            }
        }
        if (slotMap.isEmpty()) {
            return;
        }
        for (final ItemRef ref : slotMap.keySet()) {
            final Set<Integer> set = slotMap.get((Object)ref);
            if (set.size() <= 1) {
                continue;
            }
            int biggestSlot = -1;
            int biggestSize = -1;
            int smallestSlot = -1;
            int smallestSize = Integer.MAX_VALUE;
            for (final Integer slot : set) {
                final ItemStack stackInSlot2 = this.contents.getStackInSlot((int)slot);
                if (StackHelper.isNull(stackInSlot2)) {
                    continue;
                }
                final int stacksize = StackHelper.getStacksize(stackInSlot2);
                if (biggestSize < stacksize) {
                    biggestSize = stacksize;
                    biggestSlot = slot;
                }
                if (smallestSize <= stacksize) {
                    continue;
                }
                smallestSize = stacksize;
                smallestSlot = slot;
            }
            if (smallestSlot == biggestSlot) {
                continue;
            }
            final int t = biggestSize - smallestSize;
            if (t < 2) {
                continue;
            }
            final ItemStack smallestStack = this.contents.getStackInSlot(smallestSlot);
            final ItemStack biggestStack = this.contents.getStackInSlot(biggestSlot);
            if (!ItemHandlerHelper.canItemStacksStack(smallestStack, biggestStack)) {
                continue;
            }
            StackHelper.increase(smallestStack);
            StackHelper.decrease(biggestStack);
            this.func_70296_d();
        }
    }
    
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        final boolean wasPowered = this.powered.value;
        final boolean newPower = worldIn.func_175687_A(pos) > 0;
        if (newPower != wasPowered && (this.powered.value = newPower) && this.redstone_state.value == RedstoneState.OPERATE_REDSTONE_PULSE) {
            final NBTSerializable.Int pulses = this.pulses;
            ++pulses.value;
        }
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerAnalogCrafter(this, player);
    }
    
    public static class ContainerAnalogCrafter extends DynamicContainerTile
    {
        static final TByteObjectHashMap<float[]> side_colors;
        
        public ContainerAnalogCrafter(final TileAnalogCrafter tile, final EntityPlayer player) {
            super(tile);
            this.addTitle(Lang.getItemName(XU2Entries.analogCrafter.value));
            this.crop();
            final int u = this.height;
            final int l2 = 4;
            this.addWidget(new WidgetProgressArrowTimer(l2 + 54 + 4, u + 18) {
                @Override
                protected float getTime() {
                    return (float)tile.progress.value;
                }
                
                @Override
                protected float getMaxTime() {
                    return (float)tile.max_progress.value;
                }
            });
            this.addWidget(new WidgetSlotItemHandler((IItemHandler)tile.extractHandler, 0, l2 + 54 + 22 + 8, u + 18));
            this.addWidget(new WidgetRawData() {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeBytes(tile.slot_sides.array);
                }
                
                @Override
                public void handleDescriptionPacket(final XUPacketBuffer packet) {
                    packet.data.readBytes(tile.slot_sides.array);
                }
            });
            for (int y = 0; y < 3; ++y) {
                for (int x = 0; x < 3; ++x) {
                    final int i = x + y * 3;
                    this.addWidget(new WidgetSlotItemHandler(tile.contents, i, l2 + x * 18, u + y * 18) {
                        @Override
                        public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                            final float[] cols = (float[])ContainerAnalogCrafter.side_colors.get(tile.slot_sides.array[i]);
                            if (cols != null) {
                                GlStateManager.func_179131_c(cols[0], cols[1], cols[2], 1.0f);
                            }
                            super.renderBackground(manager, gui, guiLeft, guiTop);
                            if (cols != null) {
                                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                            }
                        }
                    });
                    final WidgetClickMCButtonChoices<Byte> button = new WidgetClickMCButtonChoices<Byte>(l2 + 8 + 54 + 22 + 8 + 18 + 18 * x, u + y * 18) {
                        @Override
                        protected void onSelectedServer(final Byte marker) {
                            tile.slot_sides.array[i] = marker;
                        }
                        
                        @Override
                        public Byte getSelectedValue() {
                            return tile.slot_sides.array[i];
                        }
                    };
                    button.addChoice((Byte)(-1), "x", Lang.translate("Disabled"));
                    for (final EnumFacing facing : EnumFacing.values()) {
                        button.addChoice((byte)facing.ordinal(), facing.func_176742_j().substring(0, 1).toLowerCase(Locale.ENGLISH), Lang.translate(StringHelper.capFirst(facing.func_176742_j()) + " Only"));
                    }
                    button.addChoice((Byte)7, "a", Lang.translate("Accessible from all Sides"));
                    this.addWidget(button);
                }
            }
            this.crop();
            final IWidget w;
            this.addWidget(w = new WidgetClickMCButtonBoolean.NBTBoolean(4, this.height + 4, tile.sticky, Lang.translate("Sticky"), Lang.translate("Keep at least one item in each slot (does not apply to items that do not stack)")));
            this.addWidget(new WidgetClickMCButtonBoolean.NBTBoolean(w.getX() + w.getW() + 4, this.height + 4, tile.spread, Lang.translate("Spread Items"), Lang.translate("Distribute input items evenly among existing stacks")));
            this.crop();
            this.addWidget(TileAdvInteractor.getRSWidget(4, this.height + 4, tile.redstone_state, tile.pulses));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
        
        static {
            (side_colors = new TByteObjectHashMap()).put((byte)(-1), (Object)new float[] { 0.7f, 0.7f, 0.7f });
            ContainerAnalogCrafter.side_colors.put((byte)7, (Object)new float[] { 1.0f, 1.0f, 1.0f });
            ContainerAnalogCrafter.side_colors.put((byte)0, (Object)new float[] { 1.0f, 0.7f, 1.0f });
            ContainerAnalogCrafter.side_colors.put((byte)1, (Object)new float[] { 0.7f, 1.0f, 1.0f });
            ContainerAnalogCrafter.side_colors.put((byte)2, (Object)new float[] { 1.0f, 0.7f, 0.7f });
            ContainerAnalogCrafter.side_colors.put((byte)3, (Object)new float[] { 0.7f, 0.7f, 1.0f });
            ContainerAnalogCrafter.side_colors.put((byte)4, (Object)new float[] { 0.7f, 1.0f, 0.7f });
            ContainerAnalogCrafter.side_colors.put((byte)5, (Object)new float[] { 1.0f, 1.0f, 0.7f });
        }
    }
}
