// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.util.Map;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.NpcMiscInventory;
import java.util.HashMap;

public class Bank
{
    public int id;
    public String name;
    public HashMap<Integer, Integer> slotTypes;
    public int startSlots;
    public int maxSlots;
    public NpcMiscInventory currencyInventory;
    public NpcMiscInventory upgradeInventory;
    
    public Bank() {
        this.id = -1;
        this.name = "";
        this.startSlots = 1;
        this.maxSlots = 6;
        this.slotTypes = new HashMap<Integer, Integer>();
        this.currencyInventory = new NpcMiscInventory(6);
        this.upgradeInventory = new NpcMiscInventory(6);
        for (int i = 0; i < 6; ++i) {
            this.slotTypes.put(i, 0);
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("BankID", this.id);
        nbttagcompound.func_74782_a("BankCurrency", (NBTBase)this.currencyInventory.getToNBT());
        nbttagcompound.func_74782_a("BankUpgrade", (NBTBase)this.upgradeInventory.getToNBT());
        nbttagcompound.func_74778_a("Username", this.name);
        nbttagcompound.func_74768_a("MaxSlots", this.maxSlots);
        nbttagcompound.func_74768_a("StartSlots", this.startSlots);
        nbttagcompound.func_74782_a("BankTypes", (NBTBase)NBTTags.nbtIntegerIntegerMap(this.slotTypes));
    }
    
    public void readEntityFromNBT(final NBTTagCompound nbttagcompound) {
        this.id = nbttagcompound.func_74762_e("BankID");
        this.name = nbttagcompound.func_74779_i("Username");
        this.startSlots = nbttagcompound.func_74762_e("StartSlots");
        this.maxSlots = nbttagcompound.func_74762_e("MaxSlots");
        this.slotTypes = NBTTags.getIntegerIntegerMap(nbttagcompound.func_150295_c("BankTypes", 10));
        this.currencyInventory.setFromNBT(nbttagcompound.func_74775_l("BankCurrency"));
        this.upgradeInventory.setFromNBT(nbttagcompound.func_74775_l("BankUpgrade"));
    }
    
    public boolean isUpgraded(final int slot) {
        return this.slotTypes.get(slot) != null && this.slotTypes.get(slot) == 2;
    }
    
    public boolean canBeUpgraded(final int slot) {
        return this.upgradeInventory.func_70301_a(slot) != null && !this.upgradeInventory.func_70301_a(slot).func_190926_b() && (this.slotTypes.get(slot) == null || this.slotTypes.get(slot) == 0);
    }
    
    public int getMaxSlots() {
        for (int i = 0; i < this.maxSlots; ++i) {
            if ((this.currencyInventory.func_70301_a(i) == null || this.currencyInventory.func_70301_a(i).func_190926_b()) && i > this.startSlots - 1) {
                return i;
            }
        }
        return this.maxSlots;
    }
}
