// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import noppes.npcs.api.CustomNPCsException;
import net.minecraft.util.math.MathHelper;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.controllers.PlayerQuestController;
import noppes.npcs.controllers.FactionController;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import java.util.Set;
import net.minecraft.scoreboard.ServerScoreboard;
import noppes.npcs.CustomNpcs;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.VersionCompatibility;
import noppes.npcs.constants.EnumAvailabilityScoreboard;
import noppes.npcs.constants.EnumAvailabilityFaction;
import noppes.npcs.constants.EnumAvailabilityFactionType;
import noppes.npcs.constants.EnumDayTime;
import noppes.npcs.constants.EnumAvailabilityQuest;
import noppes.npcs.constants.EnumAvailabilityDialog;
import noppes.npcs.api.handler.data.IAvailability;
import noppes.npcs.ICompatibilty;

public class Availability implements ICompatibilty, IAvailability
{
    public int version;
    public EnumAvailabilityDialog dialogAvailable;
    public EnumAvailabilityDialog dialog2Available;
    public EnumAvailabilityDialog dialog3Available;
    public EnumAvailabilityDialog dialog4Available;
    public int dialogId;
    public int dialog2Id;
    public int dialog3Id;
    public int dialog4Id;
    public EnumAvailabilityQuest questAvailable;
    public EnumAvailabilityQuest quest2Available;
    public EnumAvailabilityQuest quest3Available;
    public EnumAvailabilityQuest quest4Available;
    public int questId;
    public int quest2Id;
    public int quest3Id;
    public int quest4Id;
    public EnumDayTime daytime;
    public int factionId;
    public int faction2Id;
    public EnumAvailabilityFactionType factionAvailable;
    public EnumAvailabilityFactionType faction2Available;
    public EnumAvailabilityFaction factionStance;
    public EnumAvailabilityFaction faction2Stance;
    public EnumAvailabilityScoreboard scoreboardType;
    public EnumAvailabilityScoreboard scoreboard2Type;
    public String scoreboardObjective;
    public String scoreboard2Objective;
    public int scoreboardValue;
    public int scoreboard2Value;
    public int minPlayerLevel;
    
    public Availability() {
        this.version = VersionCompatibility.ModRev;
        this.dialogAvailable = EnumAvailabilityDialog.Always;
        this.dialog2Available = EnumAvailabilityDialog.Always;
        this.dialog3Available = EnumAvailabilityDialog.Always;
        this.dialog4Available = EnumAvailabilityDialog.Always;
        this.dialogId = -1;
        this.dialog2Id = -1;
        this.dialog3Id = -1;
        this.dialog4Id = -1;
        this.questAvailable = EnumAvailabilityQuest.Always;
        this.quest2Available = EnumAvailabilityQuest.Always;
        this.quest3Available = EnumAvailabilityQuest.Always;
        this.quest4Available = EnumAvailabilityQuest.Always;
        this.questId = -1;
        this.quest2Id = -1;
        this.quest3Id = -1;
        this.quest4Id = -1;
        this.daytime = EnumDayTime.Always;
        this.factionId = -1;
        this.faction2Id = -1;
        this.factionAvailable = EnumAvailabilityFactionType.Always;
        this.faction2Available = EnumAvailabilityFactionType.Always;
        this.factionStance = EnumAvailabilityFaction.Friendly;
        this.faction2Stance = EnumAvailabilityFaction.Friendly;
        this.scoreboardType = EnumAvailabilityScoreboard.EQUAL;
        this.scoreboard2Type = EnumAvailabilityScoreboard.EQUAL;
        this.scoreboardObjective = "";
        this.scoreboard2Objective = "";
        this.scoreboardValue = 1;
        this.scoreboard2Value = 1;
        this.minPlayerLevel = 0;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.version = compound.func_74762_e("ModRev");
        VersionCompatibility.CheckAvailabilityCompatibility(this, compound);
        this.dialogAvailable = EnumAvailabilityDialog.values()[compound.func_74762_e("AvailabilityDialog")];
        this.dialog2Available = EnumAvailabilityDialog.values()[compound.func_74762_e("AvailabilityDialog2")];
        this.dialog3Available = EnumAvailabilityDialog.values()[compound.func_74762_e("AvailabilityDialog3")];
        this.dialog4Available = EnumAvailabilityDialog.values()[compound.func_74762_e("AvailabilityDialog4")];
        this.dialogId = compound.func_74762_e("AvailabilityDialogId");
        this.dialog2Id = compound.func_74762_e("AvailabilityDialog2Id");
        this.dialog3Id = compound.func_74762_e("AvailabilityDialog3Id");
        this.dialog4Id = compound.func_74762_e("AvailabilityDialog4Id");
        this.questAvailable = EnumAvailabilityQuest.values()[compound.func_74762_e("AvailabilityQuest")];
        this.quest2Available = EnumAvailabilityQuest.values()[compound.func_74762_e("AvailabilityQuest2")];
        this.quest3Available = EnumAvailabilityQuest.values()[compound.func_74762_e("AvailabilityQuest3")];
        this.quest4Available = EnumAvailabilityQuest.values()[compound.func_74762_e("AvailabilityQuest4")];
        this.questId = compound.func_74762_e("AvailabilityQuestId");
        this.quest2Id = compound.func_74762_e("AvailabilityQuest2Id");
        this.quest3Id = compound.func_74762_e("AvailabilityQuest3Id");
        this.quest4Id = compound.func_74762_e("AvailabilityQuest4Id");
        this.setFactionAvailability(compound.func_74762_e("AvailabilityFaction"));
        this.setFactionAvailabilityStance(compound.func_74762_e("AvailabilityFactionStance"));
        this.setFaction2Availability(compound.func_74762_e("AvailabilityFaction2"));
        this.setFaction2AvailabilityStance(compound.func_74762_e("AvailabilityFaction2Stance"));
        this.factionId = compound.func_74762_e("AvailabilityFactionId");
        this.faction2Id = compound.func_74762_e("AvailabilityFaction2Id");
        this.scoreboardObjective = compound.func_74779_i("AvailabilityScoreboardObjective");
        this.scoreboard2Objective = compound.func_74779_i("AvailabilityScoreboard2Objective");
        this.initScore(this.scoreboardObjective);
        this.initScore(this.scoreboard2Objective);
        this.scoreboardType = EnumAvailabilityScoreboard.values()[compound.func_74762_e("AvailabilityScoreboardType")];
        this.scoreboard2Type = EnumAvailabilityScoreboard.values()[compound.func_74762_e("AvailabilityScoreboard2Type")];
        this.scoreboardValue = compound.func_74762_e("AvailabilityScoreboardValue");
        this.scoreboard2Value = compound.func_74762_e("AvailabilityScoreboard2Value");
        this.daytime = EnumDayTime.values()[compound.func_74762_e("AvailabilityDayTime")];
        this.minPlayerLevel = compound.func_74762_e("AvailabilityMinPlayerLevel");
    }
    
    private void initScore(final String objective) {
        if (objective.isEmpty()) {
            return;
        }
        if (CustomNpcs.Server == null) {
            return;
        }
        for (final WorldServer world : CustomNpcs.Server.field_71305_c) {
            final ServerScoreboard board = (ServerScoreboard)world.field_96442_D;
            final ScoreObjective so = board.func_96518_b(objective);
            if (so != null) {
                final Set<ScoreObjective> addedObjectives = (Set<ScoreObjective>)ObfuscationReflectionHelper.getPrivateValue((Class)ServerScoreboard.class, (Object)board, 1);
                if (!addedObjectives.contains(so)) {
                    board.func_96549_e(so);
                }
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74768_a("ModRev", this.version);
        compound.func_74768_a("AvailabilityDialog", this.dialogAvailable.ordinal());
        compound.func_74768_a("AvailabilityDialog2", this.dialog2Available.ordinal());
        compound.func_74768_a("AvailabilityDialog3", this.dialog3Available.ordinal());
        compound.func_74768_a("AvailabilityDialog4", this.dialog4Available.ordinal());
        compound.func_74768_a("AvailabilityDialogId", this.dialogId);
        compound.func_74768_a("AvailabilityDialog2Id", this.dialog2Id);
        compound.func_74768_a("AvailabilityDialog3Id", this.dialog3Id);
        compound.func_74768_a("AvailabilityDialog4Id", this.dialog4Id);
        compound.func_74768_a("AvailabilityQuest", this.questAvailable.ordinal());
        compound.func_74768_a("AvailabilityQuest2", this.quest2Available.ordinal());
        compound.func_74768_a("AvailabilityQuest3", this.quest3Available.ordinal());
        compound.func_74768_a("AvailabilityQuest4", this.quest4Available.ordinal());
        compound.func_74768_a("AvailabilityQuestId", this.questId);
        compound.func_74768_a("AvailabilityQuest2Id", this.quest2Id);
        compound.func_74768_a("AvailabilityQuest3Id", this.quest3Id);
        compound.func_74768_a("AvailabilityQuest4Id", this.quest4Id);
        compound.func_74768_a("AvailabilityFaction", this.factionAvailable.ordinal());
        compound.func_74768_a("AvailabilityFaction2", this.faction2Available.ordinal());
        compound.func_74768_a("AvailabilityFactionStance", this.factionStance.ordinal());
        compound.func_74768_a("AvailabilityFaction2Stance", this.faction2Stance.ordinal());
        compound.func_74768_a("AvailabilityFactionId", this.factionId);
        compound.func_74768_a("AvailabilityFaction2Id", this.faction2Id);
        compound.func_74778_a("AvailabilityScoreboardObjective", this.scoreboardObjective);
        compound.func_74778_a("AvailabilityScoreboard2Objective", this.scoreboard2Objective);
        compound.func_74768_a("AvailabilityScoreboardType", this.scoreboardType.ordinal());
        compound.func_74768_a("AvailabilityScoreboard2Type", this.scoreboard2Type.ordinal());
        compound.func_74768_a("AvailabilityScoreboardValue", this.scoreboardValue);
        compound.func_74768_a("AvailabilityScoreboard2Value", this.scoreboard2Value);
        compound.func_74768_a("AvailabilityDayTime", this.daytime.ordinal());
        compound.func_74768_a("AvailabilityMinPlayerLevel", this.minPlayerLevel);
        return compound;
    }
    
    public void setFactionAvailability(final int value) {
        this.factionAvailable = EnumAvailabilityFactionType.values()[value];
    }
    
    public void setFaction2Availability(final int value) {
        this.faction2Available = EnumAvailabilityFactionType.values()[value];
    }
    
    public void setFactionAvailabilityStance(final int integer) {
        this.factionStance = EnumAvailabilityFaction.values()[integer];
    }
    
    public void setFaction2AvailabilityStance(final int integer) {
        this.faction2Stance = EnumAvailabilityFaction.values()[integer];
    }
    
    public boolean isAvailable(final EntityPlayer player) {
        if (this.daytime == EnumDayTime.Day) {
            final long time = player.field_70170_p.func_72820_D() % 24000L;
            if (time > 12000L) {
                return false;
            }
        }
        if (this.daytime == EnumDayTime.Night) {
            final long time = player.field_70170_p.func_72820_D() % 24000L;
            if (time < 12000L) {
                return false;
            }
        }
        return this.dialogAvailable(this.dialogId, this.dialogAvailable, player) && this.dialogAvailable(this.dialog2Id, this.dialog2Available, player) && this.dialogAvailable(this.dialog3Id, this.dialog3Available, player) && this.dialogAvailable(this.dialog4Id, this.dialog4Available, player) && this.questAvailable(this.questId, this.questAvailable, player) && this.questAvailable(this.quest2Id, this.quest2Available, player) && this.questAvailable(this.quest3Id, this.quest3Available, player) && this.questAvailable(this.quest4Id, this.quest4Available, player) && this.factionAvailable(this.factionId, this.factionStance, this.factionAvailable, player) && this.factionAvailable(this.faction2Id, this.faction2Stance, this.faction2Available, player) && this.scoreboardAvailable(player, this.scoreboardObjective, this.scoreboardType, this.scoreboardValue) && this.scoreboardAvailable(player, this.scoreboard2Objective, this.scoreboard2Type, this.scoreboard2Value) && player.field_71068_ca >= this.minPlayerLevel;
    }
    
    private boolean scoreboardAvailable(final EntityPlayer player, final String objective, final EnumAvailabilityScoreboard type, final int value) {
        if (objective.isEmpty()) {
            return true;
        }
        final ScoreObjective sbObjective = player.func_96123_co().func_96518_b(objective);
        if (sbObjective == null) {
            return false;
        }
        if (!player.func_96123_co().func_178819_b(player.func_70005_c_(), sbObjective)) {
            return false;
        }
        final int i = player.func_96123_co().func_96529_a(player.func_70005_c_(), sbObjective).func_96652_c();
        if (type == EnumAvailabilityScoreboard.EQUAL) {
            return i == value;
        }
        if (type == EnumAvailabilityScoreboard.BIGGER) {
            return i > value;
        }
        return i < value;
    }
    
    private boolean factionAvailable(final int id, final EnumAvailabilityFaction stance, final EnumAvailabilityFactionType available, final EntityPlayer player) {
        if (available == EnumAvailabilityFactionType.Always) {
            return true;
        }
        final Faction faction = FactionController.instance.getFaction(id);
        if (faction == null) {
            return true;
        }
        final PlayerFactionData data = PlayerData.get(player).factionData;
        final int points = data.getFactionPoints(player, id);
        EnumAvailabilityFaction current = EnumAvailabilityFaction.Neutral;
        if (points < faction.neutralPoints) {
            current = EnumAvailabilityFaction.Hostile;
        }
        if (points >= faction.friendlyPoints) {
            current = EnumAvailabilityFaction.Friendly;
        }
        return (available == EnumAvailabilityFactionType.Is && stance == current) || (available == EnumAvailabilityFactionType.IsNot && stance != current);
    }
    
    public boolean dialogAvailable(final int id, final EnumAvailabilityDialog en, final EntityPlayer player) {
        if (en == EnumAvailabilityDialog.Always) {
            return true;
        }
        final boolean hasRead = PlayerData.get(player).dialogData.dialogsRead.contains(id);
        return (hasRead && en == EnumAvailabilityDialog.After) || (!hasRead && en == EnumAvailabilityDialog.Before);
    }
    
    public boolean questAvailable(final int id, final EnumAvailabilityQuest en, final EntityPlayer player) {
        return en == EnumAvailabilityQuest.Always || (en == EnumAvailabilityQuest.After && PlayerQuestController.isQuestFinished(player, id)) || (en == EnumAvailabilityQuest.Before && !PlayerQuestController.isQuestFinished(player, id)) || (en == EnumAvailabilityQuest.Active && PlayerQuestController.isQuestActive(player, id)) || (en == EnumAvailabilityQuest.NotActive && !PlayerQuestController.isQuestActive(player, id)) || (en == EnumAvailabilityQuest.Completed && PlayerQuestController.isQuestCompleted(player, id)) || (en == EnumAvailabilityQuest.CanStart && PlayerQuestController.canQuestBeAccepted(player, id));
    }
    
    @Override
    public int getVersion() {
        return this.version;
    }
    
    @Override
    public void setVersion(final int version) {
        this.version = version;
    }
    
    @Override
    public boolean isAvailable(final IPlayer player) {
        return this.isAvailable(player.getMCEntity());
    }
    
    @Override
    public int getDaytime() {
        return this.daytime.ordinal();
    }
    
    @Override
    public void setDaytime(final int type) {
        this.daytime = EnumDayTime.values()[MathHelper.func_76125_a(type, 0, 2)];
    }
    
    @Override
    public int getMinPlayerLevel() {
        return this.minPlayerLevel;
    }
    
    @Override
    public void setMinPlayerLevel(final int level) {
        this.minPlayerLevel = level;
    }
    
    @Override
    public int getDialog(final int i) {
        if (i < 0 && i > 3) {
            throw new CustomNPCsException(i + " isnt between 0 and 3", new Object[0]);
        }
        if (i == 0) {
            return this.dialogId;
        }
        if (i == 1) {
            return this.dialog2Id;
        }
        if (i == 2) {
            return this.dialog3Id;
        }
        return this.dialog4Id;
    }
    
    @Override
    public void setDialog(final int i, final int id, final int type) {
        if (i < 0 && i > 3) {
            throw new CustomNPCsException(i + " isnt between 0 and 3", new Object[0]);
        }
        final EnumAvailabilityDialog e = EnumAvailabilityDialog.values()[MathHelper.func_76125_a(type, 0, 2)];
        if (i == 0) {
            this.dialogId = id;
            this.dialogAvailable = e;
        }
        else if (i == 1) {
            this.dialog2Id = id;
            this.dialog2Available = e;
        }
        else if (i == 2) {
            this.dialog3Id = id;
            this.dialog3Available = e;
        }
        else if (i == 3) {
            this.dialog4Id = id;
            this.dialog4Available = e;
        }
    }
    
    @Override
    public void removeDialog(final int i) {
        if (i < 0 && i > 3) {
            throw new CustomNPCsException(i + " isnt between 0 and 3", new Object[0]);
        }
        if (i == 0) {
            this.dialogId = -1;
            this.dialogAvailable = EnumAvailabilityDialog.Always;
        }
        else if (i == 1) {
            this.dialog2Id = -1;
            this.dialog2Available = EnumAvailabilityDialog.Always;
        }
        else if (i == 2) {
            this.dialog3Id = -1;
            this.dialog3Available = EnumAvailabilityDialog.Always;
        }
        else if (i == 3) {
            this.dialog4Id = -1;
            this.dialog4Available = EnumAvailabilityDialog.Always;
        }
    }
    
    @Override
    public int getQuest(final int i) {
        if (i < 0 && i > 3) {
            throw new CustomNPCsException(i + " isnt between 0 and 3", new Object[0]);
        }
        if (i == 0) {
            return this.questId;
        }
        if (i == 1) {
            return this.quest2Id;
        }
        if (i == 2) {
            return this.quest3Id;
        }
        return this.quest4Id;
    }
    
    @Override
    public void setQuest(final int i, final int id, final int type) {
        if (i < 0 && i > 3) {
            throw new CustomNPCsException(i + " isnt between 0 and 3", new Object[0]);
        }
        final EnumAvailabilityQuest e = EnumAvailabilityQuest.values()[MathHelper.func_76125_a(type, 0, 5)];
        if (i == 0) {
            this.questId = id;
            this.questAvailable = e;
        }
        else if (i == 1) {
            this.quest2Id = id;
            this.quest2Available = e;
        }
        else if (i == 2) {
            this.quest3Id = id;
            this.quest3Available = e;
        }
        else if (i == 3) {
            this.quest4Id = id;
            this.quest4Available = e;
        }
    }
    
    @Override
    public void removeQuest(final int i) {
        if (i < 0 && i > 3) {
            throw new CustomNPCsException(i + " isnt between 0 and 3", new Object[0]);
        }
        if (i == 0) {
            this.questId = -1;
            this.questAvailable = EnumAvailabilityQuest.Always;
        }
        else if (i == 1) {
            this.quest2Id = -1;
            this.quest2Available = EnumAvailabilityQuest.Always;
        }
        else if (i == 2) {
            this.quest3Id = -1;
            this.quest3Available = EnumAvailabilityQuest.Always;
        }
        else if (i == 3) {
            this.quest4Id = -1;
            this.quest4Available = EnumAvailabilityQuest.Always;
        }
    }
    
    @Override
    public void setFaction(final int i, final int id, final int type, final int stance) {
        if (i < 0 && i > 1) {
            throw new CustomNPCsException(i + " isnt between 0 and 1", new Object[0]);
        }
        final EnumAvailabilityFactionType e = EnumAvailabilityFactionType.values()[MathHelper.func_76125_a(type, 0, 2)];
        final EnumAvailabilityFaction ee = EnumAvailabilityFaction.values()[MathHelper.func_76125_a(stance, 0, 2)];
        if (i == 0) {
            this.factionId = id;
            this.factionAvailable = e;
            this.factionStance = ee;
        }
        else if (i == 1) {
            this.faction2Id = id;
            this.faction2Available = e;
            this.faction2Stance = ee;
        }
    }
    
    @Override
    public void setScoreboard(final int i, String objective, final int type, final int value) {
        if (i < 0 && i > 1) {
            throw new CustomNPCsException(i + " isnt between 0 and 1", new Object[0]);
        }
        if (objective == null) {
            objective = "";
        }
        final EnumAvailabilityScoreboard e = EnumAvailabilityScoreboard.values()[MathHelper.func_76125_a(type, 0, 2)];
        if (i == 0) {
            this.scoreboardObjective = objective;
            this.scoreboardType = e;
            this.scoreboardValue = value;
        }
        else if (i == 1) {
            this.scoreboard2Objective = objective;
            this.scoreboard2Type = e;
            this.scoreboard2Value = value;
        }
    }
    
    @Override
    public void removeFaction(final int i) {
        if (i < 0 && i > 1) {
            throw new CustomNPCsException(i + " isnt between 0 and 1", new Object[0]);
        }
        if (i == 0) {
            this.factionId = -1;
            this.factionAvailable = EnumAvailabilityFactionType.Always;
            this.factionStance = EnumAvailabilityFaction.Friendly;
        }
        else if (i == 1) {
            this.faction2Id = -1;
            this.faction2Available = EnumAvailabilityFactionType.Always;
            this.faction2Stance = EnumAvailabilityFaction.Friendly;
        }
    }
}
