// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import java.util.HashSet;
import ic2.core.slot.SlotHologramSlot;
import net.minecraft.crash.CrashReportCategory;
import ic2.core.util.LogCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.crash.ICrashReportDetail;
import net.minecraft.crash.CrashReport;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.util.StackUtil;
import ic2.core.IC2;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import ic2.core.IHasGui;

public abstract class HandHeldInventory implements IHasGui
{
    protected ItemStack containerStack;
    protected final ItemStack[] inventory;
    protected final EntityPlayer player;
    private boolean cleared;
    private static final Set<EntityPlayer> PLAYERS_IN_GUI;
    
    public HandHeldInventory(final EntityPlayer player, final ItemStack containerStack, final int inventorySize) {
        this.containerStack = containerStack;
        this.inventory = new ItemStack[inventorySize];
        this.player = player;
        if (IC2.platform.isSimulating()) {
            final NBTTagCompound nbt = StackUtil.getOrCreateNbtData(containerStack);
            if (!nbt.func_150297_b("uid", 3)) {
                nbt.func_74768_a("uid", IC2.random.nextInt());
            }
            final NBTTagList contentList = nbt.func_150295_c("Items", 10);
            for (int i = 0; i < contentList.func_74745_c(); ++i) {
                final NBTTagCompound slotNbt = contentList.func_150305_b(i);
                final int slot = slotNbt.func_74771_c("Slot");
                if (slot >= 0 && slot < this.inventory.length) {
                    this.inventory[slot] = new ItemStack(slotNbt);
                }
            }
        }
    }
    
    public int func_70302_i_() {
        return this.inventory.length;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.inventory) {
            if (!StackUtil.isEmpty(stack)) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack func_70301_a(final int slot) {
        return StackUtil.wrapEmpty(this.inventory[slot]);
    }
    
    public ItemStack func_70298_a(final int index, final int amount) {
        final ItemStack stack;
        if (index >= 0 && index < this.inventory.length && !StackUtil.isEmpty(stack = this.inventory[index])) {
            ItemStack ret;
            if (amount >= StackUtil.getSize(stack)) {
                ret = stack;
                this.inventory[index] = StackUtil.emptyStack;
            }
            else {
                ret = StackUtil.copyWithSize(stack, amount);
                this.inventory[index] = StackUtil.decSize(stack, amount);
            }
            this.save();
            return ret;
        }
        return StackUtil.emptyStack;
    }
    
    public void func_70299_a(final int slot, ItemStack stack) {
        if (!StackUtil.isEmpty(stack) && StackUtil.getSize(stack) > this.func_70297_j_()) {
            stack = StackUtil.copyWithSize(stack, this.func_70297_j_());
        }
        if (StackUtil.isEmpty(stack)) {
            this.inventory[slot] = StackUtil.emptyStack;
        }
        else {
            this.inventory[slot] = stack;
        }
        this.save();
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack1) {
        return false;
    }
    
    public void func_70296_d() {
        this.save();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return player == this.player && this.getPlayerInventoryIndex() >= -1;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack ret = this.func_70301_a(index);
        if (!StackUtil.isEmpty(ret)) {
            this.func_70299_a(index, null);
        }
        return ret;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    @Override
    public void onGuiClosed(final EntityPlayer player) {
        this.save();
        if (!player.func_130014_f_().field_72995_K) {
            if (HandHeldInventory.PLAYERS_IN_GUI.contains(player)) {
                HandHeldInventory.PLAYERS_IN_GUI.remove(player);
            }
            else {
                StackUtil.getOrCreateNbtData(this.containerStack).func_82580_o("uid");
            }
        }
    }
    
    public boolean isThisContainer(final ItemStack stack) {
        if (StackUtil.isEmpty(stack) || stack.func_77973_b() != this.containerStack.func_77973_b()) {
            return false;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        return nbt != null && nbt.func_74762_e("uid") == this.getUid();
    }
    
    protected int getUid() {
        final NBTTagCompound nbt = StackUtil.getOrCreateNbtData(this.containerStack);
        return nbt.func_74762_e("uid");
    }
    
    protected int getPlayerInventoryIndex() {
        for (int i = -1; i < this.player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = (i == -1) ? this.player.field_71071_by.func_70445_o() : this.player.field_71071_by.func_70301_a(i);
            if (this.isThisContainer(stack)) {
                return i;
            }
        }
        return Integer.MIN_VALUE;
    }
    
    protected void save() {
        if (!IC2.platform.isSimulating()) {
            return;
        }
        if (this.cleared) {
            return;
        }
        boolean dropItself = false;
        for (int i = 0; i < this.inventory.length; ++i) {
            if (this.isThisContainer(this.inventory[i])) {
                this.inventory[i] = null;
                dropItself = true;
            }
        }
        final NBTTagList contentList = new NBTTagList();
        for (int j = 0; j < this.inventory.length; ++j) {
            if (!StackUtil.isEmpty(this.inventory[j])) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74774_a("Slot", (byte)j);
                this.inventory[j].func_77955_b(nbt);
                contentList.func_74742_a((NBTBase)nbt);
            }
        }
        StackUtil.getOrCreateNbtData(this.containerStack).func_74782_a("Items", (NBTBase)contentList);
        try {
            this.containerStack = StackUtil.copyWithSize(this.containerStack, 1);
        }
        catch (final IllegalArgumentException e) {
            final CrashReport crash = new CrashReport("Hand held container stack vanished", (Throwable)e);
            CrashReportCategory category = crash.func_85058_a("Container stack");
            category.func_71507_a("Stack", (Object)StackUtil.toStringSafe(this.containerStack));
            category.func_71507_a("NBT", (Object)this.containerStack.func_77978_p());
            category.func_71507_a("Position", (Object)this.getPlayerInventoryIndex());
            category.func_71507_a("Had thrown", (Object)dropItself);
            category = crash.func_85058_a("Container info");
            category.func_71507_a("Type", (Object)this.getClass().getName());
            category.func_71507_a("Container", (Object)((this.player.field_71070_bA == null) ? null : this.player.field_71070_bA.getClass().getName()));
            if (this.player.field_70170_p.field_72995_K) {
                category.func_189529_a("GUI", (ICrashReportDetail)new ICrashReportDetail<String>() {
                    public String call() throws Exception {
                        final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
                        return (gui == null) ? null : gui.getClass().getName();
                    }
                });
            }
            category.func_71507_a("Opened by", (Object)this.player);
            throw new ReportedException(crash);
        }
        if (dropItself) {
            StackUtil.dropAsEntity(this.player.func_130014_f_(), this.player.func_180425_c(), this.containerStack);
            this.func_174888_l();
        }
        else {
            final int idx = this.getPlayerInventoryIndex();
            if (idx < -1) {
                IC2.log.warn(LogCategory.Item, "Handheld inventory saving failed for player " + this.player.func_145748_c_().func_150260_c() + '.');
                this.func_174888_l();
            }
            else if (idx == -1) {
                this.player.field_71071_by.func_70437_b(this.containerStack);
            }
            else {
                this.player.field_71071_by.func_70299_a(idx, this.containerStack);
            }
        }
    }
    
    public void saveAndThrow(final ItemStack stack) {
        final NBTTagList contentList = new NBTTagList();
        for (int i = 0; i < this.inventory.length; ++i) {
            if (!StackUtil.isEmpty(this.inventory[i])) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74774_a("Slot", (byte)i);
                this.inventory[i].func_77955_b(nbt);
                contentList.func_74742_a((NBTBase)nbt);
            }
        }
        StackUtil.getOrCreateNbtData(stack).func_74782_a("Items", (NBTBase)contentList);
        this.func_174888_l();
    }
    
    public void func_174888_l() {
        for (int i = 0; i < this.inventory.length; ++i) {
            this.inventory[i] = null;
        }
        this.cleared = true;
    }
    
    public SlotHologramSlot.ChangeCallback makeSaveCallback() {
        return new SlotHologramSlot.ChangeCallback() {
            @Override
            public void onChanged(final int index) {
                HandHeldInventory.this.save();
            }
        };
    }
    
    public void onEvent(final String event) {
    }
    
    public static void addMaintainedPlayer(final EntityPlayer player) {
        HandHeldInventory.PLAYERS_IN_GUI.add(player);
    }
    
    static {
        PLAYERS_IN_GUI = new HashSet<EntityPlayer>();
    }
}
