// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import java.util.Arrays;
import net.minecraft.util.text.TextComponentTranslation;
import com.buuz135.industrial.utils.ItemStackUtils;
import com.buuz135.industrial.proxy.client.ClientProxy;
import net.ndrei.teslacorelib.gui.ToggleButtonPiece;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.ndrei.teslacorelib.items.TeslaWrench;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import org.jetbrains.annotations.NotNull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import org.jetbrains.annotations.Nullable;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.client.infopiece.BlackHoleInfoPiece;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.ndrei.teslacorelib.gui.LockedInventoryTogglePiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import net.minecraft.nbt.NBTTagInt;
import net.minecraftforge.items.ItemStackHandler;
import javax.annotation.Nonnull;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.inventory.LockableItemHandler;
import com.buuz135.industrial.proxy.client.infopiece.IHasDisplayStack;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class BlackHoleUnitTile extends CustomSidedTileEntity implements IHasDisplayStack
{
    public static final String NBT_ITEMSTACK = "itemstack";
    public static final String NBT_AMOUNT = "amount";
    public static final String NBT_AMOUNT_LABEL = "label";
    public static final String NBT_META = "meta";
    public static final String NBT_ITEM_NBT = "stack_nbt";
    private LockableItemHandler inItems;
    private LockableItemHandler outItems;
    private ItemStack stack;
    private int amount;
    private int labelAmount;
    private BlackHoleHandler itemHandler;
    private boolean needsUpdate;
    
    public BlackHoleUnitTile() {
        super(BlackHoleUnitTile.class.getName().hashCode());
        this.itemHandler = new BlackHoleHandler(this);
        this.stack = ItemStack.field_190927_a;
        this.amount = 0;
        this.labelAmount = 0;
        this.needsUpdate = false;
    }
    
    protected void innerUpdate() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return;
        }
        this.inItems.setLocked(this.outItems.getLocked());
        this.inItems.setFilter(this.outItems.getFilter());
        if (this.getAmount() > 0) {
            final ItemStack stack = this.outItems.getStackInSlot(0);
            final int amountMissing = Math.min(this.getItemStack().func_77976_d() - stack.func_190916_E(), this.amount);
            if (amountMissing != 0) {
                this.amount -= amountMissing;
                final ItemStack output = this.getItemStack().func_77946_l();
                output.func_190920_e(stack.func_190916_E() + amountMissing);
                this.outItems.setStackInSlot(0, output);
            }
            if (!this.field_145850_b.field_72995_K && amountMissing != 0) {
                this.updateForLabel();
            }
        }
        else {
            this.stack = ItemStack.field_190927_a;
        }
        if (!this.field_145850_b.field_72995_K && this.needsUpdate && this.field_145850_b.func_82737_E() % 5L == 0L) {
            this.labelAmount = this.getAmount();
            this.partialSync("label", true);
            this.needsUpdate = false;
            if (this.getAmount() == 0) {
                this.updateItemStack();
            }
        }
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.inItems = new LockableItemHandler(1) {
            protected void onContentsChanged(final int slot) {
                final ItemStack in = BlackHoleUnitTile.this.inItems.getStackInSlot(0);
                if (in.func_190926_b()) {
                    return;
                }
                if (BlackHoleUnitTile.this.stack.func_190926_b()) {
                    BlackHoleUnitTile.this.stack = in;
                    BlackHoleUnitTile.this.amount = 0;
                    BlackHoleUnitTile.access$300(BlackHoleUnitTile.this);
                }
                BlackHoleUnitTile.this.amount += in.func_190916_E();
                BlackHoleUnitTile.this.inItems.setStackInSlot(0, ItemStack.field_190927_a);
                BlackHoleUnitTile.this.updateForLabel();
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.inItems, EnumDyeColor.BLUE, "Input items", new BoundingRectangle(16, 25, 18, 18)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return BlackHoleUnitTile.this.canInsertItem(stack);
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
            
            public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
                super.setStackInSlot(slot, stack);
            }
        });
        this.addInventoryToStorage((ItemStackHandler)this.inItems, "block_hole_in");
        this.outItems = new LockableItemHandler(1) {
            protected void onContentsChanged(final int slot) {
                BlackHoleUnitTile.this.updateForLabel();
                if (BlackHoleUnitTile.this.getItemStack().func_190926_b()) {
                    BlackHoleUnitTile.access$500(BlackHoleUnitTile.this);
                }
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.outItems, EnumDyeColor.ORANGE, "Output items", new BoundingRectangle(16, 61, 18, 18)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
            
            public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
                super.setStackInSlot(slot, stack);
            }
        });
        this.addInventoryToStorage((ItemStackHandler)this.outItems, "black_hole_out");
        this.registerSyncIntPart("amount", nbtTagInt -> this.amount = nbtTagInt.func_150287_d(), () -> new NBTTagInt(this.amount), SyncProviderLevel.TICK_ONLY);
        this.registerSyncIntPart("label", nbtTagInt -> this.labelAmount = nbtTagInt.func_150287_d(), () -> new NBTTagInt(this.labelAmount), SyncProviderLevel.TICK);
    }
    
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> list = super.getGuiContainerPieces(container);
        list.add((IGuiContainerPiece)new LockedInventoryTogglePiece(45, 83, (SidedTileEntity)this, EnumDyeColor.ORANGE));
        list.add((IGuiContainerPiece)new BlackHoleInfoPiece(this, 44, 25));
        list.add((IGuiContainerPiece)new TransferActionButton(136, 84, 13, 13, 0, new ItemStack(Items.field_185165_cW), "FILL_PLAYER", "fill"));
        list.add((IGuiContainerPiece)new TransferActionButton(154, 84, 13, 13, 0, new ItemStack(Items.field_151054_z), "EMPTY_PLAYER", "empty"));
        return list;
    }
    
    @Nullable
    protected SimpleNBTMessage processClientMessage(@Nullable final String messageType, @Nullable final EntityPlayerMP player, @NotNull final NBTTagCompound compound) {
        if (player != null && messageType != null) {
            if (messageType.equalsIgnoreCase("FILL_PLAYER")) {
                final int maxStack = this.stack.func_77976_d();
                for (ItemStack stack = this.itemHandler.extractItem(0, maxStack, true); !stack.func_190926_b() && player.field_71071_by.func_70441_a(stack); stack = this.itemHandler.extractItem(0, maxStack, true)) {
                    this.itemHandler.extractItem(0, maxStack, false);
                }
                this.forceSync();
            }
            if (messageType.equalsIgnoreCase("EMPTY_PLAYER")) {
                for (final ItemStack itemStack : player.field_71071_by.field_70462_a) {
                    if (!itemStack.func_190926_b() && this.itemHandler.insertItem(0, itemStack, true).func_190926_b()) {
                        this.itemHandler.insertItem(0, itemStack.func_77946_l(), false);
                        itemStack.func_190920_e(0);
                    }
                }
                this.forceSync();
            }
        }
        return super.processClientMessage(messageType, player, compound);
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound tagCompound = super.func_189515_b(compound);
        tagCompound.func_74778_a("itemstack", this.stack.func_77973_b().getRegistryName().toString());
        tagCompound.func_74768_a("amount", this.amount);
        tagCompound.func_74768_a("meta", this.stack.func_77960_j());
        tagCompound.func_74782_a("stack_nbt", (NBTBase)(this.stack.func_77942_o() ? this.stack.func_77978_p() : new NBTTagCompound()));
        return tagCompound;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        if (!compound.func_74764_b("itemstack")) {
            this.stack = ItemStack.field_190927_a;
        }
        else {
            final Item item = Item.func_111206_d(compound.func_74779_i("itemstack"));
            if (item != null) {
                this.stack = new ItemStack(item, 1, compound.func_74762_e("meta"));
                final NBTTagCompound nbttag = compound.func_74775_l("stack_nbt");
                if (!nbttag.func_82582_d()) {
                    this.stack.func_77982_d(nbttag);
                }
            }
        }
        if (!compound.func_74764_b("amount")) {
            this.amount = 0;
        }
        else {
            this.amount = compound.func_74762_e("amount");
        }
    }
    
    public boolean canInsertItem(final ItemStack stack) {
        if (2147483647L < stack.func_190916_E() + (long)this.getAmount()) {
            return false;
        }
        if (this.inItems.getLocked()) {
            return this.inItems.canInsertItem(0, stack);
        }
        return this.stack.func_190926_b() || (stack.func_77969_a(this.stack) && stack.func_77942_o() == this.stack.func_77942_o() && (!stack.func_77942_o() || !this.stack.func_77942_o() || stack.func_77978_p().equals((Object)this.stack.func_77978_p())));
    }
    
    public void setStack(final ItemStack stack) {
        this.stack = stack;
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.outItems.getLocked() ? this.outItems.getFilterStack(0) : (this.stack.func_190926_b() ? this.outItems.getStackInSlot(0) : this.stack);
    }
    
    @Override
    public int getAmount() {
        return this.amount + (this.outItems.getStackInSlot(0).func_190926_b() ? 0 : this.outItems.getStackInSlot(0).func_190916_E());
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    @Override
    public String getDisplayNameUnlocalized() {
        return this.getItemStack().func_77977_a().endsWith(".name") ? this.getItemStack().func_77977_a() : (this.getItemStack().func_77977_a() + ".name");
    }
    
    @Override
    public int getDisplayAmount() {
        return this.labelAmount;
    }
    
    private void updateForLabel() {
        this.needsUpdate = true;
    }
    
    private void updateItemStack() {
        this.forceSync();
    }
    
    @NotNull
    public EnumActionResult onWrenchUse(@NotNull final TeslaWrench wrench, @NotNull final EntityPlayer player, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final EnumHand hand, @NotNull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.PASS;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability != null && (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing));
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean getAllowRedstoneControl() {
        return false;
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return false;
    }
    
    static /* synthetic */ void access$300(final BlackHoleUnitTile x0) {
        x0.forceSync();
    }
    
    static /* synthetic */ void access$500(final BlackHoleUnitTile x0) {
        x0.forceSync();
    }
    
    private class BlackHoleHandler implements IItemHandler
    {
        private BlackHoleUnitTile tile;
        
        public BlackHoleHandler(final BlackHoleUnitTile tile) {
            this.tile = tile;
        }
        
        public int getSlots() {
            return 1;
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            final ItemStack stack = this.tile.getItemStack().func_77946_l();
            stack.func_190920_e(this.tile.getAmount());
            return stack;
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            if (this.tile.canInsertItem(stack)) {
                return BlackHoleUnitTile.this.inItems.insertItem(0, stack, simulate);
            }
            return stack;
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            if (amount == 0) {
                return ItemStack.field_190927_a;
            }
            final ItemStack existing = this.tile.getItemStack().func_77946_l();
            if (existing.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            if (this.tile.getAmount() <= amount) {
                final int newAmount = this.tile.getAmount();
                if (!simulate) {
                    this.tile.setAmount(0);
                    BlackHoleUnitTile.this.outItems.setStackInSlot(0, ItemStack.field_190927_a);
                    BlackHoleUnitTile.this.updateForLabel();
                    BlackHoleUnitTile.this.updateItemStack();
                }
                return ItemHandlerHelper.copyStackWithSize(existing, newAmount);
            }
            if (!simulate) {
                this.tile.setAmount(this.tile.amount - amount);
                BlackHoleUnitTile.this.updateForLabel();
            }
            return ItemHandlerHelper.copyStackWithSize(existing, amount);
        }
        
        public int getSlotLimit(final int slot) {
            return Integer.MAX_VALUE;
        }
    }
    
    private class TransferActionButton extends ToggleButtonPiece
    {
        private final ItemStack display;
        private final String nbtmsg;
        private final String displayName;
        
        public TransferActionButton(final int left, final int top, final int width, final int height, final int hoverOffset, final ItemStack display, final String nbtmsg, final String displayName) {
            super(left, top, width, height, hoverOffset);
            this.display = display;
            this.nbtmsg = nbtmsg;
            this.displayName = displayName;
        }
        
        protected void renderState(final BasicTeslaGuiContainer container, final int state, final BoundingRectangle box) {
        }
        
        public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
            super.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
            container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
            container.drawTexturedRect(this.getLeft() - 1, this.getTop() - 1, 49, 56, 16, 16);
            ItemStackUtils.renderItemIntoGUI(this.display, this.getLeft() + guiX - 2, this.getTop() + guiY - 2, 9);
        }
        
        protected void clicked() {
            BlackHoleUnitTile.this.sendToServer(BlackHoleUnitTile.this.setupSpecialNBTMessage(this.nbtmsg));
        }
        
        @NotNull
        protected List<String> getStateToolTip(final int state) {
            return Arrays.asList(new TextComponentTranslation("text.industrialforegoing.button.blackhole." + this.displayName, new Object[0]).func_150254_d());
        }
    }
}
