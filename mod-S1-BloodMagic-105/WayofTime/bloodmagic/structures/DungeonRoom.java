// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;
import java.util.Random;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.gen.structure.template.Template;
import java.util.Iterator;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import java.util.ArrayList;
import java.util.HashMap;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Map;

public class DungeonRoom
{
    public int dungeonWeight;
    public Map<String, BlockPos> structureMap;
    public Map<EnumFacing, List<BlockPos>> doorMap;
    public List<AreaDescriptor.Rectangle> descriptorList;
    
    public DungeonRoom(final Map<String, BlockPos> structureMap, final Map<EnumFacing, List<BlockPos>> doorMap, final List<AreaDescriptor.Rectangle> descriptorList) {
        this.dungeonWeight = 1;
        this.structureMap = new HashMap<String, BlockPos>();
        this.doorMap = new HashMap<EnumFacing, List<BlockPos>>();
        this.descriptorList = new ArrayList<AreaDescriptor.Rectangle>();
        this.structureMap = structureMap;
        this.doorMap = doorMap;
        this.descriptorList = descriptorList;
    }
    
    public List<AreaDescriptor> getAreaDescriptors(final PlacementSettings settings, final BlockPos offset) {
        final List<AreaDescriptor> newList = new ArrayList<AreaDescriptor>();
        for (final AreaDescriptor desc : this.descriptorList) {
            newList.add(desc.rotateDescriptor(settings).offset(offset));
        }
        return newList;
    }
    
    public List<BlockPos> getDoorOffsetsForFacing(final PlacementSettings settings, final EnumFacing facing, final BlockPos offset) {
        final List<BlockPos> offsetList = new ArrayList<BlockPos>();
        final EnumFacing originalFacing = DungeonUtil.reverseRotate(settings.func_186212_b(), settings.func_186215_c(), facing);
        if (this.doorMap.containsKey(originalFacing)) {
            final List<BlockPos> doorList = this.doorMap.get(originalFacing);
            for (final BlockPos doorPos : doorList) {
                offsetList.add(Template.func_186266_a(settings, doorPos).func_177971_a((Vec3i)offset));
            }
        }
        return offsetList;
    }
    
    public boolean placeStructureAtPosition(final Random rand, final PlacementSettings settings, final WorldServer world, final BlockPos pos) {
        for (final Map.Entry<String, BlockPos> entry : this.structureMap.entrySet()) {
            final ResourceLocation location = new ResourceLocation((String)entry.getKey());
            final DungeonStructure structure = new DungeonStructure(location);
            final BlockPos offsetPos = Template.func_186266_a(settings, (BlockPos)entry.getValue());
            structure.placeStructureAtPosition(rand, settings, world, pos.func_177971_a((Vec3i)offsetPos));
        }
        return true;
    }
}
