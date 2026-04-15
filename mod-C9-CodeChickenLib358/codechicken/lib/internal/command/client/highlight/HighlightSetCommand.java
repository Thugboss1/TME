// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client.highlight;

import java.util.Collections;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandException;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import codechicken.lib.raytracer.RayTracer;
import codechicken.lib.internal.HighlightHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import codechicken.lib.command.help.IBetterHelpCommand;
import codechicken.lib.command.ClientCommandBase;

public class HighlightSetCommand extends ClientCommandBase implements IBetterHelpCommand
{
    @Override
    public void execute(final Minecraft mc, final EntityPlayerSP player, final String[] args) throws CommandException {
        final BlockPos prev = HighlightHandler.highlight;
        BlockPos newPos;
        if (args.length == 0) {
            final RayTraceResult traceResult = RayTracer.retrace((EntityPlayer)player, 3000.0);
            if (traceResult == null || traceResult.field_72313_a != RayTraceResult.Type.BLOCK) {
                throw new CommandException("Not looking at something within 3000 blocks.", new Object[0]);
            }
            newPos = traceResult.func_178782_a();
        }
        else {
            if (args.length != 3) {
                throw new CommandException("Please specify 3 arguments for manual, or 0 for look.", new Object[0]);
            }
            newPos = func_175757_a((ICommandSender)player, args, 0, false);
        }
        HighlightHandler.highlight = newPos;
        if (prev != null) {
            player.func_145747_a((ITextComponent)new TextComponentString(String.format("Moved highlight from %s, %s, %s to %s, %s, %s", prev.func_177958_n(), prev.func_177956_o(), prev.func_177952_p(), newPos.func_177958_n(), newPos.func_177956_o(), newPos.func_177952_p())));
        }
        else {
            player.func_145747_a((ITextComponent)new TextComponentString(String.format("Set highlight at %s, %s, %s", newPos.func_177958_n(), newPos.func_177956_o(), newPos.func_177952_p())));
        }
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    @Override
    public String getDesc() {
        return "Set the location for the highlight overlay.";
    }
    
    @Override
    public List<String> getHelp() {
        return Collections.singletonList(this.getDesc());
    }
    
    public String func_71517_b() {
        return "set";
    }
}
