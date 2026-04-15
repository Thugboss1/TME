// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.Translator;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import forestry.api.mail.IStamps;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.InventoryAdapter;
import javax.annotation.Nullable;
import forestry.api.mail.IMailAddress;
import java.util.Random;
import forestry.api.mail.ILetter;

public class Letter implements ILetter
{
    private static final Random rand;
    public static final short SLOT_ATTACHMENT_1 = 0;
    public static final short SLOT_ATTACHMENT_COUNT = 18;
    public static final short SLOT_POSTAGE_1 = 18;
    public static final short SLOT_POSTAGE_COUNT = 4;
    private boolean isProcessed;
    private IMailAddress sender;
    @Nullable
    private IMailAddress recipient;
    private String text;
    private final InventoryAdapter inventory;
    private final String uid;
    
    public Letter(final IMailAddress sender, final IMailAddress recipient) {
        this.isProcessed = false;
        this.text = "";
        this.inventory = new InventoryAdapter(22, "INV");
        this.sender = sender;
        this.recipient = recipient;
        this.uid = String.valueOf(Letter.rand.nextInt());
    }
    
    public Letter(final NBTTagCompound nbttagcompound) {
        this.isProcessed = false;
        this.text = "";
        this.inventory = new InventoryAdapter(22, "INV");
        this.isProcessed = nbttagcompound.func_74767_n("PRC");
        this.sender = new MailAddress(nbttagcompound.func_74775_l("SDR"));
        this.recipient = new MailAddress(nbttagcompound.func_74775_l("RC"));
        this.text = nbttagcompound.func_74779_i("TXT");
        this.uid = nbttagcompound.func_74779_i("UID");
        this.inventory.readFromNBT(nbttagcompound);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74757_a("PRC", this.isProcessed);
        NBTTagCompound subcompound = new NBTTagCompound();
        this.sender.writeToNBT(subcompound);
        nbttagcompound.func_74782_a("SDR", (NBTBase)subcompound);
        if (this.recipient != null) {
            subcompound = new NBTTagCompound();
            this.recipient.writeToNBT(subcompound);
            nbttagcompound.func_74782_a("RC", (NBTBase)subcompound);
        }
        nbttagcompound.func_74778_a("TXT", this.text);
        nbttagcompound.func_74778_a("UID", this.uid);
        this.inventory.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public NonNullList<ItemStack> getPostage() {
        return InventoryUtil.getStacks((IInventory)this.inventory, 18, 4);
    }
    
    @Override
    public NonNullList<ItemStack> getAttachments() {
        return InventoryUtil.getStacks((IInventory)this.inventory, 0, 18);
    }
    
    @Override
    public int countAttachments() {
        int count = 0;
        for (final ItemStack stack : this.getAttachments()) {
            if (!stack.func_190926_b()) {
                ++count;
            }
        }
        return count;
    }
    
    @Override
    public void addAttachment(final ItemStack itemstack) {
        InventoryUtil.tryAddStack((IInventory)this.inventory, itemstack, false);
    }
    
    @Override
    public void addAttachments(final NonNullList<ItemStack> itemstacks) {
        for (final ItemStack stack : itemstacks) {
            this.addAttachment(stack);
        }
    }
    
    @Override
    public void invalidatePostage() {
        for (int i = 18; i < 22; ++i) {
            this.inventory.func_70299_a(i, ItemStack.field_190927_a);
        }
    }
    
    @Override
    public void setProcessed(final boolean flag) {
        this.isProcessed = flag;
    }
    
    @Override
    public boolean isProcessed() {
        return this.isProcessed;
    }
    
    @Override
    public boolean isMailable() {
        return !this.isProcessed && this.recipient != null;
    }
    
    @Override
    public boolean isPostPaid() {
        int posted = 0;
        for (final ItemStack stamp : this.getPostage()) {
            if (stamp.func_190926_b()) {
                continue;
            }
            if (!(stamp.func_77973_b() instanceof IStamps)) {
                continue;
            }
            posted += ((IStamps)stamp.func_77973_b()).getPostage(stamp).getValue() * stamp.func_190916_E();
        }
        return posted >= this.requiredPostage();
    }
    
    @Override
    public int requiredPostage() {
        int required = 1;
        for (final ItemStack attach : this.getAttachments()) {
            if (!attach.func_190926_b()) {
                ++required;
            }
        }
        return required;
    }
    
    @Override
    public void addStamps(final ItemStack stamps) {
        InventoryUtil.tryAddStack((IInventory)this.inventory, stamps, 18, 4, false);
    }
    
    @Override
    public boolean hasRecipient() {
        return this.recipient != null && !StringUtils.isBlank((CharSequence)this.recipient.getName());
    }
    
    @Override
    public void setSender(final IMailAddress address) {
        this.sender = address;
    }
    
    @Override
    public IMailAddress getSender() {
        return this.sender;
    }
    
    @Override
    public void setRecipient(@Nullable final IMailAddress address) {
        this.recipient = address;
    }
    
    @Nullable
    @Override
    public IMailAddress getRecipient() {
        return this.recipient;
    }
    
    @Override
    public String getRecipientString() {
        if (this.recipient == null) {
            return "";
        }
        return this.recipient.getName();
    }
    
    @Override
    public void setText(final String text) {
        this.text = text;
    }
    
    @Override
    public String getText() {
        return this.text;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (StringUtils.isNotBlank((CharSequence)this.sender.getName())) {
            list.add(Translator.translateToLocal("for.gui.mail.from") + ": " + this.sender.getName());
        }
        if (this.recipient != null) {
            list.add(Translator.translateToLocal("for.gui.mail.to") + ": " + this.getRecipientString());
        }
    }
    
    public boolean func_191420_l() {
        return this.inventory.func_191420_l();
    }
    
    public int func_70302_i_() {
        return this.inventory.func_70302_i_();
    }
    
    public ItemStack func_70301_a(final int var1) {
        return this.inventory.func_70301_a(var1);
    }
    
    public ItemStack func_70298_a(final int var1, final int var2) {
        return this.inventory.func_70298_a(var1, var2);
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.inventory.func_70304_b(index);
    }
    
    public void func_70299_a(final int var1, final ItemStack var2) {
        this.inventory.func_70299_a(var1, var2);
    }
    
    public String func_70005_c_() {
        return this.inventory.func_70005_c_();
    }
    
    public int func_70297_j_() {
        return this.inventory.func_70297_j_();
    }
    
    public void func_70296_d() {
        this.inventory.func_70296_d();
    }
    
    public boolean func_70300_a(final EntityPlayer var1) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer var1) {
        this.inventory.func_174889_b(var1);
    }
    
    public void func_174886_c(final EntityPlayer var1) {
        this.inventory.func_174886_c(var1);
    }
    
    public boolean func_145818_k_() {
        return this.inventory.func_145818_k_();
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return this.inventory.func_94041_b(i, itemstack);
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
    
    public ITextComponent func_145748_c_() {
        return this.inventory.func_145748_c_();
    }
    
    static {
        rand = new Random();
    }
}
