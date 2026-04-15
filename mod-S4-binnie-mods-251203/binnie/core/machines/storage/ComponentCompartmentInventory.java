// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Function;
import java.util.HashMap;
import binnie.core.machines.IMachine;
import java.util.Map;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.inventory.ComponentInventorySlots;

class ComponentCompartmentInventory extends ComponentInventorySlots implements INetwork.GuiNBT
{
    private final int tabCount;
    private final int slotsPerPage;
    private final Map<Integer, CompartmentTab> tabs;
    
    public ComponentCompartmentInventory(final IMachine machine, final int tabCount, final int pageSize) {
        super(machine);
        this.tabs = new HashMap<Integer, CompartmentTab>();
        this.tabCount = tabCount;
        this.slotsPerPage = pageSize;
        for (int i = 0; i < this.tabCount * this.slotsPerPage; ++i) {
            this.addSlot(i, "compartment");
        }
    }
    
    public int getPageSize() {
        return this.slotsPerPage;
    }
    
    public int getTabCount() {
        return this.tabCount;
    }
    
    public int[] getSlotsForTab(final int currentTab) {
        final int[] slots = new int[this.slotsPerPage];
        for (int i = 0; i < this.slotsPerPage; ++i) {
            slots[i] = i + currentTab * this.slotsPerPage;
        }
        return slots;
    }
    
    public CompartmentTab getTab(final int i) {
        return this.tabs.computeIfAbsent(i, CompartmentTab::new);
    }
    
    @Override
    public void sendGuiNBTToClient(final Map<String, NBTTagCompound> data) {
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.tabCount; ++i) {
            final NBTTagCompound nbt2 = new NBTTagCompound();
            this.getTab(i).writeToNBT(nbt2);
            list.func_74742_a((NBTBase)nbt2);
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("tabs", (NBTBase)list);
        data.put("comp-tabs", tag);
    }
    
    @Override
    public void receiveGuiNBTOnClient(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("comp-tabs")) {
            final NBTTagList tags = nbt.func_150295_c("tabs", 10);
            for (int i = 0; i < tags.func_74745_c(); ++i) {
                final NBTTagCompound tag = tags.func_150305_b(i);
                final CompartmentTab tab = new CompartmentTab(tag);
                this.tabs.put(tab.getId(), tab);
            }
        }
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("comp-change-tab")) {
            final CompartmentTab tab2 = new CompartmentTab(nbt);
            this.tabs.put(tab2.getId(), tab2);
            this.getMachine().getTileEntity().func_70296_d();
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        super.readFromNBT(compound);
        final NBTTagList tags = compound.func_150295_c("tabs", 10);
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            final NBTTagCompound tag = tags.func_150305_b(i);
            final CompartmentTab tab = new CompartmentTab(tag);
            this.tabs.put(tab.getId(), tab);
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        final NBTTagCompound nbt = super.writeToNBT(compound);
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.tabCount; ++i) {
            final NBTTagCompound nbt2 = new NBTTagCompound();
            this.getTab(i).writeToNBT(nbt2);
            list.func_74742_a((NBTBase)nbt2);
        }
        nbt.func_74782_a("tabs", (NBTBase)list);
        return nbt;
    }
}
