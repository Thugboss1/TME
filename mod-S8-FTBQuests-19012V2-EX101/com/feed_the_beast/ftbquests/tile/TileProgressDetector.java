// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigNull;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraft.util.ITickable;

public class TileProgressDetector extends TileWithTeam implements ITickable, IConfigCallback
{
    public int object;
    public boolean level;
    public int redstoneOutput;
    private QuestObject cObject;
    
    public TileProgressDetector() {
        this.object = 0;
        this.level = false;
        this.redstoneOutput = 0;
    }
    
    @Override
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        super.writeData(nbt, type);
        this.cObject = this.getObject();
        if (this.cObject != null) {
            this.object = this.cObject.id;
        }
        if (this.object != 0) {
            nbt.func_74768_a("Object", this.object);
        }
        if (this.level) {
            nbt.func_74757_a("Level", true);
        }
        if (this.redstoneOutput > 0 && !type.item) {
            nbt.func_74774_a("RedstoneOutput", (byte)this.redstoneOutput);
        }
    }
    
    @Override
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        super.readData(nbt, type);
        this.object = nbt.func_74762_e("Object");
        this.level = nbt.func_74767_n("Level");
        if (!type.item) {
            this.redstoneOutput = nbt.func_74771_c("RedstoneOutput");
        }
        this.func_145836_u();
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.cObject = null;
    }
    
    @Nullable
    public QuestObject getObject() {
        if (this.object == 0) {
            return null;
        }
        if (this.cObject == null || this.cObject.invalid) {
            final QuestFile file = FTBQuests.PROXY.getQuestFile(this.field_145850_b);
            if (file == null) {
                return null;
            }
            this.cObject = file.get(this.object);
        }
        return this.cObject;
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.func_145836_u();
        this.func_70296_d();
        this.updateRedstoneOutput();
        BlockUtils.notifyBlockUpdate(this.field_145850_b, this.field_174879_c, this.getBlockState());
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.func_82737_E() % 7L == 0L) {
            this.updateRedstoneOutput();
        }
        this.checkIfDirty();
    }
    
    public void updateRedstoneOutput() {
        final int rout = this.redstoneOutput;
        this.redstoneOutput = 0;
        final QuestFile file = FTBQuests.PROXY.getQuestFile(this.field_145850_b);
        if (file == null) {
            return;
        }
        final QuestData data = file.getData(this.team);
        final QuestObject o = file.get(this.object);
        if (data != null && o != null) {
            final int rel = o.getRelativeProgress(data);
            if (rel >= 100) {
                this.redstoneOutput = 15;
            }
            else if (rel > 0 && this.level) {
                this.redstoneOutput = 1 + (int)(rel * 14.0 / 100.0);
            }
        }
        if (rout != this.redstoneOutput) {
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
            this.func_70296_d();
        }
    }
    
    public void editConfig(final EntityPlayerMP player) {
        final boolean editor = FTBQuests.canEdit((EntityPlayer)player);
        if (!editor && !this.isOwner((EntityPlayer)player)) {
            return;
        }
        final ConfigGroup group0 = ConfigGroup.newGroup("tile");
        group0.setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.progress_detector.name", new Object[0]));
        final ConfigGroup config = group0.getGroup("ftbquests.progress_detector");
        if (editor) {
            config.add("team", (ConfigValue)this.createTeamConfig(), (ConfigValue)ConfigNull.INSTANCE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.team", new Object[0]));
        }
        config.add("object", (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, this.object, QuestObjectType.ALL_PROGRESSING) {
            @Override
            public void setObject(final int v) {
                TileProgressDetector.this.object = v;
                TileProgressDetector.this.cObject = this.file.get(TileProgressDetector.this.object);
            }
        }, (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, 1, QuestObjectType.ALL_PROGRESSING));
        config.addBool("level", () -> this.level, v -> this.level = v, false);
        FTBLibAPI.editServerConfig(player, group0, (IConfigCallback)this);
    }
}
