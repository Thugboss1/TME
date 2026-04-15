// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.util.Collection;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IQuest;
import java.util.List;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import noppes.npcs.api.handler.data.IQuestCategory;

public class QuestCategory implements IQuestCategory
{
    public HashMap<Integer, Quest> quests;
    public int id;
    public String title;
    
    public QuestCategory() {
        this.id = -1;
        this.title = "";
        this.quests = new HashMap<Integer, Quest>();
    }
    
    public void readNBT(final NBTTagCompound nbttagcompound) {
        this.id = nbttagcompound.func_74762_e("Slot");
        this.title = nbttagcompound.func_74779_i("Title");
        final NBTTagList dialogsList = nbttagcompound.func_150295_c("Dialogs", 10);
        if (dialogsList != null) {
            for (int ii = 0; ii < dialogsList.func_74745_c(); ++ii) {
                final NBTTagCompound nbttagcompound2 = dialogsList.func_150305_b(ii);
                final Quest quest = new Quest(this);
                quest.readNBT(nbttagcompound2);
                this.quests.put(quest.id, quest);
            }
        }
    }
    
    public NBTTagCompound writeNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("Slot", this.id);
        nbttagcompound.func_74778_a("Title", this.title);
        final NBTTagList dialogs = new NBTTagList();
        for (final int dialogId : this.quests.keySet()) {
            final Quest quest = this.quests.get(dialogId);
            dialogs.func_74742_a((NBTBase)quest.writeToNBT(new NBTTagCompound()));
        }
        nbttagcompound.func_74782_a("Dialogs", (NBTBase)dialogs);
        return nbttagcompound;
    }
    
    @Override
    public List<IQuest> quests() {
        return new ArrayList<IQuest>(this.quests.values());
    }
    
    @Override
    public String getName() {
        return this.title;
    }
    
    @Override
    public IQuest create() {
        return new Quest(this);
    }
}
