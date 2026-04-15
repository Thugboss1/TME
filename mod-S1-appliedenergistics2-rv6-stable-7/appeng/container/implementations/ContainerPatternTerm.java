// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraftforge.items.wrapper.PlayerInvWrapper;
import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IMEMonitor;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.MachineSource;
import appeng.util.item.AEItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.InventoryCraftResult;
import appeng.items.storage.ItemViewCell;
import appeng.api.config.Actionable;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.container.ContainerNull;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.data.IAEItemStack;
import appeng.util.InventoryAdaptor;
import appeng.util.inv.AdaptorItemHandler;
import appeng.util.inv.WrapperCursorItemHandler;
import appeng.core.sync.packets.PacketPatternSlot;
import appeng.util.Platform;
import appeng.api.definitions.IDefinitions;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.AEApi;
import appeng.util.inv.InvOperation;
import net.minecraft.world.World;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import appeng.container.slot.SlotPatternOutputs;
import appeng.api.storage.IStorageMonitorable;
import net.minecraft.inventory.Slot;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import net.minecraft.item.crafting.IRecipe;
import appeng.container.slot.SlotRestrictedInput;
import appeng.container.slot.SlotPatternTerm;
import appeng.container.slot.OptionalSlotFake;
import appeng.container.slot.SlotFakeCraftingMatrix;
import net.minecraftforge.items.IItemHandler;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.parts.reporting.PartPatternTerminal;
import appeng.helpers.IContainerCraftingPacket;
import appeng.container.slot.IOptionalSlotHost;
import appeng.util.inv.IAEAppEngInventory;

public class ContainerPatternTerm extends ContainerMEMonitorable implements IAEAppEngInventory, IOptionalSlotHost, IContainerCraftingPacket
{
    private final PartPatternTerminal patternTerminal;
    private final AppEngInternalInventory cOut;
    private final IItemHandler crafting;
    private final SlotFakeCraftingMatrix[] craftingSlots;
    private final OptionalSlotFake[] outputSlots;
    private final SlotPatternTerm craftSlot;
    private final SlotRestrictedInput patternSlotIN;
    private final SlotRestrictedInput patternSlotOUT;
    private IRecipe currentRecipe;
    @GuiSync(97)
    public boolean craftingMode;
    @GuiSync(96)
    public boolean substitute;
    
    public ContainerPatternTerm(final InventoryPlayer ip, final ITerminalHost monitorable) {
        super(ip, monitorable, false);
        this.cOut = new AppEngInternalInventory(null, 1);
        this.craftingSlots = new SlotFakeCraftingMatrix[9];
        this.outputSlots = new OptionalSlotFake[3];
        this.craftingMode = true;
        this.substitute = false;
        this.patternTerminal = (PartPatternTerminal)monitorable;
        final IItemHandler patternInv = this.getPatternTerminal().getInventoryByName("pattern");
        final IItemHandler output = this.getPatternTerminal().getInventoryByName("output");
        this.crafting = this.getPatternTerminal().getInventoryByName("crafting");
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                this.func_75146_a(this.craftingSlots[x + y * 3] = new SlotFakeCraftingMatrix(this.crafting, x + y * 3, 18 + x * 18, -76 + y * 18));
            }
        }
        this.func_75146_a(this.craftSlot = new SlotPatternTerm(ip.field_70458_d, this.getActionSource(), this.getPowerSource(), monitorable, this.crafting, patternInv, (IItemHandler)this.cOut, 110, -58, this, 2, this));
        this.craftSlot.setIIcon(-1);
        for (int y = 0; y < 3; ++y) {
            this.func_75146_a(this.outputSlots[y] = new SlotPatternOutputs(output, this, y, 110, -76 + y * 18, 0, 0, 1));
            this.outputSlots[y].setRenderDisabled(false);
            this.outputSlots[y].setIIcon(-1);
        }
        this.func_75146_a(this.patternSlotIN = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.BLANK_PATTERN, patternInv, 0, 147, -81, this.getInventoryPlayer()));
        this.func_75146_a(this.patternSlotOUT = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.ENCODED_PATTERN, patternInv, 1, 147, -38, this.getInventoryPlayer()));
        this.patternSlotOUT.setStackLimit(1);
        this.bindPlayerInventory(ip, 0, 0);
        this.updateOrderOfOutputSlots();
    }
    
    private void updateOrderOfOutputSlots() {
        if (!this.isCraftingMode()) {
            this.craftSlot.field_75223_e = -9000;
            for (int y = 0; y < 3; ++y) {
                this.outputSlots[y].field_75223_e = this.outputSlots[y].getX();
            }
        }
        else {
            this.craftSlot.field_75223_e = this.craftSlot.getX();
            for (int y = 0; y < 3; ++y) {
                this.outputSlots[y].field_75223_e = -9000;
            }
        }
    }
    
    public void func_75141_a(final int slotID, final ItemStack stack) {
        super.func_75141_a(slotID, stack);
        this.getAndUpdateOutput();
    }
    
    private ItemStack getAndUpdateOutput() {
        final World world = this.getPlayerInv().field_70458_d.field_70170_p;
        final InventoryCrafting ic = new InventoryCrafting((Container)this, 3, 3);
        for (int x = 0; x < ic.func_70302_i_(); ++x) {
            ic.func_70299_a(x, this.crafting.getStackInSlot(x));
        }
        if (this.currentRecipe == null || !this.currentRecipe.func_77569_a(ic, world)) {
            this.currentRecipe = CraftingManager.func_192413_b(ic, world);
        }
        ItemStack is;
        if (this.currentRecipe == null) {
            is = ItemStack.field_190927_a;
        }
        else {
            is = this.currentRecipe.func_77572_b(ic);
        }
        this.cOut.setStackInSlot(0, is);
        return is;
    }
    
    @Override
    public void saveChanges() {
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
    }
    
    public void encode() {
        ItemStack output = this.patternSlotOUT.func_75211_c();
        final ItemStack[] in = this.getInputs();
        final ItemStack[] out = this.getOutputs();
        if (in == null || out == null) {
            return;
        }
        if (!output.func_190926_b() && !this.isPattern(output)) {
            return;
        }
        if (output.func_190926_b()) {
            output = this.patternSlotIN.func_75211_c();
            if (output.func_190926_b() || !this.isPattern(output)) {
                return;
            }
            output.func_190920_e(output.func_190916_E() - 1);
            if (output.func_190916_E() == 0) {
                this.patternSlotIN.func_75215_d(ItemStack.field_190927_a);
            }
            final Optional<ItemStack> maybePattern = AEApi.instance().definitions().items().encodedPattern().maybeStack(1);
            if (maybePattern.isPresent()) {
                output = maybePattern.get();
                this.patternSlotOUT.func_75215_d(output);
            }
        }
        final NBTTagCompound encodedValue = new NBTTagCompound();
        final NBTTagList tagIn = new NBTTagList();
        final NBTTagList tagOut = new NBTTagList();
        for (final ItemStack i : in) {
            tagIn.func_74742_a(this.createItemTag(i));
        }
        for (final ItemStack i : out) {
            tagOut.func_74742_a(this.createItemTag(i));
        }
        encodedValue.func_74782_a("in", (NBTBase)tagIn);
        encodedValue.func_74782_a("out", (NBTBase)tagOut);
        encodedValue.func_74757_a("crafting", this.isCraftingMode());
        encodedValue.func_74757_a("substitute", this.isSubstitute());
        output.func_77982_d(encodedValue);
    }
    
    private ItemStack[] getInputs() {
        final ItemStack[] input = new ItemStack[9];
        boolean hasValue = false;
        for (int x = 0; x < this.craftingSlots.length; ++x) {
            input[x] = this.craftingSlots[x].func_75211_c();
            if (!input[x].func_190926_b()) {
                hasValue = true;
            }
        }
        if (hasValue) {
            return input;
        }
        return null;
    }
    
    private ItemStack[] getOutputs() {
        if (this.isCraftingMode()) {
            final ItemStack out = this.getAndUpdateOutput();
            if (!out.func_190926_b() && out.func_190916_E() > 0) {
                return new ItemStack[] { out };
            }
        }
        else {
            final List<ItemStack> list = new ArrayList<ItemStack>(3);
            boolean hasValue = false;
            for (final OptionalSlotFake outputSlot : this.outputSlots) {
                final ItemStack out2 = outputSlot.func_75211_c();
                if (!out2.func_190926_b() && out2.func_190916_E() > 0) {
                    list.add(out2);
                    hasValue = true;
                }
            }
            if (hasValue) {
                return list.toArray(new ItemStack[list.size()]);
            }
        }
        return null;
    }
    
    private boolean isPattern(final ItemStack output) {
        if (output.func_190926_b()) {
            return false;
        }
        final IDefinitions definitions = AEApi.instance().definitions();
        boolean isPattern = definitions.items().encodedPattern().isSameAs(output);
        isPattern |= definitions.materials().blankPattern().isSameAs(output);
        return isPattern;
    }
    
    private NBTBase createItemTag(final ItemStack i) {
        final NBTTagCompound c = new NBTTagCompound();
        if (!i.func_190926_b()) {
            i.func_77955_b(c);
        }
        return (NBTBase)c;
    }
    
    @Override
    public boolean isSlotEnabled(final int idx) {
        if (idx == 1) {
            return Platform.isServer() ? (!this.getPatternTerminal().isCraftingRecipe()) : (!this.isCraftingMode());
        }
        return idx == 2 && (Platform.isServer() ? this.getPatternTerminal().isCraftingRecipe() : this.isCraftingMode());
    }
    
    public void craftOrGetItem(final PacketPatternSlot packetPatternSlot) {
        if (packetPatternSlot.slotItem != null && this.getCellInventory() != null) {
            final IAEItemStack out = packetPatternSlot.slotItem.copy();
            InventoryAdaptor inv = new AdaptorItemHandler((IItemHandler)new WrapperCursorItemHandler(this.getPlayerInv().field_70458_d.field_71071_by));
            final InventoryAdaptor playerInv = InventoryAdaptor.getAdaptor(this.getPlayerInv().field_70458_d);
            if (packetPatternSlot.shift) {
                inv = playerInv;
            }
            if (!inv.simulateAdd(out.createItemStack()).func_190926_b()) {
                return;
            }
            final IAEItemStack extracted = Platform.poweredExtraction(this.getPowerSource(), this.getCellInventory(), out, this.getActionSource());
            final EntityPlayer p = this.getPlayerInv().field_70458_d;
            if (extracted != null) {
                inv.addItems(extracted.createItemStack());
                if (p instanceof EntityPlayerMP) {
                    this.updateHeld((EntityPlayerMP)p);
                }
                this.func_75142_b();
                return;
            }
            final InventoryCrafting ic = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
            final InventoryCrafting real = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
            for (int x = 0; x < 9; ++x) {
                ic.func_70299_a(x, (packetPatternSlot.pattern[x] == null) ? ItemStack.field_190927_a : packetPatternSlot.pattern[x].createItemStack());
            }
            final IRecipe r = CraftingManager.func_192413_b(ic, p.field_70170_p);
            if (r == null) {
                return;
            }
            final IMEMonitor<IAEItemStack> storage = this.getPatternTerminal().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            final IItemList<IAEItemStack> all = storage.getStorageList();
            final ItemStack is = r.func_77572_b(ic);
            for (int x2 = 0; x2 < ic.func_70302_i_(); ++x2) {
                if (!ic.func_70301_a(x2).func_190926_b()) {
                    final ItemStack pulled = Platform.extractItemsByRecipe(this.getPowerSource(), this.getActionSource(), storage, p.field_70170_p, r, is, ic, ic.func_70301_a(x2), x2, all, Actionable.MODULATE, ItemViewCell.createFilter(this.getViewCells()));
                    real.func_70299_a(x2, pulled);
                }
            }
            final IRecipe rr = CraftingManager.func_192413_b(real, p.field_70170_p);
            if (rr == r && Platform.itemComparisons().isSameItem(rr.func_77572_b(real), is)) {
                final InventoryCraftResult craftingResult = new InventoryCraftResult();
                craftingResult.func_193056_a(rr);
                final SlotCrafting sc = new SlotCrafting(p, real, (IInventory)craftingResult, 0, 0, 0);
                sc.func_190901_a(p, is);
                for (int x3 = 0; x3 < real.func_70302_i_(); ++x3) {
                    final ItemStack failed = playerInv.addItems(real.func_70301_a(x3));
                    if (!failed.func_190926_b()) {
                        p.func_71019_a(failed, false);
                    }
                }
                inv.addItems(is);
                if (p instanceof EntityPlayerMP) {
                    this.updateHeld((EntityPlayerMP)p);
                }
                this.func_75142_b();
            }
            else {
                for (int x4 = 0; x4 < real.func_70302_i_(); ++x4) {
                    final ItemStack failed2 = real.func_70301_a(x4);
                    if (!failed2.func_190926_b()) {
                        this.getCellInventory().injectItems(AEItemStack.fromItemStack(failed2), Actionable.MODULATE, new MachineSource(this.getPatternTerminal()));
                    }
                }
            }
        }
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        if (Platform.isServer()) {
            if (this.isCraftingMode() != this.getPatternTerminal().isCraftingRecipe()) {
                this.setCraftingMode(this.getPatternTerminal().isCraftingRecipe());
                this.updateOrderOfOutputSlots();
            }
            this.substitute = this.patternTerminal.isSubstitution();
        }
    }
    
    @Override
    public void onUpdate(final String field, final Object oldValue, final Object newValue) {
        super.onUpdate(field, oldValue, newValue);
        if (field.equals("craftingMode")) {
            this.getAndUpdateOutput();
            this.updateOrderOfOutputSlots();
        }
    }
    
    @Override
    public void onSlotChange(final Slot s) {
        if (s == this.patternSlotOUT && Platform.isServer()) {
            for (final IContainerListener listener : this.field_75149_d) {
                for (final Slot slot : this.field_75151_b) {
                    if (slot instanceof OptionalSlotFake || slot instanceof SlotFakeCraftingMatrix) {
                        listener.func_71111_a((Container)this, slot.field_75222_d, slot.func_75211_c());
                    }
                }
                if (listener instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)listener).field_71137_h = false;
                }
            }
            this.func_75142_b();
        }
        if (s == this.craftSlot && Platform.isClient()) {
            this.getAndUpdateOutput();
        }
    }
    
    public void clear() {
        for (final Slot s : this.craftingSlots) {
            s.func_75215_d(ItemStack.field_190927_a);
        }
        for (final Slot s : this.outputSlots) {
            s.func_75215_d(ItemStack.field_190927_a);
        }
        this.func_75142_b();
        this.getAndUpdateOutput();
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("player")) {
            return (IItemHandler)new PlayerInvWrapper(this.getInventoryPlayer());
        }
        return this.getPatternTerminal().getInventoryByName(name);
    }
    
    @Override
    public boolean useRealItems() {
        return false;
    }
    
    public void toggleSubstitute() {
        this.substitute = !this.substitute;
        this.func_75142_b();
        this.getAndUpdateOutput();
    }
    
    public boolean isCraftingMode() {
        return this.craftingMode;
    }
    
    private void setCraftingMode(final boolean craftingMode) {
        this.craftingMode = craftingMode;
    }
    
    public PartPatternTerminal getPatternTerminal() {
        return this.patternTerminal;
    }
    
    private boolean isSubstitute() {
        return this.substitute;
    }
    
    public void setSubstitute(final boolean substitute) {
        this.substitute = substitute;
    }
}
