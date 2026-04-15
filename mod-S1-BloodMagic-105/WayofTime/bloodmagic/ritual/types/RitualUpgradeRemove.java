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
import net.minecraft.entity.effect.EntityLightningBolt;
import WayofTime.bloodmagic.livingArmour.StatTracker;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.Map;
import java.util.HashMap;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import com.google.common.collect.Iterables;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("upgrade_remove")
public class RitualUpgradeRemove extends Ritual
{
    public static final String CHECK_RANGE = "fillRange";
    
    public RitualUpgradeRemove() {
        super("ritualUpgradeRemove", 2, 25000, "ritual.bloodmagic.upgradeRemoveRitual");
        this.addBlockRange("fillRange", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1, 2, 1));
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        if (world.field_72995_K) {
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final AreaDescriptor checkRange = masterRitualStone.getBlockRange("fillRange");
        final List<EntityPlayer> playerList = world.func_72872_a((Class)EntityPlayer.class, checkRange.getAABB(pos));
        for (final EntityPlayer player : playerList) {
            if (LivingArmour.hasFullSet(player)) {
                boolean removedUpgrade = false;
                final ItemStack chestStack = ((ItemStack[])Iterables.toArray(player.func_184193_aE(), (Class)ItemStack.class))[2];
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour == null) {
                    continue;
                }
                final HashMap<String, LivingArmourUpgrade> upgradeMap = (HashMap<String, LivingArmourUpgrade>)armour.upgradeMap.clone();
                for (final Map.Entry<String, LivingArmourUpgrade> entry : upgradeMap.entrySet()) {
                    final LivingArmourUpgrade upgrade = entry.getValue();
                    final String upgradeKey = entry.getKey();
                    final ItemStack upgradeStack = new ItemStack(RegistrarBloodMagicItems.UPGRADE_TOME);
                    ItemHelper.LivingUpgrades.setKey(upgradeStack, upgradeKey);
                    ItemHelper.LivingUpgrades.setLevel(upgradeStack, upgrade.getUpgradeLevel());
                    final boolean successful = armour.removeUpgrade(player, upgrade);
                    if (successful) {
                        removedUpgrade = true;
                        world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, upgradeStack));
                        for (final Map.Entry<String, StatTracker> trackerEntry : armour.trackerMap.entrySet()) {
                            final StatTracker tracker = trackerEntry.getValue();
                            if (tracker != null && tracker.providesUpgrade(upgradeKey)) {
                                tracker.resetTracker();
                            }
                        }
                    }
                }
                if (!removedUpgrade) {
                    continue;
                }
                ((ItemLivingArmour)chestStack.func_77973_b()).setLivingArmour(chestStack, armour, true);
                ItemLivingArmour.setLivingArmour(chestStack, armour);
                armour.recalculateUpgradePoints();
                masterRitualStone.setActive(false);
                world.func_72838_d((Entity)new EntityLightningBolt(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() - 1), (double)pos.func_177952_p(), true));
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
        this.addCornerRunes(components, 1, 0, EnumRuneType.DUSK);
        this.addCornerRunes(components, 2, 0, EnumRuneType.FIRE);
        this.addOffsetRunes(components, 1, 2, 0, EnumRuneType.FIRE);
        this.addCornerRunes(components, 1, 1, EnumRuneType.WATER);
        this.addParallelRunes(components, 4, 0, EnumRuneType.EARTH);
        this.addCornerRunes(components, 1, 3, EnumRuneType.WATER);
        this.addParallelRunes(components, 1, 4, EnumRuneType.AIR);
        for (int i = 0; i < 4; ++i) {
            this.addCornerRunes(components, 3, i, EnumRuneType.EARTH);
        }
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualUpgradeRemove();
    }
}
