// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.WorldServer;
import net.minecraft.command.CommandException;
import com.google.common.base.Throwables;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.CommandBase;
import java.util.Locale;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import cofh.core.init.CoreProps;
import net.minecraft.world.World;
import cofh.CoFHCore;
import java.text.DecimalFormat;

public class CommandTPS implements ISubCommand
{
    public static final CommandTPS INSTANCE;
    public static int permissionLevel;
    private static DecimalFormat floatfmt;
    
    public static void config() {
        final String category = "Command." + CommandTPS.INSTANCE.getCommandName();
        final String comment = "Adjust this value to change the default permission level for the " + CommandTPS.INSTANCE.getCommandName() + " command.";
        CommandTPS.permissionLevel = CoFHCore.CONFIG_CORE.getConfiguration().getInt("PermissionLevel", category, CommandTPS.permissionLevel, -1, 4, comment);
    }
    
    private double getTickTimeSum(final long[] times) {
        long timesum = 0L;
        if (times == null) {
            return 0.0;
        }
        for (final long time : times) {
            timesum += time;
        }
        return (double)(timesum / times.length);
    }
    
    private double getTickMs(final World world) {
        return this.getTickTimeSum((world == null) ? CoreProps.server.field_71311_j : CoreProps.server.worldTickTimes.get(world.field_73011_w.getDimension())) * 1.0E-6;
    }
    
    private double getTps(final World world) {
        final double tps = 1000.0 / this.getTickMs(world);
        return (tps > 20.0) ? 20.0 : tps;
    }
    
    @Override
    public String getCommandName() {
        return "tps";
    }
    
    @Override
    public int getPermissionLevel() {
        return CommandTPS.permissionLevel;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) throws CommandException {
        if (arguments.length < 2) {
            double tps = this.getTps(null);
            double tickms = this.getTickMs(null);
            sender.func_145747_a((ITextComponent)new TextComponentString("Overall: " + CommandTPS.floatfmt.format(tps) + " TPS/" + CommandTPS.floatfmt.format(tickms) + "MS (" + (int)(tps / 20.0 * 100.0) + "%)"));
            for (final World world : CoreProps.server.field_71305_c) {
                tps = this.getTps(world);
                tickms = this.getTickMs(world);
                sender.func_145747_a((ITextComponent)new TextComponentString(world.field_73011_w.func_186058_p().func_186065_b() + " [" + world.field_73011_w.getDimension() + "]: " + CommandTPS.floatfmt.format(tps) + " TPS/" + CommandTPS.floatfmt.format(tickms) + "MS (" + (int)(tps / 20.0 * 100.0) + "%)"));
            }
        }
        else if (arguments[1].toLowerCase(Locale.US).charAt(0) == 'o') {
            final double tickms2 = this.getTickMs(null);
            final double tps2 = this.getTps(null);
            sender.func_145747_a((ITextComponent)new TextComponentString("Overall server tick"));
            sender.func_145747_a((ITextComponent)new TextComponentString("TPS: " + CommandTPS.floatfmt.format(tps2) + " TPS of " + CommandTPS.floatfmt.format(20L) + " TPS (" + (int)(tps2 / 20.0 * 100.0) + "%)"));
            sender.func_145747_a((ITextComponent)new TextComponentString("Tick time: " + CommandTPS.floatfmt.format(tickms2) + " ms of " + CommandTPS.floatfmt.format(50L) + " ms"));
        }
        else if (arguments[1].toLowerCase(Locale.US).charAt(0) == 'a') {
            final double tickms2 = this.getTickMs(null);
            final double tps2 = this.getTps(null);
            sender.func_145747_a((ITextComponent)new TextComponentString("Overall server tick"));
            sender.func_145747_a((ITextComponent)new TextComponentString("TPS: " + CommandTPS.floatfmt.format(tps2) + " TPS of " + CommandTPS.floatfmt.format(20L) + " TPS (" + (int)(tps2 / 20.0 * 100.0) + "%)"));
            sender.func_145747_a((ITextComponent)new TextComponentString("Tick time: " + CommandTPS.floatfmt.format(tickms2) + " ms of " + CommandTPS.floatfmt.format(50L) + " ms"));
            int loadedChunks = 0;
            int entities = 0;
            int te = 0;
            int worlds = 0;
            for (final WorldServer world2 : CoreProps.server.field_71305_c) {
                loadedChunks += world2.func_72863_F().func_73152_e();
                entities += world2.field_72996_f.size();
                te += world2.field_147482_g.size();
                ++worlds;
            }
            sender.func_145747_a((ITextComponent)new TextComponentString("Total Loaded Worlds/Chunks: " + worlds + "/" + loadedChunks));
            sender.func_145747_a((ITextComponent)new TextComponentString("Total Entities/TileEntities: " + entities + "/" + te));
        }
        else {
            int dim = 0;
            try {
                dim = CommandBase.func_175755_a(arguments[1]);
            }
            catch (final Throwable e) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]));
                Throwables.propagate(e);
            }
            final WorldServer world3 = CoreProps.server.func_71218_a(dim);
            if (world3 == null) {
                throw new CommandException("chat.cofh.command.world.notFound", new Object[0]);
            }
            final double tickms = this.getTickMs((World)world3);
            final double tps3 = this.getTps((World)world3);
            sender.func_145747_a((ITextComponent)new TextComponentString("World " + world3.field_73011_w.getDimension() + ": " + world3.field_73011_w.func_186058_p().func_186065_b() + " - Loaded chunks: " + world3.func_72863_F().func_73152_e()));
            sender.func_145747_a((ITextComponent)new TextComponentString("TPS: " + CommandTPS.floatfmt.format(tps3) + "/" + CommandTPS.floatfmt.format(20L) + " TPS (" + (int)(tps3 / 20.0 * 100.0) + "%) - Tick: " + CommandTPS.floatfmt.format(tickms) + " ms of " + CommandTPS.floatfmt.format(50L) + " ms"));
            sender.func_145747_a((ITextComponent)new TextComponentString("Entities: " + world3.field_72996_f.size() + " - Tile entities: " + world3.field_147482_g.size()));
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 2) {
            final List<String> worldIDs = new ArrayList<String>();
            worldIDs.add("o");
            worldIDs.add("a");
            for (final World world : CoreProps.server.field_71305_c) {
                worldIDs.add(Integer.toString(world.field_73011_w.getDimension()));
            }
            return CommandBase.func_71530_a(args, (String[])worldIDs.toArray(new String[] { "" }));
        }
        return null;
    }
    
    static {
        INSTANCE = new CommandTPS();
        CommandTPS.permissionLevel = 0;
        CommandTPS.floatfmt = new DecimalFormat("##0.00");
    }
}
