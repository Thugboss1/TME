// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft;

import com.google.common.base.Preconditions;
import binnie.core.gui.minecraft.control.EnumHighlighting;
import binnie.core.gui.minecraft.control.ControlSlot;
import java.util.List;
import java.util.ArrayList;
import binnie.core.network.packet.MessageBase;
import binnie.core.network.packet.MessageContainerUpdate;
import binnie.core.BinnieCore;
import java.util.function.Predicate;
import java.util.Objects;
import binnie.core.machines.power.ITankMachine;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.errors.IErrorStateSource;
import binnie.core.machines.power.IPoweredMachine;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IContainerListener;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.ClickType;
import java.util.Iterator;
import binnie.core.machines.transfer.TransferResult;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import binnie.core.machines.transfer.TransferRequest;
import com.mojang.authlib.GameProfile;
import binnie.core.machines.IMachine;
import net.minecraftforge.fml.relauncher.Side;
import binnie.core.machines.Machine;
import java.util.HashMap;
import com.google.common.collect.Sets;
import javax.annotation.Nullable;
import binnie.core.machines.errors.ErrorState;
import binnie.core.machines.power.ProcessInfo;
import binnie.core.machines.power.PowerInfo;
import binnie.core.machines.power.TankInfo;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Set;
import net.minecraft.inventory.Container;

public class ContainerCraftGUI extends Container
{
    private final Set<EntityPlayer> crafters;
    private final Window window;
    private final Map<String, NBTTagCompound> syncedNBT;
    private final Map<String, NBTTagCompound> sentNBT;
    private final Map<Integer, TankInfo> syncedTanks;
    private PowerInfo syncedPower;
    private ProcessInfo syncedProcess;
    private int errorType;
    @Nullable
    private ErrorState error;
    private int mousedOverSlotNumber;
    
    public ContainerCraftGUI(final Window window) {
        this.crafters = Sets.newConcurrentHashSet();
        this.syncedNBT = new HashMap<String, NBTTagCompound>();
        this.sentNBT = new HashMap<String, NBTTagCompound>();
        this.syncedTanks = new HashMap<Integer, TankInfo>();
        this.syncedPower = new PowerInfo();
        this.syncedProcess = new ProcessInfo();
        this.errorType = 0;
        this.error = null;
        this.mousedOverSlotNumber = -1;
        this.window = window;
        final IMachine machine = Machine.getMachine(window.getInventory());
        if (this.getSide() == Side.SERVER && machine != null) {
            final GameProfile user = machine.getOwner();
            if (user != null) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74778_a("username", user.getName());
                this.sendNBTToClient("username", nbt);
            }
        }
        this.func_75142_b();
    }
    
    private Side getSide() {
        return this.window.isServer() ? Side.SERVER : Side.CLIENT;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        this.crafters.remove(playerIn);
        super.func_75134_a(playerIn);
        final WindowInventory inventory = this.window.getWindowInventory();
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (inventory.dispenseOnClose(i)) {
                final ItemStack stack = inventory.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    final TransferRequest transferRequest = new TransferRequest(stack, (IInventory)playerIn.field_71071_by);
                    final TransferResult transferResult = transferRequest.transfer(playerIn, true);
                    if (transferResult.isSuccess()) {
                        for (final ItemStack result : transferResult.getRemaining()) {
                            playerIn.func_71019_a(result, false);
                        }
                    }
                }
            }
        }
    }
    
    public ItemStack func_184996_a(final int slotNum, final int dragType, final ClickType clickType, final EntityPlayer player) {
        final Slot slot = this.func_75139_a(slotNum);
        if (slot instanceof CustomSlot && ((CustomSlot)slot).handleClick()) {
            ((CustomSlot)slot).onSlotClick(this, dragType, clickType, player);
            return player.field_71071_by.func_70445_o();
        }
        return super.func_184996_a(slotNum, dragType, clickType, player);
    }
    
    public void sendNBTToClient(final String key, final NBTTagCompound nbt) {
        this.syncedNBT.put(key, nbt);
    }
    
    public boolean func_75145_c(final EntityPlayer entityPlayer) {
        if (entityPlayer instanceof EntityPlayerMP) {
            this.crafters.add(entityPlayer);
            this.sentNBT.clear();
        }
        final IInventory inventory = this.window.getInventory();
        return inventory == null || inventory.func_70300_a(entityPlayer);
    }
    
    public final ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        return this.shiftClick(player, slotID);
    }
    
    private ItemStack shiftClick(final EntityPlayer player, final int slotnumber) {
        final TransferRequest request = this.getShiftClickRequest(player, slotnumber);
        final TransferResult transferResult = request.transfer(player, true);
        if (transferResult.isSuccess()) {
            final NonNullList<ItemStack> results = transferResult.getRemaining();
            if (results.size() >= 1) {
                final ItemStack itemstack = (ItemStack)results.get(results.size() - 1);
                final Slot shiftClickedSlot = this.field_75151_b.get(slotnumber);
                shiftClickedSlot.func_75215_d(itemstack);
                shiftClickedSlot.func_75218_e();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    private TransferRequest getShiftClickRequest(final EntityPlayer player, final int slotnumber) {
        final Slot shiftClickedSlot = this.field_75151_b.get(slotnumber);
        ItemStack itemstack = ItemStack.field_190927_a;
        if (shiftClickedSlot.func_75216_d()) {
            final ItemStack shiftClickedStack = shiftClickedSlot.func_75211_c();
            if (!shiftClickedStack.func_190926_b()) {
                itemstack = shiftClickedStack.func_77946_l();
            }
        }
        final IInventory playerInventory = (IInventory)player.field_71071_by;
        final IInventory containerInventory = this.window.getInventory();
        final IInventory windowInventory = (IInventory)this.window.getWindowInventory();
        final IInventory fromPlayer = (containerInventory == null) ? windowInventory : containerInventory;
        TransferRequest request;
        if (shiftClickedSlot.field_75224_c == playerInventory) {
            request = new TransferRequest(itemstack, fromPlayer).setOrigin(shiftClickedSlot.field_75224_c);
        }
        else {
            final int[] target = new int[36];
            for (int i = 0; i < 36; ++i) {
                target[i] = i;
            }
            request = new TransferRequest(itemstack, playerInventory).setOrigin(shiftClickedSlot.field_75224_c).setTargetSlots(target);
        }
        if (this.window instanceof IWindowAffectsShiftClick) {
            ((IWindowAffectsShiftClick)this.window).alterRequest(request);
        }
        return request;
    }
    
    public final void tankClick(final EntityPlayer player, final int slotID) {
        final IInventory inventory = this.window.getInventory();
        if (inventory == null) {
            return;
        }
        ItemStack heldItem = player.field_71071_by.func_70445_o();
        if (heldItem.func_190926_b()) {
            return;
        }
        heldItem = heldItem.func_77946_l();
        final TransferRequest transferRequest = new TransferRequest(heldItem, inventory).setTargetTanks(slotID);
        final TransferResult transferResult = transferRequest.transfer(player, true);
        if (transferResult.isSuccess()) {
            final NonNullList<ItemStack> results = transferResult.getRemaining();
            if (results.size() > 0) {
                final ItemStack heldItemResult = (ItemStack)results.remove(results.size() - 1);
                player.field_71071_by.func_70437_b(heldItemResult);
                if (player instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)player).func_71113_k();
                }
                if (results.size() > 0) {
                    final IItemHandler itemHandler = (IItemHandler)new InvWrapper(inventory);
                    for (final ItemStack remaining : results) {
                        ItemHandlerHelper.insertItemStacked(itemHandler, remaining, false);
                    }
                }
            }
        }
    }
    
    public boolean handleNBTServer(final EntityPlayer player, final String name, final NBTTagCompound action) {
        if (name.equals("tank-click")) {
            this.tankClick(player, action.func_74771_c("id"));
        }
        if (name.equals("slot-reg")) {
            final int type = action.func_74771_c("t");
            final int index = action.func_74765_d("i");
            final int slotNumber = action.func_74765_d("n");
            this.createServerSlot(InventoryType.values()[type % 4], index, slotNumber);
            for (final IContainerListener listener : this.field_75149_d) {
                listener.func_71110_a((Container)this, this.func_75138_a());
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean handleNBTClient(final EntityPlayer player, final String name, final NBTTagCompound action) {
        if (name.contains("tank-update")) {
            this.onTankUpdate(action);
        }
        else if (name.equals("power-update")) {
            this.onPowerUpdate(action);
        }
        else if (name.equals("process-update")) {
            this.onProcessUpdate(action);
        }
        else if (name.equals("error-update")) {
            this.onErrorUpdate(action);
        }
        else if (name.equals("mouse-over-slot")) {
            this.onMouseOverSlot(player, action);
        }
        else if (name.equals("shift-click-info")) {
            this.onRecieveShiftClickHighlights(action);
        }
        return false;
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (this.crafters.size() <= 0) {
            return;
        }
        this.sendTankChanges();
        final IPoweredMachine powered = Machine.getInterface(IPoweredMachine.class, this.window.getInventory());
        final IErrorStateSource error = Machine.getInterface(IErrorStateSource.class, this.window.getInventory());
        final IProcess process = Machine.getInterface(IProcess.class, this.window.getInventory());
        if (powered != null && this.window.isServer()) {
            this.syncedNBT.put("power-update", this.createPowerNBT(powered.getPowerInfo()));
        }
        if (process != null && this.window.isServer()) {
            this.syncedNBT.put("process-update", this.createProcessNBT(process.getInfo()));
        }
        if (error != null && this.window.isServer()) {
            this.syncedNBT.put("error-update", this.createErrorNBT(error));
        }
        final INetwork.SendGuiNBT machineSync = Machine.getInterface(INetwork.SendGuiNBT.class, this.window.getInventory());
        if (machineSync != null) {
            machineSync.sendGuiNBTToClient(this.syncedNBT);
        }
        this.sendChangesToPlayers();
    }
    
    private void sendTankChanges() {
        final ITankMachine tanks = Machine.getInterface(ITankMachine.class, this.window.getInventory());
        if (tanks != null && this.window.isServer()) {
            for (int i = 0; i < tanks.getTankInfos().length; ++i) {
                final TankInfo tank = tanks.getTankInfos()[i];
                if (!this.getTankInfo(i).equals(tank)) {
                    this.syncedNBT.put("tank-update-" + i, this.createTankNBT(i, tank));
                    this.syncedTanks.put(i, tank);
                }
            }
        }
    }
    
    private void sendChangesToPlayers() {
        final Map<String, NBTTagCompound> sentThisTime = new HashMap<String, NBTTagCompound>();
        for (final Map.Entry<String, NBTTagCompound> nbt : this.syncedNBT.entrySet()) {
            nbt.getValue().func_74778_a("type", (String)nbt.getKey());
            boolean shouldSend = true;
            final NBTTagCompound lastSent = this.sentNBT.get(nbt.getKey());
            if (lastSent != null) {
                shouldSend = !lastSent.equals((Object)nbt.getValue());
            }
            if (shouldSend) {
                this.crafters.stream().filter(Objects::nonNull).forEach(entityPlayer -> BinnieCore.getBinnieProxy().sendToPlayer(new MessageContainerUpdate(nbt.getValue()), entityPlayer));
                sentThisTime.put(nbt.getKey(), nbt.getValue());
            }
        }
        this.sentNBT.putAll(sentThisTime);
        this.syncedNBT.clear();
    }
    
    private NBTTagCompound createErrorNBT(final IErrorStateSource error) {
        final NBTTagCompound nbt = new NBTTagCompound();
        ErrorState state = null;
        if (error.canWork() != null) {
            nbt.func_74774_a("type", (byte)0);
            state = error.canWork();
        }
        else if (error.canProgress() != null) {
            nbt.func_74774_a("type", (byte)1);
            state = error.canProgress();
        }
        if (state != null) {
            state.writeToNBT(nbt);
        }
        return nbt;
    }
    
    public NBTTagCompound createPowerNBT(final PowerInfo powerInfo) {
        final NBTTagCompound nbt = new NBTTagCompound();
        powerInfo.writeToNBT(nbt);
        return nbt;
    }
    
    public NBTTagCompound createProcessNBT(final ProcessInfo powerInfo) {
        final NBTTagCompound nbt = new NBTTagCompound();
        powerInfo.writeToNBT(nbt);
        return nbt;
    }
    
    public NBTTagCompound createTankNBT(final int tank, final TankInfo tankInfo) {
        final NBTTagCompound nbt = new NBTTagCompound();
        tankInfo.writeToNBT(nbt);
        nbt.func_74774_a("tank", (byte)tank);
        return nbt;
    }
    
    public void onTankUpdate(final NBTTagCompound nbt) {
        final int tankID = nbt.func_74771_c("tank");
        final TankInfo tank = new TankInfo();
        tank.readFromNBT(nbt);
        this.syncedTanks.put(tankID, tank);
    }
    
    public void onProcessUpdate(final NBTTagCompound nbt) {
        (this.syncedProcess = new ProcessInfo()).readFromNBT(nbt);
    }
    
    public void onPowerUpdate(final NBTTagCompound nbt) {
        (this.syncedPower = new PowerInfo()).readFromNBT(nbt);
    }
    
    public PowerInfo getPowerInfo() {
        return this.syncedPower;
    }
    
    public ProcessInfo getProcessInfo() {
        return this.syncedProcess;
    }
    
    public TankInfo getTankInfo(final int tank) {
        return this.syncedTanks.containsKey(tank) ? this.syncedTanks.get(tank) : new TankInfo();
    }
    
    public void onErrorUpdate(final NBTTagCompound nbt) {
        this.errorType = nbt.func_74771_c("type");
        if (nbt.func_74764_b("name")) {
            this.error = new ErrorState(nbt);
        }
        else {
            this.error = null;
        }
    }
    
    @Nullable
    public ErrorState getErrorState() {
        return this.error;
    }
    
    public int getErrorType() {
        return this.errorType;
    }
    
    public CustomSlot[] getCustomSlots() {
        final List<CustomSlot> slots = new ArrayList<CustomSlot>();
        for (final Object object : this.field_75151_b) {
            if (object instanceof CustomSlot) {
                slots.add((CustomSlot)object);
            }
        }
        return slots.toArray(new CustomSlot[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public void setMouseOverSlot(final Slot slot) {
        if (slot.field_75222_d != this.mousedOverSlotNumber) {
            this.mousedOverSlotNumber = slot.field_75222_d;
            ControlSlot.highlighting.get(EnumHighlighting.SHIFT_CLICK).clear();
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74777_a("slot", (short)slot.field_75222_d);
            this.window.sendClientAction("mouse-over-slot", nbt);
        }
    }
    
    private void onMouseOverSlot(final EntityPlayer player, final NBTTagCompound data) {
        final int slotnumber = data.func_74765_d("slot");
        final TransferRequest request = this.getShiftClickRequest(player, slotnumber);
        request.transfer(player, false);
        final NBTTagCompound nbt = new NBTTagCompound();
        final List<Integer> slots = new ArrayList<Integer>();
        for (final TransferRequest.TransferSlot tslot : request.getInsertedSlots()) {
            final Slot slot = this.getSlot(tslot.getInventory(), tslot.getId());
            if (slot != null) {
                slots.add(slot.field_75222_d);
            }
        }
        final int[] array = new int[slots.size()];
        for (int i = 0; i < slots.size(); ++i) {
            array[i] = slots.get(i);
        }
        nbt.func_74783_a("slots", array);
        nbt.func_74777_a("origin", (short)slotnumber);
        this.syncedNBT.put("shift-click-info", nbt);
    }
    
    @SideOnly(Side.CLIENT)
    private void onRecieveShiftClickHighlights(final NBTTagCompound data) {
        ControlSlot.highlighting.get(EnumHighlighting.SHIFT_CLICK).clear();
        for (final int slotnumber : data.func_74759_k("slots")) {
            ControlSlot.highlighting.get(EnumHighlighting.SHIFT_CLICK).add(slotnumber);
        }
    }
    
    @Nullable
    private CustomSlot getSlot(@Nullable final IInventory inventory, final int id) {
        if (inventory != null) {
            for (final Object o : this.field_75151_b) {
                final CustomSlot slot = (CustomSlot)o;
                if (slot.field_75224_c == inventory && slot.getSlotIndex() == id) {
                    return slot;
                }
            }
        }
        return null;
    }
    
    public void receiveNBTServer(final EntityPlayer player, final NBTTagCompound action) {
        final String name = action.func_74779_i("type");
        if (this.handleNBTServer(player, name, action)) {
            return;
        }
        this.window.receiveGuiNBTOnServer(player, name, action);
        final INetwork.ReceiveGuiNBT machine = Machine.getInterface(INetwork.ReceiveGuiNBT.class, this.window.getInventory());
        if (machine != null) {
            machine.receiveGuiNBTOnServer(player, name, action);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void receiveNBTClient(final EntityPlayer player, final NBTTagCompound action) {
        final String name = action.func_74779_i("type");
        if (this.handleNBTClient(player, name, action)) {
            return;
        }
        this.window.receiveGuiNBTOnClient(player, name, action);
        final INetwork.ReceiveGuiNBT machine = Machine.getInterface(INetwork.ReceiveGuiNBT.class, this.window.getInventory());
        if (machine != null) {
            machine.receiveGuiNBTOnClient(player, name, action);
        }
    }
    
    protected IInventory getInventory(final InventoryType type) {
        switch (type) {
            case MACHINE: {
                final IInventory inventory = this.window.getInventory();
                Preconditions.checkState(inventory != null, "Window has no machine inventory: %s", (Object)this.window);
                return inventory;
            }
            case PLAYER: {
                return (IInventory)this.window.getPlayer().field_71071_by;
            }
            case WINDOW: {
                return (IInventory)this.window.getWindowInventory();
            }
            default: {
                throw new IllegalArgumentException("Unknown type: " + type);
            }
        }
    }
    
    public Slot createClientSlot(final InventoryType type, final int index) {
        final IInventory inventory = this.getInventory(type);
        Slot slot = this.getSlot(inventory, index);
        if (slot == null) {
            slot = new CustomSlot(inventory, index);
            this.func_75146_a(slot);
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74774_a("t", (byte)type.ordinal());
        nbt.func_74777_a("i", (short)index);
        nbt.func_74777_a("n", (short)slot.field_75222_d);
        this.window.sendClientAction("slot-reg", nbt);
        return slot;
    }
    
    @Nullable
    private Slot createServerSlot(final InventoryType type, final int index, final int slotNumber) {
        final IInventory inventory = this.getInventory(type);
        if (this.field_75151_b.size() > slotNumber && this.field_75151_b.get(slotNumber) != null) {
            return null;
        }
        final Slot slot = new CustomSlot(inventory, index);
        if (this.field_75151_b.size() > (slot.field_75222_d = slotNumber)) {
            this.field_75151_b.set(slotNumber, slot);
            this.field_75153_a.set(slotNumber, (Object)ItemStack.field_190927_a);
        }
        else {
            this.field_75151_b.add(slot);
            this.field_75153_a.add((Object)ItemStack.field_190927_a);
        }
        return slot;
    }
}
