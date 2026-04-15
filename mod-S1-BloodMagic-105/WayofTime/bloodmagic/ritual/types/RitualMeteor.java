// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.meteor.Meteor;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.entity.projectile.EntityMeteor;
import WayofTime.bloodmagic.meteor.MeteorRegistry;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("meteor")
public class RitualMeteor extends Ritual
{
    public static final String ITEM_RANGE = "itemRange";
    public static final double destructiveWillDrain = 50.0;
    
    public RitualMeteor() {
        super("ritualMeteor", 2, 0, "ritual.bloodmagic.meteorRitual");
        this.addBlockRange("itemRange", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("itemRange", 0, 10, 10);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final BlockPos pos = masterRitualStone.getBlockPos();
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        final double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        final double destructiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DESTRUCTIVE, willConfig);
        final double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        final double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        final double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        final AreaDescriptor itemDetectionRange = masterRitualStone.getBlockRange("itemRange");
        final List<EntityItem> itemList = world.func_72872_a((Class)EntityItem.class, itemDetectionRange.getAABB(pos));
        final double radiusModifier = this.getRadiusModifier(rawWill);
        final double explosionModifier = this.getExplosionModifier(steadfastWill);
        final double fillerChance = this.getFillerChance(corrosiveWill);
        boolean successful = false;
        for (final EntityItem entityItem : itemList) {
            final ItemStack stack = entityItem.func_92059_d();
            final Meteor meteor = MeteorRegistry.getMeteorForItem(stack);
            if (meteor != null) {
                final SoulNetwork network = masterRitualStone.getOwnerNetwork();
                final int cost = meteor.getCost();
                if (currentEssence < cost) {
                    network.causeNausea();
                    break;
                }
                network.syphon(masterRitualStone.ticket(cost));
                final EntityMeteor entityMeteor = new EntityMeteor(world, pos.func_177958_n(), 260.0, pos.func_177952_p(), 0.0, -0.1, 0.0, radiusModifier, explosionModifier, fillerChance);
                entityMeteor.setMeteorStack(stack.func_77946_l());
                world.func_72838_d((Entity)entityMeteor);
                entityItem.func_70106_y();
                if (destructiveWill >= 50.0 && currentEssence >= 1000000000) {
                    network.syphon(masterRitualStone.ticket(cost / 10));
                }
                else {
                    masterRitualStone.setActive(false);
                }
                successful = true;
                break;
            }
        }
        if (successful) {
            if (rawWill > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DEFAULT, rawWill, true);
            }
            if (corrosiveWill > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.CORROSIVE, corrosiveWill, true);
            }
            if (steadfastWill > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.STEADFAST, steadfastWill, true);
            }
        }
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return 0;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addParallelRunes(components, 2, 0, EnumRuneType.FIRE);
        this.addOffsetRunes(components, 3, 1, 0, EnumRuneType.AIR);
        this.addOffsetRunes(components, 4, 2, 0, EnumRuneType.AIR);
        this.addOffsetRunes(components, 5, 3, 0, EnumRuneType.DUSK);
        this.addCornerRunes(components, 4, 0, EnumRuneType.DUSK);
        for (int i = 4; i <= 6; ++i) {
            this.addParallelRunes(components, 4, 0, EnumRuneType.EARTH);
        }
        this.addParallelRunes(components, 8, 0, EnumRuneType.EARTH);
        this.addParallelRunes(components, 8, 1, EnumRuneType.EARTH);
        this.addParallelRunes(components, 7, 1, EnumRuneType.EARTH);
        this.addParallelRunes(components, 7, 2, EnumRuneType.EARTH);
        this.addParallelRunes(components, 6, 2, EnumRuneType.FIRE);
        this.addParallelRunes(components, 6, 3, EnumRuneType.WATER);
        this.addParallelRunes(components, 5, 3, EnumRuneType.WATER);
        this.addParallelRunes(components, 5, 4, EnumRuneType.AIR);
        this.addOffsetRunes(components, 1, 4, 4, EnumRuneType.AIR);
        this.addParallelRunes(components, 4, 4, EnumRuneType.AIR);
        this.addOffsetRunes(components, 2, 4, 4, EnumRuneType.WATER);
        this.addOffsetRunes(components, 2, 3, 4, EnumRuneType.FIRE);
        this.addCornerRunes(components, 3, 4, EnumRuneType.FIRE);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualMeteor();
    }
    
    public double getRadiusModifier(final double rawWill) {
        return Math.pow(1.0 + rawWill / 100.0, 0.0);
    }
    
    public double getFillerChance(final double corrosiveWill) {
        return corrosiveWill / 200.0;
    }
    
    public double getExplosionModifier(final double steadfastWill) {
        return Math.max(Math.pow(0.4, steadfastWill / 100.0), 1.0);
    }
}
