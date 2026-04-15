// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import org.apache.commons.lang3.builder.ToStringBuilder;
import net.minecraft.world.World;
import java.util.function.Consumer;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import java.util.Map;

public abstract class Ritual
{
    protected final Map<String, AreaDescriptor> modableRangeMap;
    protected final Map<String, Integer> volumeRangeMap;
    protected final Map<String, Integer> horizontalRangeMap;
    protected final Map<String, Integer> verticalRangeMap;
    private final String name;
    private final int crystalLevel;
    private final int activationCost;
    private final RitualRenderer renderer;
    private final String unlocalizedName;
    
    public Ritual(final String name, final int crystalLevel, final int activationCost, final RitualRenderer renderer, final String unlocalizedName) {
        this.modableRangeMap = new HashMap<String, AreaDescriptor>();
        this.volumeRangeMap = new HashMap<String, Integer>();
        this.horizontalRangeMap = new HashMap<String, Integer>();
        this.verticalRangeMap = new HashMap<String, Integer>();
        this.name = name;
        this.crystalLevel = crystalLevel;
        this.activationCost = activationCost;
        this.renderer = renderer;
        this.unlocalizedName = unlocalizedName;
    }
    
    public Ritual(final String name, final int crystalLevel, final int activationCost, final String unlocalizedName) {
        this(name, crystalLevel, activationCost, null, unlocalizedName);
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        final NBTTagList tags = tag.func_150295_c("areas", 10);
        if (tags.func_82582_d()) {
            return;
        }
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            final NBTTagCompound newTag = tags.func_150305_b(i);
            final String rangeKey = newTag.func_74779_i("key");
            final NBTTagCompound storedTag = newTag.func_74775_l("area");
            final AreaDescriptor desc = this.getBlockRange(rangeKey);
            if (desc != null) {
                desc.readFromNBT(storedTag);
            }
        }
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
        final NBTTagList tags = new NBTTagList();
        for (final Map.Entry<String, AreaDescriptor> entry : this.modableRangeMap.entrySet()) {
            final NBTTagCompound newTag = new NBTTagCompound();
            newTag.func_74778_a("key", (String)entry.getKey());
            final NBTTagCompound storedTag = new NBTTagCompound();
            entry.getValue().writeToNBT(storedTag);
            newTag.func_74782_a("area", (NBTBase)storedTag);
            tags.func_74742_a((NBTBase)newTag);
        }
        tag.func_74782_a("areas", (NBTBase)tags);
    }
    
    public boolean activateRitual(final IMasterRitualStone masterRitualStone, final EntityPlayer player, final UUID owner) {
        return true;
    }
    
    public abstract void performRitual(final IMasterRitualStone p0);
    
    public void stopRitual(final IMasterRitualStone masterRitualStone, final BreakType breakType) {
    }
    
    public abstract int getRefreshCost();
    
    public int getRefreshTime() {
        return 20;
    }
    
    public void addBlockRange(final String range, final AreaDescriptor defaultRange) {
        this.modableRangeMap.put(range, defaultRange);
    }
    
    public AreaDescriptor getBlockRange(final String range) {
        if (this.modableRangeMap.containsKey(range)) {
            return this.modableRangeMap.get(range);
        }
        return null;
    }
    
    public List<String> getListOfRanges() {
        return new ArrayList<String>(this.modableRangeMap.keySet());
    }
    
    public String getNextBlockRange(final String range) {
        final List<String> rangeList = this.getListOfRanges();
        if (rangeList.isEmpty()) {
            return "";
        }
        if (!rangeList.contains(range)) {
            return rangeList.get(0);
        }
        boolean hasMatch = false;
        for (final String rangeCheck : rangeList) {
            if (hasMatch) {
                return rangeCheck;
            }
            if (!rangeCheck.equals(range)) {
                continue;
            }
            hasMatch = true;
        }
        return rangeList.get(0);
    }
    
    public EnumReaderBoundaries canBlockRangeBeModified(final String range, final AreaDescriptor descriptor, final IMasterRitualStone master, final BlockPos offset1, final BlockPos offset2, final DemonWillHolder holder) {
        final List<EnumDemonWillType> willConfig = master.getActiveWillConfig();
        final int maxVolume = this.getMaxVolumeForRange(range, willConfig, holder);
        final int maxVertical = this.getMaxVerticalRadiusForRange(range, willConfig, holder);
        final int maxHorizontal = this.getMaxHorizontalRadiusForRange(range, willConfig, holder);
        return (maxVolume <= 0 || descriptor.getVolumeForOffsets(offset1, offset2) <= maxVolume) ? (descriptor.isWithinRange(offset1, offset2, maxVertical, maxHorizontal) ? EnumReaderBoundaries.SUCCESS : EnumReaderBoundaries.NOT_WITHIN_BOUNDARIES) : EnumReaderBoundaries.VOLUME_TOO_LARGE;
    }
    
    protected void setMaximumVolumeAndDistanceOfRange(final String range, final int volume, final int horizontalRadius, final int verticalRadius) {
        this.volumeRangeMap.put(range, volume);
        this.horizontalRangeMap.put(range, horizontalRadius);
        this.verticalRangeMap.put(range, verticalRadius);
    }
    
    protected boolean checkDescriptorIsWithinRange(final AreaDescriptor descriptor, final int maxVolume, final int maxHorizontal, final int maxVertical) {
        return descriptor.getVolume() <= maxVolume && descriptor.isWithinRange(maxVertical, maxHorizontal);
    }
    
    public int getMaxVolumeForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        return this.volumeRangeMap.get(range);
    }
    
    public int getMaxVerticalRadiusForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        return this.verticalRangeMap.get(range);
    }
    
    public int getMaxHorizontalRadiusForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        return this.horizontalRangeMap.get(range);
    }
    
    public ITextComponent getErrorForBlockRangeOnFail(final EntityPlayer player, final String range, final IMasterRitualStone master, final BlockPos offset1, final BlockPos offset2) {
        final AreaDescriptor descriptor = this.getBlockRange(range);
        if (descriptor == null) {
            return (ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.tooBig", new Object[] { "?" });
        }
        final List<EnumDemonWillType> willConfig = master.getActiveWillConfig();
        final DemonWillHolder holder = WorldDemonWillHandler.getWillHolder(master.getWorldObj(), master.getBlockPos());
        final int maxVolume = this.getMaxVolumeForRange(range, willConfig, holder);
        final int maxVertical = this.getMaxVerticalRadiusForRange(range, willConfig, holder);
        final int maxHorizontal = this.getMaxHorizontalRadiusForRange(range, willConfig, holder);
        if (maxVolume > 0 && descriptor.getVolumeForOffsets(offset1, offset2) > maxVolume) {
            return (ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.tooBig", new Object[] { maxVolume });
        }
        return (ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.tooFar", new Object[] { maxVertical, maxHorizontal });
    }
    
    public ITextComponent[] provideInformationOfRitualToPlayer(final EntityPlayer player) {
        return new ITextComponent[] { (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".info", new Object[0]) };
    }
    
    public ITextComponent provideInformationOfRangeToPlayer(final EntityPlayer player, final String range) {
        if (this.getListOfRanges().contains(range)) {
            return (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + "." + range + ".info", new Object[0]);
        }
        return (ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.noRange", new Object[0]);
    }
    
    public abstract void gatherComponents(final Consumer<RitualComponent> p0);
    
    protected final void addRune(final Consumer<RitualComponent> components, final int offset1, final int y, final int offset2, final EnumRuneType rune) {
        components.accept(new RitualComponent(new BlockPos(offset1, y, offset2), rune));
    }
    
    protected final void addOffsetRunes(final Consumer<RitualComponent> components, final int offset1, final int offset2, final int y, final EnumRuneType rune) {
        this.addRune(components, offset1, y, offset2, rune);
        this.addRune(components, offset2, y, offset1, rune);
        this.addRune(components, offset1, y, -offset2, rune);
        this.addRune(components, -offset2, y, offset1, rune);
        this.addRune(components, -offset1, y, offset2, rune);
        this.addRune(components, offset2, y, -offset1, rune);
        this.addRune(components, -offset1, y, -offset2, rune);
        this.addRune(components, -offset2, y, -offset1, rune);
    }
    
    protected final void addCornerRunes(final Consumer<RitualComponent> components, final int offset, final int y, final EnumRuneType rune) {
        this.addRune(components, offset, y, offset, rune);
        this.addRune(components, offset, y, -offset, rune);
        this.addRune(components, -offset, y, -offset, rune);
        this.addRune(components, -offset, y, offset, rune);
    }
    
    protected final void addParallelRunes(final Consumer<RitualComponent> components, final int offset, final int y, final EnumRuneType rune) {
        this.addRune(components, offset, y, 0, rune);
        this.addRune(components, -offset, y, 0, rune);
        this.addRune(components, 0, y, -offset, rune);
        this.addRune(components, 0, y, offset, rune);
    }
    
    public double getWillRespectingConfig(final World world, final BlockPos pos, final EnumDemonWillType type, final List<EnumDemonWillType> willConfig) {
        return willConfig.contains(type) ? WorldDemonWillHandler.getCurrentWill(world, pos, type) : 0.0;
    }
    
    public abstract Ritual getNewCopy();
    
    public String getName() {
        return this.name;
    }
    
    public int getCrystalLevel() {
        return this.crystalLevel;
    }
    
    public int getActivationCost() {
        return this.activationCost;
    }
    
    public RitualRenderer getRenderer() {
        return this.renderer;
    }
    
    public String getTranslationKey() {
        return this.unlocalizedName;
    }
    
    public Map<String, AreaDescriptor> getModableRangeMap() {
        return this.modableRangeMap;
    }
    
    public Map<String, Integer> getVolumeRangeMap() {
        return this.volumeRangeMap;
    }
    
    public Map<String, Integer> getHorizontalRangeMap() {
        return this.horizontalRangeMap;
    }
    
    public Map<String, Integer> getVerticalRangeMap() {
        return this.verticalRangeMap;
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder((Object)this).append("name", (Object)this.name).append("crystalLevel", this.crystalLevel).append("activationCost", this.activationCost).append("renderer", (Object)this.renderer).append("unlocalizedName", (Object)this.unlocalizedName).append("modableRangeMap", (Object)this.modableRangeMap).append("volumeRangeMap", (Object)this.volumeRangeMap).append("horizontalRangeMap", (Object)this.horizontalRangeMap).append("verticalRangeMap", (Object)this.verticalRangeMap).append("refreshTime", this.getRefreshTime()).append("listOfRanges", (Object)this.getListOfRanges()).toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Ritual)) {
            return false;
        }
        final Ritual ritual = (Ritual)o;
        if (this.crystalLevel != ritual.crystalLevel) {
            return false;
        }
        if (this.activationCost != ritual.activationCost) {
            return false;
        }
        if (this.name != null) {
            if (this.name.equals(ritual.name)) {
                return (this.unlocalizedName != null) ? this.unlocalizedName.equals(ritual.unlocalizedName) : (ritual.unlocalizedName == null);
            }
        }
        else if (ritual.name == null) {
            return (this.unlocalizedName != null) ? this.unlocalizedName.equals(ritual.unlocalizedName) : (ritual.unlocalizedName == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.name != null) ? this.name.hashCode() : 0;
        result = 31 * result + this.crystalLevel;
        result = 31 * result + this.activationCost;
        result = 31 * result + ((this.unlocalizedName != null) ? this.unlocalizedName.hashCode() : 0);
        return result;
    }
    
    public enum BreakType
    {
        REDSTONE, 
        BREAK_MRS, 
        BREAK_STONE, 
        ACTIVATE, 
        DEACTIVATE, 
        EXPLOSION;
    }
}
