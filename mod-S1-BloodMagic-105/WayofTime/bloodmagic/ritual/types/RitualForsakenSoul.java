// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.registry.EntityEntry;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.entity.passive.EntityAnimal;
import WayofTime.bloodmagic.ritual.RitualManager;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.tile.TileDemonCrystal;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("forsaken_soul")
public class RitualForsakenSoul extends Ritual
{
    public static final String CRYSTAL_RANGE = "crystal";
    public static final String DAMAGE_RANGE = "damage";
    public static final int MAX_UNIQUENESS = 10;
    public static final int HEALTH_THRESHOLD = 20;
    public double willBuffer;
    public double crystalBuffer;
    public List<Integer> keyList;
    
    public RitualForsakenSoul() {
        super("ritualForsakenSoul", 0, 40000, "ritual.bloodmagic.forsakenSoulRitual");
        this.willBuffer = 0.0;
        this.crystalBuffer = 0.0;
        this.keyList = new ArrayList<Integer>();
        this.addBlockRange("crystal", new AreaDescriptor.Rectangle(new BlockPos(-3, 2, -3), 7, 5, 7));
        this.addBlockRange("damage", new AreaDescriptor.Rectangle(new BlockPos(-10, -10, -10), 21));
        this.setMaximumVolumeAndDistanceOfRange("crystal", 250, 5, 7);
        this.setMaximumVolumeAndDistanceOfRange("damage", 0, 10, 10);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.willBuffer = tag.func_74769_h("willBuffer");
        this.crystalBuffer = tag.func_74769_h("crystalBuffer");
        this.keyList.clear();
        for (int i = 0; i < 10; ++i) {
            final String key = "uniq" + i;
            if (tag.func_74764_b(key)) {
                this.keyList.add(tag.func_74762_e(key));
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74780_a("willBuffer", this.willBuffer);
        tag.func_74780_a("crystalBuffer", this.crystalBuffer);
        for (int i = 0; i < Math.min(10, this.keyList.size()); ++i) {
            final String key = "uniq" + i;
            tag.func_74768_a(key, (int)this.keyList.get(i));
        }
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
        final int maxEffects = 100;
        int totalEffects = 0;
        final List<TileDemonCrystal> crystalList = new ArrayList<TileDemonCrystal>();
        final AreaDescriptor crystalRange = masterRitualStone.getBlockRange("crystal");
        crystalRange.resetIterator();
        while (crystalRange.hasNext()) {
            final BlockPos nextPos = crystalRange.next().func_177971_a((Vec3i)pos);
            final TileEntity tile = world.func_175625_s(nextPos);
            if (tile instanceof TileDemonCrystal) {
                crystalList.add((TileDemonCrystal)tile);
            }
        }
        final AreaDescriptor damageRange = masterRitualStone.getBlockRange("damage");
        final AxisAlignedBB range = damageRange.getAABB(pos);
        final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, range);
        for (final EntityLivingBase entity : entities) {
            final EntityEntry entityEntry = EntityRegistry.getEntry((Class)entity.getClass());
            if (entityEntry != null) {
                if (BloodMagicAPI.INSTANCE.getBlacklist().getSacrifice().contains(entityEntry.getRegistryName())) {
                    continue;
                }
                if (!entity.func_70089_S() || entity instanceof EntityPlayer || !entity.func_70097_a(RitualManager.RITUAL_DAMAGE, 1.0f) || entity.func_70089_S()) {
                    continue;
                }
                final int uniqueness = this.calculateUniqueness(entity);
                double modifier = 1.0;
                if (entity instanceof EntityAnimal && !((EntityAnimal)entity).field_70132_H) {
                    modifier = 4.0;
                }
                this.willBuffer += modifier * this.getWillForUniqueness(uniqueness) / 20.0 * entity.func_110138_aP();
                this.crystalBuffer += modifier * entity.func_110138_aP() / 20.0;
                if (++totalEffects >= maxEffects) {
                    break;
                }
                continue;
            }
        }
        if (crystalList.size() > 0 && this.crystalBuffer > 0.0) {
            final double growth = Math.min(this.crystalBuffer, 1.0);
            final double willSyphonAmount = growth * this.willBuffer / this.crystalBuffer;
            final TileDemonCrystal chosenCrystal = crystalList.get(world.field_73012_v.nextInt(crystalList.size()));
            final double percentageGrowth = chosenCrystal.growCrystalWithWillAmount(growth * this.willBuffer / this.crystalBuffer, growth);
            if (percentageGrowth > 0.0) {
                this.crystalBuffer -= percentageGrowth;
                this.willBuffer -= percentageGrowth * willSyphonAmount;
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost() * totalEffects));
    }
    
    public int calculateUniqueness(final EntityLivingBase mob) {
        final int key = mob.getClass().hashCode();
        this.keyList.add(key);
        if (this.keyList.size() > 10) {
            this.keyList.remove(0);
        }
        final List<Integer> uniquenessList = new ArrayList<Integer>();
        for (final int value : this.keyList) {
            if (!uniquenessList.contains(value)) {
                uniquenessList.add(value);
            }
        }
        return Math.min(uniquenessList.size(), 10);
    }
    
    public double getWillForUniqueness(final int uniqueness) {
        return Math.max(50.0 - 15.0 * Math.sqrt(uniqueness), 0.0);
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
        this.addCornerRunes(components, 1, 0, EnumRuneType.AIR);
        this.addParallelRunes(components, 1, -1, EnumRuneType.DUSK);
        this.addParallelRunes(components, 1, 1, EnumRuneType.FIRE);
        this.addParallelRunes(components, 2, 1, EnumRuneType.FIRE);
        this.addParallelRunes(components, 3, 1, EnumRuneType.FIRE);
        this.addOffsetRunes(components, 3, 1, 1, EnumRuneType.FIRE);
        this.addCornerRunes(components, 3, 1, EnumRuneType.EARTH);
        this.addCornerRunes(components, 3, 0, EnumRuneType.EARTH);
        this.addOffsetRunes(components, 3, 2, 0, EnumRuneType.EARTH);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualForsakenSoul();
    }
}
