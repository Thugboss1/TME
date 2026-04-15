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
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("jumping")
public class RitualJumping extends Ritual
{
    public static final String JUMP_RANGE = "jumpRange";
    public static final String JUMP_POWER = "jumpPower";
    
    public RitualJumping() {
        super("ritualJump", 0, 5000, "ritual.bloodmagic.jumpRitual");
        this.addBlockRange("jumpRange", new AreaDescriptor.Rectangle(new BlockPos(-1, 1, -1), 3, 1, 3));
        this.setMaximumVolumeAndDistanceOfRange("jumpRange", 0, 5, 5);
        this.addBlockRange("jumpPower", new AreaDescriptor.Rectangle(new BlockPos(0, 0, 0), 0, 5, 0));
        this.setMaximumVolumeAndDistanceOfRange("jumpPower", 0, 0, 100);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final int maxEffects = currentEssence / this.getRefreshCost();
        int totalEffects = 0;
        final AreaDescriptor jumpRange = masterRitualStone.getBlockRange("jumpRange");
        final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, jumpRange.getAABB(masterRitualStone.getBlockPos()));
        for (final EntityLivingBase entity : entities) {
            if (totalEffects >= maxEffects) {
                break;
            }
            final double motionY = masterRitualStone.getBlockRange("jumpPower").getHeight() * 0.3;
            entity.field_70143_R = 0.0f;
            if (entity.func_70093_af()) {
                continue;
            }
            entity.field_70181_x = motionY;
            ++totalEffects;
            if (!(entity instanceof EntityPlayer)) {
                continue;
            }
            Utils.setPlayerSpeedFromServer((EntityPlayer)entity, entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return this.getBlockRange("jumpPower").getHeight();
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        for (int i = -1; i <= 1; ++i) {
            this.addCornerRunes(components, 1, i, EnumRuneType.AIR);
        }
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualJumping();
    }
}
