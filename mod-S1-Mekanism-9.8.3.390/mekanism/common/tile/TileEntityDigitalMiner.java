// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import java.util.stream.IntStream;
import net.minecraft.block.state.BlockFaceShape;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import mekanism.api.Range4D;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import mekanism.common.content.miner.MOreDictFilter;
import mekanism.common.content.miner.MItemStackFilter;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.item.Item;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.content.transporter.InvStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockBush;
import mekanism.common.util.StackUtils;
import net.minecraft.tileentity.TileEntityShulkerBox;
import java.util.Objects;
import net.minecraft.world.WorldServer;
import mekanism.common.config.MekanismConfig;
import mekanism.common.content.transporter.TransitRequest;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import mekanism.api.Coord4D;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import mekanism.api.EnumColor;
import mekanism.common.util.TransporterUtils;
import mekanism.common.util.InventoryUtils;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.base.ILogisticalTransporter;
import net.minecraft.block.Block;
import mekanism.common.util.MinerUtils;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.inventory.container.ContainerFilter;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collection;
import java.util.HashSet;
import mekanism.common.Upgrade;
import net.minecraft.util.NonNullList;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import java.util.HashMap;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentChunkLoader;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentUpgrade;
import net.minecraft.util.math.ChunkPos;
import java.util.Set;
import net.minecraft.item.ItemStack;
import mekanism.common.content.miner.ThreadMinerSearch;
import mekanism.common.HashList;
import mekanism.common.content.miner.MinerFilter;
import java.util.BitSet;
import mekanism.api.Chunk3D;
import java.util.Map;
import mekanism.common.base.IAdvancedBoundingBlock;
import mekanism.common.chunkloading.IChunkLoader;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.IActiveState;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public class TileEntityDigitalMiner extends TileEntityElectricBlock implements IUpgradeTile, IRedstoneControl, IActiveState, ISustainedData, IChunkLoader, IAdvancedBoundingBlock
{
    private static final int[] INV_SLOTS;
    public Map<Chunk3D, BitSet> oresToMine;
    public Map<Integer, MinerFilter> replaceMap;
    public HashList<MinerFilter> filters;
    public ThreadMinerSearch searcher;
    public final double BASE_ENERGY_USAGE;
    public double energyUsage;
    private int radius;
    public boolean inverse;
    public int minY;
    public int maxY;
    public boolean doEject;
    public boolean doPull;
    public ItemStack missingStack;
    public int BASE_DELAY;
    public int delay;
    public int delayLength;
    public int clientToMine;
    public boolean isActive;
    public boolean clientActive;
    public boolean silkTouch;
    public boolean running;
    public double prevEnergy;
    public int delayTicks;
    public boolean initCalc;
    public int numPowering;
    public boolean clientRendering;
    private Set<ChunkPos> chunkSet;
    public RedstoneControl controlType;
    public TileComponentUpgrade upgradeComponent;
    public TileComponentSecurity securityComponent;
    public TileComponentChunkLoader chunkLoaderComponent;
    public String[] methods;
    
    public TileEntityDigitalMiner() {
        super("DigitalMiner", BlockStateMachine.MachineType.DIGITAL_MINER.getStorage());
        this.oresToMine = new HashMap<Chunk3D, BitSet>();
        this.replaceMap = new HashMap<Integer, MinerFilter>();
        this.filters = new HashList<MinerFilter>();
        this.searcher = new ThreadMinerSearch(this);
        this.BASE_ENERGY_USAGE = BlockStateMachine.MachineType.DIGITAL_MINER.getUsage();
        this.energyUsage = this.BASE_ENERGY_USAGE;
        this.minY = 0;
        this.maxY = 60;
        this.doEject = false;
        this.doPull = false;
        this.missingStack = ItemStack.field_190927_a;
        this.BASE_DELAY = 80;
        this.delayLength = this.BASE_DELAY;
        this.initCalc = false;
        this.clientRendering = false;
        this.controlType = RedstoneControl.DISABLED;
        this.upgradeComponent = new TileComponentUpgrade(this, TileEntityDigitalMiner.INV_SLOTS.length);
        this.securityComponent = new TileComponentSecurity(this);
        this.chunkLoaderComponent = new TileComponentChunkLoader(this);
        this.methods = new String[] { "setRadius", "setMin", "setMax", "addFilter", "removeFilter", "addOreFilter", "removeOreFilter", "reset", "start", "stop", "getToMine" };
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(TileEntityDigitalMiner.INV_SLOTS.length + 1, (Object)ItemStack.field_190927_a);
        this.radius = 10;
        this.upgradeComponent.setSupported(Upgrade.ANCHOR);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.getActive()) {
            for (final EntityPlayer player : new HashSet(this.playersUsing)) {
                if (player.field_71070_bA instanceof ContainerNull || player.field_71070_bA instanceof ContainerFilter) {
                    player.func_71053_j();
                }
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            if (!this.initCalc) {
                if (this.searcher.state == ThreadMinerSearch.State.FINISHED) {
                    final boolean prevRunning = this.running;
                    this.reset();
                    this.start();
                    this.running = prevRunning;
                }
                this.initCalc = true;
            }
            ChargeUtils.discharge(27, this);
            if (MekanismUtils.canFunction(this) && this.running && this.getEnergy() >= this.getPerTick() && this.searcher.state == ThreadMinerSearch.State.FINISHED && this.oresToMine.size() > 0) {
                this.setActive(true);
                if (this.delay > 0) {
                    --this.delay;
                }
                this.setEnergy(this.getEnergy() - this.getPerTick());
                if (this.delay == 0) {
                    boolean did = false;
                    final Iterator<Chunk3D> it = this.oresToMine.keySet().iterator();
                    while (it.hasNext()) {
                        final Chunk3D chunk = it.next();
                        final BitSet set = this.oresToMine.get(chunk);
                        int next = 0;
                        while (!did) {
                            final int index = set.nextSetBit(next);
                            final Coord4D coord = this.getCoordFromIndex(index);
                            if (index == -1) {
                                it.remove();
                                break;
                            }
                            if (!coord.exists(this.field_145850_b)) {
                                set.clear(index);
                                if (set.cardinality() == 0) {
                                    it.remove();
                                    break;
                                }
                                next = index + 1;
                            }
                            else {
                                final IBlockState state = coord.getBlockState((IBlockAccess)this.field_145850_b);
                                final Block block = state.func_177230_c();
                                final int meta = block.func_176201_c(state);
                                if (coord.isAirBlock((IBlockAccess)this.field_145850_b)) {
                                    set.clear(index);
                                    if (set.cardinality() == 0) {
                                        it.remove();
                                        break;
                                    }
                                    next = index + 1;
                                }
                                else {
                                    boolean hasFilter = false;
                                    final ItemStack is = new ItemStack(block, 1, meta);
                                    for (final MinerFilter filter : this.filters) {
                                        if (filter.canFilter(is)) {
                                            hasFilter = true;
                                            break;
                                        }
                                    }
                                    if (this.inverse == hasFilter || !this.canMine(coord)) {
                                        set.clear(index);
                                        if (set.cardinality() == 0) {
                                            it.remove();
                                            break;
                                        }
                                        next = index + 1;
                                    }
                                    else {
                                        final List<ItemStack> drops = MinerUtils.getDrops(this.field_145850_b, coord, this.silkTouch, this.field_174879_c);
                                        if (this.canInsert(drops) && this.setReplace(coord, index)) {
                                            did = true;
                                            this.add(drops);
                                            set.clear(index);
                                            if (set.cardinality() == 0) {
                                                it.remove();
                                            }
                                            this.field_145850_b.func_175718_b(2001, coord.getPos(), Block.func_176210_f(state));
                                            this.missingStack = ItemStack.field_190927_a;
                                            break;
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    this.delay = this.getDelay();
                }
            }
            else if (this.prevEnergy >= this.getEnergy()) {
                this.setActive(false);
            }
            final TransitRequest ejectMap = this.getEjectItemMap();
            if (this.doEject && this.delayTicks == 0 && !ejectMap.isEmpty()) {
                final TileEntity ejectInv = this.getEjectInv();
                final TileEntity ejectTile = this.getEjectTile();
                if (ejectInv != null && ejectTile != null) {
                    final ILogisticalTransporter capability = CapabilityUtils.getCapability((ICapabilityProvider)ejectInv, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, this.facing.func_176734_d());
                    TransitRequest.TransitResponse response;
                    if (capability == null) {
                        response = InventoryUtils.putStackInInventory(ejectInv, ejectMap, this.facing.func_176734_d(), false);
                    }
                    else {
                        response = TransporterUtils.insert(ejectTile, capability, ejectMap, null, true, 0);
                    }
                    if (!response.isEmpty()) {
                        response.getInvStack(ejectTile, this.facing.func_176734_d()).use();
                    }
                    this.delayTicks = 10;
                }
            }
            else if (this.delayTicks > 0) {
                --this.delayTicks;
            }
            if (this.playersUsing.size() > 0) {
                for (final EntityPlayer player2 : this.playersUsing) {
                    Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(this, this.getSmallPacket(new TileNetworkList())), (EntityPlayerMP)player2);
                }
            }
            this.prevEnergy = this.getEnergy();
        }
    }
    
    public double getPerTick() {
        double ret = this.energyUsage;
        if (this.silkTouch) {
            ret *= MekanismConfig.current().general.minerSilkMultiplier.val();
        }
        final int baseRad = Math.max(this.radius - 10, 0);
        ret *= 1.0f + baseRad / 22.0f;
        final int baseHeight = Math.max(this.maxY - this.minY - 60, 0);
        ret *= 1.0f + baseHeight / 195.0f;
        return ret;
    }
    
    public int getDelay() {
        return this.delayLength;
    }
    
    public int getRadius() {
        return this.radius;
    }
    
    public void setRadius(final int newRadius) {
        final boolean changed = this.radius != newRadius;
        this.radius = newRadius;
        if (changed && this.func_145830_o() && this.field_145850_b.field_72995_K) {
            this.chunkSet = null;
            this.getChunkSet();
        }
    }
    
    public boolean setReplace(final Coord4D obj, final int index) {
        final ItemStack stack = this.getReplace(index);
        final BlockPos pos = obj.getPos();
        final EntityPlayer fakePlayer = Objects.requireNonNull(Mekanism.proxy.getDummyPlayer((WorldServer)this.field_145850_b, this.field_174879_c).get());
        final TileEntity te = this.field_145850_b.func_175625_s(pos);
        TileEntityShulkerBox tileEntityShulkerBox = null;
        if (te instanceof TileEntityShulkerBox) {
            tileEntityShulkerBox = (TileEntityShulkerBox)te;
            this.field_145850_b.func_175713_t(pos);
        }
        if (!stack.func_190926_b()) {
            this.field_145850_b.func_180501_a(pos, StackUtils.getStateForPlacement(stack, this.field_145850_b, pos, fakePlayer), 3);
            final IBlockState s = obj.getBlockState((IBlockAccess)this.field_145850_b);
            if (s.func_177230_c() instanceof BlockBush && !((BlockBush)s.func_177230_c()).func_180671_f(this.field_145850_b, pos, s)) {
                s.func_177230_c().func_176226_b(this.field_145850_b, pos, s, 1);
                this.field_145850_b.func_175698_g(pos);
            }
            return true;
        }
        final MinerFilter filter = this.replaceMap.get(index);
        if (filter == null || filter.replaceStack.func_190926_b() || !filter.requireStack) {
            this.field_145850_b.func_175698_g(pos);
            return true;
        }
        this.missingStack = filter.replaceStack;
        if (tileEntityShulkerBox != null) {
            tileEntityShulkerBox.func_145829_t();
            this.field_145850_b.func_175690_a(pos, (TileEntity)tileEntityShulkerBox);
        }
        return false;
    }
    
    private boolean canMine(final Coord4D coord) {
        final IBlockState state = coord.getBlockState((IBlockAccess)this.field_145850_b);
        final EntityPlayer dummy = Objects.requireNonNull(Mekanism.proxy.getDummyPlayer((WorldServer)this.field_145850_b, this.field_174879_c).get());
        final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(this.field_145850_b, coord.getPos(), state, dummy);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return !event.isCanceled();
    }
    
    public ItemStack getReplace(final int index) {
        final MinerFilter filter = this.replaceMap.get(index);
        if (filter == null || filter.replaceStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        for (int i = 0; i < 27; ++i) {
            final ItemStack stack = (ItemStack)this.inventory.get(i);
            if (!stack.func_190926_b() && stack.func_77969_a(filter.replaceStack)) {
                stack.func_190918_g(1);
                return StackUtils.size(filter.replaceStack, 1);
            }
        }
        if (this.doPull && this.getPullInv() != null) {
            final InvStack stack2 = InventoryUtils.takeDefinedItem(this.getPullInv(), EnumFacing.UP, filter.replaceStack.func_77946_l(), 1, 1);
            if (stack2 != null) {
                stack2.use();
                return StackUtils.size(filter.replaceStack, 1);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> copy(final NonNullList<ItemStack> stacks) {
        final NonNullList<ItemStack> toReturn = (NonNullList<ItemStack>)NonNullList.func_191197_a(stacks.size(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < stacks.size(); ++i) {
            toReturn.set(i, (Object)(((ItemStack)stacks.get(i)).func_190926_b() ? ItemStack.field_190927_a : ((ItemStack)stacks.get(i)).func_77946_l()));
        }
        return toReturn;
    }
    
    public TransitRequest getEjectItemMap() {
        final TransitRequest request = new TransitRequest();
        for (int i = 26; i >= 0; --i) {
            final ItemStack stack = (ItemStack)this.inventory.get(i);
            if (!stack.func_190926_b() && !this.isReplaceStack(stack)) {
                request.addItem(stack, i);
            }
        }
        return request;
    }
    
    public boolean canInsert(final List<ItemStack> stacks) {
        if (stacks.isEmpty()) {
            return true;
        }
        final NonNullList<ItemStack> testInv = this.copy(this.inventory);
        int added = 0;
        for (ItemStack stack : stacks) {
            stack = stack.func_77946_l();
            if (stack.func_190926_b()) {
                continue;
            }
            for (int i = 0; i < 27; ++i) {
                final ItemStack existingStack = (ItemStack)testInv.get(i);
                if (existingStack.func_190926_b()) {
                    testInv.set(i, (Object)stack);
                    ++added;
                    break;
                }
                if (ItemHandlerHelper.canItemStacksStack(existingStack, stack) && existingStack.func_190916_E() + stack.func_190916_E() <= stack.func_77976_d()) {
                    existingStack.func_190917_f(stack.func_190916_E());
                    ++added;
                    break;
                }
            }
        }
        return added == stacks.size();
    }
    
    public TileEntity getPullInv() {
        return Coord4D.get(this).translate(0, 2, 0).getTileEntity((IBlockAccess)this.field_145850_b);
    }
    
    public TileEntity getEjectInv() {
        final EnumFacing side = this.facing.func_176734_d();
        final BlockPos pos = this.func_174877_v().func_177984_a().func_177967_a(side, 2);
        if (this.field_145850_b.func_175667_e(pos)) {
            return this.field_145850_b.func_175625_s(pos);
        }
        return null;
    }
    
    public void add(final List<ItemStack> stacks) {
        if (stacks.isEmpty()) {
            return;
        }
        for (final ItemStack stack : stacks) {
            for (int i = 0; i < 27; ++i) {
                final ItemStack currentStack = (ItemStack)this.inventory.get(i);
                if (currentStack.func_190926_b()) {
                    this.inventory.set(i, (Object)stack);
                    break;
                }
                if (ItemHandlerHelper.canItemStacksStack(currentStack, stack) && currentStack.func_190916_E() + stack.func_190916_E() <= stack.func_77976_d()) {
                    currentStack.func_190917_f(stack.func_190916_E());
                    break;
                }
            }
        }
    }
    
    public void start() {
        if (this.searcher.state == ThreadMinerSearch.State.IDLE) {
            this.searcher.start();
        }
        this.running = true;
        MekanismUtils.saveChunk(this);
    }
    
    public void stop() {
        if (this.searcher.state == ThreadMinerSearch.State.SEARCHING) {
            this.searcher.interrupt();
            this.reset();
            return;
        }
        if (this.searcher.state == ThreadMinerSearch.State.FINISHED) {
            this.running = false;
        }
        MekanismUtils.saveChunk(this);
    }
    
    public void reset() {
        this.searcher = new ThreadMinerSearch(this);
        this.running = false;
        this.oresToMine.clear();
        this.replaceMap.clear();
        this.missingStack = ItemStack.field_190927_a;
        this.setActive(false);
        MekanismUtils.saveChunk(this);
    }
    
    public boolean isReplaceStack(final ItemStack stack) {
        for (final MinerFilter filter : this.filters) {
            if (!filter.replaceStack.func_190926_b() && filter.replaceStack.func_77969_a(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public int getSize() {
        int size = 0;
        for (final Chunk3D chunk : this.oresToMine.keySet()) {
            size += this.oresToMine.get(chunk).cardinality();
        }
        return size;
    }
    
    @Override
    public void func_174889_b(@Nonnull final EntityPlayer player) {
        super.func_174889_b(player);
        if (!this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage((TILE)this), (EntityPlayerMP)player);
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        final boolean func_74767_n = nbtTags.func_74767_n("isActive");
        this.isActive = func_74767_n;
        this.clientActive = func_74767_n;
        this.running = nbtTags.func_74767_n("running");
        this.delay = nbtTags.func_74762_e("delay");
        this.numPowering = nbtTags.func_74762_e("numPowering");
        this.searcher.state = ThreadMinerSearch.State.values()[nbtTags.func_74762_e("state")];
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
        this.setConfigurationData(nbtTags);
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.searcher.state == ThreadMinerSearch.State.SEARCHING) {
            this.reset();
        }
        nbtTags.func_74757_a("isActive", this.isActive);
        nbtTags.func_74757_a("running", this.running);
        nbtTags.func_74768_a("delay", this.delay);
        nbtTags.func_74768_a("numPowering", this.numPowering);
        nbtTags.func_74768_a("state", this.searcher.state.ordinal());
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        return this.getConfigurationData(nbtTags);
    }
    
    private void readBasicData(final ByteBuf dataStream) {
        this.setRadius(dataStream.readInt());
        this.minY = dataStream.readInt();
        this.maxY = dataStream.readInt();
        this.doEject = dataStream.readBoolean();
        this.doPull = dataStream.readBoolean();
        this.clientActive = dataStream.readBoolean();
        this.running = dataStream.readBoolean();
        this.silkTouch = dataStream.readBoolean();
        this.numPowering = dataStream.readInt();
        this.searcher.state = ThreadMinerSearch.State.values()[dataStream.readInt()];
        this.clientToMine = dataStream.readInt();
        this.controlType = RedstoneControl.values()[dataStream.readInt()];
        this.inverse = dataStream.readBoolean();
        if (dataStream.readBoolean()) {
            this.missingStack = new ItemStack(Item.func_150899_d(dataStream.readInt()), 1, dataStream.readInt());
        }
        else {
            this.missingStack = ItemStack.field_190927_a;
        }
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            switch (type) {
                case 0: {
                    this.doEject = !this.doEject;
                    break;
                }
                case 1: {
                    this.doPull = !this.doPull;
                    break;
                }
                case 3: {
                    this.start();
                    break;
                }
                case 4: {
                    this.stop();
                    break;
                }
                case 5: {
                    this.reset();
                    break;
                }
                case 6: {
                    this.setRadius(Math.min(dataStream.readInt(), MekanismConfig.current().general.digitalMinerMaxRadius.val()));
                    break;
                }
                case 7: {
                    this.minY = dataStream.readInt();
                    break;
                }
                case 8: {
                    this.maxY = dataStream.readInt();
                    break;
                }
                case 9: {
                    this.silkTouch = !this.silkTouch;
                    break;
                }
                case 10: {
                    this.inverse = !this.inverse;
                    break;
                }
                case 11: {
                    final int filterIndex = dataStream.readInt();
                    this.filters.swap(filterIndex, filterIndex - 1);
                    for (final EntityPlayer player : this.playersUsing) {
                        this.func_174889_b(player);
                    }
                    break;
                }
                case 12: {
                    final int filterIndex = dataStream.readInt();
                    this.filters.swap(filterIndex, filterIndex + 1);
                    for (final EntityPlayer player : this.playersUsing) {
                        this.func_174889_b(player);
                    }
                    break;
                }
            }
            MekanismUtils.saveChunk(this);
            for (final EntityPlayer player2 : this.playersUsing) {
                Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(this, this.getGenericPacket(new TileNetworkList())), (EntityPlayerMP)player2);
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                this.readBasicData(dataStream);
                this.filters.clear();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    this.filters.add(MinerFilter.readFromPacket(dataStream));
                }
            }
            else if (type == 1) {
                this.readBasicData(dataStream);
            }
            else if (type == 2) {
                this.filters.clear();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    this.filters.add(MinerFilter.readFromPacket(dataStream));
                }
            }
            else if (type == 3) {
                this.clientActive = dataStream.readBoolean();
                this.running = dataStream.readBoolean();
                this.clientToMine = dataStream.readInt();
                if (dataStream.readBoolean()) {
                    this.missingStack = new ItemStack(Item.func_150899_d(dataStream.readInt()), 1, dataStream.readInt());
                }
                else {
                    this.missingStack = ItemStack.field_190927_a;
                }
            }
            if (this.clientActive != this.isActive) {
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    private void addBasicData(final TileNetworkList data) {
        data.add((Object)this.radius);
        data.add((Object)this.minY);
        data.add((Object)this.maxY);
        data.add((Object)this.doEject);
        data.add((Object)this.doPull);
        data.add((Object)this.isActive);
        data.add((Object)this.running);
        data.add((Object)this.silkTouch);
        data.add((Object)this.numPowering);
        data.add((Object)this.searcher.state.ordinal());
        if (this.searcher.state == ThreadMinerSearch.State.SEARCHING) {
            data.add((Object)this.searcher.found);
        }
        else {
            data.add((Object)this.getSize());
        }
        data.add((Object)this.controlType.ordinal());
        data.add((Object)this.inverse);
        if (!this.missingStack.func_190926_b()) {
            data.add((Object)true);
            data.add((Object)MekanismUtils.getID(this.missingStack));
            data.add((Object)this.missingStack.func_77952_i());
        }
        else {
            data.add((Object)false);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)0);
        this.addBasicData(data);
        data.add((Object)this.filters.size());
        for (final MinerFilter filter : this.filters) {
            filter.write(data);
        }
        return data;
    }
    
    public TileNetworkList getSmallPacket(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)3);
        data.add((Object)this.isActive);
        data.add((Object)this.running);
        if (this.searcher.state == ThreadMinerSearch.State.SEARCHING) {
            data.add((Object)this.searcher.found);
        }
        else {
            data.add((Object)this.getSize());
        }
        if (!this.missingStack.func_190926_b()) {
            data.add((Object)true);
            data.add((Object)MekanismUtils.getID(this.missingStack));
            data.add((Object)this.missingStack.func_77952_i());
        }
        else {
            data.add((Object)false);
        }
        return data;
    }
    
    public TileNetworkList getGenericPacket(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)1);
        this.addBasicData(data);
        return data;
    }
    
    public TileNetworkList getFilterPacket(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)2);
        data.add((Object)this.filters.size());
        for (final MinerFilter filter : this.filters) {
            filter.write(data);
        }
        return data;
    }
    
    public int getTotalSize() {
        return this.getDiameter() * this.getDiameter() * (this.maxY - this.minY + 1);
    }
    
    public int getDiameter() {
        return this.radius * 2 + 1;
    }
    
    public Coord4D getStartingCoord() {
        return new Coord4D(this.func_174877_v().func_177958_n() - this.radius, this.minY, this.func_174877_v().func_177952_p() - this.radius, this.field_145850_b.field_73011_w.getDimension());
    }
    
    public Coord4D getCoordFromIndex(final int index) {
        final int diameter = this.getDiameter();
        final Coord4D start = this.getStartingCoord();
        final int x = start.x + index % diameter;
        final int y = start.y + index / diameter / diameter;
        final int z = start.z + index / diameter % diameter;
        return new Coord4D(x, y, z, this.field_145850_b.field_73011_w.getDimension());
    }
    
    @Override
    public boolean isPowered() {
        return this.redstone || this.numPowering > 0;
    }
    
    @Override
    public boolean canPulse() {
        return false;
    }
    
    @Override
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(final RedstoneControl type) {
        this.controlType = type;
        MekanismUtils.saveChunk(this);
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
    }
    
    @Override
    public boolean getActive() {
        return this.isActive;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.isActive = active;
        if (this.clientActive != active) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.clientActive = active;
        }
    }
    
    @Override
    public boolean renderUpdate() {
        return false;
    }
    
    @Override
    public boolean lightUpdate() {
        return false;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntityDigitalMiner.INFINITE_EXTENT_AABB;
    }
    
    public void onPlace() {
        for (int x = -1; x <= 1; ++x) {
            for (int y = 0; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    if (x != 0 || y != 0 || z != 0) {
                        final BlockPos pos1 = this.func_174877_v().func_177982_a(x, y, z);
                        MekanismUtils.makeAdvancedBoundingBlock(this.field_145850_b, pos1, Coord4D.get(this));
                        this.field_145850_b.func_175685_c(pos1, this.func_145838_q(), true);
                    }
                }
            }
        }
    }
    
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    public void onBreak() {
        for (int x = -1; x <= 1; ++x) {
            for (int y = 0; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(x, y, z));
                }
            }
        }
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return (side == EnumFacing.UP || side == this.facing.func_176734_d()) ? TileEntityDigitalMiner.INV_SLOTS : InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack stack) {
        return slotID != 27 || ChargeUtils.canBeDischarged(stack);
    }
    
    public TileEntity getEjectTile() {
        final EnumFacing side = this.facing.func_176734_d();
        final BlockPos pos = this.func_174877_v().func_177984_a().func_177972_a(side);
        if (this.field_145850_b.func_175667_e(pos)) {
            return this.field_145850_b.func_175625_s(pos);
        }
        return null;
    }
    
    @Override
    public boolean func_180462_a(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (side != EnumFacing.UP) {
            return false;
        }
        if (slotID == 27) {
            return ChargeUtils.canBeDischarged(itemstack);
        }
        return !itemstack.func_190926_b() && this.isReplaceStack(itemstack);
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (side != this.facing.func_176734_d()) {
            return false;
        }
        if (slotID == 27) {
            return !ChargeUtils.canBeDischarged(itemstack);
        }
        return itemstack.func_190926_b() || !this.isReplaceStack(itemstack);
    }
    
    @Override
    public void onPower() {
        ++this.numPowering;
    }
    
    @Override
    public void onNoPower() {
        --this.numPowering;
    }
    
    public String[] getMethods() {
        return this.methods;
    }
    
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (method == 0) {
            if (arguments.length != 1 || !(arguments[0] instanceof Double)) {
                return new Object[] { "Invalid parameters." };
            }
            this.setRadius(Math.min(((Double)arguments[0]).intValue(), MekanismConfig.current().general.digitalMinerMaxRadius.val()));
        }
        else if (method == 1) {
            if (arguments.length != 1 || !(arguments[0] instanceof Double)) {
                return new Object[] { "Invalid parameters." };
            }
            this.minY = ((Double)arguments[0]).intValue();
        }
        else if (method == 2) {
            if (arguments.length != 1 || !(arguments[0] instanceof Double)) {
                return new Object[] { "Invalid parameters." };
            }
            this.maxY = ((Double)arguments[0]).intValue();
        }
        else if (method == 3) {
            if (arguments.length < 1 || !(arguments[0] instanceof Double)) {
                return new Object[] { "Invalid parameters." };
            }
            final int id = ((Double)arguments[0]).intValue();
            int meta = 0;
            if (arguments.length > 1 && arguments[1] instanceof Double) {
                meta = ((Double)arguments[1]).intValue();
            }
            this.filters.add(new MItemStackFilter(new ItemStack(Item.func_150899_d(id), 1, meta)));
            return new Object[] { "Added filter." };
        }
        else if (method == 4) {
            if (arguments.length < 1 || !(arguments[0] instanceof Double)) {
                return new Object[] { "Invalid parameters." };
            }
            final int id = ((Double)arguments[0]).intValue();
            final Iterator<MinerFilter> iter = this.filters.iterator();
            while (iter.hasNext()) {
                final MinerFilter filter = iter.next();
                if (filter instanceof MItemStackFilter && MekanismUtils.getID(((MItemStackFilter)filter).getItemStack()) == id) {
                    iter.remove();
                    return new Object[] { "Removed filter." };
                }
            }
            return new Object[] { "Couldn't find filter." };
        }
        else if (method == 5) {
            if (arguments.length < 1 || !(arguments[0] instanceof String)) {
                return new Object[] { "Invalid parameters." };
            }
            final String ore = (String)arguments[0];
            final MOreDictFilter filter2 = new MOreDictFilter();
            filter2.setOreDictName(ore);
            this.filters.add(filter2);
            return new Object[] { "Added filter." };
        }
        else if (method == 6) {
            if (arguments.length < 1 || !(arguments[0] instanceof String)) {
                return new Object[] { "Invalid parameters." };
            }
            final String ore = (String)arguments[0];
            final Iterator<MinerFilter> iter = this.filters.iterator();
            while (iter.hasNext()) {
                final MinerFilter filter = iter.next();
                if (filter instanceof MOreDictFilter && ((MOreDictFilter)filter).getOreDictName().equals(ore)) {
                    iter.remove();
                    return new Object[] { "Removed filter." };
                }
            }
            return new Object[] { "Couldn't find filter." };
        }
        else {
            if (method == 7) {
                this.reset();
                return new Object[] { "Reset miner." };
            }
            if (method == 8) {
                this.start();
                return new Object[] { "Started miner." };
            }
            if (method == 9) {
                this.stop();
                return new Object[] { "Stopped miner." };
            }
            if (method == 10) {
                return new Object[] { (this.searcher != null) ? this.searcher.found : 0 };
            }
        }
        for (final EntityPlayer player : this.playersUsing) {
            Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(this, this.getGenericPacket(new TileNetworkList())), (EntityPlayerMP)player);
        }
        return null;
    }
    
    public NBTTagCompound getConfigurationData(final NBTTagCompound nbtTags) {
        nbtTags.func_74768_a("radius", this.radius);
        nbtTags.func_74768_a("minY", this.minY);
        nbtTags.func_74768_a("maxY", this.maxY);
        nbtTags.func_74757_a("doEject", this.doEject);
        nbtTags.func_74757_a("doPull", this.doPull);
        nbtTags.func_74757_a("silkTouch", this.silkTouch);
        nbtTags.func_74757_a("inverse", this.inverse);
        final NBTTagList filterTags = new NBTTagList();
        for (final MinerFilter filter : this.filters) {
            filterTags.func_74742_a((NBTBase)filter.write(new NBTTagCompound()));
        }
        if (filterTags.func_74745_c() != 0) {
            nbtTags.func_74782_a("filters", (NBTBase)filterTags);
        }
        return nbtTags;
    }
    
    public void setConfigurationData(final NBTTagCompound nbtTags) {
        this.setRadius(Math.min(nbtTags.func_74762_e("radius"), MekanismConfig.current().general.digitalMinerMaxRadius.val()));
        this.minY = nbtTags.func_74762_e("minY");
        this.maxY = nbtTags.func_74762_e("maxY");
        this.doEject = nbtTags.func_74767_n("doEject");
        this.doPull = nbtTags.func_74767_n("doPull");
        this.silkTouch = nbtTags.func_74767_n("silkTouch");
        this.inverse = nbtTags.func_74767_n("inverse");
        if (nbtTags.func_74764_b("filters")) {
            final NBTTagList tagList = nbtTags.func_150295_c("filters", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.filters.add(MinerFilter.readFromNBT(tagList.func_150305_b(i)));
            }
        }
    }
    
    public String getDataType() {
        return this.func_145838_q().func_149739_a() + "." + this.fullName + ".name";
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        ItemDataUtils.setBoolean(itemStack, "hasMinerConfig", true);
        ItemDataUtils.setInt(itemStack, "radius", this.radius);
        ItemDataUtils.setInt(itemStack, "minY", this.minY);
        ItemDataUtils.setInt(itemStack, "maxY", this.maxY);
        ItemDataUtils.setBoolean(itemStack, "doEject", this.doEject);
        ItemDataUtils.setBoolean(itemStack, "doPull", this.doPull);
        ItemDataUtils.setBoolean(itemStack, "silkTouch", this.silkTouch);
        ItemDataUtils.setBoolean(itemStack, "inverse", this.inverse);
        final NBTTagList filterTags = new NBTTagList();
        for (final MinerFilter filter : this.filters) {
            filterTags.func_74742_a((NBTBase)filter.write(new NBTTagCompound()));
        }
        if (filterTags.func_74745_c() != 0) {
            ItemDataUtils.setList(itemStack, "filters", filterTags);
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        if (ItemDataUtils.hasData(itemStack, "hasMinerConfig")) {
            this.setRadius(Math.min(ItemDataUtils.getInt(itemStack, "radius"), MekanismConfig.current().general.digitalMinerMaxRadius.val()));
            this.minY = ItemDataUtils.getInt(itemStack, "minY");
            this.maxY = ItemDataUtils.getInt(itemStack, "maxY");
            this.doEject = ItemDataUtils.getBoolean(itemStack, "doEject");
            this.doPull = ItemDataUtils.getBoolean(itemStack, "doPull");
            this.silkTouch = ItemDataUtils.getBoolean(itemStack, "silkTouch");
            this.inverse = ItemDataUtils.getBoolean(itemStack, "inverse");
            if (ItemDataUtils.hasData(itemStack, "filters")) {
                final NBTTagList tagList = ItemDataUtils.getList(itemStack, "filters");
                for (int i = 0; i < tagList.func_74745_c(); ++i) {
                    this.filters.add(MinerFilter.readFromNBT(tagList.func_150305_b(i)));
                }
            }
        }
    }
    
    @Override
    public void recalculateUpgradables(final Upgrade upgrade) {
        super.recalculateUpgradables(upgrade);
        switch (upgrade) {
            case SPEED: {
                this.delayLength = MekanismUtils.getTicks(this, this.BASE_DELAY);
            }
            case ENERGY: {
                this.energyUsage = MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_USAGE);
                this.maxEnergy = MekanismUtils.getMaxEnergy(this, this.BASE_MAX_ENERGY);
                this.setEnergy(Math.min(this.getMaxEnergy(), this.getEnergy()));
                break;
            }
        }
    }
    
    @Override
    public boolean canBoundReceiveEnergy(final BlockPos coord, final EnumFacing side) {
        final EnumFacing left = MekanismUtils.getLeft(this.facing);
        final EnumFacing right = MekanismUtils.getRight(this.facing);
        if (coord.equals((Object)this.func_174877_v().func_177972_a(left))) {
            return side == left;
        }
        return coord.equals((Object)this.func_174877_v().func_177972_a(right)) && side == right;
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return side == MekanismUtils.getLeft(this.facing) || side == MekanismUtils.getRight(this.facing) || side == EnumFacing.DOWN;
    }
    
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.CONFIG_CARD_CAPABILITY || capability == Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.CONFIG_CARD_CAPABILITY || capability == Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY) {
            return (T)this;
        }
        return super.getCapability(capability, side);
    }
    
    public boolean hasOffsetCapability(@Nonnull final Capability<?> capability, final EnumFacing side, @Nonnull final Vec3i offset) {
        return !this.isOffsetCapabilityDisabled(capability, side, offset) && (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || (this.isStrictEnergy(capability) || capability == CapabilityEnergy.ENERGY || this.isTesla(capability, side)) || this.hasCapability(capability, side));
    }
    
    public <T> T getOffsetCapability(@Nonnull final Capability<T> capability, final EnumFacing side, @Nonnull final Vec3i offset) {
        if (this.isOffsetCapabilityDisabled(capability, side, offset)) {
            return null;
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.getItemHandler(side));
        }
        if (this.isStrictEnergy(capability)) {
            return (T)this;
        }
        if (this.isTesla(capability, side)) {
            return (T)this.getTeslaEnergyWrapper(side);
        }
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.getForgeEnergyWrapper(side));
        }
        return this.getCapability(capability, side);
    }
    
    public boolean isOffsetCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side, @Nonnull final Vec3i offset) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            if (offset.equals((Object)new Vec3i(0, 1, 0))) {
                return side != EnumFacing.UP;
            }
            final EnumFacing back = this.facing.func_176734_d();
            return !offset.equals((Object)new Vec3i(back.func_82601_c(), 1, back.func_82599_e())) || side != back;
        }
        else {
            if (!this.isStrictEnergy(capability) && capability != CapabilityEnergy.ENERGY && !this.isTesla(capability, side)) {
                return false;
            }
            if (offset.equals((Object)Vec3i.field_177959_e)) {
                return side != EnumFacing.DOWN;
            }
            final EnumFacing left = MekanismUtils.getLeft(this.facing);
            final EnumFacing right = MekanismUtils.getRight(this.facing);
            if (offset.equals((Object)new Vec3i(left.func_82601_c(), 0, left.func_82599_e()))) {
                return side != left;
            }
            return !offset.equals((Object)new Vec3i(right.func_82601_c(), 0, right.func_82599_e())) || side != right;
        }
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || (this.isStrictEnergy(capability) || capability == CapabilityEnergy.ENERGY || this.isTesla(capability, side)) || super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public TileComponentChunkLoader getChunkLoader() {
        return this.chunkLoaderComponent;
    }
    
    @Override
    public Set<ChunkPos> getChunkSet() {
        if (this.chunkSet == null) {
            this.chunkSet = new Range4D(Coord4D.get(this)).expandFromCenter(this.radius).getIntersectingChunks().stream().map((Function<? super Object, ?>)Chunk3D::getPos).collect((Collector<? super Object, ?, Set<ChunkPos>>)Collectors.toSet());
        }
        return this.chunkSet;
    }
    
    @Nonnull
    public BlockFaceShape getOffsetBlockFaceShape(@Nonnull final EnumFacing face, @Nonnull final Vec3i offset) {
        if (offset.equals((Object)new Vec3i(0, 1, 0))) {
            return BlockFaceShape.SOLID;
        }
        final EnumFacing back = this.facing.func_176734_d();
        if (offset.equals((Object)new Vec3i(back.func_82601_c(), 1, back.func_82599_e()))) {
            return BlockFaceShape.SOLID;
        }
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        INV_SLOTS = IntStream.range(0, 28).toArray();
    }
}
