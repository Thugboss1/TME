// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.command.sub;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.core.registry.OrbRegistry;
import net.minecraft.command.CommandException;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.server.MinecraftServer;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.server.command.CommandTreeHelp;
import net.minecraft.command.ICommand;
import net.minecraftforge.server.command.CommandTreeBase;

public class SubCommandOrb extends CommandTreeBase
{
    public SubCommandOrb() {
        this.addSubcommand((ICommand)new Get());
        this.addSubcommand((ICommand)new Set());
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    public String func_71517_b() {
        return "orb";
    }
    
    public String func_71518_a(final ICommandSender commandSender) {
        return "commands.bloodmagic.orb.usage";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    abstract class OrbCommand extends CommandTreeBase
    {
        public EntityPlayerMP player;
        public String uuid;
        public SoulNetwork network;
        public Object info;
        
        public String func_71518_a(final ICommandSender sender) {
            return "commands.bloodmagic.orb." + this.func_71517_b() + ".usage";
        }
        
        public String getHelp() {
            return "commands.bloodmagic.orb." + this.func_71517_b() + ".help";
        }
        
        public String getInfo() {
            return "";
        }
        
        public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            if (args.length == 1 && (args[0].equals("?") || args[0].equals("help"))) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation(this.getHelp(), new Object[0]));
                return;
            }
            this.player = ((args.length < 2) ? func_71521_c(sender) : func_184888_a(server, sender, args[0]));
            this.uuid = PlayerHelper.getUUIDFromPlayer((EntityPlayer)this.player).toString();
            this.network = NetworkHelper.getSoulNetwork(this.uuid);
            this.subExecute(server, sender, args);
        }
        
        protected abstract void subExecute(final MinecraftServer p0, final ICommandSender p1, final String... p2) throws CommandException;
    }
    
    class Get extends OrbCommand
    {
        public String func_71517_b() {
            return "get";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            super.func_184881_a(server, sender, args);
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.orb.currenttier", new Object[] { this.network.getOrbTier() }));
        }
    }
    
    class Set extends OrbCommand
    {
        int maxTier;
        
        Set() {
            this.maxTier = OrbRegistry.getTierMap().size() - 1;
        }
        
        @Override
        public String getInfo() {
            return "" + this.maxTier;
        }
        
        public String func_71517_b() {
            return "set";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            super.func_184881_a(server, sender, args);
            int targetTier;
            if (args.length == 1 && Utils.isInteger(args[0])) {
                targetTier = Integer.parseInt(args[0]);
            }
            else {
                if (args.length != 2 || !Utils.isInteger(args[1])) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.error.arg.invalid", new Object[0]));
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation(this.func_71518_a(sender), new Object[0]));
                    return;
                }
                targetTier = Integer.parseInt(args[1]);
            }
            if (targetTier < 0) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.error.negative", new Object[0]));
                return;
            }
            if (targetTier > this.maxTier) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.orb.error.tierTooHigh", new Object[] { this.getInfo() }));
                return;
            }
            this.network.setOrbTier(targetTier);
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
        }
    }
}
