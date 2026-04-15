// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.server.command.sub;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.command.CommandException;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class SubCommandWard implements ISubCommand
{
    @Override
    public void execute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length >= 1 && args.length < 5 && args[0].equalsIgnoreCase("clear")) {
            int x = 0;
            int z = 0;
            int dim = 0;
            if (args.length == 1) {
                final Entity e = sender.func_174793_f();
                if (e == null) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.not_entity", new Object[0]));
                    return;
                }
                x = e.field_70176_ah;
                z = e.field_70164_aj;
                dim = e.field_71093_bK;
            }
            else {
                if (args.length < 4) {
                    throw new WrongUsageException("thaumicaugmentation.command.ward.usage", new Object[0]);
                }
                final Entity e = sender.func_174793_f();
                x = (int)CommandBase.func_175770_a((e != null) ? e.field_70165_t : 0.0, args[1], false).func_179628_a();
                z = (int)CommandBase.func_175770_a((e != null) ? e.field_70161_v : 0.0, args[2], false).func_179628_a();
                dim = CommandBase.func_175755_a(args[3]);
            }
            final World world = (World)DimensionManager.getWorld(dim);
            if (world != null) {
                if (!world.func_190526_b(x, z)) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.chunk_not_generated", new Object[0]));
                    return;
                }
                final IWardStorage storage = (IWardStorage)world.func_72964_e(x, z).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                if (storage instanceof IWardStorageServer) {
                    ((IWardStorageServer)storage).clearAllWards(world, new BlockPos(x * 16, 0, z * 16));
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.ward.cleared", new Object[0]));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.ward.not_server", new Object[0]));
                }
            }
            else {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.dim_unloaded", new Object[0]));
            }
            return;
        }
        throw new WrongUsageException("thaumicaugmentation.command.ward.usage", new Object[0]);
    }
    
    @Override
    public String getName() {
        return "ward";
    }
    
    @Override
    public List<String> getTabCompletions(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return Collections.emptyList();
    }
    
    @Override
    public boolean isUsernameIndex(final String[] args, final int index) {
        return false;
    }
}
