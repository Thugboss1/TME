// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import net.minecraft.command.ICommandSender;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigNull;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraftforge.items.IItemHandler;

public class TileQuestChest extends TileWithTeam implements IItemHandler, IConfigCallback
{
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public void openGui(final EntityPlayerMP player) {
        if (!player.func_70093_af()) {
            if (this.isOwner((EntityPlayer)player)) {
                player.func_145747_a(StringUtils.color((ITextComponent)new TextComponentTranslation("tile.ftbquests.chest.deprecated", new Object[0]), TextFormatting.RED));
            }
            return;
        }
        final boolean editor = FTBQuests.canEdit((EntityPlayer)player);
        final ConfigGroup group0 = ConfigGroup.newGroup("tile");
        group0.setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.chest.name", new Object[0]));
        final ConfigGroup group2 = group0.getGroup("ftbquests.chest");
        group2.add("team", (ConfigValue)this.createTeamConfig(), (ConfigValue)ConfigNull.INSTANCE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.team", new Object[0])).setCanEdit(editor);
        if (editor) {
            group2.addBool("indestructible", () -> this.indestructible, v -> this.indestructible = v, false).setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.screen.indestructible", new Object[0]));
        }
        FTBLibAPI.editServerConfig(player, group0, (IConfigCallback)this);
    }
    
    public int getSlots() {
        return 1;
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        return this.insert(stack, simulate, null);
    }
    
    public ItemStack insert(ItemStack stack, final boolean simulate, @Nullable final EntityPlayer player) {
        final QuestFile file = FTBQuests.PROXY.getQuestFile(this.field_145850_b);
        final QuestData data = (file == null) ? null : file.getData(this.team);
        if (data != null) {
            for (final Chapter chapter : file.chapters) {
                for (final Quest quest : chapter.quests) {
                    for (final Task task : quest.tasks) {
                        if (task.canInsertItem() && !task.isComplete(data) && task.quest.canStartTasks(data)) {
                            stack = data.getTaskData(task).insertItem(stack, false, simulate, player);
                            if (stack.func_190926_b()) {
                                return ItemStack.field_190927_a;
                            }
                            continue;
                        }
                    }
                }
            }
        }
        return stack;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return ItemStack.field_190927_a;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public void func_70296_d() {
        this.sendDirtyUpdate();
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.func_70296_d();
    }
}
