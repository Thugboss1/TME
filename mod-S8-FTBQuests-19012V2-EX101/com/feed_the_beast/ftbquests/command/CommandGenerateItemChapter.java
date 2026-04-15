// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.command;

import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.config.EnumTristate;
import com.feed_the_beast.ftbquests.quest.task.ItemTask;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.net.edit.MessageCreateObjectResponse;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandGenerateItemChapter extends CommandFTBQuestsBase
{
    public String func_71517_b() {
        return "generate_chapter_with_all_items_in_game";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Item item : Item.field_150901_e) {
            try {
                item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)list);
            }
            catch (final Throwable ex) {
                FTBQuests.LOGGER.warn("Failed to get items from " + item.getRegistryName() + ": " + ex);
            }
        }
        final Chapter chapter = new Chapter(ServerQuestFile.INSTANCE);
        chapter.id = chapter.file.newID();
        chapter.onCreated();
        chapter.title = "Generated chapter of all items in search creative tab [" + list.size() + "]";
        chapter.icon = new ItemStack(Items.field_151111_aL);
        new MessageCreateObjectResponse(chapter, null).sendToAll();
        FTBQuests.LOGGER.info("Found " + list.size() + " items in total, chapter ID: " + chapter);
        for (int i = 0; i < list.size(); ++i) {
            final Quest quest = new Quest(chapter);
            quest.id = chapter.file.newID();
            quest.onCreated();
            quest.x = i % 40;
            quest.y = i / 40;
            quest.subtitle = ((ItemStack)list.get(i)).serializeNBT().toString();
            new MessageCreateObjectResponse(quest, null).sendToAll();
            final ItemTask task = new ItemTask(quest);
            task.id = chapter.file.newID();
            task.onCreated();
            task.consumeItems = EnumTristate.TRUE;
            task.items.add((ItemStack)list.get(i));
            final NBTTagCompound extra = new NBTTagCompound();
            extra.func_74778_a("type", task.getType().getTypeForNBT());
            new MessageCreateObjectResponse(task, extra).sendToAll();
        }
        ServerQuestFile.INSTANCE.save();
        ServerQuestFile.INSTANCE.saveNow();
    }
}
