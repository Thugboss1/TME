// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.gen.structure.template.Template;
import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import java.util.Random;
import net.minecraft.util.ResourceLocation;

public class DungeonStructure
{
    public ResourceLocation resource;
    
    public DungeonStructure(final ResourceLocation resource) {
        this.resource = resource;
    }
    
    public boolean placeStructureAtPosition(final Random rand, final PlacementSettings settings, final WorldServer world, final BlockPos pos) {
        if (pos == null) {
            return false;
        }
        final MinecraftServer minecraftserver = world.func_73046_m();
        final TemplateManager templatemanager = world.func_184163_y();
        final Template template = templatemanager.func_186237_a(minecraftserver, this.resource);
        if (template == null) {
            BMLog.DEBUG.warn("Invalid template for location: " + this.resource, new Object[0]);
            return false;
        }
        final BlockPos offset = Template.func_186266_a(settings, new BlockPos(0, 0, 0));
        final BlockPos finalPos = pos.func_177971_a((Vec3i)offset);
        template.func_186260_a((World)world, finalPos, settings);
        return true;
    }
    
    public DungeonStructure copy() {
        return new DungeonStructure(this.resource);
    }
}
