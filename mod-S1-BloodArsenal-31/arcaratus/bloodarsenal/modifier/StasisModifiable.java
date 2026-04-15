// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import joptsimple.internal.Strings;
import java.util.Iterator;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import java.util.HashMap;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;

public class StasisModifiable implements IModifiable
{
    private Map<String, Pair<Modifier, ModifierTracker>> modifierMap;
    
    public StasisModifiable() {
        this.modifierMap = new HashMap<String, Pair<Modifier, ModifierTracker>>();
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        final Multimap<String, AttributeModifier> attributeMap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : this.modifierMap.entrySet()) {
            final Modifier modifier = (Modifier)entry.getValue().getLeft();
            final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
            if (modifier == Modifier.EMPTY_MODIFIER) {
                continue;
            }
            attributeMap.putAll((Multimap)modifier.getAttributeModifiers(tracker.getLevel()));
        }
        return attributeMap;
    }
    
    @Override
    public boolean hasModifier(final String modifierKey) {
        return !Strings.isNullOrEmpty(modifierKey) && this.modifierMap.containsKey(modifierKey);
    }
    
    @Override
    public boolean hasModifier(final Modifier modifier) {
        if (modifier == null || modifier == Modifier.EMPTY_MODIFIER) {
            return false;
        }
        final String modifierKey = modifier.getUniqueIdentifier();
        return !Strings.isNullOrEmpty(modifierKey) && this.modifierMap.containsKey(modifierKey);
    }
    
    @Override
    public boolean canApplyModifier(final Modifier modifier, final int level) {
        if (this.hasModifier(modifier)) {
            final ModifierTracker existingModifier = this.getTrackerForModifier(modifier);
            if (!existingModifier.isReadyToUpgrade() || existingModifier.getLevel() >= level) {
                return false;
            }
        }
        if (!ModifierHandler.isModifierCompatible(this.modifierMap.keySet(), modifier)) {
            return false;
        }
        for (final EnumModifierType modType : EnumModifierType.values()) {
            int count = 0;
            for (final Pair<Modifier, ModifierTracker> pair : this.modifierMap.values()) {
                if (((Modifier)pair.getLeft()).getType() == modType) {
                    ++count;
                }
            }
            if (count > modType.getMax()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean markModifierReady(final ItemStack itemStack, final EntityPlayer player, final Modifier modifier) {
        if (modifier == Modifier.EMPTY_MODIFIER) {
            return false;
        }
        final String key = modifier.getUniqueIdentifier();
        if (this.hasModifier(key)) {
            final ModifierTracker tracker = (ModifierTracker)this.modifierMap.get(key).getRight();
            if (!tracker.isReadyToUpgrade()) {
                final String name = ((Modifier)this.modifierMap.get(key).getLeft()).hasAltName() ? TextHelper.localize(modifier.getAlternateName(itemStack), new Object[0]) : TextHelper.localize(modifier.getUnlocalizedName(), new Object[0]);
                player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect("chat.bloodarsenal.modifier_ready", new Object[] { name, tracker.getLevel() + 1 })), false);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean applyModifier(final Pair<Modifier, ModifierTracker> modifierPair) {
        final String key = ((Modifier)modifierPair.getLeft()).getUniqueIdentifier();
        if (!this.hasModifier(key)) {
            this.modifierMap.put(key, modifierPair);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean removeModifier(final Modifier modifier) {
        final String key = modifier.getUniqueIdentifier();
        if (this.hasModifier(key)) {
            this.modifierMap.remove(key);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean upgradeModifier(final Modifier modifier) {
        final String key = modifier.getUniqueIdentifier();
        if (this.hasModifier(key)) {
            final ModifierTracker tracker = (ModifierTracker)this.modifierMap.get(key).getRight();
            if (tracker.isReadyToUpgrade()) {
                tracker.onModifierUpgraded();
            }
        }
        return false;
    }
    
    @Override
    public void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot) {
        if (world.field_72995_K) {
            return;
        }
        for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : this.modifierMap.entrySet()) {
            final Modifier modifier = (Modifier)entry.getValue().getLeft();
            final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
            if (modifier == Modifier.EMPTY_MODIFIER) {
                continue;
            }
            modifier.onUpdate(itemStack, world, entity, itemSlot, tracker.getLevel());
            if (!tracker.onTick() || !(entity instanceof EntityPlayer)) {
                continue;
            }
            this.markModifierReady(itemStack, (EntityPlayer)entity, modifier);
        }
        this.setMod(itemStack);
    }
    
    @Override
    public void hitEntity(final ItemStack itemStack, final EntityLivingBase target, final EntityLivingBase attacker) {
        for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : this.modifierMap.entrySet()) {
            final Modifier modifier = (Modifier)entry.getValue().getLeft();
            final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
            if (modifier == Modifier.EMPTY_MODIFIER) {
                continue;
            }
            modifier.hitEntity(itemStack, target, attacker, tracker.getLevel());
        }
        this.setMod(itemStack);
    }
    
    @Override
    public void onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState state, final BlockPos pos, final EntityPlayer player) {
        if (world.field_72995_K) {
            return;
        }
        for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : this.modifierMap.entrySet()) {
            final Modifier modifier = (Modifier)entry.getValue().getLeft();
            final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
            if (modifier == Modifier.EMPTY_MODIFIER) {
                continue;
            }
            modifier.onBlockDestroyed(itemStack, world, state, pos, player, tracker.getLevel());
        }
        this.setMod(itemStack);
    }
    
    @Override
    public void onRelease(final ItemStack itemStack, final World world, final EntityPlayer player, final int charge) {
        for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : this.modifierMap.entrySet()) {
            final Modifier modifier = (Modifier)entry.getValue().getLeft();
            final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
            if (modifier != Modifier.EMPTY_MODIFIER) {
                if (modifier.getType() != EnumModifierType.ABILITY) {
                    continue;
                }
                modifier.onRelease(itemStack, world, player, charge, tracker.getLevel());
            }
        }
        this.setMod(itemStack);
    }
    
    @Override
    public void onRightClick(final ItemStack itemStack, final World world, final EntityPlayer player) {
        for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : this.modifierMap.entrySet()) {
            final Modifier modifier = (Modifier)entry.getValue().getLeft();
            final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
            if (modifier != Modifier.EMPTY_MODIFIER) {
                if (modifier.getType() != EnumModifierType.ABILITY) {
                    continue;
                }
                modifier.onRightClick(itemStack, world, player, tracker.getLevel());
            }
        }
        this.setMod(itemStack);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        final NBTTagList modTags = tag.func_150295_c("modifiers", 10);
        if (modTags != null) {
            for (int i = 0; i < modTags.func_74745_c(); ++i) {
                final NBTTagCompound modTag = modTags.func_150305_b(i);
                final String key = modTag.func_74779_i("Key");
                final int level = modTag.func_74762_e("Level");
                final NBTTagCompound nbtTag = modTag.func_74775_l("modifier");
                final Modifier modifier = ModifierHandler.getModifierFromKey(key, nbtTag);
                modifier.readFromNBT(nbtTag);
                final ModifierTracker tracker = ModifierHandler.getTrackerFromKey(key, level);
                final String trackerKey = tracker.getUniqueIdentifier();
                final NBTTagCompound trackerTag = tag.func_74775_l(trackerKey);
                if (!trackerTag.func_82582_d()) {
                    tracker.readFromNBT(trackerTag);
                }
                if (modifier != Modifier.EMPTY_MODIFIER) {
                    this.modifierMap.put(key, (Pair<Modifier, ModifierTracker>)Pair.of((Object)modifier, (Object)tracker));
                }
                else {
                    modTags.func_74744_a(i);
                }
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag, final boolean forceWrite) {
        final NBTTagList tags = new NBTTagList();
        for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : this.modifierMap.entrySet()) {
            final NBTTagCompound modifierTag = new NBTTagCompound();
            final Modifier modifier = (Modifier)entry.getValue().getLeft();
            final ModifierTracker tracker = (ModifierTracker)entry.getValue().getRight();
            final NBTTagCompound nbtTag = new NBTTagCompound();
            modifier.writeToNBT(nbtTag);
            if (forceWrite || tracker.isDirty()) {
                final String key = tracker.getUniqueIdentifier();
                final NBTTagCompound trackerTag = new NBTTagCompound();
                tracker.writeToNBT(trackerTag);
                tag.func_74782_a(key, (NBTBase)trackerTag);
                tracker.resetDirty();
            }
            modifierTag.func_74778_a("Key", modifier.getUniqueIdentifier());
            modifierTag.func_74768_a("Level", tracker.getLevel());
            modifierTag.func_74782_a("modifier", (NBTBase)nbtTag);
            tags.func_74742_a((NBTBase)modifierTag);
        }
        tag.func_74782_a("modifiers", (NBTBase)tags);
    }
    
    @Override
    public void writeDirtyToNBT(final NBTTagCompound tag) {
        this.writeToNBT(tag, false);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        this.writeToNBT(tag, true);
    }
    
    public Map<String, Pair<Modifier, ModifierTracker>> getModifierMap() {
        return this.modifierMap;
    }
    
    public Modifier getModifier(final String modifierKey) {
        return (Modifier)this.modifierMap.getOrDefault(modifierKey, (Pair<Modifier, ModifierTracker>)Pair.of((Object)Modifier.EMPTY_MODIFIER, (Object)null)).getLeft();
    }
    
    public ModifierTracker getTrackerForModifier(final Modifier modifier) {
        return this.getTrackerForModifier(modifier.getUniqueIdentifier());
    }
    
    public ModifierTracker getTrackerForModifier(final String modifierKey) {
        return (ModifierTracker)this.modifierMap.getOrDefault(modifierKey, (Pair<Modifier, ModifierTracker>)Pair.of((Object)Modifier.EMPTY_MODIFIER, (Object)null)).getRight();
    }
    
    public void incrementModifierTracker(final ItemStack itemStack, final String modifierKey, final double increment) {
        final ModifierTracker tracker = this.getTrackerForModifier(modifierKey);
        if (tracker != null) {
            tracker.incrementCounter(increment);
            this.setMod(itemStack);
        }
    }
    
    public void incrementModifierTracker(final ItemStack itemStack, final Modifier modifier, final double increment) {
        this.incrementModifierTracker(itemStack, modifier.getUniqueIdentifier(), increment);
    }
    
    public void incrementModifierTracker(final ItemStack itemStack, final Modifier modifier) {
        this.incrementModifierTracker(itemStack, modifier.getUniqueIdentifier(), 1.0);
    }
    
    public void incrementModifierTracker(final ItemStack itemStack, final String modifierKey) {
        this.incrementModifierTracker(itemStack, modifierKey, 1.0);
    }
    
    public boolean checkAndIncrementTracker(final ItemStack itemStack, final Modifier modifier, final double increment) {
        if (this.hasModifier(modifier)) {
            this.incrementModifierTracker(itemStack, modifier, increment);
            return true;
        }
        return false;
    }
    
    public boolean checkAndIncrementTracker(final ItemStack itemStack, final Modifier modifier) {
        return this.checkAndIncrementTracker(itemStack, modifier, 1.0);
    }
    
    public void setMod(final ItemStack itemStack) {
        setModifiable(itemStack, this, false);
    }
    
    public static StasisModifiable getModifiableFromStack(final ItemStack itemStack) {
        final NBTTagCompound tag = getNBTTag(itemStack);
        final StasisModifiable modifiable = new StasisModifiable();
        modifiable.readFromNBT(tag);
        return modifiable;
    }
    
    public static void setModifiable(final ItemStack itemStack, final StasisModifiable modifiable, final boolean forceWrite) {
        NBTTagCompound tag = new NBTTagCompound();
        if (!forceWrite) {
            tag = getNBTTag(itemStack);
            modifiable.writeDirtyToNBT(tag);
        }
        else {
            modifiable.writeToNBT(tag);
        }
        setNBTTag(itemStack, tag);
    }
    
    public static NBTTagCompound getNBTTag(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p().func_74775_l("stasisModifiers");
    }
    
    public static void setNBTTag(final ItemStack stack, final NBTTagCompound tag) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74782_a("stasisModifiers", (NBTBase)tag);
    }
}
