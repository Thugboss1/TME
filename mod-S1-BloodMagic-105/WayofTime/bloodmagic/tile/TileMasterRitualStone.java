// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import java.util.Collection;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.ritual.EnumReaderBoundaries;
import WayofTime.bloodmagic.util.ChatUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.RitualEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import WayofTime.bloodmagic.util.helper.RitualHelper;
import WayofTime.bloodmagic.item.ItemActivationCrystal;
import WayofTime.bloodmagic.iface.IBindable;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import com.google.common.base.Strings;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.util.helper.BindableHelper;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import java.util.ArrayList;
import java.util.HashMap;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import java.util.List;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.ritual.Ritual;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import java.util.UUID;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import java.util.Map;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.tile.base.TileTicking;

public class TileMasterRitualStone extends TileTicking implements IMasterRitualStone
{
    protected final Map<String, AreaDescriptor> modableRangeMap;
    private UUID owner;
    private SoulNetwork cachedNetwork;
    private boolean active;
    private boolean redstoned;
    private int activeTime;
    private int cooldown;
    private Ritual currentRitual;
    private EnumFacing direction;
    private boolean inverted;
    private List<EnumDemonWillType> currentActiveWillConfig;
    
    public TileMasterRitualStone() {
        this.modableRangeMap = new HashMap<String, AreaDescriptor>();
        this.direction = EnumFacing.NORTH;
        this.currentActiveWillConfig = new ArrayList<EnumDemonWillType>();
    }
    
    @Override
    public void onUpdate() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        if (this.isPowered() && this.isActive()) {
            this.active = false;
            this.redstoned = true;
            this.stopRitual(Ritual.BreakType.REDSTONE);
            return;
        }
        if (!this.isActive() && !this.isPowered() && this.isRedstoned() && this.getCurrentRitual() != null) {
            this.active = true;
            final ItemStack crystalStack = NBTHelper.checkNBT(new ItemStack(RegistrarBloodMagicItems.ACTIVATION_CRYSTAL, 1, this.getCurrentRitual().getCrystalLevel()));
            BindableHelper.applyBinding(crystalStack, new Binding(this.owner, PlayerHelper.getUsernameFromUUID(this.owner)));
            this.activateRitual(crystalStack, null, this.getCurrentRitual());
            this.redstoned = false;
        }
        if (this.getCurrentRitual() != null && this.isActive()) {
            if (this.activeTime % this.getCurrentRitual().getRefreshTime() == 0) {
                this.performRitual(this.func_145831_w(), this.func_174877_v());
            }
            ++this.activeTime;
        }
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        this.owner = (tag.func_186855_b("owner") ? tag.func_186857_a("owner") : null);
        if (this.owner != null) {
            this.cachedNetwork = NetworkHelper.getSoulNetwork(this.owner);
        }
        this.currentRitual = BloodMagic.RITUAL_MANAGER.getRitual(tag.func_74779_i("currentRitual"));
        if (this.currentRitual != null) {
            final NBTTagCompound ritualTag = tag.func_74775_l("currentRitualTag");
            if (!ritualTag.func_82582_d()) {
                this.currentRitual.readFromNBT(ritualTag);
            }
        }
        this.active = tag.func_74767_n("isRunning");
        this.activeTime = tag.func_74762_e("runtime");
        this.direction = EnumFacing.field_82609_l[tag.func_74762_e("direction")];
        this.redstoned = tag.func_74767_n("isStoned");
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            if (tag.func_74767_n("EnumWill" + type)) {
                this.currentActiveWillConfig.add(type);
            }
        }
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        final String ritualId = BloodMagic.RITUAL_MANAGER.getId(this.getCurrentRitual());
        if (this.owner != null) {
            tag.func_186854_a("owner", this.owner);
        }
        tag.func_74778_a("currentRitual", Strings.isNullOrEmpty(ritualId) ? "" : ritualId);
        if (this.currentRitual != null) {
            final NBTTagCompound ritualTag = new NBTTagCompound();
            this.currentRitual.writeToNBT(ritualTag);
            tag.func_74782_a("currentRitualTag", (NBTBase)ritualTag);
        }
        tag.func_74757_a("isRunning", this.isActive());
        tag.func_74768_a("runtime", this.getActiveTime());
        tag.func_74768_a("direction", this.direction.func_176745_a());
        tag.func_74757_a("isStoned", this.redstoned);
        for (final EnumDemonWillType type : this.currentActiveWillConfig) {
            tag.func_74757_a("EnumWill" + type, true);
        }
        return tag;
    }
    
    @Override
    public boolean activateRitual(final ItemStack activationCrystal, @Nullable final EntityPlayer activator, final Ritual ritual) {
        if (PlayerHelper.isFakePlayer(activator)) {
            return false;
        }
        final Binding binding = ((IBindable)activationCrystal.func_77973_b()).getBinding(activationCrystal);
        if (binding != null && ritual != null) {
            if (activationCrystal.func_77973_b() instanceof ItemActivationCrystal) {
                final int crystalLevel = ((ItemActivationCrystal)activationCrystal.func_77973_b()).getCrystalLevel(activationCrystal);
                if (RitualHelper.canCrystalActivate(ritual, crystalLevel)) {
                    if (!this.func_145831_w().field_72995_K) {
                        final SoulNetwork network = NetworkHelper.getSoulNetwork(binding);
                        if (!this.isRedstoned() && network.getCurrentEssence() < ritual.getActivationCost() && activator != null && !activator.field_71075_bZ.field_75098_d) {
                            activator.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.ritual.weak", new Object[0]), true);
                            return false;
                        }
                        if (this.currentRitual != null) {
                            this.currentRitual.stopRitual(this, Ritual.BreakType.ACTIVATE);
                        }
                        final RitualEvent.RitualActivatedEvent event = new RitualEvent.RitualActivatedEvent(this, binding.getOwnerId(), ritual, activator, activationCrystal, crystalLevel);
                        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                            if (activator != null) {
                                activator.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.ritual.prevent", new Object[0]), true);
                            }
                            return false;
                        }
                        if (ritual.activateRitual(this, activator, binding.getOwnerId())) {
                            if (!this.isRedstoned() && activator != null && !activator.field_71075_bZ.field_75098_d) {
                                network.syphon(this.ticket(ritual.getActivationCost()));
                            }
                            if (activator != null) {
                                activator.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.ritual.activate", new Object[0]), true);
                            }
                            this.active = true;
                            this.owner = binding.getOwnerId();
                            this.cachedNetwork = network;
                            this.currentRitual = ritual;
                            if (!this.checkBlockRanges(ritual.getModableRangeMap())) {
                                this.addBlockRanges(ritual.getModableRangeMap());
                            }
                            this.notifyUpdate();
                            return true;
                        }
                    }
                    this.notifyUpdate();
                    return true;
                }
            }
        }
        else if (activator != null) {
            activator.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.ritual.notValid", new Object[0]), true);
        }
        return false;
    }
    
    @Override
    public void performRitual(final World world, final BlockPos pos) {
        if (!world.field_72995_K && this.getCurrentRitual() != null && BloodMagic.RITUAL_MANAGER.enabled(BloodMagic.RITUAL_MANAGER.getId(this.currentRitual), false)) {
            if (RitualHelper.checkValidRitual(this.func_145831_w(), this.func_174877_v(), this.currentRitual, this.getDirection())) {
                final Ritual ritual = this.getCurrentRitual();
                final RitualEvent.RitualRunEvent event = new RitualEvent.RitualRunEvent(this, this.getOwner(), ritual);
                if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                    return;
                }
                if (!this.checkBlockRanges(this.getCurrentRitual().getModableRangeMap())) {
                    this.addBlockRanges(this.getCurrentRitual().getModableRangeMap());
                }
                this.getCurrentRitual().performRitual(this);
            }
            else {
                this.stopRitual(Ritual.BreakType.BREAK_STONE);
            }
        }
    }
    
    @Override
    public void stopRitual(final Ritual.BreakType breakType) {
        if (!this.func_145831_w().field_72995_K && this.getCurrentRitual() != null) {
            final RitualEvent.RitualStopEvent event = new RitualEvent.RitualStopEvent(this, this.getOwner(), this.getCurrentRitual(), breakType);
            if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                return;
            }
            this.getCurrentRitual().stopRitual(this, breakType);
            if (breakType != Ritual.BreakType.REDSTONE) {
                this.currentRitual = null;
                this.active = false;
                this.activeTime = 0;
            }
            this.notifyUpdate();
        }
    }
    
    @Override
    public int getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public void setCooldown(final int cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public EnumFacing getDirection() {
        return this.direction;
    }
    
    public void setDirection(final EnumFacing direction) {
        this.direction = direction;
    }
    
    @Override
    public boolean areTanksEmpty() {
        return false;
    }
    
    @Override
    public int getRunningTime() {
        return this.activeTime;
    }
    
    @Override
    public UUID getOwner() {
        return this.owner;
    }
    
    public void setOwner(final UUID owner) {
        this.owner = owner;
    }
    
    @Override
    public SoulNetwork getOwnerNetwork() {
        return this.cachedNetwork;
    }
    
    public World func_145831_w() {
        return super.func_145831_w();
    }
    
    public BlockPos func_174877_v() {
        return super.func_174877_v();
    }
    
    @Override
    public World getWorldObj() {
        return this.func_145831_w();
    }
    
    @Override
    public BlockPos getBlockPos() {
        return this.func_174877_v();
    }
    
    @Override
    public String getNextBlockRange(final String range) {
        if (this.currentRitual != null) {
            return this.currentRitual.getNextBlockRange(range);
        }
        return "";
    }
    
    @Override
    public void provideInformationOfRitualToPlayer(final EntityPlayer player) {
        if (this.currentRitual != null) {
            ChatUtil.sendNoSpam(player, this.currentRitual.provideInformationOfRitualToPlayer(player));
        }
    }
    
    @Override
    public void provideInformationOfRangeToPlayer(final EntityPlayer player, final String range) {
        if (this.currentRitual != null && this.currentRitual.getListOfRanges().contains(range)) {
            ChatUtil.sendNoSpam(player, this.currentRitual.provideInformationOfRangeToPlayer(player, range));
        }
    }
    
    @Override
    public void setActiveWillConfig(final EntityPlayer player, final List<EnumDemonWillType> typeList) {
        this.currentActiveWillConfig = typeList;
    }
    
    @Override
    public EnumReaderBoundaries setBlockRangeByBounds(final EntityPlayer player, final String range, final BlockPos offset1, final BlockPos offset2) {
        final AreaDescriptor descriptor = this.getBlockRange(range);
        final DemonWillHolder holder = WorldDemonWillHandler.getWillHolder(this.field_145850_b, this.getBlockPos());
        final EnumReaderBoundaries modificationType = this.currentRitual.canBlockRangeBeModified(range, descriptor, this, offset1, offset2, holder);
        if (modificationType == EnumReaderBoundaries.SUCCESS) {
            descriptor.modifyAreaByBlockPositions(offset1, offset2);
        }
        return modificationType;
    }
    
    @Override
    public List<EnumDemonWillType> getActiveWillConfig() {
        return new ArrayList<EnumDemonWillType>(this.currentActiveWillConfig);
    }
    
    @Override
    public void provideInformationOfWillConfigToPlayer(final EntityPlayer player, final List<EnumDemonWillType> typeList) {
        if (typeList.size() >= 1) {
            final Object[] translations = new TextComponentTranslation[typeList.size()];
            final StringBuilder constructedString = new StringBuilder("%s");
            for (int i = 1; i < typeList.size(); ++i) {
                constructedString.append(", %s");
            }
            for (int i = 0; i < typeList.size(); ++i) {
                translations[i] = new TextComponentTranslation("tooltip.bloodmagic.currentBaseType." + typeList.get(i).name.toLowerCase(), new Object[0]);
            }
            ChatUtil.sendNoSpam(player, (ITextComponent)new TextComponentTranslation("ritual.bloodmagic.willConfig.set", new Object[] { new TextComponentTranslation(constructedString.toString(), translations) }));
        }
        else {
            ChatUtil.sendNoSpam(player, (ITextComponent)new TextComponentTranslation("ritual.bloodmagic.willConfig.void", new Object[0]));
        }
    }
    
    public boolean isPowered() {
        if (this.inverted) {
            return !this.func_145831_w().func_175640_z(this.func_174877_v());
        }
        return this.func_145831_w().func_175640_z(this.func_174877_v());
    }
    
    public SoulNetwork getCachedNetwork() {
        return this.cachedNetwork;
    }
    
    public void setCachedNetwork(final SoulNetwork cachedNetwork) {
        this.cachedNetwork = cachedNetwork;
    }
    
    @Override
    public boolean isActive() {
        return this.active;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.active = active;
    }
    
    public boolean isRedstoned() {
        return this.redstoned;
    }
    
    public void setRedstoned(final boolean redstoned) {
        this.redstoned = redstoned;
    }
    
    public int getActiveTime() {
        return this.activeTime;
    }
    
    public void setActiveTime(final int activeTime) {
        this.activeTime = activeTime;
    }
    
    @Override
    public Ritual getCurrentRitual() {
        return this.currentRitual;
    }
    
    public void setCurrentRitual(final Ritual currentRitual) {
        this.currentRitual = currentRitual;
    }
    
    public boolean isInverted() {
        return this.inverted;
    }
    
    public void setInverted(final boolean inverted) {
        this.inverted = inverted;
    }
    
    public List<EnumDemonWillType> getCurrentActiveWillConfig() {
        return this.currentActiveWillConfig;
    }
    
    public void setCurrentActiveWillConfig(final List<EnumDemonWillType> currentActiveWillConfig) {
        this.currentActiveWillConfig = currentActiveWillConfig;
    }
    
    @Override
    public AreaDescriptor getBlockRange(final String range) {
        if (this.modableRangeMap.containsKey(range)) {
            return this.modableRangeMap.get(range);
        }
        return null;
    }
    
    @Override
    public void addBlockRange(final String range, final AreaDescriptor defaultRange) {
        this.modableRangeMap.putIfAbsent(range, defaultRange.copy());
    }
    
    @Override
    public void addBlockRanges(final Map<String, AreaDescriptor> blockRanges) {
        for (final Map.Entry<String, AreaDescriptor> entry : blockRanges.entrySet()) {
            this.modableRangeMap.putIfAbsent(entry.getKey(), entry.getValue().copy());
        }
    }
    
    @Override
    public void setBlockRange(final String range, final AreaDescriptor defaultRange) {
        this.modableRangeMap.put(range, defaultRange.copy());
    }
    
    @Override
    public void setBlockRanges(final Map<String, AreaDescriptor> blockRanges) {
        for (final Map.Entry<String, AreaDescriptor> entry : blockRanges.entrySet()) {
            this.modableRangeMap.put(entry.getKey(), entry.getValue().copy());
        }
    }
    
    public boolean checkBlockRanges(final Map<String, AreaDescriptor> blockRanges) {
        for (final Map.Entry<String, AreaDescriptor> entry : blockRanges.entrySet()) {
            if (this.modableRangeMap.get(entry.getKey()) == null) {
                return false;
            }
        }
        return true;
    }
}
