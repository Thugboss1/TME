// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.command.sub;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.teleport.Teleports;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import WayofTime.bloodmagic.core.data.Binding;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import WayofTime.bloodmagic.item.ItemTelepositionFocus;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashSet;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.server.command.CommandTreeHelp;
import net.minecraft.command.ICommand;
import WayofTime.bloodmagic.tile.TileTeleposer;
import java.util.Set;
import net.minecraftforge.server.command.CommandTreeBase;

public class SubCommandTeleposer extends CommandTreeBase
{
    public static final Set<TileTeleposer> teleposerSet;
    public static TileTeleposer[] teleposerArray;
    
    public SubCommandTeleposer() {
        this.addSubcommand((ICommand)new OutputTeleposerList());
        this.addSubcommand((ICommand)new TeleportToTeleposer());
        this.addSubcommand((ICommand)new TeleportToTeleposerFocus());
        this.addSubcommand((ICommand)new RemoveTeleposer());
        this.addSubcommand((ICommand)new RecursiveRemoveTeleposer());
        this.addSubcommand((ICommand)new RemoveAllOfPlayer());
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71517_b() {
        return "teleposer";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "commands.bloodmagic.teleposer.usage";
    }
    
    static {
        teleposerSet = new HashSet<TileTeleposer>();
    }
    
    abstract class TeleposeHelper extends CommandTreeBase
    {
        public EntityPlayer player;
        
        public String func_71518_a(final ICommandSender sender) {
            return "commands.bloodmagic.teleposer." + this.func_71517_b() + ".usage";
        }
        
        public String getHelp() {
            return "commands.bloodmagic.teleposer." + this.func_71517_b() + ".help";
        }
        
        public String getInfo() {
            return "";
        }
        
        public int func_82362_a() {
            return 2;
        }
        
        public TileTeleposer[] cleanUpAndCreateArrayFromTeleposerList(final EntityPlayer player) {
            if (player == null) {
                for (final TileTeleposer i : SubCommandTeleposer.teleposerSet) {
                    if (i == null || i.func_145837_r() || i.func_191420_l()) {
                        SubCommandTeleposer.teleposerSet.remove(i);
                    }
                }
            }
            else {
                for (final TileTeleposer i : SubCommandTeleposer.teleposerSet) {
                    if (i == null || i.func_145837_r() || i.func_191420_l()) {
                        SubCommandTeleposer.teleposerSet.remove(i);
                    }
                    else {
                        final ItemStack stack = i.func_70301_a(0);
                        final ItemTelepositionFocus focus = (ItemTelepositionFocus)stack.func_77973_b();
                        final Binding binding = focus.getBinding(stack);
                        if (binding == null || binding.getOwnerName().equals(player.func_70005_c_())) {
                            continue;
                        }
                        SubCommandTeleposer.teleposerSet.remove(i);
                    }
                }
            }
            return SubCommandTeleposer.teleposerArray = SubCommandTeleposer.teleposerSet.toArray(new TileTeleposer[0]);
        }
        
        public void sendOwnedTeleposerList(final ICommandSender sender, final EntityPlayer player) {
            SubCommandTeleposer.teleposerArray = this.cleanUpAndCreateArrayFromTeleposerList(player);
            for (int i = 0; i < SubCommandTeleposer.teleposerArray.length; ++i) {
                final ItemStack stack = SubCommandTeleposer.teleposerArray[i].func_70301_a(0);
                final ItemTelepositionFocus focus = (ItemTelepositionFocus)stack.func_77973_b();
                final Binding binding = focus.getBinding(stack);
                if (binding != null) {
                    final String name = binding.getOwnerName();
                    if (player != null) {
                        if (name.equals(player.func_70005_c_())) {
                            sender.func_145747_a((ITextComponent)new TextComponentString(i + new TextComponentTranslation("commands.bloodmagic.teleposer.anddimension", new Object[0]).func_150254_d() + SubCommandTeleposer.teleposerArray[i].func_145831_w().field_73011_w.getDimension() + " " + SubCommandTeleposer.teleposerArray[i].func_174877_v() + " " + new TextComponentTranslation("commands.bloodmagic.teleposer.focusanddim", new Object[0]).func_150254_d() + " " + focus.getWorld(stack).field_73011_w.getDimension() + " " + focus.getBlockPos(stack) + " " + new TextComponentTranslation("commands.bloodmagic.teleposer.owner", new Object[0]).func_150254_d() + " " + name));
                        }
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString(i + new TextComponentTranslation("commands.bloodmagic.teleposer.anddimension", new Object[0]).func_150254_d() + SubCommandTeleposer.teleposerArray[i].func_145831_w().field_73011_w.getDimension() + " " + SubCommandTeleposer.teleposerArray[i].func_174877_v() + " " + new TextComponentTranslation("commands.bloodmagic.teleposer.focusanddim", new Object[0]).func_150254_d() + " " + focus.getWorld(stack).field_73011_w.getDimension() + " " + focus.getBlockPos(stack) + " " + new TextComponentTranslation("commands.bloodmagic.teleposer.owner", new Object[0]).func_150254_d() + " " + name));
                    }
                }
            }
        }
        
        public Integer getIDFromArgs(final ICommandSender sender, final String[] args) {
            if (args.length == 0) {
                return null;
            }
            int teleposerID;
            if (Utils.isInteger(args[0])) {
                teleposerID = Integer.parseInt(args[0]);
            }
            else {
                if (args.length <= 1 || !Utils.isInteger(args[1])) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.error.arg.invalid", new Object[0]));
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation(this.func_71518_a(sender), new Object[0]));
                    return null;
                }
                teleposerID = Integer.parseInt(args[1]);
            }
            if (teleposerID < 0) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.error.negative", new Object[0]));
                return null;
            }
            return teleposerID;
        }
        
        public final void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            if ((args.length == 1 && args[0].equals("?")) || args[0].equals("help")) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation(this.getHelp(), new Object[0]));
                return;
            }
            if (!this.func_71517_b().equals("rmrf") && !this.func_71517_b().equals("remove")) {
                this.player = (EntityPlayer)((args.length < 2) ? func_71521_c(sender) : func_184888_a(server, sender, args[0]));
            }
            this.subExecute(server, sender, args);
        }
        
        protected abstract void subExecute(final MinecraftServer p0, final ICommandSender p1, final String... p2) throws CommandException;
    }
    
    class OutputTeleposerList extends TeleposeHelper
    {
        public String func_71517_b() {
            return "list";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            this.sendOwnedTeleposerList(sender, this.player);
        }
    }
    
    class TeleportToTeleposer extends TeleposeHelper
    {
        public String func_71517_b() {
            return "teleport";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            final Integer teleposerID = this.getIDFromArgs(sender, args);
            if (teleposerID == null) {
                this.sendOwnedTeleposerList(sender, null);
            }
            else {
                if (sender.func_130014_f_().field_72995_K) {
                    return;
                }
                if (teleposerID > SubCommandTeleposer.teleposerArray.length) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.error.outofbounds", new Object[0]));
                    return;
                }
                final TileTeleposer brunhilde = SubCommandTeleposer.teleposerArray[teleposerID];
                final BlockPos brunhildePos = brunhilde.func_174877_v();
                final World brunhildeWorld = brunhilde.func_145831_w();
                if (this.player.func_130014_f_().equals(brunhildeWorld)) {
                    new Teleports.TeleportSameDim(brunhildePos, (Entity)this.player, this.player.func_110124_au(), false).teleport();
                }
                else {
                    new Teleports.TeleportToDim(brunhildePos, (Entity)this.player, this.player.func_110124_au(), this.player.func_130014_f_(), brunhildeWorld.field_73011_w.getDimension(), false).teleport();
                }
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
        }
    }
    
    class TeleportToTeleposerFocus extends TeleposeHelper
    {
        public String func_71517_b() {
            return "teleportfocus";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            final Integer teleposerID = this.getIDFromArgs(sender, args);
            if (teleposerID == null) {
                this.sendOwnedTeleposerList(sender, null);
            }
            else {
                if (sender.func_130014_f_().field_72995_K) {
                    return;
                }
                if (teleposerID > SubCommandTeleposer.teleposerArray.length) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.outofbounds", new Object[0]));
                    return;
                }
                final TileTeleposer brunhilde = SubCommandTeleposer.teleposerArray[teleposerID];
                final ItemStack stack = brunhilde.func_70301_a(0);
                final ItemTelepositionFocus focus = (ItemTelepositionFocus)stack.func_77973_b();
                final BlockPos brunhildeFocusPos = focus.getBlockPos(stack);
                final World brunhildeFocusWorld = focus.getWorld(stack);
                if (this.player.func_130014_f_().equals(brunhildeFocusWorld)) {
                    new Teleports.TeleportSameDim(brunhildeFocusPos, (Entity)this.player, this.player.func_110124_au(), false).teleport();
                }
                else {
                    new Teleports.TeleportToDim(brunhildeFocusPos, (Entity)this.player, this.player.func_110124_au(), this.player.func_130014_f_(), brunhildeFocusWorld.field_73011_w.getDimension(), false).teleport();
                }
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
        }
    }
    
    class RemoveTeleposer extends TeleposeHelper
    {
        public String func_71517_b() {
            return "remove";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            final Integer teleposerID = this.getIDFromArgs(sender, args);
            if (teleposerID == null) {
                this.sendOwnedTeleposerList(sender, null);
            }
            else {
                if (sender.func_130014_f_().field_72995_K) {
                    return;
                }
                if (teleposerID > SubCommandTeleposer.teleposerArray.length) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.outofbounds", new Object[0]));
                    return;
                }
                final TileTeleposer brunhilde = SubCommandTeleposer.teleposerArray[teleposerID];
                final BlockPos brunhildePos = brunhilde.func_174877_v();
                final World brunhildeWorld = brunhilde.func_145831_w();
                brunhildeWorld.func_175698_g(brunhildePos);
                this.cleanUpAndCreateArrayFromTeleposerList(null);
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
        }
    }
    
    class RecursiveRemoveTeleposer extends TeleposeHelper
    {
        public String func_71517_b() {
            return "rmrf";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            final Integer teleposerID = this.getIDFromArgs(sender, args);
            if (teleposerID == null) {
                this.sendOwnedTeleposerList(sender, null);
            }
            else {
                if (sender.func_130014_f_().field_72995_K) {
                    return;
                }
                if (teleposerID > SubCommandTeleposer.teleposerArray.length) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.outofbounds", new Object[0]));
                    return;
                }
                TileTeleposer brunhilde = SubCommandTeleposer.teleposerArray[teleposerID];
                while (true) {
                    final BlockPos brunhildePos = brunhilde.func_174877_v();
                    final World brunhildeWorld = brunhilde.func_145831_w();
                    final ItemStack stack = brunhilde.func_70301_a(0);
                    final ItemTelepositionFocus focus = (ItemTelepositionFocus)stack.func_77973_b();
                    final BlockPos brunhildeFocusPos = focus.getBlockPos(stack);
                    final World brunhildeFocusWorld = focus.getWorld(stack);
                    brunhilde.func_70299_a(0, ItemStack.field_190927_a);
                    brunhildeWorld.func_175698_g(brunhildePos);
                    final TileEntity testTile = brunhildeFocusWorld.func_175625_s(brunhildeFocusPos);
                    if (!(testTile instanceof TileTeleposer) || ((TileTeleposer)testTile).func_70301_a(0).func_190926_b()) {
                        break;
                    }
                    for (final TileTeleposer i : SubCommandTeleposer.teleposerArray) {
                        if (i.func_174877_v().equals((Object)brunhildeFocusPos)) {
                            brunhilde = i;
                            break;
                        }
                    }
                }
                this.cleanUpAndCreateArrayFromTeleposerList(null);
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
        }
    }
    
    class RemoveAllOfPlayer extends TeleposeHelper
    {
        public String func_71517_b() {
            return "removeall";
        }
        
        public void subExecute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
            this.cleanUpAndCreateArrayFromTeleposerList(this.player);
            if (!sender.func_130014_f_().field_72995_K) {
                for (final TileTeleposer i : SubCommandTeleposer.teleposerArray) {
                    i.func_70299_a(0, ItemStack.field_190927_a);
                    i.func_145831_w().func_175698_g(i.func_174877_v());
                }
            }
            this.cleanUpAndCreateArrayFromTeleposerList(null);
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
        }
    }
}
