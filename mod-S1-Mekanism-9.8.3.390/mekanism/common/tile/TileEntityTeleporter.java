// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.api.Chunk3D;
import net.minecraft.util.math.ChunkPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.api.TileNetworkList;
import mekanism.common.PacketHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import mekanism.common.MekanismBlocks;
import net.minecraft.util.math.BlockPos;
import mekanism.common.config.MekanismConfig;
import mekanism.common.network.PacketEntityMove;
import net.minecraft.world.World;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketPortalFX;
import net.minecraftforge.fml.common.FMLCommonHandler;
import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.Iterator;
import mekanism.common.frequency.FrequencyManager;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.Mekanism;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import mekanism.api.Coord4D;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.Upgrade;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.HashSet;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentUpgrade;
import mekanism.common.tile.component.TileComponentChunkLoader;
import mekanism.common.tile.component.TileComponentSecurity;
import java.util.List;
import mekanism.common.frequency.Frequency;
import java.util.UUID;
import java.util.Set;
import net.minecraft.util.math.AxisAlignedBB;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.frequency.IFrequencyHandler;
import mekanism.common.chunkloading.IChunkLoader;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public class TileEntityTeleporter extends TileEntityElectricBlock implements IComputerIntegration, IChunkLoader, IFrequencyHandler, IRedstoneControl, ISecurityTile, IUpgradeTile, IComparatorSupport
{
    private static final String[] methods;
    public AxisAlignedBB teleportBounds;
    public Set<UUID> didTeleport;
    public int teleDelay;
    public boolean shouldRender;
    public boolean prevShouldRender;
    public Frequency frequency;
    public List<Frequency> publicCache;
    public List<Frequency> privateCache;
    public byte status;
    public RedstoneControl controlType;
    public TileComponentSecurity securityComponent;
    public TileComponentChunkLoader chunkLoaderComponent;
    public TileComponentUpgrade upgradeComponent;
    
    public TileEntityTeleporter() {
        super("Teleporter", BlockStateMachine.MachineType.TELEPORTER.getStorage());
        this.teleportBounds = null;
        this.didTeleport = new HashSet<UUID>();
        this.teleDelay = 0;
        this.publicCache = new ArrayList<Frequency>();
        this.privateCache = new ArrayList<Frequency>();
        this.status = 0;
        this.controlType = RedstoneControl.DISABLED;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.securityComponent = new TileComponentSecurity(this);
        this.chunkLoaderComponent = new TileComponentChunkLoader(this);
        (this.upgradeComponent = new TileComponentUpgrade(this, 1)).clearSupportedTypes();
        this.upgradeComponent.setSupported(Upgrade.ANCHOR);
    }
    
    public static void teleportPlayerTo(final EntityPlayerMP player, final Coord4D coord, final TileEntityTeleporter teleporter) {
        if (player.field_71093_bK != coord.dimensionId) {
            player.changeDimension(coord.dimensionId, (world, entity, yaw) -> entity.func_70634_a(coord.x + 0.5, (double)(coord.y + 1), coord.z + 0.5));
        }
        else {
            player.func_70634_a(coord.x + 0.5, (double)(coord.y + 1), coord.z + 0.5);
        }
        player.field_70170_p.func_72866_a((Entity)player, true);
    }
    
    public static void alignPlayer(final EntityPlayerMP player, final Coord4D coord) {
        final Coord4D upperCoord = coord.offset(EnumFacing.UP);
        EnumFacing side = null;
        float yaw = player.field_70177_z;
        for (final EnumFacing iterSide : MekanismUtils.SIDE_DIRS) {
            if (upperCoord.offset(iterSide).isAirBlock((IBlockAccess)player.field_70170_p)) {
                side = iterSide;
                break;
            }
        }
        if (side != null) {
            switch (side) {
                case NORTH: {
                    yaw = 180.0f;
                    break;
                }
                case SOUTH: {
                    yaw = 0.0f;
                    break;
                }
                case WEST: {
                    yaw = 90.0f;
                    break;
                }
                case EAST: {
                    yaw = 270.0f;
                    break;
                }
            }
        }
        player.field_71135_a.func_147364_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, yaw, player.field_70125_A);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.teleportBounds == null) {
            this.resetBounds();
        }
        if (!this.field_145850_b.field_72995_K) {
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                if (this.frequency != null && !this.frequency.valid) {
                    this.frequency = manager.validateFrequency(this.getSecurity().getOwnerUUID(), Coord4D.get(this), this.frequency);
                }
                if (this.frequency != null) {
                    this.frequency = manager.update(Coord4D.get(this), this.frequency);
                }
            }
            else {
                this.frequency = null;
            }
            this.status = this.canTeleport();
            if (MekanismUtils.canFunction(this) && this.status == 1 && this.teleDelay == 0) {
                this.teleport();
            }
            if (this.teleDelay == 0 && this.didTeleport.size() > 0) {
                this.cleanTeleportCache();
            }
            this.shouldRender = (this.status == 1 || this.status > 4);
            if (this.shouldRender != this.prevShouldRender) {
                Mekanism.packetHandler.sendUpdatePacket(this);
                MekanismUtils.notifyLoadedNeighborsOfTileChange(this.field_145850_b, Coord4D.get(this));
            }
            this.prevShouldRender = this.shouldRender;
            this.teleDelay = Math.max(0, this.teleDelay - 1);
        }
        ChargeUtils.discharge(0, this);
    }
    
    @Override
    public Frequency getFrequency(final FrequencyManager manager) {
        if (manager == Mekanism.securityFrequencies) {
            return this.getSecurity().getFrequency();
        }
        return this.frequency;
    }
    
    public Coord4D getClosest() {
        if (this.frequency != null) {
            return this.frequency.getClosestCoords(Coord4D.get(this));
        }
        return null;
    }
    
    public void setFrequency(final String name, final boolean publicFreq) {
        final FrequencyManager manager = this.getManager(new Frequency(name, null).setPublic(publicFreq));
        manager.deactivate(Coord4D.get(this));
        for (final Frequency freq : manager.getFrequencies()) {
            if (freq.name.equals(name)) {
                this.frequency = freq;
                this.frequency.activeCoords.add(Coord4D.get(this));
                MekanismUtils.saveChunk(this);
                return;
            }
        }
        final Frequency freq2 = new Frequency(name, this.getSecurity().getOwnerUUID()).setPublic(publicFreq);
        freq2.activeCoords.add(Coord4D.get(this));
        manager.addFrequency(freq2);
        this.frequency = freq2;
        MekanismUtils.saveChunk(this);
    }
    
    public FrequencyManager getManager(final Frequency freq) {
        if (this.getSecurity().getOwnerUUID() == null || freq == null) {
            return null;
        }
        if (freq.isPublic()) {
            return Mekanism.publicTeleporters;
        }
        if (!Mekanism.privateTeleporters.containsKey(this.getSecurity().getOwnerUUID())) {
            final FrequencyManager manager = new FrequencyManager(Frequency.class, "Teleporter", this.getSecurity().getOwnerUUID());
            Mekanism.privateTeleporters.put(this.getSecurity().getOwnerUUID(), manager);
            manager.createOrLoad(this.field_145850_b);
        }
        return Mekanism.privateTeleporters.get(this.getSecurity().getOwnerUUID());
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        if (!this.field_145850_b.field_72995_K && this.frequency != null) {
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                manager.deactivate(Coord4D.get(this));
            }
        }
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        if (!this.field_145850_b.field_72995_K && this.frequency != null) {
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                manager.deactivate(Coord4D.get(this));
            }
        }
    }
    
    public void cleanTeleportCache() {
        final List<UUID> list = new ArrayList<UUID>();
        for (final Entity e : this.field_145850_b.func_72872_a((Class)Entity.class, this.teleportBounds)) {
            list.add(e.getPersistentID());
        }
        final Set<UUID> teleportCopy = new HashSet<UUID>(this.didTeleport);
        for (final UUID id : teleportCopy) {
            if (!list.contains(id)) {
                this.didTeleport.remove(id);
            }
        }
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return new int[] { 0 };
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        return slotID != 0 || ChargeUtils.canBeDischarged(itemstack);
    }
    
    public void resetBounds() {
        this.teleportBounds = new AxisAlignedBB(this.func_174877_v(), this.func_174877_v().func_177982_a(1, 3, 1));
    }
    
    public byte canTeleport() {
        if (!this.hasFrame()) {
            return 2;
        }
        if (this.getClosest() == null) {
            return 3;
        }
        final List<Entity> entitiesInPortal = this.getToTeleport();
        final Coord4D closestCoords = this.getClosest();
        int electricityNeeded = 0;
        for (final Entity entity : entitiesInPortal) {
            electricityNeeded += this.calculateEnergyCost(entity, closestCoords);
        }
        if (this.getEnergy() < electricityNeeded) {
            return 4;
        }
        return 1;
    }
    
    public void teleport() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final List<Entity> entitiesInPortal = this.getToTeleport();
        final Coord4D closestCoords = this.getClosest();
        if (closestCoords == null) {
            return;
        }
        for (final Entity entity : entitiesInPortal) {
            final World teleWorld = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(closestCoords.dimensionId);
            final TileEntityTeleporter teleporter = (TileEntityTeleporter)closestCoords.getTileEntity((IBlockAccess)teleWorld);
            if (teleporter != null) {
                teleporter.didTeleport.add(entity.getPersistentID());
                teleporter.teleDelay = 5;
                if (entity instanceof EntityPlayerMP) {
                    teleportPlayerTo((EntityPlayerMP)entity, closestCoords, teleporter);
                    alignPlayer((EntityPlayerMP)entity, closestCoords);
                }
                else {
                    this.teleportEntityTo(entity, closestCoords, teleporter);
                }
                for (final Coord4D coords : this.frequency.activeCoords) {
                    Mekanism.packetHandler.sendToAllTracking((IMessage)new PacketPortalFX.PortalFXMessage(coords), coords);
                }
                this.setEnergy(this.getEnergy() - this.calculateEnergyCost(entity, closestCoords));
                this.field_145850_b.func_184134_a(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, SoundEvents.field_187534_aX, entity.func_184176_by(), 1.0f, 1.0f, false);
            }
        }
    }
    
    public void teleportEntityTo(final Entity entity, final Coord4D coord, final TileEntityTeleporter teleporter) {
        if (entity.field_70170_p.field_73011_w.getDimension() != coord.dimensionId) {
            entity.changeDimension(coord.dimensionId, (world, entity2, yaw) -> entity2.func_70634_a(coord.x + 0.5, (double)(coord.y + 1), coord.z + 0.5));
        }
        else {
            entity.func_70634_a(coord.x + 0.5, (double)(coord.y + 1), coord.z + 0.5);
            Mekanism.packetHandler.sendToAllTracking((IMessage)new PacketEntityMove.EntityMoveMessage(entity), new Coord4D(entity));
        }
    }
    
    public List<Entity> getToTeleport() {
        final List<Entity> entities = this.field_145850_b.func_72872_a((Class)Entity.class, this.teleportBounds);
        final List<Entity> ret = new ArrayList<Entity>();
        for (final Entity entity : entities) {
            if (!this.didTeleport.contains(entity.getPersistentID())) {
                ret.add(entity);
            }
        }
        return ret;
    }
    
    public int calculateEnergyCost(final Entity entity, final Coord4D coords) {
        int energyCost = MekanismConfig.current().usage.teleporterBase.val();
        if (entity.field_70170_p.field_73011_w.getDimension() != coords.dimensionId) {
            energyCost += MekanismConfig.current().usage.teleporterDimensionPenalty.val();
        }
        else {
            final int distance = (int)entity.func_70011_f((double)coords.x, (double)coords.y, (double)coords.z);
            energyCost += distance * MekanismConfig.current().usage.teleporterDistance.val();
        }
        return energyCost;
    }
    
    public boolean hasFrame() {
        return (this.isFrame(this.func_174877_v().func_177958_n() - 1, this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n() + 1, this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n() - 1, this.func_174877_v().func_177956_o() + 1, this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n() + 1, this.func_174877_v().func_177956_o() + 1, this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n() - 1, this.func_174877_v().func_177956_o() + 2, this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n() + 1, this.func_174877_v().func_177956_o() + 2, this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n() - 1, this.func_174877_v().func_177956_o() + 3, this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n() + 1, this.func_174877_v().func_177956_o() + 3, this.func_174877_v().func_177952_p()) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 3, this.func_174877_v().func_177952_p())) || (this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p() - 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p() + 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 1, this.func_174877_v().func_177952_p() - 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 1, this.func_174877_v().func_177952_p() + 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 2, this.func_174877_v().func_177952_p() - 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 2, this.func_174877_v().func_177952_p() + 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 3, this.func_174877_v().func_177952_p() - 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 3, this.func_174877_v().func_177952_p() + 1) && this.isFrame(this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o() + 3, this.func_174877_v().func_177952_p()));
    }
    
    public boolean isFrame(final int x, final int y, final int z) {
        final IBlockState state = this.field_145850_b.func_180495_p(new BlockPos(x, y, z));
        return state.func_177230_c() == MekanismBlocks.BasicBlock && state.func_177230_c().func_176201_c(state) == 7;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
        if (nbtTags.func_74764_b("frequency")) {
            this.frequency = new Frequency(nbtTags.func_74775_l("frequency"));
            this.frequency.valid = false;
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        if (this.frequency != null) {
            final NBTTagCompound frequencyTag = new NBTTagCompound();
            this.frequency.write(frequencyTag);
            nbtTags.func_74782_a("frequency", (NBTBase)frequencyTag);
        }
        return nbtTags;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                final String name = PacketHandler.readString(dataStream);
                final boolean isPublic = dataStream.readBoolean();
                this.setFrequency(name, isPublic);
            }
            else if (type == 1) {
                final String freq = PacketHandler.readString(dataStream);
                final boolean isPublic = dataStream.readBoolean();
                final FrequencyManager manager = this.getManager(new Frequency(freq, null).setPublic(isPublic));
                if (manager != null) {
                    manager.remove(freq, this.getSecurity().getOwnerUUID());
                }
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            if (dataStream.readBoolean()) {
                this.frequency = new Frequency(dataStream);
            }
            else {
                this.frequency = null;
            }
            this.status = dataStream.readByte();
            this.shouldRender = dataStream.readBoolean();
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            this.publicCache.clear();
            this.privateCache.clear();
            for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                this.publicCache.add(new Frequency(dataStream));
            }
            for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                this.privateCache.add(new Frequency(dataStream));
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        if (this.frequency != null) {
            data.add((Object)true);
            this.frequency.write(data);
        }
        else {
            data.add((Object)false);
        }
        data.add((Object)this.status);
        data.add((Object)this.shouldRender);
        data.add((Object)this.controlType.ordinal());
        data.add((Object)Mekanism.publicTeleporters.getFrequencies().size());
        for (final Frequency freq : Mekanism.publicTeleporters.getFrequencies()) {
            freq.write(data);
        }
        final FrequencyManager manager = this.getManager(new Frequency(null, null).setPublic(false));
        if (manager != null) {
            data.add((Object)manager.getFrequencies().size());
            for (final Frequency freq2 : manager.getFrequencies()) {
                freq2.write(data);
            }
        }
        else {
            data.add((Object)0);
        }
        return data;
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return ChargeUtils.canBeOutputted(itemstack, false);
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityTeleporter.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.canTeleport() };
            }
            case 2: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 3: {
                this.teleport();
                return new Object[] { "Attempted to teleport." };
            }
            case 4: {
                if (!(arguments[0] instanceof String) || !(arguments[1] instanceof Boolean)) {
                    return new Object[] { "Invalid parameters." };
                }
                final String freq = ((String)arguments[0]).trim();
                final boolean isPublic = (boolean)arguments[1];
                this.setFrequency(freq, isPublic);
                return new Object[] { "Frequency set." };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntityTeleporter.INFINITE_EXTENT_AABB;
    }
    
    @Override
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(final RedstoneControl type) {
        this.controlType = type;
    }
    
    @Override
    public boolean canPulse() {
        return false;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public TileComponentChunkLoader getChunkLoader() {
        return this.chunkLoaderComponent;
    }
    
    @Override
    public Set<ChunkPos> getChunkSet() {
        final Set<ChunkPos> ret = new HashSet<ChunkPos>();
        ret.add(new Chunk3D(Coord4D.get(this)).getPos());
        return ret;
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
    }
    
    @Override
    public int getRedstoneLevel() {
        return this.shouldRender ? 15 : 0;
    }
    
    static {
        methods = new String[] { "getEnergy", "canTeleport", "getMaxEnergy", "teleport", "setFrequency" };
    }
}
