// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.command;

import net.minecraft.command.ICommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.ilexiconn.llibrary.server.command.argument.ArgumentParsers;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandBase;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.Locale;
import java.util.function.Function;
import java.util.Arrays;
import java.util.HashMap;
import net.ilexiconn.llibrary.server.command.argument.IArgumentParser;
import java.util.Map;

public enum CommandHandler
{
    INSTANCE;
    
    private Map<Class<?>, IArgumentParser<?>> argumentParserMap;
    
    private CommandHandler() {
        this.argumentParserMap = new HashMap<Class<?>, IArgumentParser<?>>();
    }
    
    public <T> void registerArgumentParser(final Class<T> type, final IArgumentParser<T> argumentParser) {
        this.argumentParserMap.put(type, argumentParser);
    }
    
    public <T extends Enum<T>> IArgumentParser<T> getEnumParser(final Class<T> enumClass) {
        return new IArgumentParser<T>() {
            private String[] values = Arrays.stream(enumClass.getEnumConstants()).map((Function<? super Object, ?>)Enum::name).map(s -> s.toLowerCase(Locale.ENGLISH)).toArray(String[]::new);
            
            @Override
            public T parseArgument(final MinecraftServer server, final ICommandSender sender, final String argument) {
                return Enum.valueOf(enumClass, argument.toUpperCase(Locale.ENGLISH));
            }
            
            @Override
            public List<String> getTabCompletion(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
                return CommandBase.func_71530_a(args, this.values);
            }
        };
    }
    
    public <T> IArgumentParser<T> getParserForType(final Class<T> type) {
        final IArgumentParser<T> argumentParser = ArgumentParsers.getBuiltinParser(type);
        if (argumentParser != null) {
            return argumentParser;
        }
        if (this.argumentParserMap.containsKey(type)) {
            return (IArgumentParser)this.argumentParserMap.get(type);
        }
        return null;
    }
    
    public void registerCommand(final FMLServerStartingEvent event, final Command command, final ICommandExecutor executor) {
        event.registerServerCommand((ICommand)command.setExecutor(executor));
    }
}
