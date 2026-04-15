// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import noppes.npcs.api.handler.data.IQuest;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.IContainer;
import net.minecraft.nbt.NBTTagString;
import java.util.ArrayList;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import noppes.npcs.controllers.QuestController;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.entity.data.IPlayerMail;
import net.minecraft.inventory.IInventory;

public class PlayerMail implements IInventory, IPlayerMail
{
    public String subject;
    public String sender;
    public NBTTagCompound message;
    public long time;
    public boolean beenRead;
    public int questId;
    public NonNullList<ItemStack> items;
    public long timePast;
    
    public PlayerMail() {
        this.subject = "";
        this.sender = "";
        this.message = new NBTTagCompound();
        this.time = 0L;
        this.beenRead = false;
        this.questId = -1;
        this.items = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
    }
    
    public void readNBT(final NBTTagCompound compound) {
        this.subject = compound.func_74779_i("Subject");
        this.sender = compound.func_74779_i("Sender");
        this.time = compound.func_74763_f("Time");
        this.beenRead = compound.func_74767_n("BeenRead");
        this.message = compound.func_74775_l("Message");
        this.timePast = compound.func_74763_f("TimePast");
        if (compound.func_74764_b("MailQuest")) {
            this.questId = compound.func_74762_e("MailQuest");
        }
        this.items.clear();
        final NBTTagList nbttaglist = compound.func_150295_c("MailItems", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound1 = nbttaglist.func_150305_b(i);
            final int j = nbttagcompound1.func_74771_c("Slot") & 0xFF;
            if (j >= 0 && j < this.items.size()) {
                this.items.set(j, (Object)new ItemStack(nbttagcompound1));
            }
        }
    }
    
    public NBTTagCompound writeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("Subject", this.subject);
        compound.func_74778_a("Sender", this.sender);
        compound.func_74772_a("Time", this.time);
        compound.func_74757_a("BeenRead", this.beenRead);
        compound.func_74782_a("Message", (NBTBase)this.message);
        compound.func_74772_a("TimePast", System.currentTimeMillis() - this.time);
        compound.func_74768_a("MailQuest", this.questId);
        if (this.hasQuest()) {
            compound.func_74778_a("MailQuestTitle", this.getQuest().title);
        }
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < this.items.size(); ++i) {
            if (!((ItemStack)this.items.get(i)).func_190926_b()) {
                final NBTTagCompound nbttagcompound1 = new NBTTagCompound();
                nbttagcompound1.func_74774_a("Slot", (byte)i);
                ((ItemStack)this.items.get(i)).func_77955_b(nbttagcompound1);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound1);
            }
        }
        compound.func_74782_a("MailItems", (NBTBase)nbttaglist);
        return compound;
    }
    
    public boolean isValid() {
        return !this.subject.isEmpty() && !this.message.func_82582_d() && !this.sender.isEmpty();
    }
    
    public boolean hasQuest() {
        return this.getQuest() != null;
    }
    
    public Quest getQuest() {
        return (QuestController.instance != null) ? QuestController.instance.quests.get(this.questId) : null;
    }
    
    public int func_70302_i_() {
        return 4;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public ItemStack func_70301_a(final int i) {
        return (ItemStack)this.items.get(i);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack itemstack = ItemStackHelper.func_188382_a((List)this.items, index, count);
        if (!itemstack.func_190926_b()) {
            this.func_70296_d();
        }
        return itemstack;
    }
    
    public ItemStack func_70304_b(final int var1) {
        return (ItemStack)this.items.set(var1, (Object)ItemStack.field_190927_a);
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.items.set(index, (Object)stack);
        if (stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_70300_a(final EntityPlayer var1) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int var1, final ItemStack var2) {
        return true;
    }
    
    public PlayerMail copy() {
        final PlayerMail mail = new PlayerMail();
        mail.readNBT(this.writeNBT());
        return mail;
    }
    
    public String func_70005_c_() {
        return null;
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
    
    public boolean func_191420_l() {
        for (int slot = 0; slot < this.func_70302_i_(); ++slot) {
            final ItemStack item = this.func_70301_a(slot);
            if (!NoppesUtilServer.IsItemStackNull(item) && !item.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public String getSender() {
        return this.sender;
    }
    
    public void setSender(final String sender) {
        this.sender = sender;
    }
    
    public String getSubject() {
        return this.subject;
    }
    
    public void setSubject(final String subject) {
        this.subject = subject;
    }
    
    public String[] getText() {
        final List<String> list = new ArrayList<String>();
        final NBTTagList pages = this.message.func_150295_c("pages", 8);
        for (int i = 0; i < pages.func_74745_c(); ++i) {
            list.add(pages.func_150307_f(i));
        }
        return list.toArray(new String[list.size()]);
    }
    
    public void setText(final String[] pages) {
        final NBTTagList list = new NBTTagList();
        if (pages != null && pages.length > 0) {
            for (final String page : pages) {
                list.func_74742_a((NBTBase)new NBTTagString(page));
            }
        }
        this.message.func_74782_a("pages", (NBTBase)list);
    }
    
    public void setQuest(final int id) {
        this.questId = id;
    }
    
    public IContainer getContainer() {
        return NpcAPI.Instance().getIContainer((IInventory)this);
    }
}
