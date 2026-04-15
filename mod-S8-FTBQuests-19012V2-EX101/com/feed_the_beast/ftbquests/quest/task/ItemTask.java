// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.integration.FTBLibJEIIntegration;
import com.feed_the_beast.ftbquests.gui.tree.GuiValidItems;
import com.feed_the_beast.ftbquests.net.MessageClaimReward;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.net.MessageSubmitTask;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.Loader;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import java.util.function.Function;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigItemStack;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.item.Item;
import java.util.Objects;
import com.latmod.mods.itemfilters.item.ItemFiltersItems;
import com.feed_the_beast.ftblib.lib.util.StringJoiner;
import com.feed_the_beast.ftblib.lib.icon.IconAnimation;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import net.minecraftforge.items.ItemHandlerHelper;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.io.Bits;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftbquests.FTBQuests;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import com.latmod.mods.itemfilters.item.ItemMissing;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.latmod.mods.itemfilters.filters.NBTMatchingMode;
import com.feed_the_beast.ftblib.lib.config.EnumTristate;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public class ItemTask extends Task implements Predicate<ItemStack>
{
    public final List<ItemStack> items;
    public long count;
    public EnumTristate consumeItems;
    public boolean ignoreDamage;
    public NBTMatchingMode nbtMode;
    public EnumTristate onlyFromCrafting;
    
    public ItemTask(final Quest quest) {
        super(quest);
        this.items = new ArrayList<ItemStack>();
        this.count = 1L;
        this.consumeItems = EnumTristate.DEFAULT;
        this.ignoreDamage = false;
        this.nbtMode = NBTMatchingMode.MATCH;
        this.onlyFromCrafting = EnumTristate.DEFAULT;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.ITEM;
    }
    
    @Override
    public long getMaxProgress() {
        return this.count;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        final NBTTagList list = new NBTTagList();
        for (final ItemStack stack : this.items) {
            if (!stack.func_190926_b()) {
                list.func_74742_a(ItemMissing.write(stack, true));
            }
        }
        nbt.func_74782_a("items", (NBTBase)list);
        if (this.count > 1L) {
            nbt.func_74772_a("count", this.count);
        }
        this.consumeItems.write(nbt, "consume_items");
        if (this.ignoreDamage) {
            nbt.func_74757_a("ignore_damage", true);
        }
        if (this.nbtMode != NBTMatchingMode.MATCH) {
            nbt.func_74774_a("ignore_nbt", (byte)this.nbtMode.ordinal());
        }
        this.onlyFromCrafting.write(nbt, "only_from_crafting");
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.items.clear();
        final NBTTagList list = nbt.func_150295_c("items", 10);
        if (list.func_82582_d()) {
            final ItemStack stack = ItemMissing.read(nbt.func_74781_a("item"));
            if (!stack.func_190926_b()) {
                this.items.add(stack);
            }
            else {
                FTBQuests.LOGGER.warn("That's odd... Item is empty from tag " + nbt.func_74781_a("item") + " in " + this.quest.chapter + "/" + this.quest + "/" + this);
            }
        }
        else {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final ItemStack stack2 = ItemMissing.read(list.func_179238_g(i));
                if (!stack2.func_190926_b()) {
                    this.items.add(stack2);
                }
                else {
                    FTBQuests.LOGGER.warn("That's odd... Item is empty from tag " + list.func_179238_g(i) + " in " + this.quest.chapter + "/" + this.quest + "/" + this);
                }
            }
        }
        if (this.items.isEmpty()) {
            FTBQuests.LOGGER.warn("Item list is empty? That's not good... Task: " + this.quest.chapter + "/" + this.quest + "/" + this);
        }
        this.count = nbt.func_74763_f("count");
        if (this.count < 1L) {
            this.count = 1L;
        }
        this.consumeItems = EnumTristate.read(nbt, "consume_items");
        this.ignoreDamage = nbt.func_74767_n("ignore_damage");
        this.nbtMode = NBTMatchingMode.VALUES[nbt.func_74771_c("ignore_nbt")];
        this.onlyFromCrafting = EnumTristate.read(nbt, "only_from_crafting");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        int flags = 0;
        flags = Bits.setFlag(flags, 1, this.count > 1L);
        flags = Bits.setFlag(flags, 2, this.ignoreDamage);
        flags = Bits.setFlag(flags, 4, this.nbtMode != NBTMatchingMode.MATCH);
        flags = Bits.setFlag(flags, 8, this.nbtMode == NBTMatchingMode.CONTAIN);
        flags = Bits.setFlag(flags, 16, this.consumeItems != EnumTristate.DEFAULT);
        flags = Bits.setFlag(flags, 32, this.consumeItems == EnumTristate.TRUE);
        flags = Bits.setFlag(flags, 64, this.items.size() == 1);
        flags = Bits.setFlag(flags, 128, this.onlyFromCrafting != EnumTristate.DEFAULT);
        flags = Bits.setFlag(flags, 256, this.onlyFromCrafting == EnumTristate.TRUE);
        data.writeVarInt(flags);
        if (this.items.size() == 1) {
            DataOut.ITEM_STACK.write(data, (Object)this.items.get(0));
        }
        else {
            data.writeCollection((Collection)this.items, DataOut.ITEM_STACK);
        }
        if (this.count > 1L) {
            data.writeVarLong(this.count);
        }
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        final int flags = data.readVarInt();
        this.ignoreDamage = Bits.getFlag(flags, 2);
        this.nbtMode = (Bits.getFlag(flags, 4) ? (Bits.getFlag(flags, 8) ? NBTMatchingMode.CONTAIN : NBTMatchingMode.IGNORE) : NBTMatchingMode.MATCH);
        this.consumeItems = (Bits.getFlag(flags, 16) ? (Bits.getFlag(flags, 32) ? EnumTristate.TRUE : EnumTristate.FALSE) : EnumTristate.DEFAULT);
        this.onlyFromCrafting = (Bits.getFlag(flags, 128) ? (Bits.getFlag(flags, 256) ? EnumTristate.TRUE : EnumTristate.FALSE) : EnumTristate.DEFAULT);
        if (Bits.getFlag(flags, 64)) {
            this.items.clear();
            this.items.add((ItemStack)DataIn.ITEM_STACK.read(data));
        }
        else {
            data.readCollection((Collection)this.items, DataIn.ITEM_STACK);
        }
        if (Bits.getFlag(flags, 1)) {
            this.count = data.readVarLong();
        }
        else {
            this.count = 1L;
        }
    }
    
    public List<ItemStack> getValidItems() {
        if (this.items.size() == 1 && ItemFiltersAPI.isFilter((ItemStack)this.items.get(0))) {
            final List<ItemStack> validItems = new ArrayList<ItemStack>();
            ItemFiltersAPI.getValidItems((ItemStack)this.items.get(0), (List)validItems);
            return validItems;
        }
        return this.items;
    }
    
    @Override
    public Icon getAltIcon() {
        final List<Icon> icons = new ArrayList<Icon>();
        for (final ItemStack stack : this.getValidItems()) {
            final Icon icon = ItemIcon.getItemIcon(ItemHandlerHelper.copyStackWithSize(stack, 1));
            if (!icon.isEmpty()) {
                icons.add(icon);
            }
        }
        if (icons.isEmpty()) {
            return super.getAltIcon();
        }
        return IconAnimation.fromList((List)icons, false);
    }
    
    @Override
    public String getAltTitle() {
        String name;
        if (this.items.size() == 1) {
            name = this.items.get(0).func_82833_r();
        }
        else {
            final String[] s = new String[this.items.size()];
            for (int i = 0; i < s.length; ++i) {
                s[i] = this.items.get(i).func_82833_r();
            }
            name = "[" + StringJoiner.with(", ").joinStrings(s) + "]";
        }
        if (this.count > 1L) {
            name = this.count + "x " + name;
        }
        return name;
    }
    
    @Override
    public boolean test(final ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b() == ItemFiltersItems.MISSING) {
            return false;
        }
        if (this.items.size() == 1 && ItemFiltersAPI.isFilter((ItemStack)this.items.get(0))) {
            return ItemFiltersAPI.filter((ItemStack)this.items.get(0), stack);
        }
        final Item item = stack.func_77973_b();
        final int meta = this.ignoreDamage ? 0 : stack.func_77960_j();
        final NBTTagCompound nbt = (this.nbtMode == NBTMatchingMode.CONTAIN) ? stack.func_77978_p() : item.getNBTShareTag(stack);
        for (final ItemStack stack2 : this.items) {
            if (item == stack2.func_77973_b() && (this.ignoreDamage || meta == stack2.func_77960_j())) {
                switch (this.nbtMode) {
                    case MATCH: {
                        return Objects.equals(nbt, stack2.func_77973_b().getNBTShareTag(stack2));
                    }
                    case IGNORE: {
                        return true;
                    }
                    case CONTAIN: {
                        final NBTTagCompound nbt2 = stack2.func_77978_p();
                        if (nbt2 == null || nbt2.func_82582_d()) {
                            return true;
                        }
                        if (nbt == null || nbt.func_82582_d()) {
                            return false;
                        }
                        for (final String s : nbt2.func_150296_c()) {
                            if (!Objects.equals(nbt.func_74781_a(s), nbt2.func_74781_a(s))) {
                                return false;
                            }
                        }
                        return true;
                    }
                    default: {
                        continue;
                    }
                }
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addList("items", (Collection)this.items, (ConfigValue)new ConfigItemStack(ItemStack.field_190927_a, true), v -> new ConfigItemStack(v, true), (Function)ConfigItemStack::getStack);
        config.addLong("count", () -> this.count, v -> this.count = v, 1L, 1L, Long.MAX_VALUE);
        config.addEnum("consume_items", () -> this.consumeItems, v -> this.consumeItems = v, EnumTristate.NAME_MAP).setCanEdit(!this.quest.canRepeat);
        config.addBool("ignore_damage", () -> this.ignoreDamage, v -> this.ignoreDamage = v, false);
        config.addEnum("nbt_mode", () -> this.nbtMode, v -> this.nbtMode = v, NameMap.create((Object)NBTMatchingMode.MATCH, (Object[])NBTMatchingMode.VALUES));
        config.addEnum("only_from_crafting", () -> this.onlyFromCrafting, v -> this.onlyFromCrafting = v, EnumTristate.NAME_MAP).setCanEdit(!this.quest.canRepeat);
    }
    
    @Override
    public boolean canInsertItem() {
        return this.quest.canRepeat || this.consumeItems.get(this.quest.chapter.file.defaultTeamConsumeItems);
    }
    
    @Override
    public boolean submitItemsOnInventoryChange() {
        return !this.canInsertItem();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onButtonClicked(final boolean canClick) {
        GuiHelper.playClickSound();
        final List<ItemStack> validItems = this.getValidItems();
        if (!this.consumesResources() && validItems.size() == 1 && Loader.isModLoaded("jei")) {
            this.showJEIRecipe(validItems.get(0));
        }
        else if (GuiScreen.func_146272_n()) {
            for (int r = GuiScreen.func_146271_m() ? 16 : 1, i = 0; i < r; ++i) {
                new MessageSubmitTask(this.id).sendToServer();
                for (final Reward reward : this.quest.rewards) {
                    new MessageClaimReward(reward.id, false).sendToServer();
                }
            }
        }
        else {
            new GuiValidItems(this, validItems, canClick).openGui();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void showJEIRecipe(final ItemStack stack) {
        FTBLibJEIIntegration.showRecipe((Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addMouseOverText(final List<String> list, @Nullable final TaskData data) {
        if (this.consumesResources()) {
            list.add("");
            list.add(TextFormatting.YELLOW.toString() + TextFormatting.UNDERLINE + I18n.func_135052_a("ftbquests.task.click_to_submit", new Object[0]));
        }
        else if (this.getValidItems().size() > 1) {
            list.add("");
            list.add(TextFormatting.YELLOW.toString() + TextFormatting.UNDERLINE + I18n.func_135052_a("ftbquests.task.ftbquests.item.view_items", new Object[0]));
        }
        else if (Loader.isModLoaded("jei")) {
            list.add("");
            list.add(TextFormatting.YELLOW.toString() + TextFormatting.UNDERLINE + I18n.func_135052_a("ftbquests.task.ftbquests.item.click_recipe", new Object[0]));
        }
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends TaskData<ItemTask>
    {
        private Data(final ItemTask t, final QuestData data) {
            super(t, data);
        }
        
        @Override
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        }
        
        @Nullable
        @Override
        public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return (T)((capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) ? this : null);
        }
        
        @Override
        public ItemStack insertItem(final ItemStack stack, final boolean singleItem, final boolean simulate, @Nullable final EntityPlayer player) {
            if (!this.isComplete() && ((ItemTask)this.task).test(stack)) {
                long add = Math.min(stack.func_190916_E(), ((ItemTask)this.task).count - this.progress);
                if (add > 0L) {
                    if (singleItem) {
                        add = 1L;
                    }
                    if (!simulate && !this.data.getFile().isClient()) {
                        this.addProgress(add);
                    }
                    return ItemHandlerHelper.copyStackWithSize(stack, (int)(stack.func_190916_E() - add));
                }
            }
            return stack;
        }
        
        @Override
        public int getSlotLimit(final int slot) {
            return (int)Math.min(64L, ((ItemTask)this.task).count - this.progress);
        }
        
        @Override
        public void submitTask(final EntityPlayerMP player, final ItemStack item) {
            if (this.isComplete()) {
                return;
            }
            if (!((ItemTask)this.task).canInsertItem()) {
                if (((ItemTask)this.task).onlyFromCrafting.get(false)) {
                    if (item.func_190926_b() || !((ItemTask)this.task).test(item)) {
                        return;
                    }
                    final long count = Math.min(((ItemTask)this.task).count, item.func_190916_E());
                    if (count > this.progress) {
                        this.setProgress(count);
                        return;
                    }
                }
                long count = 0L;
                for (final ItemStack stack : player.field_71071_by.field_70462_a) {
                    if (!stack.func_190926_b() && ((ItemTask)this.task).test(stack)) {
                        count += stack.func_190916_E();
                    }
                }
                count = Math.min(((ItemTask)this.task).count, count);
                if (count > this.progress) {
                    this.setProgress(count);
                }
            }
            else {
                if (!item.func_190926_b()) {
                    return;
                }
                boolean changed = false;
                for (int i = 0; i < player.field_71071_by.field_70462_a.size(); ++i) {
                    final ItemStack stack2 = (ItemStack)player.field_71071_by.field_70462_a.get(i);
                    final ItemStack stack3 = this.insertItem(stack2, false, false, (EntityPlayer)player);
                    if (!ItemStack.func_77989_b(stack2, stack3)) {
                        changed = true;
                        player.field_71071_by.field_70462_a.set(i, (Object)(stack3.func_190926_b() ? ItemStack.field_190927_a : stack3));
                    }
                }
                if (changed) {
                    player.field_71071_by.func_70296_d();
                    player.field_71070_bA.func_75142_b();
                }
            }
        }
    }
}
