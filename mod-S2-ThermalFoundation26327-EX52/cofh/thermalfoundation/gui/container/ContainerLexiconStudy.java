// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.gui.container;

import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import cofh.thermalfoundation.network.PacketTFBase;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.oredict.OreDictionaryArbiter;
import cofh.thermalfoundation.util.LexiconManager;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotLocked;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import cofh.core.gui.container.ContainerInventoryItem;

public class ContainerLexiconStudy extends ContainerInventoryItem
{
    public static final byte ORE_PREV = 0;
    public static final byte ORE_NEXT = 1;
    public static final byte SET_PREFERRED = 2;
    public static final byte CLEAR_PREFERRED = 3;
    public static final byte SELECT_ORE = 4;
    ArrayList<ItemStack> oreList;
    int oreSelection;
    boolean hasPreferredStack;
    boolean syncClient;
    EntityPlayer player;
    public InventoryLexiconStudy lexiconInv;
    
    public ContainerLexiconStudy(final ItemStack stack, final InventoryPlayer inventory) {
        super(stack, inventory);
        this.oreSelection = -1;
        this.hasPreferredStack = false;
        this.syncClient = false;
        this.lexiconInv = new InventoryLexiconStudy();
        this.player = inventory.field_70458_d;
        this.func_75146_a((Slot)new SlotLocked((IInventory)this.lexiconInv, 0, 95, 33));
    }
    
    public boolean canSetPreferred() {
        final ItemStack input = this.lexiconInv.func_70301_a(0);
        return !input.func_190926_b() && LexiconManager.validOre(input);
    }
    
    public boolean doSetPreferred() {
        if (!this.canSetPreferred()) {
            return false;
        }
        LexiconManager.setPreferredStack(this.player, this.lexiconInv.func_70301_a(0));
        this.hasPreferredStack = true;
        return this.syncClient = true;
    }
    
    public boolean doClearPreferred() {
        if (!this.hasPreferredOre()) {
            return false;
        }
        LexiconManager.clearPreferredStack(this.player, this.lexiconInv.func_70301_a(0));
        this.hasPreferredStack = false;
        return this.syncClient = true;
    }
    
    public boolean hasMultipleOres() {
        return this.oreList != null && this.oreList.size() > 1;
    }
    
    public boolean hasPreferredOre() {
        return this.hasPreferredStack;
    }
    
    public void prevOre() {
        this.oreSelection += this.oreList.size() - 1;
        this.oreSelection %= this.oreList.size();
        this.lexiconInv.func_70299_a(0, this.oreList.get(this.oreSelection));
    }
    
    public void nextOre() {
        ++this.oreSelection;
        this.oreSelection %= this.oreList.size();
        this.lexiconInv.func_70299_a(0, this.oreList.get(this.oreSelection));
    }
    
    public void onSelectionChanged(final String oreName) {
        this.oreList = OreDictionaryArbiter.getOres(oreName);
        if (LexiconManager.hasPreferredStack(this.player, oreName)) {
            final ItemStack ore = LexiconManager.getPreferredStack(this.player, oreName);
            this.lexiconInv.func_70299_a(0, ore);
            for (int i = 0; i < this.oreList.size(); ++i) {
                if (ItemHelper.itemsIdentical((ItemStack)this.oreList.get(i), ore)) {
                    this.oreSelection = i;
                    break;
                }
            }
        }
        PacketTFBase.sendLexiconStudySelectPacketToServer(4, oreName);
    }
    
    public void handlePacket(final PacketTFBase payload) {
        switch (payload.getByte()) {
            case 0: {
                this.prevOre();
                return;
            }
            case 1: {
                this.nextOre();
                return;
            }
            case 2: {
                this.doSetPreferred();
                return;
            }
            case 3: {
                this.doClearPreferred();
                return;
            }
            case 4: {
                final String oreName = payload.getString();
                this.oreList = OreDictionaryArbiter.getOres(oreName);
                if (LexiconManager.hasPreferredStack(this.player, oreName)) {
                    final ItemStack ore = LexiconManager.getPreferredStack(this.player, oreName);
                    this.lexiconInv.func_70299_a(0, ore);
                    for (int i = 0; i < this.oreList.size(); ++i) {
                        if (ItemHelper.itemsIdentical((ItemStack)this.oreList.get(i), ore)) {
                            this.oreSelection = i;
                            break;
                        }
                    }
                    this.hasPreferredStack = true;
                }
                else {
                    this.lexiconInv.func_70299_a(0, OreDictionaryArbiter.getOres(oreName).get(0));
                    this.oreSelection = 0;
                    this.hasPreferredStack = false;
                }
                this.syncClient = true;
                break;
            }
        }
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.syncClient) {
                listener.func_71112_a((Container)this, 0, (int)(this.hasPreferredStack ? 1 : 0));
                this.syncClient = false;
            }
        }
    }
    
    public void func_75137_b(final int i, final int j) {
        this.hasPreferredStack = (j == 1);
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        return ItemStack.field_190927_a;
    }
    
    protected int getPlayerInventoryVerticalOffset() {
        return 84;
    }
}
