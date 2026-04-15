// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.registry.EntityEntry;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.ritual.RitualManager;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("well_of_suffering")
public class RitualWellOfSuffering extends Ritual
{
    public static final String ALTAR_RANGE = "altar";
    public static final String DAMAGE_RANGE = "damage";
    public static final int SACRIFICE_AMOUNT = 25;
    public BlockPos altarOffsetPos;
    
    public RitualWellOfSuffering() {
        super("ritualWellOfSuffering", 0, 40000, "ritual.bloodmagic.wellOfSufferingRitual");
        this.altarOffsetPos = new BlockPos(0, 0, 0);
        this.addBlockRange("altar", new AreaDescriptor.Rectangle(new BlockPos(-5, -10, -5), 11, 21, 11));
        this.addBlockRange("damage", new AreaDescriptor.Rectangle(new BlockPos(-10, -10, -10), 21));
        this.setMaximumVolumeAndDistanceOfRange("altar", 0, 10, 15);
        this.setMaximumVolumeAndDistanceOfRange("damage", 0, 15, 15);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final int maxEffects = currentEssence / this.getRefreshCost();
        int totalEffects = 0;
        final BlockPos altarPos = pos.func_177971_a((Vec3i)this.altarOffsetPos);
        TileEntity tile = world.func_175625_s(altarPos);
        final AreaDescriptor altarRange = masterRitualStone.getBlockRange("altar");
        if (!altarRange.isWithinArea(this.altarOffsetPos) || !(tile instanceof TileAltar)) {
            for (final BlockPos newPos : altarRange.getContainedPositions(pos)) {
                final TileEntity nextTile = world.func_175625_s(newPos);
                if (nextTile instanceof TileAltar) {
                    tile = nextTile;
                    this.altarOffsetPos = newPos.func_177973_b((Vec3i)pos);
                    altarRange.resetCache();
                    break;
                }
            }
        }
        if (tile instanceof TileAltar) {
            final TileAltar tileAltar = (TileAltar)tile;
            final AreaDescriptor damageRange = masterRitualStone.getBlockRange("damage");
            final AxisAlignedBB range = damageRange.getAABB(pos);
            final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, range);
            for (final EntityLivingBase entity : entities) {
                final EntityEntry entityEntry = EntityRegistry.getEntry((Class)entity.getClass());
                if (entityEntry != null) {
                    if (BloodMagicAPI.INSTANCE.getBlacklist().getSacrifice().contains(entityEntry.getRegistryName())) {
                        continue;
                    }
                    int lifeEssenceRatio = BloodMagicAPI.INSTANCE.getValueManager().getSacrificial().getOrDefault(entityEntry.getRegistryName(), 25);
                    if (lifeEssenceRatio <= 0) {
                        continue;
                    }
                    if (!entity.func_70089_S() || entity instanceof EntityPlayer || !entity.func_70097_a(RitualManager.RITUAL_DAMAGE, 1.0f)) {
                        continue;
                    }
                    if (entity.func_70631_g_()) {
                        lifeEssenceRatio *= (int)0.5f;
                    }
                    tileAltar.sacrificialDaggerCall(lifeEssenceRatio, true);
                    if (++totalEffects >= maxEffects) {
                        break;
                    }
                    continue;
                }
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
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
        this.addCornerRunes(components, 1, 0, EnumRuneType.FIRE);
        this.addCornerRunes(components, 2, -1, EnumRuneType.FIRE);
        this.addParallelRunes(components, 2, -1, EnumRuneType.EARTH);
        this.addCornerRunes(components, -3, -1, EnumRuneType.DUSK);
        this.addOffsetRunes(components, 2, 4, -1, EnumRuneType.WATER);
        this.addOffsetRunes(components, 1, 4, 0, EnumRuneType.WATER);
        this.addParallelRunes(components, 4, 1, EnumRuneType.AIR);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualWellOfSuffering();
    }
}
