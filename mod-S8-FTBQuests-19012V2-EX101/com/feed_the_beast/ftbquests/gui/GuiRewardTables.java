// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import java.util.regex.Matcher;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import java.util.regex.Pattern;
import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import com.feed_the_beast.ftbquests.quest.reward.RandomReward;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.net.edit.MessageCreateObject;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;

public class GuiRewardTables extends GuiButtonListBase
{
    public GuiRewardTables() {
        this.setTitle(I18n.func_135052_a("ftbquests.reward_tables", new Object[0]));
        this.setHasSearchBox(true);
        this.setBorder(1, 1, 1);
    }
    
    public void addButtons(final Panel panel) {
        final SimpleTextButton button = new SimpleTextButton(panel, I18n.func_135052_a("gui.add", new Object[0]), GuiIcons.ADD) {
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                new GuiEditConfigValue("id", (ConfigValue)new ConfigString(""), (value, set) -> {
                    GuiRewardTables.this.openGui();
                    if (set) {
                        final RewardTable table = new RewardTable(ClientQuestFile.INSTANCE);
                        table.title = value.getString();
                        new MessageCreateObject(table, null).sendToServer();
                    }
                }).openGui();
            }
        };
        button.setHeight(14);
        panel.add((Widget)button);
        for (final RewardTable table : ClientQuestFile.INSTANCE.rewardTables) {
            panel.add((Widget)new ButtonRewardTable(panel, table));
        }
    }
    
    public Theme getTheme() {
        return FTBQuestsTheme.INSTANCE;
    }
    
    private class ButtonRewardTable extends SimpleTextButton
    {
        private final RewardTable table;
        
        public ButtonRewardTable(final Panel panel, final RewardTable t) {
            super(panel, t.getTitle(), t.getIcon());
            this.table = t;
            this.setHeight(14);
            if (this.table.lootCrate != null) {
                this.title = TextFormatting.YELLOW + this.title;
            }
        }
        
        public void onClicked(final MouseButton button) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: new             Ljava/util/ArrayList;
            //     6: dup            
            //     7: invokespecial   java/util/ArrayList.<init>:()V
            //    10: astore_2        /* contextMenu */
            //    11: aload_2         /* contextMenu */
            //    12: aload_0         /* this */
            //    13: getfield        com/feed_the_beast/ftbquests/gui/GuiRewardTables$ButtonRewardTable.this$0:Lcom/feed_the_beast/ftbquests/gui/GuiRewardTables;
            //    16: aload_0         /* this */
            //    17: getfield        com/feed_the_beast/ftbquests/gui/GuiRewardTables$ButtonRewardTable.table:Lcom/feed_the_beast/ftbquests/quest/loot/RewardTable;
            //    20: invokestatic    com/feed_the_beast/ftbquests/gui/tree/GuiQuestTree.addObjectMenuItems:(Ljava/util/List;Lcom/feed_the_beast/ftblib/lib/gui/IOpenableGui;Lcom/feed_the_beast/ftbquests/quest/QuestObjectBase;)V
            //    23: aload_2         /* contextMenu */
            //    24: new             Lcom/feed_the_beast/ftbquests/gui/GuiRewardTables$ButtonRewardTable$1;
            //    27: dup            
            //    28: aload_0         /* this */
            //    29: ldc             "item.ftbquests.lootcrate.name"
            //    31: iconst_0       
            //    32: anewarray       Ljava/lang/Object;
            //    35: invokestatic    net/minecraft/client/resources/I18n.func_135052_a:(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
            //    38: getstatic       com/feed_the_beast/ftblib/lib/gui/GuiIcons.ACCEPT:Lcom/feed_the_beast/ftblib/lib/icon/Icon;
            //    41: aload_0         /* this */
            //    42: invokedynamic   BootstrapMethod #0, run:(Lcom/feed_the_beast/ftbquests/gui/GuiRewardTables$ButtonRewardTable;)Ljava/lang/Runnable;
            //    47: invokespecial   com/feed_the_beast/ftbquests/gui/GuiRewardTables$ButtonRewardTable$1.<init>:(Lcom/feed_the_beast/ftbquests/gui/GuiRewardTables$ButtonRewardTable;Ljava/lang/String;Lcom/feed_the_beast/ftblib/lib/icon/Icon;Ljava/lang/Runnable;)V
            //    50: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
            //    55: pop            
            //    56: aload_0         /* this */
            //    57: invokevirtual   com/feed_the_beast/ftbquests/gui/GuiRewardTables$ButtonRewardTable.getGui:()Lcom/feed_the_beast/ftblib/lib/gui/GuiBase;
            //    60: aload_2         /* contextMenu */
            //    61: invokevirtual   com/feed_the_beast/ftblib/lib/gui/GuiBase.openContextMenu:(Ljava/util/List;)Lcom/feed_the_beast/ftblib/lib/gui/ContextMenu;
            //    64: pop            
            //    65: return         
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public void addMouseOverText(final List<String> list) {
            super.addMouseOverText((List)list);
            int usedIn = 0;
            for (final Chapter chapter : this.table.file.chapters) {
                for (final Quest quest : chapter.quests) {
                    for (final Reward reward : quest.rewards) {
                        if (reward instanceof RandomReward && ((RandomReward)reward).table == this.table) {
                            ++usedIn;
                        }
                    }
                }
            }
            if (usedIn > 0) {
                list.add(TextFormatting.GRAY + I18n.func_135052_a("ftbquests.reward_table.used_in", new Object[] { usedIn }));
            }
            this.table.addMouseOverText(list, true, true);
        }
    }
}
