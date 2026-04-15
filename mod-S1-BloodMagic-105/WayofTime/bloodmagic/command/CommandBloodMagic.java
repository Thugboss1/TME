// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.command;

import net.minecraft.command.ICommandSender;
import net.minecraftforge.server.command.CommandTreeHelp;
import WayofTime.bloodmagic.command.sub.SubCommandTeleposer;
import WayofTime.bloodmagic.command.sub.SubCommandRitual;
import WayofTime.bloodmagic.command.sub.SubCommandOrb;
import WayofTime.bloodmagic.command.sub.SubCommandNetwork;
import net.minecraft.command.ICommand;
import WayofTime.bloodmagic.command.sub.SubCommandBind;
import net.minecraftforge.server.command.CommandTreeBase;

public class CommandBloodMagic extends CommandTreeBase
{
    public CommandBloodMagic() {
        this.addSubcommand((ICommand)new SubCommandBind());
        this.addSubcommand((ICommand)new SubCommandNetwork());
        this.addSubcommand((ICommand)new SubCommandOrb());
        this.addSubcommand((ICommand)new SubCommandRitual());
        this.addSubcommand((ICommand)new SubCommandTeleposer());
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    public String func_71517_b() {
        return "bloodmagic";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/bloodmagic help";
    }
    
    public int func_82362_a() {
        return 2;
    }
}
