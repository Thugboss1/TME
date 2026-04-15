// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command.help;

import net.minecraft.command.ICommand;
import java.util.Map;

public interface IHelpCommandHost
{
    Map<String, ICommand> getSubCommandMap();
    
    String getParentName();
}
