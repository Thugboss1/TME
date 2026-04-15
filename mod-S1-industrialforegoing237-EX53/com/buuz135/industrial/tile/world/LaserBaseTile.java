// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.WeightedRandom;
import com.buuz135.industrial.proxy.BlockRegistry;
import com.buuz135.industrial.api.recipe.LaserDrillEntry;
import com.buuz135.industrial.utils.ItemStackWeightedItem;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import net.minecraft.nbt.NBTTagCompound;
import com.buuz135.industrial.proxy.client.infopiece.TextInfoPiece;
import net.minecraft.client.gui.GuiScreen;
import net.ndrei.teslacorelib.TeslaCoreLib;
import com.buuz135.industrial.proxy.client.infopiece.ArrowInfoPiece;
import com.buuz135.industrial.proxy.client.infopiece.LaserBaseInfoPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.item.LaserLensItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import net.minecraft.nbt.NBTTagInt;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.proxy.client.infopiece.IHasDisplayString;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class LaserBaseTile extends CustomSidedTileEntity implements IHasDisplayString
{
    private static String NBT_CURRENT;
    private int depth;
    private int currentWork;
    private ItemStackHandler outItems;
    private ItemStackHandler lensItems;
    
    public LaserBaseTile() {
        super(LaserBaseTile.class.getName().hashCode());
        this.currentWork = 0;
        this.depth = 0;
        this.registerSyncIntPart("Depth", nbtTagInt -> this.depth = nbtTagInt.func_150287_d(), () -> new NBTTagInt(this.depth), SyncProviderLevel.GUI);
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.lensItems = new ItemStackHandler(6) {
            protected void onContentsChanged(final int slot) {
                LaserBaseTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.lensItems, EnumDyeColor.GREEN, "Lens items", 36, 25, 2, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return stack.func_77973_b() instanceof LaserLensItem;
            }
            
            public boolean canExtractItem(final int slot) {
                return super.canExtractItem(slot);
            }
        });
        this.addInventoryToStorage(this.lensItems, "lensItems");
        this.outItems = new ItemStackHandler(18) {
            protected void onContentsChanged(final int slot) {
                LaserBaseTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outItems, EnumDyeColor.ORANGE, "Output items", 78, 25, 6, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outItems, "outItems");
        this.registerSyncIntPart(LaserBaseTile.NBT_CURRENT, nbtTagInt -> this.currentWork = nbtTagInt.func_150287_d(), () -> new NBTTagInt(this.currentWork), SyncProviderLevel.GUI);
    }
    
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
        pieces.add((IGuiContainerPiece)new LaserBaseInfoPiece(this, 10, 25));
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(153, 85, 1, 104, "text.industrialforegoing.button.increase_depth") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    if (GuiScreen.func_146272_n()) {
                        LaserBaseTile.this.sendToServer(LaserBaseTile.this.setupSpecialNBTMessage("DEPTH_INCREASE_10"));
                    }
                    else {
                        LaserBaseTile.this.sendToServer(LaserBaseTile.this.setupSpecialNBTMessage("DEPTH_INCREASE"));
                    }
                }
            }
        });
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(117, 85, 16, 104, "text.industrialforegoing.button.decrease_depth") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    if (GuiScreen.func_146272_n()) {
                        LaserBaseTile.this.sendToServer(LaserBaseTile.this.setupSpecialNBTMessage("DEPTH_DECREASE_10"));
                    }
                    else {
                        LaserBaseTile.this.sendToServer(LaserBaseTile.this.setupSpecialNBTMessage("DEPTH_DECREASE"));
                    }
                }
            }
        });
        pieces.add((IGuiContainerPiece)new TextInfoPiece(this, 1, 132, 87));
        return pieces;
    }
    
    @Nullable
    protected SimpleNBTMessage processClientMessage(final String messageType, final NBTTagCompound compound) {
        super.processClientMessage(messageType, compound);
        if (messageType.equals("DEPTH_INCREASE_10")) {
            this.depth = Math.min(this.depth + 10, 255);
            this.partialSync("Depth", true);
        }
        if (messageType.equals("DEPTH_INCREASE")) {
            this.depth = Math.min(this.depth + 1, 255);
            this.partialSync("Depth", true);
        }
        if (messageType.equals("DEPTH_DECREASE_10")) {
            this.depth = Math.max(this.depth - 10, 0);
            this.partialSync("Depth", true);
        }
        if (messageType.equals("DEPTH_DECREASE")) {
            this.depth = Math.max(this.depth - 1, 0);
            this.partialSync("Depth", true);
        }
        return null;
    }
    
    protected void innerUpdate() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.currentWork >= this.getMaxWork()) {
            final List<ItemStackWeightedItem> items = new ArrayList<ItemStackWeightedItem>();
            LaserDrillEntry.LASER_DRILL_ENTRIES[this.depth].forEach(entry -> {
                if ((entry.getWhitelist().isEmpty() || entry.getWhitelist().contains(this.func_145831_w().func_180494_b(this.func_174877_v()))) && !entry.getBlacklist().contains(this.func_145831_w().func_180494_b(this.func_174877_v()))) {
                    int increase = 0;
                    for (int i = 0; i < this.lensItems.getSlots(); ++i) {
                        if (!this.lensItems.getStackInSlot(i).func_190926_b() && this.lensItems.getStackInSlot(i).func_77960_j() == entry.getLaserMeta() && this.lensItems.getStackInSlot(i).func_77973_b() instanceof LaserLensItem) {
                            if (((LaserLensItem)this.lensItems.getStackInSlot(i).func_77973_b()).isInverted()) {
                                increase -= BlockRegistry.laserBaseBlock.getLenseChanceIncrease();
                            }
                            else {
                                increase += BlockRegistry.laserBaseBlock.getLenseChanceIncrease();
                            }
                        }
                    }
                    items.add(new ItemStackWeightedItem(entry.getStack(), entry.getWeight() + increase));
                }
                return;
            });
            if (!items.isEmpty()) {
                final ItemStack stack = ((ItemStackWeightedItem)WeightedRandom.func_76271_a(this.field_145850_b.field_73012_v, (List)items)).getStack().func_77946_l();
                if (ItemHandlerHelper.insertItem((IItemHandler)this.outItems, stack, true).func_190926_b()) {
                    ItemHandlerHelper.insertItem((IItemHandler)this.outItems, stack, false);
                }
            }
            this.currentWork = 0;
        }
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.currentWork = 0;
        this.depth = 0;
        if (compound.func_74764_b(LaserBaseTile.NBT_CURRENT)) {
            this.currentWork = compound.func_74762_e(LaserBaseTile.NBT_CURRENT);
        }
        if (compound.func_74764_b("Depth")) {
            this.depth = compound.func_74762_e("Depth");
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74768_a(LaserBaseTile.NBT_CURRENT, this.currentWork);
        compound.func_74768_a("Depth", this.depth);
        return super.func_189515_b(compound);
    }
    
    public int getCurrentWork() {
        return this.currentWork;
    }
    
    public int getDepth() {
        return this.depth;
    }
    
    public int getMaxWork() {
        return BlockRegistry.laserBaseBlock.getWorkNeeded();
    }
    
    public void increaseWork() {
        ++this.currentWork;
        this.partialSync(LaserBaseTile.NBT_CURRENT, true);
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return false;
    }
    
    protected boolean getShowRedstoneControlPiece() {
        return false;
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    @Override
    public String getString(final int id) {
        return "" + TextFormatting.DARK_GRAY + this.getDepth();
    }
    
    static {
        LaserBaseTile.NBT_CURRENT = "currentWork";
    }
}
