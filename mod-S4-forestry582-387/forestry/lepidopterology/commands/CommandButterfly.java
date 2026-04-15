// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.commands;

import net.minecraft.command.WrongUsageException;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.EntitySelectors;
import forestry.lepidopterology.entities.EntityButterfly;
import forestry.core.commands.IForestryCommand;
import forestry.core.commands.CommandHelpers;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import forestry.core.commands.SubCommand;

public class CommandButterfly extends SubCommand
{
    public CommandButterfly() {
        super("butterfly");
        this.addAlias("bfly");
        this.addChildCommand(new CommandButterflyKill());
    }
    
    public static class CommandButterflyKill extends SubCommand
    {
        public CommandButterflyKill() {
            super("kill");
            this.addAlias("killall");
            this.setPermLevel(PermLevel.ADMIN);
        }
        
        @Override
        public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws WrongUsageException {
            if (args.length > 1) {
                CommandHelpers.throwWrongUsage(sender, this);
            }
            int killCount = 0;
            for (final EntityButterfly butterfly : sender.func_130014_f_().func_175644_a((Class)EntityButterfly.class, EntitySelectors.field_94557_a)) {
                butterfly.func_70106_y();
                ++killCount;
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("for.chat.command.forestry.butterfly.kill.response", new Object[] { killCount }));
        }
    }
}
