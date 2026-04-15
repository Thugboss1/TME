// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import java.util.List;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.Map;
import WayofTime.bloodmagic.util.handler.event.GenericHandler;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("ward_of_sacrosanctity")
public class RitualWardOfSacrosanctity extends Ritual
{
    public static final String SPAWN_WARD = "spawnWard";
    
    public RitualWardOfSacrosanctity() {
        super("ritualWardOfSacrosanctity", 0, 40000, "ritual.bloodmagic.wardOfSacrosanctityRitual");
        this.addBlockRange("spawnWard", new AreaDescriptor.Rectangle(new BlockPos(-16, -10, -16), 33));
        this.setMaximumVolumeAndDistanceOfRange("spawnWard", 0, 256, 256);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final BlockPos pos = masterRitualStone.getBlockPos();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        final DemonWillHolder holder = WorldDemonWillHandler.getWillHolder(world, pos);
        final double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        final double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        final double destructiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DESTRUCTIVE, willConfig);
        final double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        final double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        final double rawDrained = 0.0;
        final double corrosiveDrained = 0.0;
        final double destructiveDrained = 0.0;
        final double steadfastDrained = 0.0;
        final double vengefulDrained = 0.0;
        if (GenericHandler.preventSpawnMap.containsKey(world)) {
            Map<IMasterRitualStone, AreaDescriptor> preventSpawnMap = GenericHandler.preventSpawnMap.get(world);
            if (preventSpawnMap != null) {
                preventSpawnMap.put(masterRitualStone, masterRitualStone.getBlockRange("spawnWard"));
            }
            else {
                preventSpawnMap = new HashMap<IMasterRitualStone, AreaDescriptor>();
                preventSpawnMap.put(masterRitualStone, masterRitualStone.getBlockRange("spawnWard"));
                GenericHandler.preventSpawnMap.put(world, preventSpawnMap);
            }
        }
        else {
            final HashMap<IMasterRitualStone, AreaDescriptor> preventSpawnMap2 = new HashMap<IMasterRitualStone, AreaDescriptor>();
            preventSpawnMap2.put(masterRitualStone, masterRitualStone.getBlockRange("spawnWard"));
            GenericHandler.preventSpawnMap.put(world, preventSpawnMap2);
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
    }
    
    @Override
    public int getRefreshTime() {
        return 25;
    }
    
    @Override
    public int getRefreshCost() {
        return 2;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        for (int i = 2; i < 5; ++i) {
            if (i < 4) {
                this.addParallelRunes(components, 1, 0, EnumRuneType.AIR);
            }
            this.addCornerRunes(components, i, 0, EnumRuneType.FIRE);
        }
        this.addParallelRunes(components, 5, 0, EnumRuneType.DUSK);
        this.addOffsetRunes(components, 5, 6, 0, EnumRuneType.WATER);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualWardOfSacrosanctity();
    }
}
