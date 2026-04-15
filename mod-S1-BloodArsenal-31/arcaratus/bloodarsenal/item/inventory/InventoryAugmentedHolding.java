// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.inventory;

import arcaratus.bloodarsenal.item.sigil.ItemSigilAugmentedHolding;
import WayofTime.bloodmagic.item.sigil.ItemSigilHolding;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.item.inventory.ItemInventory;

public class InventoryAugmentedHolding extends ItemInventory
{
    protected ItemStack[] inventory;
    
    public InventoryAugmentedHolding(final ItemStack itemStack) {
        super(itemStack, 9, "SigilOfAugmentedHolding");
    }
    
    public void onGuiSaved(final EntityPlayer entityPlayer) {
        this.masterStack = this.findParentStack(entityPlayer);
        if (!this.masterStack.func_190926_b()) {
            this.save();
        }
    }
    
    public ItemStack findParentStack(final EntityPlayer entityPlayer) {
        if (Utils.hasUUID(this.masterStack)) {
            final UUID parentStackUUID = new UUID(this.masterStack.func_77978_p().func_74763_f("mostSig"), this.masterStack.func_77978_p().func_74763_f("leastSig"));
            for (int i = 0; i < entityPlayer.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack itemStack = entityPlayer.field_71071_by.func_70301_a(i);
                if (!itemStack.func_190926_b() && Utils.hasUUID(itemStack) && itemStack.func_77978_p().func_74763_f("mostSig") == parentStackUUID.getMostSignificantBits() && itemStack.func_77978_p().func_74763_f("leastSig") == parentStackUUID.getLeastSignificantBits()) {
                    return itemStack;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public void save() {
        NBTTagCompound nbtTagCompound = this.masterStack.func_77978_p();
        if (nbtTagCompound == null) {
            nbtTagCompound = new NBTTagCompound();
            final UUID uuid = UUID.randomUUID();
            nbtTagCompound.func_74772_a("mostSig", uuid.getMostSignificantBits());
            nbtTagCompound.func_74772_a("leastSig", uuid.getLeastSignificantBits());
        }
        this.writeToNBT(nbtTagCompound);
        this.masterStack.func_77982_d(nbtTagCompound);
    }
    
    public boolean func_94041_b(final int slotIndex, final ItemStack itemStack) {
        return itemStack.func_77973_b() instanceof ISigil && !(itemStack.func_77973_b() instanceof ItemSigilHolding) && !(itemStack.func_77973_b() instanceof ItemSigilAugmentedHolding);
    }
    
    public int func_70297_j_() {
        return 1;
    }
}
