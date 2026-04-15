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

@RitualRegister("veil_of_evil")
public class RitualVeilOfEvil extends Ritual
{
    public static final String VEIL_RANGE = "veilRange";
    
    public RitualVeilOfEvil() {
        super("ritualVeilOfEvil", 0, 40000, "ritual.bloodmagic.veilOfEvilRitual");
        this.addBlockRange("veilRange", new AreaDescriptor.Rectangle(new BlockPos(-16, 0, -16), 33));
        this.setMaximumVolumeAndDistanceOfRange("veilRange", 0, 256, 256);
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
        if (GenericHandler.forceSpawnMap.containsKey(world)) {
            Map<IMasterRitualStone, AreaDescriptor> forceSpawnMap = GenericHandler.forceSpawnMap.get(world);
            if (forceSpawnMap != null) {
                forceSpawnMap.put(masterRitualStone, masterRitualStone.getBlockRange("veilRange"));
            }
            else {
                forceSpawnMap = new HashMap<IMasterRitualStone, AreaDescriptor>();
                forceSpawnMap.put(masterRitualStone, masterRitualStone.getBlockRange("veilRange"));
                GenericHandler.forceSpawnMap.put(world, forceSpawnMap);
            }
        }
        else {
            final HashMap<IMasterRitualStone, AreaDescriptor> forceSpawnMap2 = new HashMap<IMasterRitualStone, AreaDescriptor>();
            forceSpawnMap2.put(masterRitualStone, masterRitualStone.getBlockRange("veilRange"));
            GenericHandler.forceSpawnMap.put(world, forceSpawnMap2);
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
    }
    
    @Override
    public int getRefreshCost() {
        return 0;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addOffsetRunes(components, 1, 0, 2, EnumRuneType.DUSK);
        this.addCornerRunes(components, 3, 0, EnumRuneType.FIRE);
        for (int i = 0; i <= 1; ++i) {
            this.addParallelRunes(components, 4 + i, i, EnumRuneType.DUSK);
            this.addOffsetRunes(components, 4 + i, i, -1, EnumRuneType.BLANK);
            this.addOffsetRunes(components, 4, 5, i, EnumRuneType.EARTH);
        }
        this.addCornerRunes(components, 5, 1, EnumRuneType.BLANK);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualVeilOfEvil();
    }
}
