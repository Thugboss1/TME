// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import com.rwtema.extrautils2.gui.backend.WidgetSlotGhost;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetTextTranslate;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.tile.RedstoneState;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.itemhandler.ConcatItemHandler;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.itemhandler.PublicWrapper;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import com.rwtema.extrautils2.tile.TileAdvInteractor;

public class TileGrouper extends TileAdvInteractor implements IDynamicHandler, ITickable
{
    private static final int SLOT_COUNT = 9;
    private XUTileItemStackHandler ghostSlots;
    private XUTileItemStackHandler inputs;
    private XUTileItemStackHandler outputs;
    private NBTSerializable.NBTEnum<State> state;
    private IItemHandler handler;
    
    public TileGrouper() {
        this.ghostSlots = this.registerNBT("ghost_stacks", new XUTileItemStackHandler(9, this));
        this.inputs = this.registerNBT("inputs", new XUTileItemStackHandler(9, (XUTile)this) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                final ItemStack ghostStack = TileGrouper.this.ghostSlots.getStackInSlot(slot);
                if (StackHelper.isEmpty(ghostStack) || !ItemHandlerHelper.canItemStacksStackRelaxed(stack, ghostStack)) {
                    return 0;
                }
                return super.getStackLimit(slot, stack);
            }
        });
        this.outputs = this.registerNBT("outputs", new XUTileItemStackHandler(9, this));
        this.state = this.registerNBT("state", new NBTSerializable.NBTEnum<State>(State.INSERTION));
        this.handler = (IItemHandler)new ConcatItemHandler(new IItemHandler[] { (IItemHandler)new PublicWrapper.Insert((IItemHandlerModifiable)this.inputs), (IItemHandler)new PublicWrapper.Extract((IItemHandlerModifiable)this.outputs) {
                @ItemStackNonNull
                @Override
                public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                    if (TileGrouper.this.state.value != State.EXTRACTION) {
                        return StackHelper.empty();
                    }
                    final ItemStack stack = this.handler.extractItem(slot, amount, simulate);
                    if (!simulate) {
                        for (int i = 0; i < TileGrouper.this.outputs.getSlots(); ++i) {
                            if (!StackHelper.isEmpty(TileGrouper.this.outputs.getStackInSlot(i))) {
                                return stack;
                            }
                        }
                        TileGrouper.this.cooldown.value = 20;
                        TileGrouper.this.state.value = State.INSERTION;
                    }
                    return stack;
                }
            } });
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerGrouper(this, player);
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return InventoryHelper.getItemHandlerIterator((IItemHandler)this.inputs, (IItemHandler)this.outputs);
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.handler;
    }
    
    @Override
    protected boolean operate() {
        if (this.state.value == State.INSERTION) {
            boolean flag = false;
            for (int i = 0; i < 9; ++i) {
                final ItemStack ghostStack = this.ghostSlots.getStackInSlot(i);
                final int stacksize = StackHelper.getStacksize(ghostStack);
                flag = (flag || stacksize > 0);
                if (stacksize > 0 && (StackHelper.getStacksize(this.inputs.getStackInSlot(i)) < stacksize || !ItemHandlerHelper.canItemStacksStackRelaxed(this.inputs.getStackInSlot(i), ghostStack))) {
                    if (this.redstone_state.value == RedstoneState.OPERATE_REDSTONE_PULSE) {
                        final NBTSerializable.Int pulses = this.pulses;
                        ++pulses.value;
                    }
                    return false;
                }
            }
            for (int i = 0; i < 9; ++i) {
                final int stacksize2 = StackHelper.getStacksize(this.ghostSlots.getStackInSlot(i));
                this.outputs.insertItem(i, this.inputs.extractItem(i, stacksize2, false), false);
            }
            this.state.value = State.EXTRACTION;
        }
        else {
            for (int j = 0; j < 9; ++j) {
                if (!StackHelper.isEmpty(this.outputs.getStackInSlot(j))) {
                    return false;
                }
            }
            this.state.value = State.INSERTION;
        }
        return true;
    }
    
    enum State
    {
        INSERTION, 
        EXTRACTION;
    }
    
    public static class ContainerGrouper extends DynamicContainerTile
    {
        public ContainerGrouper(final TileGrouper tileGrouper, final EntityPlayer player) {
            super(tileGrouper);
            this.addTitle(tileGrouper);
            this.crop();
            this.addWidget(new WidgetTextTranslate(4, this.height, Lang.translate("Input Inventory"), 162));
            this.crop();
            for (int i = 0; i < 9; ++i) {
                this.addWidget(new WidgetSlotItemHandler(tileGrouper.inputs, i, 76 + (9 + 18 * i - 81), this.height) {
                    @Override
                    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                        if (this.func_75216_d()) {
                            final ItemStack ghostStack = tileGrouper.ghostSlots.getStackInSlot(this.index);
                            if (StackHelper.isEmpty(ghostStack) || !ItemHandlerHelper.canItemStacksStackRelaxed(this.func_75211_c(), ghostStack)) {
                                GlStateManager.func_179124_c(1.0f, 0.0f, 0.0f);
                            }
                        }
                        else {
                            final ItemStack ghostStack = tileGrouper.ghostSlots.getStackInSlot(this.index);
                            if (StackHelper.isEmpty(ghostStack)) {
                                GlStateManager.func_179124_c(0.5f, 0.5f, 0.5f);
                            }
                        }
                        super.renderBackground(manager, gui, guiLeft, guiTop);
                        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                    }
                });
            }
            this.crop();
            this.addWidget(new WidgetTextTranslate(4, this.height, Lang.translate("Required Items"), 162));
            this.crop();
            for (int i = 0; i < 9; ++i) {
                this.addWidget(new WidgetSlotGhost(tileGrouper.ghostSlots, i, 76 + (9 + 18 * i - 81), this.height) {
                    @Override
                    public void func_75215_d(final ItemStack stack) {
                        ((IItemHandlerModifiable)this.getItemHandler()).setStackInSlot(this.index, StackHelper.safeCopy(stack));
                        this.func_75218_e();
                    }
                });
            }
            this.crop();
            this.addWidget(new WidgetTextTranslate(4, this.height, Lang.translate("Output Inventory"), 162));
            this.crop();
            for (int i = 0; i < 9; ++i) {
                this.addWidget(new WidgetSlotItemHandler(tileGrouper.outputs, i, 76 + (9 + 18 * i - 81), this.height) {
                    public boolean func_75214_a(@Nonnull final ItemStack stack) {
                        return false;
                    }
                    
                    @Override
                    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                        if (!this.func_75216_d()) {
                            final ItemStack ghostStack = tileGrouper.ghostSlots.getStackInSlot(this.index);
                            if (StackHelper.isEmpty(ghostStack)) {
                                GlStateManager.func_179124_c(0.5f, 0.5f, 0.5f);
                            }
                        }
                        super.renderBackground(manager, gui, guiLeft, guiTop);
                        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                    }
                });
            }
            this.crop();
            this.addWidget(tileGrouper.upgrades.getSpeedUpgradeSlot(63, this.height + 4));
            this.addWidget(TileAdvInteractor.getRSWidget(89, this.height + 4, tileGrouper.redstone_state, tileGrouper.pulses));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
