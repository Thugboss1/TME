// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.inventory;

import forestry.core.errors.EnumErrorCode;
import forestry.api.core.IErrorState;
import com.google.common.collect.ImmutableSet;
import net.minecraft.item.Item;
import forestry.core.items.ItemWithGui;
import forestry.mail.items.ItemStamps;
import forestry.core.utils.SlotUtil;
import forestry.mail.LetterProperties;
import net.minecraft.nbt.NBTTagCompound;
import forestry.mail.Letter;
import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.mail.ILetter;
import forestry.api.core.IErrorSource;
import forestry.core.inventory.ItemInventory;

public class ItemInventoryLetter extends ItemInventory implements IErrorSource
{
    private final ILetter letter;
    
    public ItemInventoryLetter(final EntityPlayer player, final ItemStack itemstack) {
        super(player, 0, itemstack);
        final NBTTagCompound tagCompound = itemstack.func_77978_p();
        Preconditions.checkNotNull((Object)tagCompound);
        this.letter = new Letter(tagCompound);
    }
    
    public ILetter getLetter() {
        return this.letter;
    }
    
    public void onLetterClosed() {
        final ItemStack parent = this.getParent();
        LetterProperties.closeLetter(parent, this.letter);
    }
    
    public void onLetterOpened() {
        final ItemStack parent = this.getParent();
        LetterProperties.openLetter(parent);
    }
    
    @Override
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack result = this.letter.func_70298_a(index, count);
        final NBTTagCompound tagCompound = this.getParent().func_77978_p();
        Preconditions.checkNotNull((Object)tagCompound);
        this.letter.writeToNBT(tagCompound);
        return result;
    }
    
    @Override
    public void func_70299_a(final int index, final ItemStack itemstack) {
        this.letter.func_70299_a(index, itemstack);
        final NBTTagCompound tagCompound = this.getParent().func_77978_p();
        Preconditions.checkNotNull((Object)tagCompound);
        this.letter.writeToNBT(tagCompound);
    }
    
    @Override
    public ItemStack func_70301_a(final int i) {
        return this.letter.func_70301_a(i);
    }
    
    @Override
    public int func_70302_i_() {
        return this.letter.func_70302_i_();
    }
    
    @Override
    public String func_70005_c_() {
        return this.letter.func_70005_c_();
    }
    
    @Override
    public int func_70297_j_() {
        return this.letter.func_70297_j_();
    }
    
    @Override
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return this.letter.func_70300_a(entityplayer);
    }
    
    @Override
    public ItemStack func_70304_b(final int slot) {
        return this.letter.func_70304_b(slot);
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (this.letter.isProcessed()) {
            return false;
        }
        if (SlotUtil.isSlotInRange(slotIndex, 18, 4)) {
            final Item item = itemStack.func_77973_b();
            return item instanceof ItemStamps;
        }
        return SlotUtil.isSlotInRange(slotIndex, 0, 18) && !(itemStack.func_77973_b() instanceof ItemWithGui);
    }
    
    @Override
    public ImmutableSet<IErrorState> getErrorStates() {
        final ImmutableSet.Builder<IErrorState> errorStates = (ImmutableSet.Builder<IErrorState>)ImmutableSet.builder();
        if (!this.letter.hasRecipient()) {
            errorStates.add((Object)EnumErrorCode.NO_RECIPIENT);
        }
        if (!this.letter.isProcessed() && !this.letter.isPostPaid()) {
            errorStates.add((Object)EnumErrorCode.NOT_POST_PAID);
        }
        return (ImmutableSet<IErrorState>)errorStates.build();
    }
}
