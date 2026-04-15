// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.util.Map;
import net.minecraft.command.CommandBase;

public abstract class CommandNoppesBase extends CommandBase
{
    public Map<String, Method> subcommands;
    
    public CommandNoppesBase() {
        this.subcommands = new HashMap<String, Method>();
        for (final Method m : this.getClass().getDeclaredMethods()) {
            final SubCommand sc = m.getAnnotation(SubCommand.class);
            if (sc != null) {
                String name = sc.name();
                if (name.equals("")) {
                    name = m.getName();
                }
                this.subcommands.put(name.toLowerCase(), m);
            }
        }
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return this.getDescription();
    }
    
    public abstract String getDescription();
    
    public String getUsage() {
        return "";
    }
    
    public boolean runSubCommands() {
        return !this.subcommands.isEmpty();
    }
    
    protected void sendMessage(final ICommandSender sender, final String message, final Object... obs) {
        sender.func_145747_a((ITextComponent)new TextComponentTranslation(message, obs));
    }
    
    public void executeSub(final MinecraftServer server, final ICommandSender sender, final String command, final String[] args) throws CommandException {
        final Method m = this.subcommands.get(command.toLowerCase());
        if (m == null) {
            throw new CommandException("Unknown subcommand " + command, new Object[0]);
        }
        final SubCommand sc = m.getAnnotation(SubCommand.class);
        if (!sender.func_70003_b(sc.permission(), "commands.noppes." + this.func_71517_b().toLowerCase() + "." + command.toLowerCase())) {
            throw new CommandException("You are not allowed to use this command", new Object[0]);
        }
        this.canRun(server, sender, sc.usage(), args);
        try {
            m.invoke(this, server, sender, args);
        }
        catch (final Exception e) {
            if (e.getCause() instanceof CommandException) {
                throw (CommandException)e.getCause();
            }
            e.printStackTrace();
        }
    }
    
    public void canRun(final MinecraftServer server, final ICommandSender sender, final String usage, final String[] args) throws CommandException {
        final String[] np = usage.split(" ");
        final List<String> required = new ArrayList<String>();
        for (int i = 0; i < np.length; ++i) {
            final String command = np[i];
            if (command.startsWith("<")) {
                required.add(command);
            }
            if (command.equals("<player>") && args.length > i) {
                CommandBase.func_184888_a(server, sender, args[i]);
            }
        }
        if (args.length < required.size()) {
            throw new CommandException("Missing parameter: " + required.get(args.length), new Object[0]);
        }
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.METHOD })
    public @interface SubCommand {
        String name() default "";
        
        String usage() default "";
        
        String desc();
        
        int permission() default 4;
    }
}
