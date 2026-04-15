// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.RayTracer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import cofh.CoFHCore;

public class CommandUnloadChunk implements ISubCommand
{
    public static final CommandUnloadChunk INSTANCE;
    public static int permissionLevel;
    
    public static void config() {
        final String category = "Command." + CommandUnloadChunk.INSTANCE.getCommandName();
        final String comment = "Adjust this value to change the default permission level for the " + CommandUnloadChunk.INSTANCE.getCommandName() + " command.";
        CommandUnloadChunk.permissionLevel = CoFHCore.CONFIG_CORE.getConfiguration().getInt("PermissionLevel", category, CommandUnloadChunk.permissionLevel, -1, 4, comment);
    }
    
    @Override
    public String getCommandName() {
        return "unloadchunk";
    }
    
    @Override
    public int getPermissionLevel() {
        return CommandUnloadChunk.permissionLevel;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!(sender instanceof EntityPlayerMP)) {
            return;
        }
        final EntityPlayerMP player = (EntityPlayerMP)sender;
        final RayTraceResult trace = RayTracer.retrace((EntityPlayer)player, 100.0);
        final Chunk chunk = player.field_70170_p.func_175726_f(trace.func_178782_a());
        player.func_71121_q().func_72863_F().func_189549_a(chunk);
        CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.unloadchunk.success", chunk.field_76635_g, chunk.field_76647_h);
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        return null;
    }
    
    static {
        INSTANCE = new CommandUnloadChunk();
        CommandUnloadChunk.permissionLevel = 4;
    }
}
