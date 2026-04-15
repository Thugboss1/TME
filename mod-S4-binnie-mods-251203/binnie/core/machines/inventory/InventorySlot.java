// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import binnie.core.util.I18N;
import binnie.core.ModId;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;

public class InventorySlot extends BaseSlot<ItemStack>
{
    private ItemStack content;
    private Type type;
    
    public InventorySlot(final int index, final ResourceLocation unlocLocation) {
        super(index, unlocLocation);
        this.content = ItemStack.field_190927_a;
        this.type = Type.Standard;
    }
    
    public boolean isFake() {
        return false;
    }
    
    @Nonnull
    @Override
    public ItemStack getContent() {
        return this.content.func_190926_b() ? ItemStack.field_190927_a : this.content;
    }
    
    public void setContent(final ItemStack itemStack) {
        this.content = itemStack;
    }
    
    public ItemStack getItemStack() {
        return this.content;
    }
    
    public ItemStack decrStackSize(final int amount) {
        if (this.content.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.content.func_190916_E() <= amount) {
            final ItemStack stack = this.content.func_77946_l();
            this.content = ItemStack.field_190927_a;
            return stack;
        }
        final ItemStack stack = this.content.func_77946_l();
        this.content.func_190918_g(amount);
        stack.func_190920_e(amount);
        return stack;
    }
    
    public void readFromNBT(final NBTTagCompound slotNBT) {
        if (slotNBT.func_74764_b("item")) {
            final NBTTagCompound itemNBT = slotNBT.func_74775_l("item");
            this.content = new ItemStack(itemNBT);
        }
        else {
            this.content = ItemStack.field_190927_a;
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound slotNBT) {
        final NBTTagCompound itemNBT = new NBTTagCompound();
        if (!this.content.func_190926_b()) {
            this.content.func_77955_b(itemNBT);
        }
        slotNBT.func_74782_a("item", (NBTBase)itemNBT);
        return slotNBT;
    }
    
    @Override
    public SlotValidator getValidator() {
        return (SlotValidator)super.getValidator();
    }
    
    public void setType(final Type type) {
        this.type = type;
        if (type == Type.Recipe) {
            this.forbidInteraction();
        }
    }
    
    public boolean isRecipe() {
        return this.type == Type.Recipe;
    }
    
    @Override
    public String getName() {
        final SlotValidator validator = this.getValidator();
        if (validator != null) {
            return I18N.localise(ModId.CORE, "gui.slot.validated", validator.getTooltip());
        }
        if (this.unlocLocation == null) {
            return "";
        }
        return I18N.localise(this.unlocLocation);
    }
    
    public enum Type
    {
        Standard, 
        Recipe;
    }
}
