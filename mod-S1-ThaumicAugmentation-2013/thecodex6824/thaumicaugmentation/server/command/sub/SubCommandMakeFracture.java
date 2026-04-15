// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.server.command.sub;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.command.CommandException;
import net.minecraft.world.WorldServer;
import thecodex6824.thaumicaugmentation.common.util.FractureLocatorSearchManager;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.world.capability.CapabilityFractureLocations;
import thecodex6824.thaumicaugmentation.api.world.capability.IFractureLocations;
import net.minecraft.entity.Entity;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.entity.EntityDimensionalFracture;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.WrongUsageException;
import net.minecraft.command.CommandBase;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class SubCommandMakeFracture implements ISubCommand
{
    @Override
    public void execute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        int x1 = 0;
        int y1 = 0;
        int z1 = 0;
        int dim1 = 0;
        int x2 = 0;
        int y2 = 0;
        int z2 = 0;
        int dim2 = 0;
        final Entity e = sender.func_174793_f();
        if (args.length == 6) {
            if (e == null) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.not_entity", new Object[0]));
                return;
            }
            x1 = (int)CommandBase.func_175770_a(e.field_70165_t, args[0], true).func_179628_a();
            y1 = (int)CommandBase.func_175770_a(e.field_70163_u, args[1], true).func_179628_a();
            z1 = (int)CommandBase.func_175770_a(e.field_70161_v, args[2], true).func_179628_a();
            x2 = (int)CommandBase.func_175770_a(e.field_70165_t, args[3], true).func_179628_a();
            y2 = (int)CommandBase.func_175770_a(e.field_70163_u, args[4], true).func_179628_a();
            z2 = (int)CommandBase.func_175770_a(e.field_70161_v, args[5], true).func_179628_a();
            dim1 = e.field_71093_bK;
            dim2 = e.field_71093_bK;
        }
        else {
            if (args.length != 8) {
                throw new WrongUsageException("thaumicaugmentation.command.makefracture.usage", new Object[0]);
            }
            final BlockPos origin = (e != null) ? e.func_180425_c() : BlockPos.field_177992_a;
            x1 = (int)CommandBase.func_175770_a((double)origin.func_177958_n(), args[0], true).func_179628_a();
            y1 = (int)CommandBase.func_175770_a((double)origin.func_177956_o(), args[1], true).func_179628_a();
            z1 = (int)CommandBase.func_175770_a((double)origin.func_177952_p(), args[2], true).func_179628_a();
            dim1 = CommandBase.func_175755_a(args[3]);
            x2 = (int)CommandBase.func_175770_a((double)origin.func_177958_n(), args[4], true).func_179628_a();
            y2 = (int)CommandBase.func_175770_a((double)origin.func_177956_o(), args[5], true).func_179628_a();
            z2 = (int)CommandBase.func_175770_a((double)origin.func_177952_p(), args[6], true).func_179628_a();
            dim2 = CommandBase.func_175755_a(args[7]);
        }
        final WorldServer world1 = DimensionManager.getWorld(dim1, true);
        final WorldServer world2 = DimensionManager.getWorld(dim2, true);
        if (world1 == null || world2 == null) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.dim_unloaded", new Object[0]));
            return;
        }
        BlockPos placeAt = new BlockPos(x1, y1, z1);
        EntityDimensionalFracture fracture = new EntityDimensionalFracture((World)world1);
        fracture.func_70012_b((double)x1, (double)y1, (double)z1, (float)ThreadLocalRandom.current().nextInt(360), 0.0f);
        fracture.setLinkedDimension(dim2);
        fracture.setLinkedPosition(new BlockPos(x2, y2, z2));
        fracture.setLinkLocated(true);
        world1.func_72838_d((Entity)fracture);
        IFractureLocations loc = (IFractureLocations)world1.func_175726_f(placeAt).getCapability((Capability)CapabilityFractureLocations.FRACTURE_LOCATIONS, (EnumFacing)null);
        if (loc != null) {
            loc.addFractureLocation(placeAt);
            FractureLocatorSearchManager.addFractureLocation((World)world1, placeAt);
        }
        placeAt = new BlockPos(x2, y2, z2);
        fracture = new EntityDimensionalFracture((World)world2);
        fracture.func_70012_b((double)x2, (double)y2, (double)z2, (float)ThreadLocalRandom.current().nextInt(360), 0.0f);
        fracture.setLinkedDimension(dim1);
        fracture.setLinkedPosition(new BlockPos(x1, y1, z1));
        fracture.setLinkLocated(true);
        world2.func_72838_d((Entity)fracture);
        loc = (IFractureLocations)world2.func_175726_f(placeAt).getCapability((Capability)CapabilityFractureLocations.FRACTURE_LOCATIONS, (EnumFacing)null);
        if (loc != null) {
            loc.addFractureLocation(placeAt);
            FractureLocatorSearchManager.addFractureLocation((World)world2, placeAt);
        }
        sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.makefracture.done", new Object[0]));
    }
    
    @Override
    public String getName() {
        return "makefracture";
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
