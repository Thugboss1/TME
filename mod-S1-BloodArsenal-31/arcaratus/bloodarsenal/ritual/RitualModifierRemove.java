// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.StatTracker;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import com.google.common.collect.Iterables;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.Entity;
import arcaratus.bloodarsenal.modifier.ModifierHelper;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import arcaratus.bloodarsenal.modifier.ModifierTracker;
import arcaratus.bloodarsenal.modifier.Modifier;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;
import java.util.HashMap;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import arcaratus.bloodarsenal.modifier.IModifiableItem;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("upgrade_remove")
public class RitualModifierRemove extends Ritual
{
    public static final String CHECK_RANGE = "fillRange";
    
    public RitualModifierRemove() {
        super("ritualUpgradeRemove", 0, 25000, "ritual.bloodmagic.upgradeRemoveRitual");
        this.addBlockRange("fillRange", (AreaDescriptor)new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1, 2, 1));
    }
    
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        if (world.field_72995_K) {
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final AreaDescriptor checkRange = masterRitualStone.getBlockRange("fillRange");
        final List<EntityItem> itemList = world.func_72872_a((Class)EntityItem.class, checkRange.getAABB(pos));
        boolean modifierRemove = false;
        for (final EntityItem entityItem : itemList) {
            boolean removedModifier = false;
            final ItemStack itemStack = entityItem.func_92059_d();
            if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IModifiableItem) {
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
                if (modifiable == null) {
                    continue;
                }
                final HashMap<String, Pair<Modifier, ModifierTracker>> modifierMap = (HashMap)modifiable.getModifierMap();
                for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : modifierMap.entrySet()) {
                    final Modifier modifier = (Modifier)entry.getValue().getLeft();
                    final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
                    final String modifierKey = entry.getKey();
                    final ItemStack modifierStack = new ItemStack(RegistrarBloodArsenalItems.MODIFIER_TOME);
                    NBTHelper.checkNBT(modifierStack);
                    ModifierHelper.setKey(modifierStack, modifierKey);
                    ModifierHelper.setLevel(modifierStack, tracker.getLevel());
                    ModifierHelper.setReady(modifierStack, tracker.isReadyToUpgrade());
                    modifier.writeSpecialNBT(modifierStack, new ItemStack(itemStack.func_77978_p().func_74775_l("itemStack")), tracker.getLevel());
                    final boolean successful = modifiable.removeModifier(modifier);
                    if (successful) {
                        modifierRemove = true;
                        removedModifier = true;
                        world.func_72838_d((Entity)new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5, modifierStack));
                    }
                }
                if (!removedModifier) {
                    continue;
                }
                StasisModifiable.setModifiable(itemStack, modifiable, true);
                masterRitualStone.setActive(false);
                world.func_72838_d((Entity)new EntityLightningBolt(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() - 1), (double)pos.func_177952_p(), true));
            }
        }
        if (modifierRemove) {
            masterRitualStone.setActive(false);
            return;
        }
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
                for (final Map.Entry<String, LivingArmourUpgrade> entry2 : upgradeMap.entrySet()) {
                    final LivingArmourUpgrade upgrade = entry2.getValue();
                    final String upgradeKey = entry2.getKey();
                    final ItemStack upgradeStack = new ItemStack(RegistrarBloodMagicItems.UPGRADE_TOME);
                    ItemHelper.LivingUpgrades.setKey(upgradeStack, upgradeKey);
                    ItemHelper.LivingUpgrades.setLevel(upgradeStack, upgrade.getUpgradeLevel());
                    final boolean successful = armour.removeUpgrade(player, upgrade);
                    if (successful) {
                        removedUpgrade = true;
                        world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, upgradeStack));
                        for (final Map.Entry<String, StatTracker> trackerEntry : armour.trackerMap.entrySet()) {
                            final StatTracker tracker2 = trackerEntry.getValue();
                            if (tracker2 != null && tracker2.providesUpgrade(upgradeKey)) {
                                tracker2.resetTracker();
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
    
    public int getRefreshTime() {
        return 1;
    }
    
    public int getRefreshCost() {
        return 0;
    }
    
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes((Consumer)components, 1, 0, EnumRuneType.DUSK);
        this.addCornerRunes((Consumer)components, 2, 0, EnumRuneType.FIRE);
        this.addOffsetRunes((Consumer)components, 1, 2, 0, EnumRuneType.FIRE);
        this.addCornerRunes((Consumer)components, 1, 1, EnumRuneType.WATER);
        this.addParallelRunes((Consumer)components, 4, 0, EnumRuneType.EARTH);
        this.addCornerRunes((Consumer)components, 1, 3, EnumRuneType.WATER);
        this.addParallelRunes((Consumer)components, 1, 4, EnumRuneType.AIR);
        for (int i = 0; i < 4; ++i) {
            this.addCornerRunes((Consumer)components, 3, i, EnumRuneType.EARTH);
        }
    }
    
    public Ritual getNewCopy() {
        return new RitualModifierRemove();
    }
}
