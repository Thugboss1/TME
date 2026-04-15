// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.tileentity;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import codechicken.lib.data.MCDataOutput;
import com.brandon3055.brandonscore.lib.EnergyHandlerWrapper;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Collection;
import java.util.ArrayList;
import codechicken.lib.data.MCDataInput;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.packet.PacketCustom;
import net.minecraft.inventory.IContainerListener;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandlerClient;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandlerServer;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import net.minecraft.util.EnumHand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3i;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import com.brandon3055.draconicevolution.handlers.DEEventHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import java.util.HashMap;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandler;
import cofh.redstoneflux.impl.EnergyStorage;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.lib.Vec3B;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.blocks.energynet.EnergyCrystal;
import java.util.Map;
import com.brandon3055.draconicevolution.api.IENetEffectTile;
import cofh.redstoneflux.api.IEnergyHandler;
import com.brandon3055.brandonscore.lib.IActivatableTile;
import net.minecraft.util.ITickable;
import com.brandon3055.draconicevolution.api.ICrystalLink;
import com.brandon3055.brandonscore.lib.ITilePlaceListener;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public abstract class TileCrystalBase extends TileBCBase implements ITilePlaceListener, ICrystalLink, ITickable, IActivatableTile, IEnergyHandler, IENetEffectTile
{
    private static Map<EnergyCrystal.CrystalType, int[]> MAX_LINKS;
    protected int tick;
    private int crystalTier;
    protected LinkedList<Vec3B> linkedCrystals;
    public LinkedList<int[]> transferRatesArrays;
    public LinkedList<Byte> flowRates;
    private LinkedList<BlockPos> linkedPosCache;
    protected EnergyStorage energyStorage;
    protected ENetFXHandler fxHandler;
    boolean hashCached;
    int hashID;
    public Map<Integer, Integer> containerEnergyFlow;
    
    public TileCrystalBase() {
        this.tick = 0;
        this.crystalTier = -1;
        this.linkedCrystals = new LinkedList<Vec3B>();
        this.transferRatesArrays = new LinkedList<int[]>();
        this.flowRates = new LinkedList<Byte>();
        this.linkedPosCache = null;
        this.energyStorage = new EnergyStorage(0);
        this.hashCached = false;
        this.hashID = 0;
        this.containerEnergyFlow = new HashMap<Integer, Integer>();
        this.setShouldRefreshOnBlockChange();
        this.fxHandler = DraconicEvolution.proxy.createENetFXHandler(this);
    }
    
    public void func_73660_a() {
        super.update();
        if (this.linkedCrystals.size() != this.transferRatesArrays.size() && !this.field_145850_b.field_72995_K) {
            this.rebuildTransferList();
        }
        this.balanceLinkedDevices();
        this.fxHandler.update();
        if (!this.field_145850_b.field_72995_K && DEEventHandler.serverTicks % 10 == 0) {
            this.flowRates.clear();
            for (int i = 0; i < this.linkedCrystals.size(); ++i) {
                this.flowRates.add(this.calculateFlow(i));
            }
            this.fxHandler.detectAndSendChanges();
        }
        ++this.tick;
    }
    
    public void balanceLinkedDevices() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        for (final BlockPos linkedPos : this.getLinks()) {
            final TileEntity linkedTile = this.field_145850_b.func_175625_s(linkedPos);
            if (!(linkedTile instanceof ICrystalLink)) {
                if (this.field_145850_b.func_175667_e(linkedPos)) {
                    this.breakLink(linkedPos);
                    return;
                }
                continue;
            }
            else {
                final ICrystalLink linkedCrystal = (ICrystalLink)linkedTile;
                final double thisCap = this.getEnergyStored() / (double)this.getMaxEnergyStored();
                final double thatCap = linkedCrystal.getEnergyStored() / (double)linkedCrystal.getMaxEnergyStored();
                final double diff = thisCap - thatCap;
                if (linkedCrystal.balanceMode() == 0 && thatCap < 1.0) {
                    this.transferRatesArrays.get(this.linkedPosCache.indexOf(linkedPos))[this.tick % 20] = this.balanceTransfer(linkedCrystal, 1.0 - thatCap);
                }
                else if (diff <= 0.0 || linkedCrystal.balanceMode() == 2) {
                    this.transferRatesArrays.get(this.linkedPosCache.indexOf(linkedPos))[this.tick % 20] = 0;
                }
                else {
                    this.transferRatesArrays.get(this.linkedPosCache.indexOf(linkedPos))[this.tick % 20] = this.balanceTransfer(linkedCrystal, diff);
                }
            }
        }
    }
    
    protected int balanceTransfer(final ICrystalLink sendTo, final double capDiff) {
        final int stored = this.getEnergyStored();
        if (stored <= 0) {
            return 0;
        }
        final double transferCap = Math.min(this.getMaxEnergyStored(), sendTo.getMaxEnergyStored());
        final int energyToEqual = (int)(capDiff * sendTo.getMaxEnergyStored() / 2.1);
        final double maxFlow = Math.min(energyToEqual, Math.min(transferCap, sendTo.getMaxEnergyStored() - sendTo.getEnergyStored()));
        final double flowRate = Math.min(1.0, capDiff * 10.0);
        int transfer = (int)(flowRate * maxFlow);
        final double minFlow = 0.002 * transferCap;
        if (transfer < minFlow) {
            transfer = (int)Math.min(minFlow, energyToEqual);
        }
        sendTo.modifyEnergyStored(transfer = this.energyStorage.extractEnergy(transfer, false));
        return transfer;
    }
    
    public void rebuildTransferList() {
        this.transferRatesArrays.clear();
        this.flowRates.clear();
        for (int i = 0; i < this.linkedCrystals.size(); ++i) {
            this.transferRatesArrays.add(new int[20]);
            this.flowRates.add((Byte)0);
        }
    }
    
    @Nonnull
    public List<BlockPos> getLinks() {
        if (this.linkedPosCache == null || this.linkedPosCache.size() != this.linkedCrystals.size()) {
            this.linkedPosCache = new LinkedList<BlockPos>();
            for (final Vec3B offset : this.linkedCrystals) {
                this.linkedPosCache.add(this.fromOffset(offset));
            }
            this.fxHandler.reloadConnections();
            this.updateBlock();
        }
        return this.linkedPosCache;
    }
    
    public boolean binderUsed(final EntityPlayer player, final BlockPos linkTarget, final EnumFacing sideClicked) {
        final TileEntity te = this.field_145850_b.func_175625_s(linkTarget);
        if (!(te instanceof ICrystalLink)) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.deviceInvalid.info", TextFormatting.RED, new Object[] { -442611624 });
            return false;
        }
        final ICrystalLink target = (ICrystalLink)te;
        if (this.getLinks().contains(te.func_174877_v())) {
            this.breakLink(te.func_174877_v());
            target.breakLink(this.field_174879_c);
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.linkBroken.info", TextFormatting.GREEN, new Object[] { -442611624 });
            return true;
        }
        if (this.getLinks().size() >= this.maxLinks()) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.linkLimitReachedThis.info", TextFormatting.RED, new Object[] { -442611624 });
            return false;
        }
        if (target.getLinks().size() >= target.maxLinks()) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.linkLimitReachedTarget.info", TextFormatting.RED, new Object[] { -442611624 });
            return false;
        }
        if (!Utils.inRangeSphere(this.field_174879_c, linkTarget, this.maxLinkRange())) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.thisRangeLimit.info", TextFormatting.RED, new Object[] { -442611624 });
            return false;
        }
        if (!Utils.inRangeSphere(this.field_174879_c, linkTarget, target.maxLinkRange())) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.targetRangeLimit.info", TextFormatting.RED, new Object[] { -442611624 });
            return false;
        }
        if (!target.createLink(this)) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.linkFailedUnknown.info", TextFormatting.RED, new Object[] { -442611624 });
            return false;
        }
        if (!this.createLink(target)) {
            target.breakLink(this.field_174879_c);
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.linkFailedUnknown.info", TextFormatting.RED, new Object[] { -442611624 });
            return false;
        }
        ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.devicesLinked.info", TextFormatting.GREEN, new Object[] { -442611624 });
        return true;
    }
    
    public boolean createLink(final ICrystalLink otherCrystal) {
        final Vec3B offset = this.getOffset(((TileEntity)otherCrystal).func_174877_v());
        this.linkedCrystals.add(offset);
        this.linkedPosCache = null;
        this.updateBlock();
        this.dirtyBlock();
        this.fxHandler.reloadConnections();
        return true;
    }
    
    public void breakLink(final BlockPos otherCrystal) {
        final Vec3B offset = this.getOffset(otherCrystal);
        if (this.linkedCrystals.contains(offset)) {
            this.linkedCrystals.remove(offset);
        }
        this.linkedPosCache = null;
        this.updateBlock();
        this.dirtyBlock();
        this.fxHandler.reloadConnections();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return false;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return this.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return this.getMaxEnergyStored();
    }
    
    public int maxLinks() {
        return TileCrystalBase.MAX_LINKS.get(this.getType())[this.getTier()];
    }
    
    public int maxLinkRange() {
        switch (this.getTier()) {
            case 0: {
                return 32;
            }
            case 1: {
                return 64;
            }
            case 2: {
                return 127;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int balanceMode() {
        return 1;
    }
    
    public int getEnergyStored() {
        return this.energyStorage.getEnergyStored();
    }
    
    public int getMaxEnergyStored() {
        return this.energyStorage.getMaxEnergyStored();
    }
    
    public void modifyEnergyStored(final int energy) {
        this.energyStorage.modifyEnergyStored(energy);
    }
    
    public int getTier() {
        if (this.crystalTier == -1) {
            this.crystalTier = (int)this.getState(this.getBlockTypeSafe((Block)DEFeatures.energyCrystal)).func_177229_b((IProperty)EnergyCrystal.TIER);
        }
        return this.crystalTier;
    }
    
    public abstract EnergyCrystal.CrystalType getType();
    
    private int getCapacityForTier(final int tier) {
        switch (tier) {
            case 0: {
                return 4000000;
            }
            case 1: {
                return 16000000;
            }
            case 2: {
                return 64000000;
            }
            default: {
                return 0;
            }
        }
    }
    
    public Vec3B getOffset(final BlockPos target) {
        return new Vec3B(this.field_174879_c.func_177973_b((Vec3i)target));
    }
    
    public BlockPos fromOffset(final Vec3B targetOffset) {
        return this.field_174879_c.func_177973_b((Vec3i)targetOffset.getPos());
    }
    
    public ENetFXHandler getFxHandler() {
        return this.fxHandler;
    }
    
    public byte calculateFlow(final int index) {
        long sum = 0L;
        for (final int transfer : this.transferRatesArrays.get(index)) {
            sum += transfer;
        }
        final double rf = (double)(sum / 20L);
        final double d = rf / (this.getMaxEnergyStored() * 0.001 + rf);
        return (byte)(d * 255.0);
    }
    
    public void getLinkData(final List<LinkData> data) {
        for (final BlockPos target : this.getLinks()) {
            final TileEntity tile = this.field_145850_b.func_175625_s(target);
            if (tile == null) {
                continue;
            }
            final LinkData ld = new LinkData();
            ld.displayName = tile.getClass().getSimpleName();
            long sum = 0L;
            for (final int transfer : this.transferRatesArrays.get(this.linkedPosCache.indexOf(target))) {
                sum += transfer;
            }
            ld.transferPerTick = (int)(sum / 20L);
            ld.linkTarget = target;
            ld.data = "Data...";
            data.add(ld);
        }
    }
    
    public boolean onBlockActivated(final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!this.field_145850_b.field_72995_K) {
            player.openGui((Object)DraconicEvolution.instance, 18, this.field_145850_b, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
        }
        return true;
    }
    
    public String getUnlocalizedName() {
        return "tile.draconicevolution:energy_crystal." + this.getType().func_176610_l() + "." + ((this.getTier() == 0) ? "basic" : ((this.getTier() == 1) ? "wyvern" : "draconic")) + ".name";
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return pass == 0 || !DEShaders.useShaders();
    }
    
    @SideOnly(Side.CLIENT)
    public abstract CrystalGLFXBase createStaticFX();
    
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1));
    }
    
    @SideOnly(Side.CLIENT)
    public void addDisplayData(final List<String> displayList) {
        final double charge = Utils.round(this.getEnergyStored() / (double)this.getMaxEnergyStored() * 100.0, 100.0);
        displayList.add(TextFormatting.BLUE + I18n.func_135052_a("eNet.de.hudCharge.info", new Object[0]) + ": " + Utils.formatNumber((long)this.getEnergyStored()) + " / " + Utils.formatNumber((long)this.getMaxEnergyStored()) + " RF [" + charge + "%]");
        displayList.add(TextFormatting.GREEN + I18n.func_135052_a("eNet.de.hudLinks.info", new Object[0]) + ": " + this.getLinks().size() + " / " + this.maxLinks() + "");
    }
    
    public ENetFXHandler createServerFXHandler() {
        return new ENetFXHandlerServer(this);
    }
    
    @SideOnly(Side.CLIENT)
    public ENetFXHandler createClientFXHandler() {
        return new ENetFXHandlerClient(this);
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        for (final Vec3B vec : this.linkedCrystals) {
            list.func_74742_a((NBTBase)new NBTTagByteArray(new byte[] { vec.x, vec.y, vec.z }));
        }
        compound.func_74782_a("LinkedCrystals", (NBTBase)list);
        this.fxHandler.writeToNBT(compound);
        final byte[] array = new byte[this.flowRates.size()];
        for (int i = 0; i < array.length; ++i) {
            array[i] = this.flowRates.get(i);
        }
        compound.func_74773_a("FlowRates", array);
        compound.func_74774_a("Tier", (byte)this.getTier());
        this.energyStorage.writeToNBT(compound);
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        final NBTTagList list = compound.func_150295_c("LinkedCrystals", 7);
        this.linkedCrystals.clear();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final byte[] data = ((NBTTagByteArray)list.func_179238_g(i)).func_150292_c();
            this.linkedCrystals.add(new Vec3B(data[0], data[1], data[2]));
        }
        if (this.linkedPosCache != null) {
            this.linkedPosCache.clear();
        }
        this.fxHandler.readFromNBT(compound);
        if (compound.func_74764_b("FlowRates")) {
            final byte[] array = compound.func_74770_j("FlowRates");
            this.flowRates.clear();
            for (final byte b : array) {
                this.flowRates.add(b);
            }
        }
        final int cap = this.getCapacityForTier(compound.func_74771_c("Tier"));
        this.energyStorage.setCapacity(cap).setMaxTransfer(cap);
        this.energyStorage.readFromNBT(compound);
    }
    
    public void writeToItemStack(final NBTTagCompound tileCompound, final boolean willHarvest) {
        super.writeToItemStack(tileCompound, willHarvest);
        if (this.energyStorage.getEnergyStored() > 0) {
            tileCompound.func_74774_a("Tier", (byte)this.getTier());
            this.energyStorage.writeToNBT(tileCompound);
        }
    }
    
    @Nullable
    public void readFromItemStack(final NBTTagCompound tileCompound) {
        super.readFromItemStack(tileCompound);
        if (tileCompound.func_74764_b("Tier")) {
            final int cap = this.getCapacityForTier(tileCompound.func_74771_c("Tier"));
            this.energyStorage.setCapacity(cap).setMaxTransfer(cap);
            this.energyStorage.readFromNBT(tileCompound);
        }
    }
    
    public void onTilePlaced(final World world, final BlockPos pos, final EnumFacing placedAgainst, final float hitX, final float hitY, final float hitZ, final EntityPlayer placer, final ItemStack stack) {
        final int cap = this.getCapacityForTier(this.getTier());
        this.energyStorage.setCapacity(cap).setMaxTransfer(cap);
    }
    
    public int getIDHash() {
        if (!this.hashCached) {
            this.hashID = this.field_174879_c.hashCode();
            this.hashCached = true;
        }
        return this.hashID;
    }
    
    public void onLoad() {
        super.onLoad();
        if (!CrystalUpdateBatcher.ID_CRYSTAL_MAP.containsKey(this.getIDHash())) {
            CrystalUpdateBatcher.ID_CRYSTAL_MAP.put(this.getIDHash(), this.field_174879_c);
        }
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (CrystalUpdateBatcher.ID_CRYSTAL_MAP.containsKey(this.getIDHash())) {
            CrystalUpdateBatcher.ID_CRYSTAL_MAP.remove(this.getIDHash());
        }
        this.fxHandler.tileUnload();
    }
    
    public void receiveBatchedUpdate(final CrystalUpdateBatcher.BatchedCrystalUpdate update) {
        this.fxHandler.updateReceived(update);
    }
    
    public void detectAndSendContainerChanges(final List<IContainerListener> listeners) {
        if (this.linkedCrystals.size() != this.transferRatesArrays.size() && !this.field_145850_b.field_72995_K) {
            this.rebuildTransferList();
        }
        final List<BlockPos> positions = this.getLinks();
        final NBTTagList list = new NBTTagList();
        for (final BlockPos lPos : positions) {
            final int index = positions.indexOf(lPos);
            if (!this.containerEnergyFlow.containsKey(index) || this.containerEnergyFlow.get(index) != this.getLinkFlow(index)) {
                this.containerEnergyFlow.put(index, this.getLinkFlow(index));
                final NBTTagCompound data = new NBTTagCompound();
                data.func_74774_a("I", (byte)index);
                data.func_74768_a("E", this.getLinkFlow(index));
                list.func_74742_a((NBTBase)data);
            }
        }
        if (!list.func_82582_d()) {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74782_a("L", (NBTBase)list);
            this.sendUpdateToListeners(listeners, this.sendPacketToClient(output -> output.writeNBTTagCompound(compound), 0));
        }
        else if (this.containerEnergyFlow.size() > this.linkedCrystals.size()) {
            this.containerEnergyFlow.clear();
            this.sendUpdateToListeners(listeners, this.sendPacketToClient(output -> {}, 1));
        }
    }
    
    public void sendUpdateToListeners(final List<IContainerListener> listeners, final PacketCustom packet) {
        for (final IContainerListener listener : listeners) {
            if (listener instanceof EntityPlayerMP) {
                packet.sendToPlayer((EntityPlayer)listener);
            }
        }
    }
    
    public void receivePacketFromServer(final MCDataInput data, final int id) {
        if (id == 0) {
            final NBTTagCompound compound = data.readNBTTagCompound();
            final NBTTagList list = compound.func_150295_c("L", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound tagData = list.func_150305_b(i);
                this.containerEnergyFlow.put((int)tagData.func_74771_c("I"), tagData.func_74762_e("E"));
            }
        }
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        if (id == 10) {
            final int intValue = data.readInt();
            if (this.getLinks().size() > intValue && intValue >= 0) {
                final BlockPos target = this.getLinks().get(intValue);
                this.breakLink(target);
                final TileEntity targetTile = this.field_145850_b.func_175625_s(target);
                if (targetTile instanceof ICrystalLink) {
                    ((ICrystalLink)targetTile).breakLink(this.field_174879_c);
                }
            }
        }
        else if (id == 20) {
            final List<BlockPos> links = new ArrayList<BlockPos>(this.getLinks());
            for (final BlockPos target2 : links) {
                this.breakLink(target2);
                final TileEntity targetTile2 = this.field_145850_b.func_175625_s(target2);
                if (targetTile2 instanceof ICrystalLink) {
                    ((ICrystalLink)targetTile2).breakLink(this.field_174879_c);
                }
            }
        }
    }
    
    public int getLinkFlow(final int linkIndex) {
        if (this.transferRatesArrays.size() > linkIndex) {
            long sum = 0L;
            for (final int i : this.transferRatesArrays.get(linkIndex)) {
                sum += i;
            }
            return (int)(sum / 20L);
        }
        return 0;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return (capability == CapabilityEnergy.ENERGY && (facing == null || this.canConnectEnergy(facing))) || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY && (facing == null || this.canConnectEnergy(facing))) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new EnergyHandlerWrapper((TileEntity)this, facing));
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public LinkedList<Byte> getFlowRates() {
        return this.flowRates;
    }
    
    static {
        (TileCrystalBase.MAX_LINKS = new HashMap<EnergyCrystal.CrystalType, int[]>()).put(EnergyCrystal.CrystalType.RELAY, new int[] { 8, 16, 32 });
        TileCrystalBase.MAX_LINKS.put(EnergyCrystal.CrystalType.CRYSTAL_IO, new int[] { 2, 3, 4 });
        TileCrystalBase.MAX_LINKS.put(EnergyCrystal.CrystalType.WIRELESS, new int[] { 4, 8, 16 });
    }
    
    public static class LinkData
    {
        public String displayName;
        public int transferPerTick;
        public BlockPos linkTarget;
        public String data;
        
        public LinkData() {
        }
        
        public LinkData(final String displayName, final int transferPerTick, final BlockPos linkTarget, final String data) {
            this.displayName = displayName;
            this.transferPerTick = transferPerTick;
            this.linkTarget = linkTarget;
            this.data = data;
        }
        
        public void toBytes(final ByteBuf buf) {
            ByteBufUtils.writeUTF8String(buf, this.displayName);
            buf.writeInt(this.transferPerTick);
            buf.writeLong(this.linkTarget.func_177986_g());
            ByteBufUtils.writeUTF8String(buf, this.data);
        }
        
        public static LinkData fromBytes(final ByteBuf buf) {
            final LinkData data = new LinkData();
            data.displayName = ByteBufUtils.readUTF8String(buf);
            data.transferPerTick = buf.readInt();
            data.linkTarget = BlockPos.func_177969_a(buf.readLong());
            data.data = ByteBufUtils.readUTF8String(buf);
            return data;
        }
        
        @Override
        public int hashCode() {
            return super.hashCode();
        }
    }
}
