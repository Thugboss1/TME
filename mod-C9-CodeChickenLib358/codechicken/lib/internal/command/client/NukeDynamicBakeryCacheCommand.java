// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import codechicken.lib.command.help.IBetterHelpCommand;
import codechicken.lib.command.ClientCommandBase;

public class NukeDynamicBakeryCacheCommand extends ClientCommandBase implements IBetterHelpCommand
{
    @Override
    public void execute(final Minecraft mc, final EntityPlayerSP player, final String[] args) throws CommandException {
        ModelBakery.nukeModelCache();
        player.func_145747_a((ITextComponent)new TextComponentString("Model cache nuked!"));
    }
    
    public String func_71517_b() {
        return "nuke_dyn_bakery_cache";
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    @Override
    public String getDesc() {
        return "Clears CCL's Dynamic bakery cache.";
    }
    
    @Override
    public List<String> getHelp() {
        final List<String> lines = new ArrayList<String>();
        lines.add("This clears the model cache for CCL's Dynamic bakery.");
        lines.add("This may cause a dip in performance as models are re-baked.");
        lines.add("Really only a dev tool, but its here for others if they need.");
        return lines;
    }
}
