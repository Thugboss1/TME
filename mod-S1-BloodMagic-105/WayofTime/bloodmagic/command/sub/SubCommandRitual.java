// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.command.sub;

import net.minecraft.command.CommandException;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayerMP;
import WayofTime.bloodmagic.util.helper.RitualHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import WayofTime.bloodmagic.ritual.Ritual;
import WayofTime.bloodmagic.BloodMagic;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.server.command.CommandTreeHelp;
import net.minecraft.command.ICommand;
import net.minecraftforge.server.command.CommandTreeBase;

public class SubCommandRitual extends CommandTreeBase
{
    public SubCommandRitual() {
        this.addSubcommand((ICommand)new RitualCreate());
        this.addSubcommand((ICommand)new RitualRepair());
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    public String func_71517_b() {
        return "ritual";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return null;
    }
    
    public TileMasterRitualStone getMRS(final ICommandSender sender) {
        final BlockPos pos = sender.func_180425_c().func_177977_b();
        final World world = sender.func_130014_f_();
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileMasterRitualStone) {
            return (TileMasterRitualStone)tile;
        }
        return null;
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    class RitualCreate extends CommandTreeBase
    {
        public List<String> ritualList;
        
        public RitualCreate() {
            this.ritualList = new ArrayList<String>();
            for (final Ritual ritual : BloodMagic.RITUAL_MANAGER.getRituals()) {
                this.ritualList.add(BloodMagic.RITUAL_MANAGER.getId(ritual));
            }
        }
        
        public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
            return this.ritualList;
        }
        
        public String func_71517_b() {
            return "create";
        }
        
        public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String... args) throws CommandException {
            if (args.length == 0) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.blooodmagic.ritual.create.noRitual", new Object[0]));
                return;
            }
            if (args.length == 2 && (args[1].equals("help") || args[1].equals("?"))) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation(BloodMagic.RITUAL_MANAGER.getRitual(args[0]).getTranslationKey() + ".info", new Object[0]));
                return;
            }
            EntityPlayerMP player = (args.length < 3) ? func_71521_c(sender) : func_184888_a(server, sender, args[1]);
            boolean safe = false;
            if (args.length > 1 && args.length < 4) {
                final int k = args.length - 1;
                if (args[k].equals("true") || args[k].equals("false")) {
                    safe = Boolean.parseBoolean(args[k]);
                }
                else if (args[1].equals("safe")) {
                    safe = true;
                }
                else {
                    player = func_184888_a(server, sender, args[1]);
                }
            }
            final BlockPos pos = player.func_180425_c().func_177977_b();
            final World world = player.func_130014_f_();
            final EnumFacing direction = player.func_174811_aO();
            if (RitualHelper.createRitual(world, pos, direction, BloodMagic.RITUAL_MANAGER.getRitual(args[0]), safe)) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
            }
            else if (!safe) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.ritual.create.error.outOfWorldBoundaries", new Object[0]));
            }
            else {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.ritaul.create.error.unsafe", new Object[0]));
            }
        }
        
        public String func_71518_a(final ICommandSender sender) {
            return "commands.bloodmagic.ritual.create.help";
        }
    }
    
    class RitualRepair extends CommandTreeBase
    {
        public String func_71517_b() {
            return "repair";
        }
        
        public String func_71518_a(final ICommandSender sender) {
            return "commands.bloodmagic.ritual.repair.usage";
        }
        
        public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String... args) throws CommandException {
            final EntityPlayerMP player = (args.length < 2) ? func_71521_c(sender) : func_184888_a(server, sender, args[0]);
            final TileMasterRitualStone tile = SubCommandRitual.this.getMRS((ICommandSender)player);
            boolean safe = false;
            if (args.length > 0 && args.length < 3) {
                final int k = args.length - 1;
                if (args[k].equals("true") || args[k].equals("false")) {
                    safe = Boolean.parseBoolean(args[k]);
                }
                else if (args[0].equals("safe")) {
                    safe = true;
                }
            }
            if (tile != null) {
                if (RitualHelper.repairRitualFromRuins(tile, safe)) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.success", new Object[0]));
                }
                else if (!safe) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.ritual.create.error.outOfWorldBoundaries", new Object[0]));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.ritaul.create.error.unsafe", new Object[0]));
                }
            }
            else {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.bloodmagic.ritual.error.noMRS", new Object[0]));
            }
        }
    }
}
