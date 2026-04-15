// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;
import com.feed_the_beast.ftblib.lib.tile.TileBase;

public class TileQuestBarrier extends TileBase implements IHasConfig, ITickable
{
    public int object;
    private Boolean prevCompleted;
    public boolean completed;
    
    public TileQuestBarrier() {
        this.object = 0;
        this.prevCompleted = null;
        this.completed = false;
    }
    
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        nbt.func_74768_a("object", this.object);
    }
    
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        this.object = nbt.func_74762_e("object");
        if (this.object == 0) {
            try {
                this.object = Long.valueOf(nbt.func_74779_i("object"), 16).intValue();
            }
            catch (final Exception ex) {
                this.object = 0;
            }
        }
        this.prevCompleted = null;
    }
    
    public void editConfig(final EntityPlayerMP player, final boolean editor) {
        if (!editor) {
            return;
        }
        final ConfigGroup group0 = ConfigGroup.newGroup("tile");
        group0.setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.barrier.name", new Object[0]));
        final ConfigGroup config = group0.getGroup("ftbquests.barrier");
        final QuestObject o = this.getObject(ServerQuestFile.INSTANCE);
        config.add("object", (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, (o == null) ? 0 : o.id, QuestObjectType.ALL_PROGRESSING) {
            @Override
            public void setObject(final int v) {
                TileQuestBarrier.this.object = v;
            }
        }, (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, 1, QuestObjectType.ALL_PROGRESSING));
        FTBLibAPI.editServerConfig(player, group0, (IConfigCallback)this);
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.func_145836_u();
        this.func_70296_d();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 7L == 0L) {
            final QuestObject o = this.getObject(ClientQuestFile.INSTANCE);
            this.completed = (o != null && ClientQuestFile.existsWithTeam() && o.isComplete(ClientQuestFile.INSTANCE.self));
            if (this.prevCompleted == null || this.prevCompleted != this.completed) {
                this.prevCompleted = this.completed;
                this.func_70296_d();
            }
        }
        this.checkIfDirty();
    }
    
    protected void sendDirtyUpdate() {
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
            BlockUtils.notifyBlockUpdate(this.field_145850_b, this.field_174879_c, this.getBlockState());
        }
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.prevCompleted = null;
    }
    
    @Nullable
    public QuestObject getObject(final QuestFile file) {
        return file.get(file.getID(this.object));
    }
}
