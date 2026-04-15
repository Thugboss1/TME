// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.command.sub;

import net.minecraft.command.CommandException;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.util.helper.BindableHelper;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.iface.IBindable;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;
import net.minecraftforge.server.command.CommandTreeHelp;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.server.command.CommandTreeBase;

public class SubCommandBind extends CommandTreeBase
{
    public EntityPlayerMP player;
    
    public SubCommandBind() {
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    public String getInfo() {
        return this.player.func_70005_c_();
    }
    
    public String func_71517_b() {
        return "bind";
    }
    
    public String func_71518_a(final ICommandSender commandSender) {
        return "commands.bloodmagic.bind.usage";
    }
    
    public String getHelp() {
        return "commands.bloodmagic.bind.help";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 1 && (args[0].equals("?") || args[0].equals("help"))) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation(this.getHelp(), new Object[0]));
            return;
        }
        if (sender.func_130014_f_().field_72995_K) {
            return;
        }
        EntityPlayerMP player = (args.length < 2) ? func_71521_c(sender) : func_184888_a(server, sender, args[0]);
        final ItemStack held = player.func_184614_ca();
        boolean bind = true;
        if (held.func_77973_b() instanceof IBindable) {
            Binding binding = ((IBindable)held.func_77973_b()).getBinding(held);
            if (binding != null) {
                bind = false;
            }
            if (args.length < 2 && args.length == 1) {
                if (this.isBoolean(args[0])) {
                    bind = Boolean.parseBoolean(args[0]);
                }
                else {
                    player = func_184888_a(server, sender, args[0]);
                }
            }
            if (bind) {
                if (binding.getOwnerName().equals(player.func_70005_c_())) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.bind.error.ownerEqualsTarget", new Object[0]));
                    return;
                }
                binding = new Binding(player.func_146103_bH().getId(), player.func_146103_bH().getName());
                BindableHelper.applyBinding(held, binding);
                this.player = player;
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.bind.success", new Object[] { this.getInfo() }));
            }
            else {
                if (binding == null) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.bind.error.notBound", new Object[0]));
                }
                held.func_77978_p().func_82580_o("binding");
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.bind.remove.success", new Object[0]));
            }
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.bind.error.notBindable", new Object[0]));
        }
    }
    
    private boolean isBoolean(final String string) {
        return string.equalsIgnoreCase("true") || string.equalsIgnoreCase("false");
    }
}
