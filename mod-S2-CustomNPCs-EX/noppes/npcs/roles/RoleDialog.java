// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.api.CustomNPCsException;
import java.util.Iterator;
import noppes.npcs.controllers.PlayerQuestController;
import noppes.npcs.controllers.QuestController;
import noppes.npcs.controllers.data.Quest;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.controllers.data.DialogOption;
import noppes.npcs.controllers.data.DialogCategory;
import noppes.npcs.controllers.data.Dialog;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import java.util.HashMap;
import noppes.npcs.api.entity.data.role.IRoleDialog;

public class RoleDialog extends RoleInterface implements IRoleDialog
{
    public String dialog;
    public int questId;
    public HashMap<Integer, String> options;
    public HashMap<Integer, String> optionsTexts;
    
    public RoleDialog(final EntityNPCInterface npc) {
        super(npc);
        this.dialog = "";
        this.questId = -1;
        this.options = new HashMap<Integer, String>();
        this.optionsTexts = new HashMap<Integer, String>();
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74768_a("RoleQuestId", this.questId);
        compound.func_74778_a("RoleDialog", this.dialog);
        compound.func_74782_a("RoleOptions", NBTTags.nbtIntegerStringMap(this.options));
        compound.func_74782_a("RoleOptionTexts", NBTTags.nbtIntegerStringMap(this.optionsTexts));
        return compound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.questId = compound.func_74762_e("RoleQuestId");
        this.dialog = compound.func_74779_i("RoleDialog");
        this.options = NBTTags.getIntegerStringMap(compound.func_150295_c("RoleOptions", 10));
        this.optionsTexts = NBTTags.getIntegerStringMap(compound.func_150295_c("RoleOptionTexts", 10));
    }
    
    @Override
    public void interact(final EntityPlayer player) {
        if (this.dialog.isEmpty()) {
            this.npc.say(player, this.npc.advanced.getInteractLine());
        }
        else {
            final Dialog d = new Dialog(null);
            d.text = this.dialog;
            for (final Map.Entry<Integer, String> entry : this.options.entrySet()) {
                if (entry.getValue().isEmpty()) {
                    continue;
                }
                final DialogOption option = new DialogOption();
                final String text = this.optionsTexts.get(entry.getKey());
                if (text != null && !text.isEmpty()) {
                    option.optionType = 3;
                }
                else {
                    option.optionType = 0;
                }
                option.title = entry.getValue();
                d.options.put(entry.getKey(), option);
            }
            NoppesUtilServer.openDialog(player, this.npc, d);
        }
        final Quest quest = QuestController.instance.quests.get(this.questId);
        if (quest != null) {
            PlayerQuestController.addActiveQuest(quest, player);
        }
    }
    
    @Override
    public String getDialog() {
        return this.dialog;
    }
    
    @Override
    public void setDialog(final String text) {
        this.dialog = text;
    }
    
    @Override
    public String getOption(final int option) {
        return this.options.get(option);
    }
    
    @Override
    public void setOption(final int option, final String text) {
        if (option < 1 || option > 6) {
            throw new CustomNPCsException("Wrong dialog option slot given: " + option, new Object[0]);
        }
        this.options.put(option, text);
    }
    
    @Override
    public String getOptionDialog(final int option) {
        return this.optionsTexts.get(option);
    }
    
    @Override
    public void setOptionDialog(final int option, final String text) {
        if (option < 1 || option > 6) {
            throw new CustomNPCsException("Wrong dialog option slot given: " + option, new Object[0]);
        }
        this.optionsTexts.put(option, text);
    }
}
