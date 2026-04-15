// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import net.minecraft.inventory.Container;
import noppes.npcs.containers.ContainerNPCBankInterface;
import noppes.npcs.util.CustomNPCsScheduler;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import net.minecraft.item.ItemStack;
import noppes.npcs.controllers.BankController;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.NpcMiscInventory;
import java.util.HashMap;

public class BankData
{
    public HashMap<Integer, NpcMiscInventory> itemSlots;
    public HashMap<Integer, Boolean> upgradedSlots;
    public int unlockedSlots;
    public int bankId;
    
    public BankData() {
        this.unlockedSlots = 0;
        this.bankId = -1;
        this.itemSlots = new HashMap<Integer, NpcMiscInventory>();
        this.upgradedSlots = new HashMap<Integer, Boolean>();
        for (int i = 0; i < 6; ++i) {
            this.itemSlots.put(i, new NpcMiscInventory(54));
            this.upgradedSlots.put(i, false);
        }
    }
    
    public void readNBT(final NBTTagCompound nbttagcompound) {
        this.bankId = nbttagcompound.func_74762_e("DataBankId");
        this.unlockedSlots = nbttagcompound.func_74762_e("UnlockedSlots");
        this.itemSlots = this.getItemSlots(nbttagcompound.func_150295_c("BankInv", 10));
        this.upgradedSlots = NBTTags.getBooleanList(nbttagcompound.func_150295_c("UpdatedSlots", 10));
    }
    
    private HashMap<Integer, NpcMiscInventory> getItemSlots(final NBTTagList tagList) {
        final HashMap<Integer, NpcMiscInventory> list = new HashMap<Integer, NpcMiscInventory>();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = tagList.func_150305_b(i);
            final int slot = nbttagcompound.func_74762_e("Slot");
            final NpcMiscInventory inv = new NpcMiscInventory(54);
            inv.setFromNBT(nbttagcompound.func_74775_l("BankItems"));
            list.put(slot, inv);
        }
        return list;
    }
    
    public void writeNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("DataBankId", this.bankId);
        nbttagcompound.func_74768_a("UnlockedSlots", this.unlockedSlots);
        nbttagcompound.func_74782_a("UpdatedSlots", (NBTBase)NBTTags.nbtBooleanList(this.upgradedSlots));
        nbttagcompound.func_74782_a("BankInv", (NBTBase)this.nbtItemSlots(this.itemSlots));
    }
    
    private NBTTagList nbtItemSlots(final HashMap<Integer, NpcMiscInventory> items) {
        final NBTTagList list = new NBTTagList();
        for (final int slot : items.keySet()) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Slot", slot);
            nbttagcompound.func_74782_a("BankItems", (NBTBase)items.get(slot).getToNBT());
            list.func_74742_a((NBTBase)nbttagcompound);
        }
        return list;
    }
    
    public boolean isUpgraded(final Bank bank, final int slot) {
        return bank.isUpgraded(slot) || (bank.canBeUpgraded(slot) && this.upgradedSlots.get(slot));
    }
    
    public void openBankGui(final EntityPlayer player, final EntityNPCInterface npc, final int bankId, final int slot) {
        final Bank bank = BankController.getInstance().getBank(bankId);
        if (bank.getMaxSlots() <= slot) {
            return;
        }
        if (bank.startSlots > this.unlockedSlots) {
            this.unlockedSlots = bank.startSlots;
        }
        ItemStack currency = ItemStack.field_190927_a;
        if (this.unlockedSlots <= slot) {
            currency = bank.currencyInventory.func_70301_a(slot);
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.PlayerBankUnlock, npc, slot, bank.id, 0);
        }
        else if (this.isUpgraded(bank, slot)) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.PlayerBankLarge, npc, slot, bank.id, 0);
        }
        else if (bank.canBeUpgraded(slot)) {
            currency = bank.upgradeInventory.func_70301_a(slot);
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.PlayerBankUprade, npc, slot, bank.id, 0);
        }
        else {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.PlayerBankSmall, npc, slot, bank.id, 0);
        }
        final ItemStack item = currency;
        CustomNPCsScheduler.runTack(() -> {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74768_a("MaxSlots", bank.getMaxSlots());
            compound.func_74768_a("UnlockedSlots", this.unlockedSlots);
            if (item != null && !item.func_190926_b()) {
                compound.func_74782_a("Currency", (NBTBase)item.func_77955_b(new NBTTagCompound()));
                final ContainerNPCBankInterface container = this.getContainer(player);
                if (container != null) {
                    container.setCurrency(item);
                }
            }
            Server.sendDataChecked((EntityPlayerMP)player, EnumPacketClient.GUI_DATA, compound);
        }, 300);
    }
    
    private ContainerNPCBankInterface getContainer(final EntityPlayer player) {
        final Container con = player.field_71070_bA;
        if (con == null || !(con instanceof ContainerNPCBankInterface)) {
            return null;
        }
        return (ContainerNPCBankInterface)con;
    }
}
