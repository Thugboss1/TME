// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import java.util.Map;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;

public class CommandReward extends Reward
{
    public String command;
    public boolean playerCommand;
    
    public CommandReward(final Quest quest) {
        super(quest);
        this.command = "/say Hi, @team!";
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.COMMAND;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74778_a("command", this.command);
        if (this.playerCommand) {
            nbt.func_74757_a("player_command", true);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.command = nbt.func_74779_i("command");
        this.playerCommand = nbt.func_74767_n("player_command");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.command);
        data.writeBoolean(this.playerCommand);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.command = data.readString();
        this.playerCommand = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addString("command", () -> this.command, v -> this.command = v, "/say Hi, @team!").setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.reward.ftbquests.command", new Object[0]));
        config.addBool("player", () -> this.playerCommand, v -> this.playerCommand = v, false);
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        final Map<String, Object> overrides = new HashMap<String, Object>();
        overrides.put("p", player.func_70005_c_());
        final BlockPos pos = player.func_180425_c();
        overrides.put("x", pos.func_177958_n());
        overrides.put("y", pos.func_177956_o());
        overrides.put("z", pos.func_177952_p());
        final Chapter chapter = this.getQuestChapter();
        if (chapter != null) {
            overrides.put("chapter", chapter);
        }
        overrides.put("quest", this.quest);
        overrides.put("team", FTBLibAPI.getTeam(player.func_110124_au()));
        String s = this.command;
        for (final Map.Entry<String, Object> entry : overrides.entrySet()) {
            if (entry.getValue() != null) {
                s = s.replace("@" + entry.getKey(), entry.getValue().toString());
            }
        }
        player.field_71133_b.func_71187_D().func_71556_a((ICommandSender)(this.playerCommand ? player : player.field_71133_b), s);
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.reward.ftbquests.command", new Object[0]) + ": " + TextFormatting.RED + this.command;
    }
}
