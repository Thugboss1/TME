// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.item.IItemStack;
import java.util.Iterator;
import noppes.npcs.NoppesUtilPlayer;
import net.minecraft.item.ItemStack;
import noppes.npcs.constants.EnumGuiType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NpcMiscInventory;
import noppes.npcs.api.entity.data.role.IRoleTrader;

public class RoleTrader extends RoleMarket implements IRoleTrader
{
    public NpcMiscInventory inventoryCurrency;
    public NpcMiscInventory inventorySold;
    public boolean ignoreDamage;
    public boolean ignoreNBT;
    
    public RoleTrader(final EntityNPCInterface npc) {
        super(npc);
        this.inventoryCurrency = new NpcMiscInventory(36);
        this.inventorySold = new NpcMiscInventory(18);
        this.ignoreDamage = false;
        this.ignoreNBT = false;
    }
    
    @Override
    public String getMarketType() {
        return "default";
    }
    
    @Override
    public NBTTagCompound writeNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74782_a("TraderCurrency", (NBTBase)this.inventoryCurrency.getToNBT());
        nbttagcompound.func_74782_a("TraderSold", (NBTBase)this.inventorySold.getToNBT());
        nbttagcompound.func_74757_a("TraderIgnoreDamage", this.ignoreDamage);
        nbttagcompound.func_74757_a("TraderIgnoreNBT", this.ignoreNBT);
        return nbttagcompound;
    }
    
    @Override
    public void readNBT(final NBTTagCompound nbttagcompound) {
        this.inventoryCurrency.setFromNBT(nbttagcompound.func_74775_l("TraderCurrency"));
        this.inventorySold.setFromNBT(nbttagcompound.func_74775_l("TraderSold"));
        this.ignoreDamage = nbttagcompound.func_74767_n("TraderIgnoreDamage");
        this.ignoreNBT = nbttagcompound.func_74767_n("TraderIgnoreNBT");
    }
    
    @Override
    public EnumGuiType getInteractGui() {
        return EnumGuiType.PlayerTrader;
    }
    
    public boolean hasCurrency(final ItemStack itemstack) {
        if (itemstack == null) {
            return false;
        }
        for (final ItemStack item : this.inventoryCurrency.items) {
            if (!item.func_190926_b() && NoppesUtilPlayer.compareItems(item, itemstack, this.ignoreDamage, this.ignoreNBT)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public IItemStack getSold(final int slot) {
        return NpcAPI.Instance().getIItemStack(this.inventorySold.func_70301_a(slot));
    }
    
    @Override
    public IItemStack getCurrency1(final int slot) {
        return NpcAPI.Instance().getIItemStack(this.inventoryCurrency.func_70301_a(slot));
    }
    
    @Override
    public IItemStack getCurrency2(final int slot) {
        return NpcAPI.Instance().getIItemStack(this.inventoryCurrency.func_70301_a(slot + 18));
    }
    
    @Override
    public void set(final int slot, IItemStack currency, IItemStack currency2, final IItemStack sold) {
        if (sold == null) {
            throw new CustomNPCsException("Sold item was null", new Object[0]);
        }
        if (slot < 18 && slot >= 0) {
            if (currency == null) {
                currency = currency2;
                currency2 = null;
            }
            if (currency != null) {
                this.inventoryCurrency.items.set(slot, (Object)currency.getMCItemStack());
            }
            else {
                this.inventoryCurrency.items.set(slot, (Object)ItemStack.field_190927_a);
            }
            if (currency2 != null) {
                this.inventoryCurrency.items.set(slot + 18, (Object)currency2.getMCItemStack());
            }
            else {
                this.inventoryCurrency.items.set(slot + 18, (Object)ItemStack.field_190927_a);
            }
            this.inventorySold.items.set(slot, (Object)sold.getMCItemStack());
            return;
        }
        throw new CustomNPCsException("Invalid slot: " + slot, new Object[0]);
    }
    
    @Override
    public void remove(final int slot) {
        if (slot < 18 && slot >= 0) {
            this.inventoryCurrency.items.set(slot, (Object)ItemStack.field_190927_a);
            this.inventoryCurrency.items.set(slot + 18, (Object)ItemStack.field_190927_a);
            this.inventorySold.items.set(slot, (Object)ItemStack.field_190927_a);
            return;
        }
        throw new CustomNPCsException("Invalid slot: " + slot, new Object[0]);
    }
    
    @Override
    public void setMarket(final String name) {
        RoleMarket.load(this, this.marketName = name);
    }
    
    @Override
    public String getMarket() {
        return this.marketName;
    }
}
