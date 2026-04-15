// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.indexer;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import binnie.core.machines.inventory.SetList;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import binnie.core.machines.Machine;
import net.minecraft.inventory.IInventory;

public class ComponentApiaristIndexerInventory extends ComponentIndexerInventory<Mode> implements IInventory
{
    public ComponentApiaristIndexerInventory(final Machine machine) {
        super(machine);
    }
    
    @Override
    public void Sort() {
        int i = 0;
        while (i < this.getIndexerInventory().size()) {
            if (this.getIndexerInventory().get(i) == null) {
                this.getIndexerInventory().remove(i);
            }
            else {
                ++i;
            }
        }
        if (!this.isNeedsSorting() || this.getSortingMode() == null) {
            return;
        }
        this.setNeedsSorting(false);
        this.guiRefreshCounter = this.getGuiRefreshCounter() + 1;
        switch (this.getSortingMode()) {
            case Species:
            case Type: {
                final Map<Integer, SpeciesList> speciesList = new HashMap<Integer, SpeciesList>();
                for (final ItemStack itemStack : this.getIndexerInventory()) {
                    final int species = itemStack.func_77952_i();
                    if (!speciesList.containsKey(species)) {
                        speciesList.put(species, new SpeciesList());
                    }
                    speciesList.get(species).add(itemStack);
                }
                for (final SpeciesList sortableList : speciesList.values()) {
                    for (final ItemStack beeStack : sortableList.getBees()) {
                        if (BeeManager.beeRoot.isDrone(beeStack)) {
                            sortableList.getDrones().add(this.getIndexerInventory().indexOf(beeStack));
                        }
                        else if (BeeManager.beeRoot.isMated(beeStack)) {
                            sortableList.getQueens().add(this.getIndexerInventory().indexOf(beeStack));
                        }
                        else {
                            sortableList.getPrincesses().add(this.getIndexerInventory().indexOf(beeStack));
                        }
                    }
                }
                this.sortedInventory = new SetList<Integer>();
                switch (this.getSortingMode()) {
                    case Species: {
                        for (int j = 0; j < 1024; ++j) {
                            if (speciesList.containsKey(j)) {
                                this.getSortedInventory().addAll(speciesList.get(j).getQueens());
                                this.getSortedInventory().addAll(speciesList.get(j).getPrincesses());
                                this.getSortedInventory().addAll(speciesList.get(j).getDrones());
                            }
                        }
                        break;
                    }
                    case Type: {
                        for (int j = 0; j < 1024; ++j) {
                            if (speciesList.containsKey(j)) {
                                this.getSortedInventory().addAll(speciesList.get(j).getQueens());
                            }
                        }
                        for (int j = 0; j < 1024; ++j) {
                            if (speciesList.containsKey(j)) {
                                this.getSortedInventory().addAll(speciesList.get(j).getPrincesses());
                            }
                        }
                        for (int j = 0; j < 1024; ++j) {
                            if (speciesList.containsKey(j)) {
                                this.getSortedInventory().addAll(speciesList.get(j).getDrones());
                            }
                        }
                        break;
                    }
                }
                break;
            }
            default: {
                this.getSortedInventory().clear();
                for (i = 0; i < this.getIndexerInventory().size(); ++i) {
                    this.getSortedInventory().add(i);
                }
                break;
            }
        }
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public void func_174888_l() {
    }
    
    public boolean func_191420_l() {
        return this.getSortedInventory().isEmpty();
    }
    
    public ItemStack func_70304_b(final int index) {
        return ItemStack.field_190927_a;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return true;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public enum Mode
    {
        None, 
        Species, 
        Type;
    }
}
