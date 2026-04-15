// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.iface.ISigil;
import WayofTime.bloodmagic.item.ItemBindableBase;

public class ItemSigil extends ItemBindableBase implements ISigil
{
    private int lpUsed;
    
    public ItemSigil(final int lpUsed) {
        this.lpUsed = lpUsed;
        this.func_77625_d(1);
    }
    
    public boolean isUnusable(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        return stack.func_77978_p().func_74767_n("unusable");
    }
    
    public ItemStack setUnusable(final ItemStack stack, final boolean unusable) {
        NBTHelper.checkNBT(stack);
        stack.func_77978_p().func_74757_a("unusable", unusable);
        return stack;
    }
    
    public int getLpUsed() {
        return this.lpUsed;
    }
}
