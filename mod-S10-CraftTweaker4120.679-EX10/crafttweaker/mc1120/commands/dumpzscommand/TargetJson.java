// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands.dumpzscommand;

import crafttweaker.mc1120.commands.SpecialMessagesChat;
import java.io.IOException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import crafttweaker.CraftTweakerAPI;
import org.apache.commons.io.FileUtils;
import crafttweaker.zenscript.GlobalRegistry;
import java.io.File;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;

public class TargetJson extends DumpZsTarget
{
    public TargetJson() {
        super("json");
    }
    
    @Override
    public String getDescription() {
        return "Dumps to a JSON file for IDE integration";
    }
    
    @Override
    public void execute(final ICommandSender sender, final MinecraftServer Server) {
        final File file = new File("zs_export.json");
        final ZsDumpCollector dump = new ZsDumpCollector();
        dump.collectTypeRegistry(GlobalRegistry.getTypes());
        dump.collectBracketHandlers(GlobalRegistry.getPrioritizedBracketHandlers());
        dump.collectRoot(GlobalRegistry.getRoot());
        try {
            FileUtils.writeStringToFile(file, dump.toJson(), "utf8");
        }
        catch (final IOException e) {
            CraftTweakerAPI.logError("Couldn't export json", e);
            sender.func_145747_a((ITextComponent)new TextComponentString("§4Couldn't export json file."));
        }
        sender.func_145747_a(SpecialMessagesChat.getFileOpenText("Dumped content of the GlobalRegistry to a json file §r[§6Click here to open§r]", file.getAbsolutePath()));
    }
}
