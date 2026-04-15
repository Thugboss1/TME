// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util.inventory;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.AspectList;
import thaumicenergistics.util.ThEUtil;
import thaumicenergistics.api.ThEApi;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumicenergistics.item.ItemDummyAspect;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

public class EssentiaCellConfig extends ItemStackHandler
{
    private ItemStack cell;
    
    public EssentiaCellConfig(final ItemStack stack) {
        super(63);
        this.cell = stack;
        this.deserializeNBT(this.cell.func_190925_c("filter"));
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b() || stack.func_77973_b() instanceof ItemDummyAspect) {
            return super.insertItem(slot, stack, simulate);
        }
        if (!(stack.func_77973_b() instanceof IEssentiaContainerItem)) {
            return stack;
        }
        final AspectList list = ((IEssentiaContainerItem)stack.func_77973_b()).getAspects(stack);
        if (list == null || list.size() < 1 || !ThEApi.instance().items().dummyAspect().maybeStack(1).isPresent()) {
            return stack;
        }
        final ItemStack dummyStack = ThEUtil.setAspect(ThEApi.instance().items().dummyAspect().maybeStack(1).get(), list.getAspects()[0]);
        super.insertItem(slot, dummyStack, simulate);
        return stack;
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b() instanceof ItemDummyAspect) {
            super.setStackInSlot(slot, stack);
            return;
        }
        if (!(stack.func_77973_b() instanceof IEssentiaContainerItem)) {
            return;
        }
        final AspectList list = ((IEssentiaContainerItem)stack.func_77973_b()).getAspects(stack);
        if (list == null || list.size() < 1 || !ThEApi.instance().items().dummyAspect().maybeStack(1).isPresent()) {
            return;
        }
        final ItemStack dummyStack = ThEUtil.setAspect(ThEApi.instance().items().dummyAspect().maybeStack(1).get(), list.getAspects()[0]);
        super.setStackInSlot(slot, dummyStack);
    }
    
    protected void onContentsChanged(final int slot) {
        NBTTagCompound tag = this.cell.func_77978_p();
        if (tag == null) {
            tag = new NBTTagCompound();
        }
        tag.func_74782_a("filter", (NBTBase)this.serializeNBT());
        this.cell.func_77982_d(tag);
    }
}
