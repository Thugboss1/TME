// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import java.util.Iterator;
import noppes.npcs.trade.TradeOffer;
import noppes.npcs.trade.TradeOfferBarter;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;

public class ContainerNPCBarterTraderSetup extends ContainerNPCBarter
{
    private static final FakeInventory fakeInv;
    
    public ContainerNPCBarterTraderSetup(final EntityNPCInterface npc, final EntityPlayer player) {
        super(npc, player);
        int slotIdx = 0;
        final int offX = 11;
        final int offY = 9;
        int x = offX + 41;
        int y = offY + 11;
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 4; ++j) {
                this.func_75146_a((Slot)new MutableSlot((IInventory)ContainerNPCBarterTraderSetup.fakeInv, slotIdx++, x + j * 18, y + i * 18));
            }
        }
        x = offX + 131;
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 4; ++j) {
                this.func_75146_a((Slot)new MutableSlot((IInventory)ContainerNPCBarterTraderSetup.fakeInv, slotIdx++, x + j * 18, y + i * 18));
            }
        }
        x = offX + 41;
        y = offY + 82;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, j + i * 9 + 9, x + j * 18, y + i * 18));
            }
        }
        y += 58;
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, i, x + i * 18, y));
        }
    }
    
    public void cleanMaterial(final int slot) {
        if (slot == -1) {
            for (int i = 0; i < ContainerNPCBarterTraderSetup.fakeInv.func_70302_i_(); ++i) {
                this.func_75139_a(i).func_75215_d(ItemStack.field_190927_a);
            }
        }
        else {
            this.func_75139_a(slot).func_75215_d(ItemStack.field_190927_a);
        }
    }
    
    public void setMaterials(final TradeOfferBarter offer) {
        this.cleanMaterial(-1);
        int index = 0;
        for (final TradeOffer.SimpleItemMaterial mat : offer.getInMats()) {
            this.func_75139_a(0 + index).func_75215_d(mat.getIcon().func_77946_l());
            ++index;
        }
        index = 0;
        for (final TradeOffer.SimpleItemMaterial mat : offer.getOutMats()) {
            this.func_75139_a(8 + index).func_75215_d(mat.getIcon().func_77946_l());
            ++index;
        }
    }
    
    public void func_75142_b() {
        for (int i = ContainerNPCBarterTraderSetup.fakeInv.func_70302_i_(); i < this.field_75151_b.size(); ++i) {
            final ItemStack itemstack = this.field_75151_b.get(i).func_75211_c();
            ItemStack itemstack2 = (ItemStack)this.field_75153_a.get(i);
            if (!ItemStack.func_77989_b(itemstack2, itemstack)) {
                final boolean clientStackChanged = !ItemStack.areItemStacksEqualUsingNBTShareTag(itemstack2, itemstack);
                itemstack2 = (itemstack.func_190926_b() ? ItemStack.field_190927_a : itemstack.func_77946_l());
                this.field_75153_a.set(i, (Object)itemstack2);
                if (clientStackChanged) {
                    for (int j = 0; j < this.field_75149_d.size(); ++j) {
                        this.field_75149_d.get(j).func_71111_a((Container)this, i, itemstack2);
                    }
                }
            }
        }
    }
    
    static {
        fakeInv = new FakeInventory(16);
    }
    
    public static class MutableSlot extends Slot
    {
        private ItemStack stack;
        
        public MutableSlot(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
            super(inventoryIn, index, xPosition, yPosition);
            this.stack = ItemStack.field_190927_a;
        }
        
        public ItemStack func_75211_c() {
            return this.stack;
        }
        
        public void func_75215_d(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void func_75218_e() {
        }
    }
    
    public static class FakeInventory implements IInventory
    {
        private final int length;
        
        public FakeInventory(final int length) {
            this.length = length;
        }
        
        public int func_70302_i_() {
            return this.length;
        }
        
        public boolean func_191420_l() {
            return true;
        }
        
        public ItemStack func_70301_a(final int index) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack func_70298_a(final int index, final int count) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack func_70304_b(final int index) {
            return ItemStack.field_190927_a;
        }
        
        public void func_70299_a(final int index, final ItemStack stack) {
        }
        
        public int func_70297_j_() {
            return 64;
        }
        
        public void func_70296_d() {
        }
        
        public boolean func_70300_a(final EntityPlayer player) {
            return true;
        }
        
        public void func_174889_b(final EntityPlayer player) {
        }
        
        public void func_174886_c(final EntityPlayer player) {
        }
        
        public boolean func_94041_b(final int index, final ItemStack stack) {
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
        
        public void func_174888_l() {
        }
        
        public String func_70005_c_() {
            return "fake";
        }
        
        public boolean func_145818_k_() {
            return false;
        }
        
        public ITextComponent func_145748_c_() {
            return (ITextComponent)new TextComponentString(this.func_70005_c_());
        }
    }
}
