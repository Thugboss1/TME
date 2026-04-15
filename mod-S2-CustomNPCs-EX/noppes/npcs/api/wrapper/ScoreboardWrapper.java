// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.scoreboard.ScorePlayerTeam;
import noppes.npcs.api.IScoreboardTeam;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;
import net.minecraft.scoreboard.Score;
import noppes.npcs.api.CustomNPCsException;
import net.minecraft.scoreboard.IScoreCriteria;
import java.util.List;
import java.util.Collection;
import net.minecraft.scoreboard.ScoreObjective;
import java.util.ArrayList;
import noppes.npcs.api.IScoreboardObjective;
import net.minecraft.server.MinecraftServer;
import net.minecraft.scoreboard.Scoreboard;
import noppes.npcs.api.IScoreboard;

public class ScoreboardWrapper implements IScoreboard
{
    private Scoreboard board;
    private MinecraftServer server;
    
    protected ScoreboardWrapper(final MinecraftServer server) {
        this.server = server;
        this.board = server.func_71218_a(0).func_96441_U();
    }
    
    @Override
    public IScoreboardObjective[] getObjectives() {
        final List<ScoreObjective> collection = new ArrayList<ScoreObjective>(this.board.func_96514_c());
        final IScoreboardObjective[] objectives = new IScoreboardObjective[collection.size()];
        for (int i = 0; i < collection.size(); ++i) {
            objectives[i] = new ScoreboardObjectiveWrapper(this.board, collection.get(i));
        }
        return objectives;
    }
    
    @Override
    public String[] getPlayerList() {
        final Collection<String> collection = this.board.func_96526_d();
        return collection.toArray(new String[collection.size()]);
    }
    
    @Override
    public IScoreboardObjective getObjective(final String name) {
        final ScoreObjective obj = this.board.func_96518_b(name);
        if (obj == null) {
            return null;
        }
        return new ScoreboardObjectiveWrapper(this.board, obj);
    }
    
    @Override
    public boolean hasObjective(final String objective) {
        return this.board.func_96518_b(objective) != null;
    }
    
    @Override
    public void removeObjective(final String objective) {
        final ScoreObjective obj = this.board.func_96518_b(objective);
        if (obj != null) {
            this.board.func_96519_k(obj);
        }
    }
    
    @Override
    public IScoreboardObjective addObjective(final String objective, final String criteria) {
        final IScoreCriteria icriteria = IScoreCriteria.field_96643_a.get(criteria);
        if (icriteria == null) {
            throw new CustomNPCsException("Unknown score criteria: %s", new Object[] { criteria });
        }
        if (objective.length() <= 0 || objective.length() > 16) {
            throw new CustomNPCsException("Score objective must be between 1-16 characters: %s", new Object[] { objective });
        }
        final ScoreObjective obj = this.board.func_96535_a(objective, icriteria);
        return new ScoreboardObjectiveWrapper(this.board, obj);
    }
    
    @Override
    public void setPlayerScore(final String player, final String objective, final int score, final String datatag) {
        final ScoreObjective objec = this.getObjectiveWithException(objective);
        if (objec.func_96680_c().func_96637_b() || score < Integer.MIN_VALUE || score > Integer.MAX_VALUE || !this.test(datatag)) {
            return;
        }
        final Score sco = this.board.func_96529_a(player, objec);
        sco.func_96647_c(score);
    }
    
    private boolean test(final String datatag) {
        if (datatag.isEmpty()) {
            return true;
        }
        try {
            final Entity entity = CommandBase.func_184885_b(this.server, (ICommandSender)this.server, datatag);
            final NBTTagCompound nbttagcompound = JsonToNBT.func_180713_a(datatag);
            final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
            entity.func_189511_e(nbttagcompound2);
            return NBTUtil.func_181123_a((NBTBase)nbttagcompound, (NBTBase)nbttagcompound2, true);
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    private ScoreObjective getObjectiveWithException(final String objective) {
        final ScoreObjective objec = this.board.func_96518_b(objective);
        if (objec == null) {
            throw new CustomNPCsException("Score objective does not exist: %s", new Object[] { objective });
        }
        return objec;
    }
    
    @Override
    public int getPlayerScore(final String player, final String objective, final String datatag) {
        final ScoreObjective objec = this.getObjectiveWithException(objective);
        if (objec.func_96680_c().func_96637_b() || !this.test(datatag)) {
            return 0;
        }
        return this.board.func_96529_a(player, objec).func_96652_c();
    }
    
    @Override
    public boolean hasPlayerObjective(final String player, final String objective, final String datatag) {
        final ScoreObjective objec = this.getObjectiveWithException(objective);
        return this.test(datatag) && this.board.func_96510_d(player).get(objec) != null;
    }
    
    @Override
    public void deletePlayerScore(final String player, final String objective, final String datatag) {
        final ScoreObjective objec = this.getObjectiveWithException(objective);
        if (!this.test(datatag)) {
            return;
        }
        if (this.board.func_96510_d(player).remove(objec) != null) {
            this.board.func_96524_g(player);
        }
    }
    
    @Override
    public IScoreboardTeam[] getTeams() {
        final List<ScorePlayerTeam> list = new ArrayList<ScorePlayerTeam>(this.board.func_96525_g());
        final IScoreboardTeam[] teams = new IScoreboardTeam[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            teams[i] = new ScoreboardTeamWrapper(list.get(i), this.board);
        }
        return teams;
    }
    
    @Override
    public boolean hasTeam(final String name) {
        return this.board.func_96508_e(name) != null;
    }
    
    @Override
    public IScoreboardTeam addTeam(final String name) {
        if (this.hasTeam(name)) {
            throw new CustomNPCsException("Team %s already exists", new Object[] { name });
        }
        return new ScoreboardTeamWrapper(this.board.func_96527_f(name), this.board);
    }
    
    @Override
    public IScoreboardTeam getTeam(final String name) {
        final ScorePlayerTeam team = this.board.func_96508_e(name);
        if (team == null) {
            return null;
        }
        return new ScoreboardTeamWrapper(team, this.board);
    }
    
    @Override
    public void removeTeam(final String name) {
        final ScorePlayerTeam team = this.board.func_96508_e(name);
        if (team != null) {
            this.board.func_96511_d(team);
        }
    }
    
    @Override
    public IScoreboardTeam getPlayerTeam(final String player) {
        final ScorePlayerTeam team = this.board.func_96509_i(player);
        if (team == null) {
            return null;
        }
        return new ScoreboardTeamWrapper(team, this.board);
    }
    
    @Override
    public void removePlayerTeam(final String player) {
        this.board.func_96524_g(player);
    }
}
