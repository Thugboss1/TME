// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import net.minecraft.command.CommandBase;
import net.minecraftforge.server.command.CommandTreeBase;
import net.minecraftforge.server.command.CommandTreeHelp;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import de.teamlapen.lib.lib.util.VersionChecker;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.math.ChunkPos;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.world.biome.Biome;
import java.util.ArrayList;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import java.util.Collections;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import java.util.Set;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommand;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.lib.lib.util.BasicCommand;

public class VampirismCommand extends BasicCommand
{
    public VampirismCommand() {
        if (VampirismMod.inDev) {
            this.aliases.add("v");
        }
        final IPlayableFaction[] pfactions = VampirismAPI.factionRegistry().getPlayableFactions();
        final String[] pfaction_names = new String[pfactions.length];
        for (int i = 0; i < pfactions.length; ++i) {
            pfaction_names[i] = pfactions[i].name();
        }
        this.addSubcommand((ICommand)new SubCommand(3) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                String cat;
                if (args == null || args.length == 0) {
                    cat = "all";
                }
                else {
                    cat = args[0];
                }
                if ("help".equals(cat)) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("You can reset Vampirism balance values to the default values. If you have not modified them, this is recommend after every update of Vampirism"));
                    sender.func_145747_a((ITextComponent)new TextComponentString("Use '/vampirism resetBalance all' to reset all categories or specify a category with '/vampirism resetBalance <category>' (Tab completion is supported)"));
                    return;
                }
                final boolean p = Balance.resetAndReload(cat);
                if (p) {
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.reset_balance.success", new Object[] { cat });
                }
                else {
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.reset_balance.not_found", new Object[] { cat });
                }
            }
            
            public String func_71517_b() {
                return "resetBalance";
            }
            
            public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
                return (args.length == 1) ? func_71530_a(args, this.getCategories()) : Arrays.asList(this.getCategories());
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " <all/[category]/help>";
            }
            
            private String[] getCategories() {
                final Set<String> categories = Balance.getCategories().keySet();
                final String[] result = categories.toArray(new String[categories.size() + 2]);
                result[result.length - 1] = "all";
                result[result.length - 2] = "help";
                return result;
            }
        });
        this.addSubcommand((ICommand)new SubCommand(2) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                if (args.length < 2 || args.length > 3) {
                    throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                }
                final EntityPlayer player = (EntityPlayer)((args.length == 3) ? func_184888_a(server, sender, args[2]) : func_71521_c(sender));
                int level;
                try {
                    level = Integer.parseInt(args[1]);
                }
                catch (final NumberFormatException e) {
                    throw new NumberInvalidException();
                }
                int i = 0;
                while (i < pfaction_names.length) {
                    if (pfaction_names[i].equalsIgnoreCase(args[0])) {
                        final IPlayableFaction newFaction = pfactions[i];
                        final FactionPlayerHandler handler = FactionPlayerHandler.get(player);
                        if (level == 0 && !handler.canLeaveFaction()) {
                            throw new CommandException("command.vampirism.base.level.cant_leave", new Object[] { new TextComponentTranslation(handler.getCurrentFaction().getUnlocalizedName(), new Object[0]) });
                        }
                        if (level > 14) {
                            level = 14;
                        }
                        if (handler.setFactionAndLevel(newFaction, level)) {
                            final ITextComponent msg = player.func_145748_c_().func_150257_a((ITextComponent)new TextComponentString(" is now a " + pfaction_names[i] + " level " + level));
                            FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_148539_a(msg);
                            return;
                        }
                        throw new CommandException("commands.vampirism.failed_to_execute", new Object[0]);
                    }
                    else {
                        ++i;
                    }
                }
                throw new CommandException("command.vampirism.base.level.faction_not_found", new Object[] { args[0] });
            }
            
            public String func_71517_b() {
                return "level";
            }
            
            public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
                return (args.length == 1) ? func_71530_a(args, pfaction_names) : Arrays.asList(pfaction_names);
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " " + ArrayUtils.toString((Object)pfaction_names) + " <level> [<player>]";
            }
        });
        this.addSubcommand((ICommand)new SubCommand(2) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                if (args.length > 1) {
                    throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                }
                final EntityPlayer player = (EntityPlayer)((args.length == 1) ? func_184888_a(server, sender, args[0]) : func_71521_c(sender));
                final IFactionPlayerHandler handler = VampirismAPI.getFactionPlayerHandler(player);
                final int currentLevel = handler.getCurrentLevel();
                if (currentLevel == 0) {
                    throw new CommandException("command.vampirism.base.levelup.nofaction", new Object[0]);
                }
                if (currentLevel == handler.getCurrentFaction().getHighestReachableLevel() || currentLevel == 14) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("command.vampirism.base.levelup.max", new Object[0]));
                }
                else {
                    if (!handler.setFactionLevel(handler.getCurrentFaction(), currentLevel + 1)) {
                        throw new CommandException("commands.vampirism.failed_to_execute", new Object[0]);
                    }
                    final ITextComponent msg = player.func_145748_c_().func_150257_a((ITextComponent)new TextComponentString(" is now a " + handler.getCurrentFaction().name() + " level " + (currentLevel + 1)));
                    FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_148539_a(msg);
                }
            }
            
            public String func_71517_b() {
                return "levelup";
            }
            
            public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
                return (args.length == 1) ? func_71530_a(args, server.func_71213_z()) : Collections.emptyList();
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " [<player>]";
            }
        });
        this.addSubcommand((ICommand)new SubCommand(0) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                if (args.length != 1) {
                    throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                }
                try {
                    final int type = Integer.parseInt(args[0]);
                    if (!VampirePlayer.get(player).setEyeType(type)) {
                        throw new NumberInvalidException("command.vampirism.base.eye.types", new Object[] { 15 });
                    }
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.eye.success", new Object[] { type });
                }
                catch (final NumberFormatException e) {
                    throw new NumberInvalidException();
                }
            }
            
            public String func_71517_b() {
                return "eye";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " <id [0-" + 15 + "]> ";
            }
        });
        this.addSubcommand((ICommand)new SubCommand(0) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                if (args.length != 1) {
                    throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                }
                try {
                    final int type = Integer.parseInt(args[0]);
                    if (!VampirePlayer.get(player).setFangType(type)) {
                        throw new NumberInvalidException("command.vampirism.base.fang.types", new Object[] { 6 });
                    }
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.fang.success", new Object[] { type });
                }
                catch (final NumberFormatException e) {
                    throw new NumberInvalidException();
                }
            }
            
            public String func_71517_b() {
                return "fang";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " <id [0-" + 6 + "]> ";
            }
        });
        this.addSubcommand((ICommand)new SubCommand(0) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                if (args.length != 1) {
                    throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                }
                final String arg = args[0];
                if ("true".equals(arg) || "1".equals(arg)) {
                    VampirePlayer.get(player).setGlowingEyes(true);
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.glowing_eyes.enabled", new Object[] { true });
                }
                else {
                    if (!"false".equals(arg) && !"0".equals(arg)) {
                        throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                    }
                    VampirePlayer.get(player).setGlowingEyes(false);
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.glowing_eyes.disabled", new Object[] { false });
                }
            }
            
            public String func_71517_b() {
                return "glowingEye";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " true/false ";
            }
        });
        this.addSubcommand((ICommand)new SubCommand(3) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (Configs.disable_vampireForest) {
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.vampire_biome.disabled", new Object[0]);
                }
                else {
                    int maxDist = 150;
                    if (args.length > 0) {
                        try {
                            maxDist = Integer.parseInt(args[0]);
                        }
                        catch (final NumberFormatException e) {
                            VampirismMod.log.w("CheckVampireBiome", "Failed to parse max dist %s", args[0]);
                            func_152373_a(sender, (ICommand)this, "command.vampirism.base.vampire_biome.parse_dist", new Object[] { maxDist });
                        }
                        if (maxDist > 500 && (args.length <= 1 || !"yes".equals(args[1]))) {
                            func_152373_a(sender, (ICommand)this, "command.vampirism.base.vampire_biome.time_warning", new Object[] { this.func_71517_b(), maxDist });
                            return;
                        }
                    }
                    final List<Biome> biomes = new ArrayList<Biome>();
                    biomes.add(ModBiomes.vampireForest);
                    func_152373_a(sender, (ICommand)this, "command.vampirism.base.vampire_biome.searching", new Object[0]);
                    final ChunkPos pos = UtilLib.findNearBiome(sender.func_130014_f_(), sender.func_180425_c(), maxDist, biomes, sender);
                    if (pos == null) {
                        func_152373_a(sender, (ICommand)this, "command.vampirism.base.vampire_biome.not_found", new Object[0]);
                    }
                    else {
                        func_152373_a(sender, (ICommand)this, "command.vampirism.base.vampire_biome.found", new Object[] { new TextComponentString("[" + pos.func_180334_c() + "," + pos.func_180333_d() + "]") });
                    }
                }
            }
            
            public String func_71517_b() {
                return "checkForVampireBiome";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " <maxRadius in chunks>";
            }
        });
        this.addSubcommand((ICommand)new SubCommand(0) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (!VampirismMod.instance.getVersionInfo().isNewVersionAvailable()) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("There is no new version available"));
                    return;
                }
                final VersionChecker.Version newVersion = VampirismMod.instance.getVersionInfo().getNewVersion();
                final List<String> changes = newVersion.getChanges();
                sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GREEN + "Vampirism " + newVersion.name + "(" + "1.12.2" + ")"));
                for (final String c : changes) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("-" + c));
                }
                sender.func_145747_a((ITextComponent)new TextComponentString(""));
                String template = UtilLib.translate("text.vampirism.update_message");
                final String homepage = VampirismMod.instance.getVersionInfo().getHomePage();
                template = template.replaceAll("@download@", (newVersion.getUrl() == null) ? homepage : newVersion.getUrl()).replaceAll("@forum@", homepage);
                final ITextComponent component = ITextComponent.Serializer.func_150699_a(template);
                sender.func_145747_a(component);
            }
            
            public String func_71517_b() {
                return "changelog";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b();
            }
        });
        this.addSubcommand((ICommand)new SubCommand(0) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender instanceof EntityPlayer) {
                    final EntityPlayer p = (EntityPlayer)sender;
                    sender.func_145747_a((ITextComponent)new TextComponentString("Dimension ID: " + p.func_130014_f_().field_73011_w.getDimension()));
                }
            }
            
            public String func_71517_b() {
                return "currentDimension";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b();
            }
        });
        this.addSubcommand((ICommand)new SubCommand(3) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final boolean enabled = VampirismMod.log.isDebug();
                VampirismMod.log.setDebug(!enabled);
                final String msg = enabled ? "command.vampirism.base.debug.true" : "command.vampirism.base.debug.false";
                func_152373_a(sender, (ICommand)this, msg, new Object[0]);
            }
            
            public String func_71517_b() {
                return "debug";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b();
            }
        });
        this.addSubcommand((ICommand)new SubCommand(0) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                if (args.length == 2) {
                    ResourceLocation id = new ResourceLocation(args[1]);
                    if ("null".equals(args[1])) {
                        id = null;
                    }
                    if (id == null || VampirismAPI.actionManager().getRegistry().containsKey(id)) {
                        if ("1".equals(args[0])) {
                            FactionPlayerHandler.get(player).setBoundAction1(id, true);
                        }
                        else {
                            if (!"2".equals(args[0])) {
                                throw new WrongUsageException("Valid keys: 1 or 2", new Object[0]);
                            }
                            FactionPlayerHandler.get(player).setBoundAction2(id, true);
                        }
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("command.vampirism.base.bind_action.success", new Object[] { args[1], args[0] }));
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("command.vampirism.base.bind_action.not_existing", new Object[] { args[1] }));
                    }
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("command.vampirism.base.bind_action.help", new Object[0]));
                    sender.func_145747_a((ITextComponent)new TextComponentString("/vampirism " + this.func_71518_a(sender)));
                }
            }
            
            public String func_71517_b() {
                return "bind-action";
            }
            
            public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
                if (args.length == 1) {
                    return func_71530_a(args, new String[] { "1", "2" });
                }
                if (args.length == 2) {
                    return func_175762_a(args, (Collection)VampirismAPI.actionManager().getRegistry().getKeys());
                }
                return Collections.emptyList();
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " <1/2>  <action-id>";
            }
        });
        this.addSubcommand((ICommand)new SubCommand(0) {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                sender.func_145747_a((ITextComponent)new TextComponentString("Vampirism: 1.6.2"));
            }
            
            public String func_71517_b() {
                return "version";
            }
            
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b();
            }
        });
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    public String func_71517_b() {
        return "vampirism";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/vampirism <sub>";
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public abstract static class SubCommand extends CommandBase
    {
        private final int perm;
        
        private SubCommand(final int perm) {
            this.perm = perm;
        }
        
        public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
            return this.perm == 0 || sender.func_70003_b(this.func_82362_a(), "vampirism." + this.func_71517_b());
        }
        
        public int func_82362_a() {
            return this.perm;
        }
    }
}
