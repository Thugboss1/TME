// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.mail.ILetter;
import forestry.core.utils.InventoryUtil;
import com.google.common.base.Preconditions;
import forestry.api.mail.PostManager;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.mail.EnumAddressee;
import forestry.core.inventory.InventoryAdapter;
import javax.annotation.Nullable;
import forestry.api.mail.IMailAddress;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.storage.WorldSavedData;

public class POBox extends WorldSavedData implements IInventory
{
    public static final String SAVE_NAME = "POBox_";
    public static final short SLOT_SIZE = 84;
    @Nullable
    private IMailAddress address;
    private final InventoryAdapter letters;
    
    public POBox(final IMailAddress address) {
        super("POBox_" + address);
        this.letters = new InventoryAdapter(84, "Letters").disableAutomation();
        if (address.getType() != EnumAddressee.PLAYER) {
            throw new IllegalArgumentException("POBox address must be a player");
        }
        this.address = address;
    }
    
    public POBox(final String savename) {
        super(savename);
        this.letters = new InventoryAdapter(84, "Letters").disableAutomation();
    }
    
    public void func_76184_a(final NBTTagCompound nbttagcompound) {
        if (nbttagcompound.func_74764_b("address")) {
            this.address = new MailAddress(nbttagcompound.func_74775_l("address"));
        }
        this.letters.readFromNBT(nbttagcompound);
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbttagcompound) {
        if (this.address != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            this.address.writeToNBT(nbt);
            nbttagcompound.func_74782_a("address", (NBTBase)nbt);
        }
        this.letters.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public boolean storeLetter(final ItemStack letterstack) {
        final ILetter letter = PostManager.postRegistry.getLetter(letterstack);
        Preconditions.checkNotNull((Object)letter, (Object)"Letter stack must be a valid letter");
        letter.setProcessed(true);
        letter.invalidatePostage();
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        letter.writeToNBT(nbttagcompound);
        letterstack.func_77982_d(nbttagcompound);
        this.func_70296_d();
        return InventoryUtil.tryAddStack((IInventory)this.letters, letterstack, true);
    }
    
    public POBoxInfo getPOBoxInfo() {
        int playerLetters = 0;
        int tradeLetters = 0;
        for (int i = 0; i < this.letters.func_70302_i_(); ++i) {
            if (!this.letters.func_70301_a(i).func_190926_b()) {
                final NBTTagCompound tagCompound = this.letters.func_70301_a(i).func_77978_p();
                if (tagCompound != null) {
                    final ILetter letter = new Letter(tagCompound);
                    if (letter.getSender().getType() == EnumAddressee.PLAYER) {
                        ++playerLetters;
                    }
                    else {
                        ++tradeLetters;
                    }
                }
            }
        }
        return new POBoxInfo(playerLetters, tradeLetters);
    }
    
    public boolean func_191420_l() {
        return this.letters.func_191420_l();
    }
    
    public void func_70296_d() {
        super.func_76185_a();
        this.letters.func_70296_d();
    }
    
    public void func_70299_a(final int var1, final ItemStack var2) {
        this.func_70296_d();
        this.letters.func_70299_a(var1, var2);
    }
    
    public int func_70302_i_() {
        return this.letters.func_70302_i_();
    }
    
    public ItemStack func_70301_a(final int var1) {
        return this.letters.func_70301_a(var1);
    }
    
    public ItemStack func_70298_a(final int var1, final int var2) {
        return this.letters.func_70298_a(var1, var2);
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.letters.func_70304_b(index);
    }
    
    public String func_70005_c_() {
        return this.letters.func_70005_c_();
    }
    
    public int func_70297_j_() {
        return this.letters.func_70297_j_();
    }
    
    public boolean func_70300_a(final EntityPlayer var1) {
        return this.letters.func_70300_a(var1);
    }
    
    public void func_174889_b(final EntityPlayer var1) {
    }
    
    public void func_174886_c(final EntityPlayer var1) {
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return this.letters.func_94041_b(i, itemstack);
    }
    
    public ITextComponent func_145748_c_() {
        return this.letters.func_145748_c_();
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
}
