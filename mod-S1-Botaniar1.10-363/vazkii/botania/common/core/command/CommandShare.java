// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.command;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandShare extends CommandBase
{
    @Nonnull
    public String func_71517_b() {
        return "botania-share";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "<entry>";
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) {
        String json = I18n.func_74838_a("botaniamisc.shareMsg");
        json = json.replaceAll("%name%", sender.func_70005_c_());
        json = json.replaceAll("%entry%", args[0]);
        json = json.replaceAll("%entryname%", I18n.func_74838_a(args[0]));
        final ITextComponent component = ITextComponent.Serializer.func_150699_a(json);
        server.func_184103_al().func_148539_a(component);
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return sender instanceof EntityPlayer;
    }
}
