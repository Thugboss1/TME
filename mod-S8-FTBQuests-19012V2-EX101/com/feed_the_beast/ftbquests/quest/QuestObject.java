// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;

public abstract class QuestObject extends QuestObjectBase
{
    public boolean disableToast;
    
    public QuestObject() {
        this.disableToast = false;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        if (this.disableToast) {
            nbt.func_74757_a("disable_toast", true);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.disableToast = nbt.func_74767_n("disable_toast");
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeBoolean(this.disableToast);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.disableToast = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addBool("disable_toast", () -> this.disableToast, v -> this.disableToast = v, false).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.disable_completion_toast", new Object[0])).setCanEdit(this.getQuestChapter() == null || !this.getQuestChapter().alwaysInvisible).setOrder(10);
    }
    
    @Override
    public abstract void changeProgress(final QuestData p0, final ChangeProgress p1);
    
    public abstract int getRelativeProgressFromChildren(final QuestData p0);
    
    public final int getRelativeProgress(final QuestData data) {
        if (!this.cacheProgress()) {
            return this.getRelativeProgressFromChildren(data);
        }
        if (data.progressCache == null) {
            (data.progressCache = new Int2ByteOpenHashMap()).defaultReturnValue((byte)(-1));
        }
        int i = data.progressCache.get(this.id);
        if (i == -1) {
            i = this.getRelativeProgressFromChildren(data);
            data.progressCache.put(this.id, (byte)i);
        }
        return i;
    }
    
    public boolean cacheProgress() {
        return true;
    }
    
    public static int getRelativeProgressFromChildren(final int progressSum, final int count) {
        if (count <= 0 || progressSum <= 0) {
            return 0;
        }
        if (progressSum >= count * 100) {
            return 100;
        }
        return Math.max(1, (int)(progressSum / (double)count));
    }
    
    public final boolean isStarted(final QuestData data) {
        return this.getRelativeProgress(data) > 0;
    }
    
    public final boolean isComplete(final QuestData data) {
        return this.getRelativeProgress(data) >= 100;
    }
    
    public boolean isVisible(final QuestData data) {
        return true;
    }
    
    public void onCompleted(final QuestData data, final List<EntityPlayerMP> onlineMembers, final List<EntityPlayerMP> notifiedPlayers) {
    }
    
    @Override
    public abstract String getAltTitle();
    
    protected boolean verifyDependenciesInternal(final QuestObject original, final boolean firstLoop) {
        return true;
    }
}
