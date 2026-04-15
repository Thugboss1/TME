// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.server.command;

import net.minecraft.command.ICommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public final class TACommands
{
    private TACommands() {
    }
    
    public static void registerCommands(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandTAGeneral());
    }
}
