// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.inventory;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import li.cil.scannable.common.capabilities.CapabilityScanResultProvider;
import li.cil.scannable.common.item.AbstractItemScannerModule;
import javax.annotation.Nonnull;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.wrapper.RangedWrapper;
import net.minecraftforge.items.IItemHandler;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

public final class ItemHandlerScanner extends ItemStackHandler
{
    private static final String TAG_ITEMS = "items";
    private final ItemStack container;
    
    public ItemHandlerScanner(final ItemStack container) {
        super(9);
        this.container = container;
    }
    
    public void updateFromNBT() {
        final NBTTagCompound nbt = this.container.func_77978_p();
        if (nbt != null && nbt.func_150297_b("items", 10)) {
            this.deserializeNBT((NBTTagCompound)nbt.func_74781_a("items"));
            if (this.stacks.size() != 9) {
                final List<ItemStack> oldStacks = new ArrayList<ItemStack>((Collection<? extends ItemStack>)this.stacks);
                this.setSize(9);
                for (int count = Math.min(9, oldStacks.size()), slot = 0; slot < count; ++slot) {
                    this.stacks.set(slot, (Object)oldStacks.get(slot));
                }
            }
        }
    }
    
    public IItemHandler getActiveModules() {
        return (IItemHandler)new RangedWrapper((IItemHandlerModifiable)this, 0, 3);
    }
    
    public IItemHandler getInactiveModules() {
        return (IItemHandler)new RangedWrapper((IItemHandlerModifiable)this, 3, 9);
    }
    
    protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof AbstractItemScannerModule) {
            return 64;
        }
        if (stack.hasCapability((Capability)CapabilityScanResultProvider.SCAN_RESULT_PROVIDER_CAPABILITY, (EnumFacing)null)) {
            return 64;
        }
        return 0;
    }
    
    protected void onContentsChanged(final int slot) {
        super.onContentsChanged(slot);
        this.container.func_77983_a("items", (NBTBase)this.serializeNBT());
    }
}
