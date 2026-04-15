// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import noppes.npcs.api.IPos;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.api.IWorld;
import noppes.npcs.EventHooks;
import noppes.npcs.api.event.WorldEvent;
import net.minecraft.world.WorldServer;
import noppes.npcs.api.NpcAPI;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import noppes.npcs.controllers.ScriptController;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.api.CommandNoppesBase;

public class CmdScript extends CommandNoppesBase
{
    @SubCommand(desc = "Reload scripts and saved data from disks script folder.")
    public Boolean reload(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        ScriptController.Instance.loadCategories();
        if (ScriptController.Instance.loadPlayerScripts()) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Reload player scripts succesfully"));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("Failed reloading player scripts"));
        }
        if (ScriptController.Instance.loadForgeScripts()) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Reload forge scripts succesfully"));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("Failed reloading forge scripts"));
        }
        if (ScriptController.Instance.loadStoredData()) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Reload stored data succesfully"));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("Failed reloading stored data"));
        }
        return true;
    }
    
    @SubCommand(desc = "Runs scriptCommand in the players scripts", usage = "[args]")
    public Boolean run(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final IWorld world = NpcAPI.Instance().getIWorld((WorldServer)sender.func_130014_f_());
        final BlockPos bpos = sender.func_180425_c();
        final IPos pos = NpcAPI.Instance().getIPos(bpos.func_177958_n(), bpos.func_177956_o(), bpos.func_177952_p());
        final WorldEvent.ScriptCommandEvent event = new WorldEvent.ScriptCommandEvent(world, pos, args);
        EventHooks.onWorldScriptEvent(event);
        return true;
    }
    
    public String func_71517_b() {
        return "script";
    }
    
    @Override
    public String getDescription() {
        return "Commands for scripts";
    }
}
