// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("condor")
public class RitualCondor extends Ritual
{
    public static final String FLIGHT_RANGE = "flightRange";
    
    public RitualCondor() {
        super("ritualCondor", 0, 1000000, "ritual.bloodmagic.condorRitual");
        this.addBlockRange("flightRange", new AreaDescriptor.Rectangle(new BlockPos(-10, 0, -10), new BlockPos(10, 30, 10)));
        this.setMaximumVolumeAndDistanceOfRange("flightRange", 0, 100, 200);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final AxisAlignedBB aabb = masterRitualStone.getBlockRange("flightRange").getAABB(masterRitualStone.getBlockPos());
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final List<EntityPlayer> entityPlayers = world.func_72872_a((Class)EntityPlayer.class, aabb);
        int entityCount = entityPlayers.size();
        if (currentEssence < this.getRefreshCost() * entityCount) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        entityCount = 0;
        for (final EntityPlayer player : entityPlayers) {
            player.func_70690_d(new PotionEffect(RegistrarBloodMagic.FLIGHT, 20, 0));
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * entityCount));
    }
    
    @Override
    public int getRefreshTime() {
        return 10;
    }
    
    @Override
    public int getRefreshCost() {
        return 5;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 1, 0, EnumRuneType.DUSK);
        this.addCornerRunes(components, 2, 0, EnumRuneType.AIR);
        this.addOffsetRunes(components, 1, 3, 0, EnumRuneType.EARTH);
        this.addParallelRunes(components, 3, 0, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 3, 4, 0, EnumRuneType.WATER);
        this.addParallelRunes(components, 1, 1, EnumRuneType.FIRE);
        this.addParallelRunes(components, 2, 1, EnumRuneType.BLANK);
        this.addParallelRunes(components, 4, 1, EnumRuneType.BLANK);
        this.addParallelRunes(components, 5, 1, EnumRuneType.AIR);
        this.addParallelRunes(components, 5, 0, EnumRuneType.DUSK);
        for (int i = 2; i <= 4; ++i) {
            this.addParallelRunes(components, i, 2, EnumRuneType.EARTH);
        }
        this.addOffsetRunes(components, 2, 1, 4, EnumRuneType.FIRE);
        this.addCornerRunes(components, 2, 4, EnumRuneType.AIR);
        this.addCornerRunes(components, 4, 2, EnumRuneType.FIRE);
        for (int i = -1; i <= 1; ++i) {
            this.addOffsetRunes(components, 3, i, 4, EnumRuneType.EARTH);
        }
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualCondor();
    }
}
