// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command.help;

import java.util.List;

public interface IHelpPage
{
    String getName();
    
    String getDesc();
    
    List<String> getHelp();
}
