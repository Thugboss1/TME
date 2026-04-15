// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import net.minecraft.command.CommandException;
import gnu.trove.iterator.TObjectIntIterator;
import java.util.List;
import net.minecraft.world.WorldServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import cofh.core.init.CoreProps;
import java.util.Locale;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import cofh.CoFHCore;

public class CommandKillAll implements ISubCommand
{
    public static final CommandKillAll INSTANCE;
    public static int permissionLevel;
    
    public static void config() {
        final String category = "Command." + CommandKillAll.INSTANCE.getCommandName();
        final String comment = "Adjust this value to change the default permission level for the " + CommandKillAll.INSTANCE.getCommandName() + " command.";
        CommandKillAll.permissionLevel = CoFHCore.CONFIG_CORE.getConfiguration().getInt("PermissionLevel", category, CommandKillAll.permissionLevel, -1, 4, comment);
    }
    
    @Override
    public String getCommandName() {
        return "killall";
    }
    
    @Override
    public int getPermissionLevel() {
        return CommandKillAll.permissionLevel;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) throws CommandException {
        int killCount = 0;
        final TObjectIntHashMap<String> names = (TObjectIntHashMap<String>)new TObjectIntHashMap();
        String target = null;
        boolean all = false;
        if (arguments.length > 1) {
            target = arguments[1].toLowerCase(Locale.US);
            all = "*".equals(target);
        }
        if ("item".equals(target) || "items".equals(target)) {
            for (final WorldServer world : CoreProps.server.field_71305_c) {
                synchronized (world) {
                    final List<Entity> list = world.field_72996_f;
                    int i = list.size();
                    while (i-- > 0) {
                        final Entity entity = list.get(i);
                        if (entity != null && entity instanceof EntityItem) {
                            final String curName = EntityList.func_75621_b(entity);
                            if (curName == null || !curName.toLowerCase(Locale.US).contains(target)) {
                                continue;
                            }
                            names.adjustOrPutValue((Object)curName, 1, 1);
                            ++killCount;
                            world.func_72900_e(entity);
                        }
                    }
                }
            }
        }
        else {
            for (final WorldServer world : CoreProps.server.field_71305_c) {
                synchronized (world) {
                    final List<Entity> list = world.field_72996_f;
                    int i = list.size();
                    while (i-- > 0) {
                        final Entity entity = list.get(i);
                        if (entity != null && !(entity instanceof EntityPlayer)) {
                            String curName = EntityList.func_75621_b(entity);
                            if (target != null | all) {
                                if (!all && (curName == null || !curName.toLowerCase(Locale.US).contains(target))) {
                                    continue;
                                }
                                names.adjustOrPutValue((Object)curName, 1, 1);
                                ++killCount;
                                world.func_72900_e(entity);
                            }
                            else {
                                if (!(entity instanceof IMob)) {
                                    continue;
                                }
                                if (curName == null) {
                                    curName = entity.getClass().getName();
                                }
                                names.adjustOrPutValue((Object)curName, 1, 1);
                                ++killCount;
                                world.func_72900_e(entity);
                            }
                        }
                    }
                }
            }
        }
        if (killCount > 0) {
            String finalNames = "";
            final TObjectIntIterator<String> it = (TObjectIntIterator<String>)names.iterator();
            while (it.hasNext()) {
                it.advance();
                finalNames = finalNames + "§c" + it.value() + "§f" + "x" + "§e" + (String)it.key() + "§f" + ", ";
            }
            finalNames = finalNames.substring(0, finalNames.length() - 2);
            CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.killall.success" + ((target != null) ? "" : "Hostile"), killCount, finalNames);
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.killall.no" + ((target != null) ? "Match" : "Hostile"), new Object[0]));
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        return null;
    }
    
    static {
        INSTANCE = new CommandKillAll();
        CommandKillAll.permissionLevel = 2;
    }
}
