// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.block.Block;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.Mirror;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.util.Rotation;
import java.util.Random;

public class BuildTestStructure
{
    public boolean placeStructureAtPosition(final Random rand, final Rotation baseRotation, final WorldServer world, final BlockPos pos, final int iteration) {
        if (pos == null) {
            return false;
        }
        final MinecraftServer minecraftserver = world.func_73046_m();
        final TemplateManager templatemanager = world.func_184163_y();
        final ResourceLocation resource = new ResourceLocation("bloodmagic", "Corridor1");
        final Template template = templatemanager.func_186237_a(minecraftserver, resource);
        if (template == null) {
            BMLog.DEBUG.warn("Invalid template for location: " + resource, new Object[0]);
            return false;
        }
        final PlacementSettings settings = new PlacementSettings();
        settings.func_186214_a(Mirror.NONE);
        Rotation rot = baseRotation;
        if (rot == null) {
            rot = Rotation.NONE;
        }
        settings.func_186220_a(rot);
        settings.func_186222_a(true);
        settings.func_186218_a((ChunkPos)null);
        settings.func_186225_a((Block)null);
        settings.func_186226_b(false);
        final BlockPos offset = Template.func_186266_a(settings, new BlockPos(0, 0, 0));
        final BlockPos finalPos = pos.func_177971_a((Vec3i)offset);
        template.func_186260_a((World)world, finalPos, settings);
        return true;
    }
}
