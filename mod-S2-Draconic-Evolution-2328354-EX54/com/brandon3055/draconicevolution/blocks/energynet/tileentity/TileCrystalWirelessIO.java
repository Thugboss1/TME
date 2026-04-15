// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.tileentity;

import net.minecraft.world.World;
import codechicken.lib.data.MCDataOutput;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.resources.I18n;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandlerClientWireless;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandlerServerWireless;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.render.effect.CrystalFXRing;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import com.brandon3055.draconicevolution.blocks.energynet.EnergyCrystal;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.draconicevolution.api.ICrystalLink;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import com.brandon3055.draconicevolution.handlers.DEEventHandler;
import java.util.Collection;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import java.util.ArrayList;
import java.util.HashMap;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.LinkedList;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.Vec3B;
import java.util.Map;

public class TileCrystalWirelessIO extends TileCrystalBase
{
    protected Map<Vec3B, EnumFacing> receiverSideMap;
    protected LinkedList<Vec3B> linkedReceivers;
    protected LinkedList<BlockPos> receiverCache;
    protected Map<BlockPos, EnumFacing> receiverFaceCache;
    protected List<LinkedDevice> fastList;
    protected List<LinkedDevice> slowList;
    public LinkedList<int[]> receiverTransferRates;
    public LinkedList<Byte> receiverFlowRates;
    public final ManagedBool useUpdateOptimisation;
    public final ManagedBool inputMode;
    public Map<Integer, Integer> containerReceiverFlow;
    
    public TileCrystalWirelessIO() {
        this.receiverSideMap = new HashMap<Vec3B, EnumFacing>();
        this.linkedReceivers = new LinkedList<Vec3B>();
        this.receiverCache = null;
        this.receiverFaceCache = null;
        this.fastList = new ArrayList<LinkedDevice>();
        this.slowList = new ArrayList<LinkedDevice>();
        this.receiverTransferRates = new LinkedList<int[]>();
        this.receiverFlowRates = new LinkedList<Byte>();
        this.useUpdateOptimisation = (ManagedBool)this.dataManager.register("transportState", (IManagedData)new ManagedBool(true)).syncViaContainer().saveToTile().saveToItem().finish();
        this.inputMode = (ManagedBool)this.dataManager.register("inputMode", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().saveToItem().finish();
        this.containerReceiverFlow = new HashMap<Integer, Integer>();
    }
    
    @Override
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            this.updateEnergyFlow();
        }
        super.func_73660_a();
    }
    
    private void updateEnergyFlow() {
        if (this.receiverTransferRates.size() != this.linkedReceivers.size()) {
            this.rebuildReceiverTransferList();
        }
        this.getReceiversFaces();
        final List<LinkedDevice> moveToSlow = new ArrayList<LinkedDevice>();
        for (final LinkedDevice receiver : this.fastList) {
            if (!this.updateDevice(receiver)) {
                this.removeReceiver(receiver.pos);
                return;
            }
            if (receiver.timeOut <= 40) {
                continue;
            }
            moveToSlow.add(receiver);
        }
        if (this.tick % 80 == 0) {
            final List<LinkedDevice> moveToFast = new ArrayList<LinkedDevice>();
            for (final LinkedDevice receiver2 : this.slowList) {
                if (!this.updateDevice(receiver2)) {
                    this.removeReceiver(receiver2.pos);
                    return;
                }
                if (receiver2.timeOut != 0) {
                    continue;
                }
                moveToFast.add(receiver2);
            }
            if (!moveToFast.isEmpty()) {
                this.fastList.addAll(moveToFast);
                this.slowList.removeAll(moveToFast);
            }
        }
        if (!moveToSlow.isEmpty()) {
            this.slowList.addAll(moveToSlow);
            this.fastList.removeAll(moveToSlow);
        }
        if (!this.field_145850_b.field_72995_K && DEEventHandler.serverTicks % 10 == 0) {
            this.receiverFlowRates.clear();
            for (int i = 0; i < this.linkedReceivers.size(); ++i) {
                this.receiverFlowRates.add(this.flowConversion(this.receiverTransfer(i)));
            }
        }
    }
    
    @Override
    public boolean onBlockActivated(final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            this.inputMode.value = !this.inputMode.value;
            return true;
        }
        return super.onBlockActivated(state, player, hand, side, hitX, hitY, hitZ);
    }
    
    protected boolean updateDevice(final LinkedDevice receiver) {
        if (!receiver.isLinkValid(this.field_145850_b)) {
            return receiver.invalidTime++ < 100;
        }
        receiver.invalidTime = 0;
        final TileEntity tile = receiver.getCachedTile();
        if (tile == null) {
            if (receiver.timeOut < 40) {
                receiver.timeOut = 40;
            }
            else {
                ++receiver.timeOut;
            }
            return true;
        }
        int transfered;
        if (this.inputMode.value) {
            transfered = EnergyHelper.extractEnergy(tile, this.energyStorage.receiveEnergy(this.getMaxWirelessTransfer(), true), receiver.side, false);
            this.energyStorage.receiveEnergy(transfered, false);
        }
        else {
            transfered = EnergyHelper.insertEnergy(tile, this.energyStorage.extractEnergy(this.getMaxWirelessTransfer(), true), receiver.side, false);
            this.energyStorage.extractEnergy(transfered, false);
        }
        if (transfered > 0) {
            receiver.timeOut = 0;
        }
        else {
            ++receiver.timeOut;
        }
        this.receiverTransferRates.get(receiver.index)[this.tick % 20] = transfered;
        return true;
    }
    
    public void rebuildReceiverTransferList() {
        this.receiverTransferRates.clear();
        this.receiverFlowRates.clear();
        for (int i = 0; i < this.linkedReceivers.size(); ++i) {
            this.receiverTransferRates.add(new int[20]);
            this.receiverFlowRates.add((Byte)0);
        }
    }
    
    public int getMaxWirelessTransfer() {
        return (this.getTier() == 0) ? 32000 : ((this.getTier() == 1) ? 128000 : 512000);
    }
    
    public int receiverTransfer(final int index) {
        long sum = 0L;
        for (final int transfer : this.receiverTransferRates.get(index)) {
            sum += transfer;
        }
        return (int)(sum / 20L);
    }
    
    public byte flowConversion(final int transferRate) {
        final double d = transferRate / (this.getMaxWirelessTransfer() * 0.01 + transferRate);
        return (byte)(d * 255.0);
    }
    
    @Override
    public boolean binderUsed(final EntityPlayer player, final BlockPos linkTarget, final EnumFacing sideClicked) {
        final TileEntity tile = this.field_145850_b.func_175625_s(linkTarget);
        if (tile == null || tile instanceof ICrystalLink) {
            return super.binderUsed(player, linkTarget, sideClicked);
        }
        final Vec3B offset = this.getOffset(linkTarget);
        if (this.linkedReceivers.contains(offset)) {
            this.removeReceiver(linkTarget);
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.linkBroken.info", TextFormatting.GREEN, new Object[0]);
            return true;
        }
        if (this.inputMode.value) {
            if (!EnergyHelper.canExtractEnergy(tile, sideClicked)) {
                if (EnergyHelper.isEnergyTile(tile)) {
                    ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.sideCanNotExtract.info", TextFormatting.RED, new Object[0]);
                    return false;
                }
                return super.binderUsed(player, linkTarget, sideClicked);
            }
        }
        else if (!EnergyHelper.canReceiveEnergy(tile, sideClicked)) {
            if (EnergyHelper.isEnergyTile(tile)) {
                ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.sideCanNotReceive.info", TextFormatting.RED, new Object[0]);
                return false;
            }
            return super.binderUsed(player, linkTarget, sideClicked);
        }
        if (this.linkedReceivers.size() >= this.getMaxReceivers()) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.maxReceivers.info", TextFormatting.RED, new Object[0]);
            return false;
        }
        this.addReceiver(linkTarget, sideClicked);
        ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.devicesLinked.info", TextFormatting.GREEN, new Object[0]);
        return true;
    }
    
    public List<BlockPos> getReceivers() {
        if (this.receiverCache == null || this.receiverCache.size() != this.linkedReceivers.size()) {
            this.reCachePositions();
        }
        return this.receiverCache;
    }
    
    public Map<BlockPos, EnumFacing> getReceiversFaces() {
        if (this.receiverCache == null || this.receiverCache.size() != this.linkedReceivers.size() || this.receiverFaceCache == null || this.receiverFaceCache.size() != this.linkedReceivers.size()) {
            this.reCachePositions();
        }
        return this.receiverFaceCache;
    }
    
    public int getMaxReceivers() {
        return (this.getTier() == 0) ? 16 : ((this.getTier() == 1) ? 32 : 64);
    }
    
    private void reCachePositions() {
        this.receiverCache = new LinkedList<BlockPos>();
        this.receiverFaceCache = new HashMap<BlockPos, EnumFacing>();
        this.fastList.clear();
        this.slowList.clear();
        for (final Vec3B offset : this.linkedReceivers) {
            this.receiverCache.add(this.fromOffset(offset));
            this.receiverFaceCache.put(this.fromOffset(offset), this.receiverSideMap.get(offset));
            this.fastList.add(new LinkedDevice(this.linkedReceivers.indexOf(offset), this.fromOffset(offset), this.receiverSideMap.get(offset)));
        }
        this.updateBlock();
    }
    
    @Override
    public EnergyCrystal.CrystalType getType() {
        return EnergyCrystal.CrystalType.WIRELESS;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public CrystalGLFXBase createStaticFX() {
        return new CrystalFXRing(this.field_145850_b, this);
    }
    
    public Vec3D getBeamLinkPos(final BlockPos linkTo) {
        final Vec3D thisVec = Vec3D.getCenter(this.field_174879_c);
        final Vec3D targVec = Vec3D.getCenter(linkTo);
        final double dist = thisVec.distXZ(targVec);
        final double offM = 0.4;
        if (dist != 0.0) {
            final double xDist = thisVec.x - targVec.x;
            final double zDist = thisVec.z - targVec.z;
            final double xOff = xDist / dist;
            final double zOff = zDist / dist;
            return thisVec.subtract(xOff * offM, 0.0, zOff * offM);
        }
        if (this.field_174879_c.func_177956_o() > linkTo.func_177956_o()) {
            return thisVec.subtract(0.0, 0.4, 0.0);
        }
        return thisVec.subtract(0.0, -0.4, 0.0);
    }
    
    public boolean renderBeamTermination() {
        return true;
    }
    
    @Override
    public ENetFXHandler createServerFXHandler() {
        return new ENetFXHandlerServerWireless(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ENetFXHandler createClientFXHandler() {
        return new ENetFXHandlerClientWireless(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addDisplayData(final List<String> displayList) {
        super.addDisplayData(displayList);
        displayList.add(TextFormatting.GREEN + I18n.func_135052_a("eNet.de.hudWirelessLinks.info", new Object[0]) + ": " + this.getReceivers().size() + " / " + this.getMaxReceivers());
        final TextFormatting colour = this.inputMode.value ? TextFormatting.DARK_AQUA : TextFormatting.GOLD;
        displayList.add(I18n.func_135052_a("eNet.de.IOOutput_" + !this.inputMode.value + ".info", new Object[] { colour }));
    }
    
    public void addReceiver(final BlockPos pos, final EnumFacing side) {
        final Vec3B offset = this.getOffset(pos);
        this.linkedReceivers.add(offset);
        this.receiverSideMap.put(offset, side);
        this.reCachePositions();
        this.updateBlock();
    }
    
    public void removeReceiver(final BlockPos pos) {
        final Vec3B offset = this.getOffset(pos);
        this.linkedReceivers.remove(offset);
        this.receiverSideMap.remove(offset);
        this.reCachePositions();
        this.updateBlock();
    }
    
    @Override
    public void writeExtraNBT(final NBTTagCompound compound) {
        super.writeExtraNBT(compound);
        final NBTTagList list = new NBTTagList();
        for (final Vec3B vec : this.linkedReceivers) {
            final NBTTagCompound receiver = new NBTTagCompound();
            receiver.func_74773_a("Offset", new byte[] { vec.x, vec.y, vec.z });
            receiver.func_74774_a("Side", (byte)this.receiverSideMap.get(vec).func_176745_a());
            list.func_74742_a((NBTBase)receiver);
        }
        compound.func_74782_a("LinkedReceivers", (NBTBase)list);
    }
    
    @Override
    public void readExtraNBT(final NBTTagCompound compound) {
        super.readExtraNBT(compound);
        final NBTTagList list = compound.func_150295_c("LinkedReceivers", 10);
        this.linkedReceivers.clear();
        this.receiverSideMap.clear();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound receiver = list.func_150305_b(i);
            final byte[] offset = receiver.func_74770_j("Offset");
            final Vec3B vec = new Vec3B(offset[0], offset[1], offset[2]);
            this.linkedReceivers.add(vec);
            this.receiverSideMap.put(vec, EnumFacing.func_82600_a((int)receiver.func_74771_c("Side")));
        }
        this.receiverCache = null;
    }
    
    @Override
    public void detectAndSendContainerChanges(final List<IContainerListener> listeners) {
        super.detectAndSendContainerChanges(listeners);
        if (this.linkedReceivers.size() != this.receiverTransferRates.size() && !this.field_145850_b.field_72995_K) {
            this.rebuildReceiverTransferList();
        }
        final List<BlockPos> positions = this.getReceivers();
        final NBTTagList list = new NBTTagList();
        for (final BlockPos lPos : positions) {
            final int index = positions.indexOf(lPos);
            if (!this.containerReceiverFlow.containsKey(index) || this.containerReceiverFlow.get(index) != this.receiverTransfer(index)) {
                this.containerReceiverFlow.put(index, this.receiverTransfer(index));
                final NBTTagCompound data = new NBTTagCompound();
                data.func_74774_a("I", (byte)index);
                data.func_74768_a("E", this.receiverTransfer(index));
                list.func_74742_a((NBTBase)data);
            }
        }
        final NBTTagCompound compound = new NBTTagCompound();
        if (!list.func_82582_d()) {
            compound.func_74782_a("L", (NBTBase)list);
            this.sendUpdateToListeners(listeners, this.sendPacketToClient(output -> output.writeNBTTagCompound(compound), 1));
        }
        else if (this.containerReceiverFlow.size() > this.linkedReceivers.size()) {
            this.containerReceiverFlow.clear();
            this.sendUpdateToListeners(listeners, this.sendPacketToClient(output -> output.writeNBTTagCompound(compound), 1));
        }
    }
    
    @Override
    public void receivePacketFromServer(final MCDataInput data, final int id) {
        super.receivePacketFromServer(data, id);
        if (id == 1) {
            final NBTTagCompound compound = data.readNBTTagCompound();
            final NBTTagList list = compound.func_150295_c("L", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound tagData = list.func_150305_b(i);
                this.containerReceiverFlow.put((int)tagData.func_74771_c("I"), tagData.func_74762_e("E"));
            }
        }
    }
    
    @Override
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        super.receivePacketFromClient(data, client, id);
        if (id == 11) {
            final int intValue = data.readInt();
            if (this.getReceivers().size() > intValue && intValue >= 0) {
                final BlockPos target = this.getReceivers().get(intValue);
                this.removeReceiver(target);
            }
        }
        else if (id == 21) {
            final List<BlockPos> links = new ArrayList<BlockPos>(this.getReceivers());
            for (final BlockPos target2 : links) {
                this.removeReceiver(target2);
            }
        }
    }
    
    private class LinkedDevice
    {
        public final int index;
        public final BlockPos pos;
        private EnumFacing side;
        public int timeOut;
        private TileEntity tileCache;
        private int invalidTime;
        
        public LinkedDevice(final int index, final BlockPos pos, final EnumFacing side) {
            this.timeOut = 0;
            this.tileCache = null;
            this.invalidTime = 0;
            this.index = index;
            this.pos = pos;
            this.side = side;
        }
        
        public boolean isLinkValid(final World world) {
            this.tileCache = world.func_175625_s(this.pos);
            return (this.tileCache != null && EnergyHelper.isEnergyTile(this.tileCache, this.side)) || !world.func_175726_f(this.pos).func_177410_o();
        }
        
        public TileEntity getCachedTile() {
            return this.tileCache;
        }
    }
}
