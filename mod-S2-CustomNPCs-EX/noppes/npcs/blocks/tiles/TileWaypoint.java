// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks.tiles;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import noppes.npcs.controllers.data.PlayerQuestData;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.translation.I18n;
import noppes.npcs.quests.QuestLocation;
import noppes.npcs.controllers.data.QuestData;
import noppes.npcs.controllers.data.PlayerData;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.util.ITickable;

public class TileWaypoint extends TileNpcEntity implements ITickable
{
    public String name;
    private int ticks;
    private List<EntityPlayer> recentlyChecked;
    private List<EntityPlayer> toCheck;
    public int range;
    
    public TileWaypoint() {
        this.name = "";
        this.ticks = 10;
        this.recentlyChecked = new ArrayList<EntityPlayer>();
        this.range = 10;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K || this.name.isEmpty()) {
            return;
        }
        --this.ticks;
        if (this.ticks > 0) {
            return;
        }
        this.ticks = 10;
        (this.toCheck = this.getPlayerList(this.range, this.range, this.range)).removeAll(this.recentlyChecked);
        final List<EntityPlayer> listMax = this.getPlayerList(this.range + 10, this.range + 10, this.range + 10);
        this.recentlyChecked.retainAll(listMax);
        this.recentlyChecked.addAll(this.toCheck);
        if (this.toCheck.isEmpty()) {
            return;
        }
        for (final EntityPlayer player : this.toCheck) {
            final PlayerData pdata = PlayerData.get(player);
            final PlayerQuestData playerdata = pdata.questData;
            for (final QuestData data : playerdata.activeQuests.values()) {
                if (data.quest.type != 3) {
                    continue;
                }
                final QuestLocation quest = (QuestLocation)data.quest.questInterface;
                if (!quest.setFound(data, this.name)) {
                    continue;
                }
                player.func_145747_a((ITextComponent)new TextComponentTranslation(this.name + " " + I18n.func_74838_a("quest.found"), new Object[0]));
                playerdata.checkQuestCompletion(player, 3);
                pdata.updateClient = true;
            }
        }
    }
    
    private List<EntityPlayer> getPlayerList(final int x, final int y, final int z) {
        return this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)).func_72314_b((double)x, (double)y, (double)z));
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.name = compound.func_74779_i("LocationName");
        this.range = compound.func_74762_e("LocationRange");
        if (this.range < 2) {
            this.range = 2;
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        if (!this.name.isEmpty()) {
            compound.func_74778_a("LocationName", this.name);
        }
        compound.func_74768_a("LocationRange", this.range);
        return super.func_189515_b(compound);
    }
}
