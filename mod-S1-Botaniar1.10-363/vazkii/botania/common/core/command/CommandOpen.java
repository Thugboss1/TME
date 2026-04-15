// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.command;

import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.common.item.ItemLexicon;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandOpen extends CommandBase
{
    @Nonnull
    public String func_71517_b() {
        return "botania-open";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "<entry>";
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) {
        if (sender instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)sender;
            final ItemStack stack = PlayerHelper.getFirstHeldItemClass(player, ItemLexicon.class);
            if (!stack.func_190926_b()) {
                ItemLexicon.setForcedPage(stack, args[0]);
                ItemLexicon.setQueueTicks(stack, 5);
            }
            else {
                sender.func_145747_a(new TextComponentTranslation("botaniamisc.noLexicon", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
        }
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return sender instanceof EntityPlayer;
    }
}
