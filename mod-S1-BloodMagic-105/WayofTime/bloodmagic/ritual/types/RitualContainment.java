// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("containment")
public class RitualContainment extends Ritual
{
    public static final String CONTAINMENT_RANGE = "containmentRange";
    
    public RitualContainment() {
        super("ritualContainment", 0, 2000, "ritual.bloodmagic.containmentRitual");
        this.addBlockRange("containmentRange", new AreaDescriptor.Rectangle(new BlockPos(-3, 0, -3), 7));
        this.setMaximumVolumeAndDistanceOfRange("containmentRange", 0, 10, 10);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final AreaDescriptor containmentRange = masterRitualStone.getBlockRange("containmentRange");
        for (final EntityLivingBase entity : world.func_72872_a((Class)EntityLivingBase.class, containmentRange.getAABB(masterRitualStone.getBlockPos()))) {
            if (entity instanceof EntityPlayer) {
                if (((EntityPlayer)entity).field_71075_bZ.field_75098_d) {
                    continue;
                }
                if (((EntityPlayer)entity).func_146103_bH().getId().equals(masterRitualStone.getOwner())) {
                    continue;
                }
            }
            final double xDif = entity.field_70165_t - (masterRitualStone.getBlockPos().func_177958_n() + 0.5);
            final double yDif = entity.field_70163_u - (masterRitualStone.getBlockPos().func_177956_o() + 2.5);
            final double zDif = entity.field_70161_v - (masterRitualStone.getBlockPos().func_177952_p() + 0.5);
            entity.field_70159_w = -0.05 * xDif;
            entity.field_70181_x = -0.05 * yDif;
            entity.field_70179_y = -0.05 * zDif;
            entity.field_70143_R = 0.0f;
        }
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return 1;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 1, 0, EnumRuneType.EARTH);
        this.addCornerRunes(components, 2, 0, EnumRuneType.EARTH);
        this.addParallelRunes(components, 1, 5, EnumRuneType.EARTH);
        this.addCornerRunes(components, 2, 5, EnumRuneType.EARTH);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualContainment();
    }
}
