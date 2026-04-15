// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import java.util.Map;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.MachineComponent;

public class ComponentChargedSlots extends MachineComponent implements INetwork.GuiNBT, IChargedSlots
{
    private final Map<Integer, Float> charges;
    
    public ComponentChargedSlots(final Machine machine) {
        super(machine);
        this.charges = new HashMap<Integer, Float>();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        super.readFromNBT(nbttagcompound);
        this.charges.clear();
        final NBTTagList list = nbttagcompound.func_150295_c("charges", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            this.charges.put((int)tag.func_74771_c("i"), tag.func_74771_c("v") / 100.0f);
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound2) {
        final NBTTagCompound nbttagcompound3 = super.writeToNBT(nbttagcompound2);
        final NBTTagList chargeList = new NBTTagList();
        for (final Map.Entry<Integer, Float> entry : this.charges.entrySet()) {
            final NBTTagCompound chargesNBT = new NBTTagCompound();
            chargesNBT.func_74774_a("i", entry.getKey().byteValue());
            chargesNBT.func_74774_a("v", (byte)(entry.getValue() * 100.0f));
            chargeList.func_74742_a((NBTBase)chargesNBT);
        }
        nbttagcompound3.func_74782_a("charges", (NBTBase)chargeList);
        return nbttagcompound3;
    }
    
    public void addCharge(final int slot) {
        this.charges.put(slot, 0.0f);
    }
    
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
    }
    
    public void receiveGuiNBTOnClient(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("slot-charges")) {
            for (final int i : this.charges.keySet()) {
                this.charges.put(i, nbt.func_74765_d(String.valueOf(i)) / 100.0f);
            }
        }
    }
    
    public void sendGuiNBTToClient(final Map<String, NBTTagCompound> data) {
        final NBTTagCompound tag = new NBTTagCompound();
        for (final int i : this.charges.keySet()) {
            tag.func_74777_a(String.valueOf(i), (short)(this.charges.get(i) * 100.0f));
        }
        data.put("slot-charges", tag);
    }
    
    @Override
    public float getCharge(final int index) {
        return this.charges.getOrDefault(index, 0.0f);
    }
    
    @Override
    public void setCharge(final int index, float value) {
        if (value > 1.0f) {
            value = 1.0f;
        }
        if (value < 0.0f) {
            value = 0.0f;
        }
        if (this.charges.containsKey(index)) {
            this.charges.put(index, value);
        }
    }
    
    @Override
    public void onUpdate() {
        for (final int slot : this.charges.keySet()) {
            if (this.getCharge(slot) <= 0.0f && !this.getUtil().decreaseStack(slot, 1).func_190926_b()) {
                this.setCharge(slot, 1.0f);
            }
        }
    }
    
    @Override
    public void alterCharge(final int index, final float value) {
        this.setCharge(index, this.getCharge(index) + value);
    }
}
