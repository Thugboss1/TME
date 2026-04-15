// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.command;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.command.CommandException;
import net.minecraft.world.GameRules;
import net.minecraft.command.CommandGameRule;
import net.minecraft.command.CommandBase;
import mekanism.api.MekanismAPI;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraft.command.ICommand;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import java.util.Stack;
import java.util.UUID;
import java.util.Map;
import net.minecraftforge.server.command.CommandTreeBase;

public class CommandMek extends CommandTreeBase
{
    private Map<UUID, Stack<BlockPos>> tpStack;
    
    public CommandMek() {
        this.tpStack = new HashMap<UUID, Stack<BlockPos>>();
        this.addSubcommand((ICommand)new Cmd("debug", "cmd.mek.debug", this::toggleDebug));
        this.addSubcommand((ICommand)new Cmd("testrules", "cmd.mek.testrules", this::setupTestRules));
        this.addSubcommand((ICommand)new Cmd("tp", "cmd.mek.tp", this::teleportPush));
        this.addSubcommand((ICommand)new Cmd("tpop", "cmd.mek.tpop", this::teleportPop));
        this.addSubcommand((ICommand)new CommandChunk());
    }
    
    public static void register(final FMLServerStartingEvent event) {
        final CommandMek cmd = new CommandMek();
        event.registerServerCommand((ICommand)cmd);
        event.registerServerCommand((ICommand)new Cmd("mtp", "cmd.mek.tp", cmd::teleportPush));
        event.registerServerCommand((ICommand)new Cmd("mtpop", "cmd.mek.tpop", cmd::teleportPop));
    }
    
    @Nonnull
    public String func_71517_b() {
        return "mek";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "cmd.mek.usage";
    }
    
    public void toggleDebug(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        MekanismAPI.debug = !MekanismAPI.debug;
        CommandBase.func_152373_a(sender, (ICommand)this, "cmd.mek.debug", new Object[] { MekanismAPI.debug });
    }
    
    public void setupTestRules(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final GameRules rules = server.func_130014_f_().func_82736_K();
        rules.func_82764_b("doMobSpawning", "false");
        rules.func_82764_b("doDaylightCycle", "false");
        rules.func_82764_b("doWeatherCycle", "false");
        server.func_130014_f_().func_72877_b(2000L);
        CommandGameRule.func_184898_a(rules, "", server);
        CommandBase.func_152373_a(sender, (ICommand)this, "cmd.mek.testrules", new Object[0]);
    }
    
    public void teleportPush(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 3) {
            func_152373_a(sender, (ICommand)this, "cmd.mek.tp.missing.args", new Object[0]);
            return;
        }
        final CommandBase.CoordinateArg xArg = func_175770_a(10.0, args[0], true);
        final CommandBase.CoordinateArg yArg = func_175770_a(10.0, args[1], true);
        final CommandBase.CoordinateArg zArg = func_175770_a(10.0, args[2], true);
        final UUID player = sender.func_174793_f().func_110124_au();
        final Stack<BlockPos> playerLocations = this.tpStack.getOrDefault(player, new Stack<BlockPos>());
        playerLocations.push(sender.func_180425_c());
        this.tpStack.put(player, playerLocations);
        this.teleport(sender.func_174793_f(), xArg.func_179628_a(), yArg.func_179628_a(), zArg.func_179628_a());
        func_152373_a(sender, (ICommand)this, "cmd.mek.tp", new Object[] { args[0], args[1], args[2] });
    }
    
    public void teleportPop(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final UUID player = sender.func_174793_f().func_110124_au();
        final Stack<BlockPos> playerLocations = this.tpStack.getOrDefault(player, new Stack<BlockPos>());
        if (!playerLocations.isEmpty()) {
            final BlockPos lastPos = playerLocations.pop();
            this.tpStack.put(player, playerLocations);
            this.teleport(sender.func_174793_f(), lastPos.func_177958_n(), lastPos.func_177956_o(), lastPos.func_177952_p());
            func_152373_a(sender, (ICommand)this, "cmd.mek.tpop", new Object[] { lastPos.func_177958_n(), lastPos.func_177956_o(), lastPos.func_177952_p(), playerLocations.size() });
        }
        else {
            func_152373_a(sender, (ICommand)this, "cmd.mek.tpop.empty.stack", new Object[0]);
        }
    }
    
    private void teleport(final Entity player, final double x, final double y, final double z) {
        if (player instanceof EntityPlayerMP) {
            final EntityPlayerMP mp = (EntityPlayerMP)player;
            mp.field_71135_a.func_147364_a(x, y, z, mp.field_70177_z, mp.field_70125_A);
        }
        else {
            final EntityPlayerSP sp = (EntityPlayerSP)player;
            sp.func_70012_b(x, y, z, sp.field_70177_z, sp.field_70125_A);
        }
    }
    
    public static class Cmd extends CommandBase
    {
        private String name;
        private String usage;
        private CmdExecute ex;
        
        Cmd(final String name, final String usage, final CmdExecute ex) {
            this.name = name;
            this.usage = usage;
            this.ex = ex;
        }
        
        @Nonnull
        public String func_71517_b() {
            return this.name;
        }
        
        @Nonnull
        public String func_71518_a(@Nonnull final ICommandSender sender) {
            return this.usage + ".usage";
        }
        
        public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
            this.ex.execute(server, sender, args);
        }
    }
    
    interface CmdExecute
    {
        void execute(final MinecraftServer p0, final ICommandSender p1, final String[] p2) throws CommandException;
    }
}
