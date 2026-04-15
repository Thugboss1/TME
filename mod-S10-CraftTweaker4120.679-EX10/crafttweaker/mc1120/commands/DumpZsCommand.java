// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import java.util.stream.Collector;
import net.minecraft.util.text.ITextComponent;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import crafttweaker.mc1120.commands.dumpzscommand.DumpZsTarget;
import java.util.Map;

public class DumpZsCommand extends CraftTweakerCommand
{
    private final Map<String, DumpZsTarget> targets;
    
    public DumpZsCommand(final DumpZsTarget... targets) {
        super("dumpzs");
        this.targets = Arrays.stream(targets).collect(Collectors.toMap(t -> t.argumentName, (Function<? super DumpZsTarget, ? extends DumpZsTarget>)Function.identity()));
        final ITextComponent[] components = new ITextComponent[this.targets.size() + 2];
        components[0] = SpecialMessagesChat.getClickableCommandText("§2/ct dumpzs " + this.targets.keySet().stream().collect((Collector<? super Object, ?, String>)Collectors.joining(" | ", "[", "]")), "/ct dumpzs", true);
        components[1] = SpecialMessagesChat.getNormalMessage(" §3Dumps the whole ZenScript Registry");
        int i = 2;
        for (final DumpZsTarget value : this.targets.values()) {
            components[i++] = SpecialMessagesChat.getNormalMessage(String.format(" §3[%s]: %s", value.argumentName, value.getDescription()));
        }
        this.setDescription(components);
    }
    
    @Override
    protected void init() {
    }
    
    @Override
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Please provide a target"));
            return;
        }
        for (final String arg : args) {
            if (!this.targets.containsKey(arg)) {
                sender.func_145747_a(SpecialMessagesChat.getNormalMessage("No target found for argument " + arg));
            }
            else {
                this.targets.get(arg).execute(sender, server);
            }
        }
    }
    
    @Override
    public List<String> getSubSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return new ArrayList<String>(this.targets.keySet());
    }
}
