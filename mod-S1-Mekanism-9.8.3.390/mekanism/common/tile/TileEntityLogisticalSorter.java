// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.content.transporter.TOreDictFilter;
import mekanism.common.util.StackUtils;
import net.minecraft.item.Item;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.TransporterUtils;
import mekanism.common.base.ILogisticalTransporter;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.content.transporter.InvStack;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.content.transporter.Finder;
import mekanism.common.content.transporter.TransitRequest;
import mekanism.common.content.transporter.TItemStackFilter;
import mekanism.common.content.transporter.StackSearcher;
import mekanism.common.util.InventoryUtils;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.Upgrade;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentUpgrade;
import mekanism.api.EnumColor;
import mekanism.common.content.transporter.TransporterFilter;
import mekanism.common.HashList;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.ISustainedData;
import mekanism.api.IConfigCardAccess;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.tile.prefab.TileEntityEffectsBlock;

public class TileEntityLogisticalSorter extends TileEntityEffectsBlock implements IRedstoneControl, IConfigCardAccess.ISpecialConfigData, ISustainedData, ISecurityTile, IComputerIntegration, IUpgradeTile, IComparatorSupport
{
    public HashList<TransporterFilter> filters;
    public RedstoneControl controlType;
    public EnumColor color;
    public boolean autoEject;
    public boolean roundRobin;
    public boolean singleItem;
    public int rrIndex;
    public int delayTicks;
    public TileComponentUpgrade upgradeComponent;
    public TileComponentSecurity securityComponent;
    public String[] methods;
    private int currentRedstoneLevel;
    
    public TileEntityLogisticalSorter() {
        super("machine.logisticalsorter", "LogisticalSorter", BlockStateMachine.MachineType.LOGISTICAL_SORTER.getStorage(), 3);
        this.filters = new HashList<TransporterFilter>();
        this.controlType = RedstoneControl.DISABLED;
        this.rrIndex = 0;
        this.securityComponent = new TileComponentSecurity(this);
        this.methods = new String[] { "setDefaultColor", "setRoundRobin", "setAutoEject", "addFilter", "removeFilter", "addOreFilter", "removeOreFilter", "setSingleItem" };
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.doAutoSync = false;
        (this.upgradeComponent = new TileComponentUpgrade(this, 1)).clearSupportedTypes();
        this.upgradeComponent.setSupported(Upgrade.MUFFLING);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            this.delayTicks = Math.max(0, this.delayTicks - 1);
            if (this.delayTicks == 6) {
                this.setActive(false);
            }
            if (MekanismUtils.canFunction(this) && this.delayTicks == 0) {
                final TileEntity back = Coord4D.get(this).offset(this.facing.func_176734_d()).getTileEntity((IBlockAccess)this.field_145850_b);
                final TileEntity front = Coord4D.get(this).offset(this.facing).getTileEntity((IBlockAccess)this.field_145850_b);
                if (InventoryUtils.isItemHandler(back, this.facing) && front != null) {
                    boolean sentItems = false;
                    int min = 0;
                Label_0321:
                    for (final TransporterFilter filter : this.filters) {
                        final StackSearcher search = new StackSearcher(back, this.facing.func_176734_d());
                        while (search.getSlotCount() >= 0) {
                            final InvStack invStack = filter.getStackFromInventory(search, this.singleItem);
                            if (invStack == null) {
                                break;
                            }
                            final ItemStack itemStack = invStack.getStack();
                            if (!filter.canFilter(itemStack, !this.singleItem)) {
                                continue;
                            }
                            if (!this.singleItem && filter instanceof TItemStackFilter) {
                                final TItemStackFilter itemFilter = (TItemStackFilter)filter;
                                if (itemFilter.sizeMode) {
                                    min = itemFilter.min;
                                }
                            }
                            final TransitRequest request = TransitRequest.getFromStack(itemStack);
                            final TransitRequest.TransitResponse response = this.emitItemToTransporter(front, request, filter.color, min);
                            if (!response.isEmpty()) {
                                invStack.use(response.getSendingAmount());
                                back.func_70296_d();
                                this.setActive(true);
                                sentItems = true;
                                break Label_0321;
                            }
                        }
                    }
                    if (!sentItems && this.autoEject) {
                        final TransitRequest request2 = TransitRequest.buildInventoryMap(back, this.facing.func_176734_d(), this.singleItem ? 1 : 64, new StrictFilterFinder());
                        final TransitRequest.TransitResponse response2 = this.emitItemToTransporter(front, request2, this.color, 0);
                        if (!response2.isEmpty()) {
                            response2.getInvStack(back, this.facing).use(response2.getSendingAmount());
                            back.func_70296_d();
                            this.setActive(true);
                        }
                    }
                }
                this.delayTicks = 10;
            }
            if (this.playersUsing.size() > 0) {
                for (final EntityPlayer player : this.playersUsing) {
                    Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(this, this.getGenericPacket(new TileNetworkList())), (EntityPlayerMP)player);
                }
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    public TransitRequest.TransitResponse emitItemToTransporter(final TileEntity front, final TransitRequest request, final EnumColor filterColor, final int min) {
        if (!CapabilityUtils.hasCapability((ICapabilityProvider)front, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, this.facing.func_176734_d())) {
            return InventoryUtils.putStackInInventory(front, request, this.facing, false);
        }
        final ILogisticalTransporter transporter = CapabilityUtils.getCapability((ICapabilityProvider)front, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, this.facing.func_176734_d());
        if (this.roundRobin) {
            return TransporterUtils.insertRR(this, transporter, request, filterColor, true, min);
        }
        return TransporterUtils.insert(this, transporter, request, filterColor, true, min);
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        if (this.color != null) {
            nbtTags.func_74768_a("color", TransporterUtils.colors.indexOf(this.color));
        }
        nbtTags.func_74757_a("autoEject", this.autoEject);
        nbtTags.func_74757_a("roundRobin", this.roundRobin);
        nbtTags.func_74757_a("singleItem", this.singleItem);
        nbtTags.func_74768_a("rrIndex", this.rrIndex);
        final NBTTagList filterTags = new NBTTagList();
        for (final TransporterFilter filter : this.filters) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            filter.write(tagCompound);
            filterTags.func_74742_a((NBTBase)tagCompound);
        }
        if (filterTags.func_74745_c() != 0) {
            nbtTags.func_74782_a("filters", (NBTBase)filterTags);
        }
        return nbtTags;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
        if (nbtTags.func_74764_b("color")) {
            this.color = TransporterUtils.colors.get(nbtTags.func_74762_e("color"));
        }
        this.autoEject = nbtTags.func_74767_n("autoEject");
        this.roundRobin = nbtTags.func_74767_n("roundRobin");
        this.singleItem = nbtTags.func_74767_n("singleItem");
        this.rrIndex = nbtTags.func_74762_e("rrIndex");
        if (nbtTags.func_74764_b("filters")) {
            final NBTTagList tagList = nbtTags.func_150295_c("filters", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.filters.add(TransporterFilter.readFromNBT(tagList.func_150305_b(i)));
            }
        }
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                final int clickType = dataStream.readInt();
                if (clickType == 0) {
                    this.color = TransporterUtils.increment(this.color);
                }
                else if (clickType == 1) {
                    this.color = TransporterUtils.decrement(this.color);
                }
                else if (clickType == 2) {
                    this.color = null;
                }
            }
            else if (type == 1) {
                this.autoEject = !this.autoEject;
            }
            else if (type == 2) {
                this.roundRobin = !this.roundRobin;
                this.rrIndex = 0;
            }
            else if (type == 3) {
                final int filterIndex = dataStream.readInt();
                this.filters.swap(filterIndex, filterIndex - 1);
                for (final EntityPlayer player : this.playersUsing) {
                    this.func_174889_b(player);
                }
            }
            else if (type == 4) {
                final int filterIndex = dataStream.readInt();
                this.filters.swap(filterIndex, filterIndex + 1);
                for (final EntityPlayer player : this.playersUsing) {
                    this.func_174889_b(player);
                }
            }
            else if (type == 5) {
                this.singleItem = !this.singleItem;
            }
            return;
        }
        final boolean wasActive = this.isActive;
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final int type2 = dataStream.readInt();
            if (type2 == 0) {
                this.readState(dataStream);
                this.readFilters(dataStream);
            }
            else if (type2 == 1) {
                this.readState(dataStream);
            }
            else if (type2 == 2) {
                this.readFilters(dataStream);
            }
            if (wasActive != this.isActive) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    private void readState(final ByteBuf dataStream) {
        this.controlType = RedstoneControl.values()[dataStream.readInt()];
        final int c = dataStream.readInt();
        if (c != -1) {
            this.color = TransporterUtils.colors.get(c);
        }
        else {
            this.color = null;
        }
        this.autoEject = dataStream.readBoolean();
        this.roundRobin = dataStream.readBoolean();
        this.singleItem = dataStream.readBoolean();
    }
    
    private void readFilters(final ByteBuf dataStream) {
        this.filters.clear();
        for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
            this.filters.add(TransporterFilter.readFromPacket(dataStream));
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)0);
        data.add((Object)this.controlType.ordinal());
        if (this.color != null) {
            data.add((Object)TransporterUtils.colors.indexOf(this.color));
        }
        else {
            data.add((Object)(-1));
        }
        data.add((Object)this.autoEject);
        data.add((Object)this.roundRobin);
        data.add((Object)this.singleItem);
        data.add((Object)this.filters.size());
        for (final TransporterFilter filter : this.filters) {
            filter.write(data);
        }
        return data;
    }
    
    public TileNetworkList getGenericPacket(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)1);
        data.add((Object)this.controlType.ordinal());
        if (this.color != null) {
            data.add((Object)TransporterUtils.colors.indexOf(this.color));
        }
        else {
            data.add((Object)(-1));
        }
        data.add((Object)this.autoEject);
        data.add((Object)this.roundRobin);
        data.add((Object)this.singleItem);
        return data;
    }
    
    public TileNetworkList getFilterPacket(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)2);
        data.add((Object)this.filters.size());
        for (final TransporterFilter filter : this.filters) {
            filter.write(data);
        }
        return data;
    }
    
    public boolean canSendHome(final ItemStack stack) {
        final TileEntity back = Coord4D.get(this).offset(this.facing.func_176734_d()).getTileEntity((IBlockAccess)this.field_145850_b);
        return InventoryUtils.canInsert(back, null, stack, this.facing.func_176734_d(), true);
    }
    
    public boolean hasInventory() {
        final TileEntity tile = Coord4D.get(this).offset(this.facing.func_176734_d()).getTileEntity((IBlockAccess)this.field_145850_b);
        return TransporterUtils.isValidAcceptorOnSide(tile, this.facing.func_176734_d());
    }
    
    public TransitRequest.TransitResponse sendHome(final ItemStack stack) {
        final TileEntity back = Coord4D.get(this).offset(this.facing.func_176734_d()).getTileEntity((IBlockAccess)this.field_145850_b);
        return InventoryUtils.putStackInInventory(back, TransitRequest.getFromStack(stack), this.facing.func_176734_d(), true);
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return false;
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        return false;
    }
    
    public int func_70297_j_() {
        return 1;
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == this.facing || side == this.facing.func_176734_d()) {
            return new int[] { 0 };
        }
        return InventoryUtils.EMPTY;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
        if (!this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendUpdatePacket(this);
        }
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
        return true;
    }
    
    @Override
    public boolean renderUpdate() {
        return true;
    }
    
    @Override
    public boolean lightUpdate() {
        return false;
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return false;
    }
    
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return true;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public NBTTagCompound getConfigurationData(final NBTTagCompound nbtTags) {
        if (this.color != null) {
            nbtTags.func_74768_a("color", TransporterUtils.colors.indexOf(this.color));
        }
        nbtTags.func_74757_a("autoEject", this.autoEject);
        nbtTags.func_74757_a("roundRobin", this.roundRobin);
        nbtTags.func_74757_a("singleItem", this.singleItem);
        nbtTags.func_74768_a("rrIndex", this.rrIndex);
        final NBTTagList filterTags = new NBTTagList();
        for (final TransporterFilter filter : this.filters) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            filter.write(tagCompound);
            filterTags.func_74742_a((NBTBase)tagCompound);
        }
        if (filterTags.func_74745_c() != 0) {
            nbtTags.func_74782_a("filters", (NBTBase)filterTags);
        }
        return nbtTags;
    }
    
    @Override
    public void setConfigurationData(final NBTTagCompound nbtTags) {
        if (nbtTags.func_74764_b("color")) {
            this.color = TransporterUtils.colors.get(nbtTags.func_74762_e("color"));
        }
        this.autoEject = nbtTags.func_74767_n("autoEject");
        this.roundRobin = nbtTags.func_74767_n("roundRobin");
        this.singleItem = nbtTags.func_74767_n("singleItem");
        this.rrIndex = nbtTags.func_74762_e("rrIndex");
        if (nbtTags.func_74764_b("filters")) {
            final NBTTagList tagList = nbtTags.func_150295_c("filters", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.filters.add(TransporterFilter.readFromNBT(tagList.func_150305_b(i)));
            }
        }
    }
    
    @Override
    public String getDataType() {
        return this.func_145838_q().func_149739_a() + "." + this.fullName + ".name";
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        ItemDataUtils.setBoolean(itemStack, "hasSorterConfig", true);
        if (this.color != null) {
            ItemDataUtils.setInt(itemStack, "color", TransporterUtils.colors.indexOf(this.color));
        }
        ItemDataUtils.setBoolean(itemStack, "autoEject", this.autoEject);
        ItemDataUtils.setBoolean(itemStack, "roundRobin", this.roundRobin);
        ItemDataUtils.setBoolean(itemStack, "singleItem", this.singleItem);
        final NBTTagList filterTags = new NBTTagList();
        for (final TransporterFilter filter : this.filters) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            filter.write(tagCompound);
            filterTags.func_74742_a((NBTBase)tagCompound);
        }
        if (filterTags.func_74745_c() != 0) {
            ItemDataUtils.setList(itemStack, "filters", filterTags);
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        if (ItemDataUtils.hasData(itemStack, "hasSorterConfig")) {
            if (ItemDataUtils.hasData(itemStack, "color")) {
                this.color = TransporterUtils.colors.get(ItemDataUtils.getInt(itemStack, "color"));
            }
            this.autoEject = ItemDataUtils.getBoolean(itemStack, "autoEject");
            this.roundRobin = ItemDataUtils.getBoolean(itemStack, "roundRobin");
            this.singleItem = ItemDataUtils.getBoolean(itemStack, "singleItem");
            if (ItemDataUtils.hasData(itemStack, "filters")) {
                final NBTTagList tagList = ItemDataUtils.getList(itemStack, "filters");
                for (int i = 0; i < tagList.func_74745_c(); ++i) {
                    this.filters.add(TransporterFilter.readFromNBT(tagList.func_150305_b(i)));
                }
            }
        }
    }
    
    @Override
    public String[] getMethods() {
        return this.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (arguments.length > 0) {
            if (method == 0) {
                if (!(arguments[0] instanceof String)) {
                    return new Object[] { "Invalid parameters." };
                }
                this.color = EnumColor.getFromDyeName((String)arguments[0]);
                if (this.color == null) {
                    return new Object[] { "Default color set to null" };
                }
                return new Object[] { "Default color set to " + this.color.dyeName };
            }
            else if (method == 1) {
                if (!(arguments[0] instanceof Boolean)) {
                    return new Object[] { "Invalid parameters." };
                }
                this.roundRobin = (boolean)arguments[0];
                return new Object[] { "Round-robin mode set to " + this.roundRobin };
            }
            else if (method == 2) {
                if (!(arguments[0] instanceof Boolean)) {
                    return new Object[] { "Invalid parameters." };
                }
                this.autoEject = (boolean)arguments[0];
                return new Object[] { "Auto-eject mode set to " + this.autoEject };
            }
            else if (method == 3) {
                if (arguments.length != 6 || !(arguments[0] instanceof String) || !(arguments[1] instanceof Double) || !(arguments[2] instanceof String) || !(arguments[3] instanceof Boolean) || !(arguments[4] instanceof Double) || !(arguments[5] instanceof Double)) {
                    return new Object[] { "Invalid parameters." };
                }
                final TItemStackFilter filter = new TItemStackFilter();
                filter.setItemStack(new ItemStack(Item.func_111206_d((String)arguments[0]), 1, ((Double)arguments[1]).intValue()));
                filter.color = EnumColor.getFromDyeName((String)arguments[2]);
                filter.sizeMode = (boolean)arguments[3];
                filter.min = ((Double)arguments[4]).intValue();
                filter.max = ((Double)arguments[5]).intValue();
                this.filters.add(filter);
                return new Object[] { "Added filter." };
            }
            else if (method == 4) {
                if (arguments.length != 2 || !(arguments[0] instanceof String) || !(arguments[1] instanceof Double)) {
                    return new Object[] { "Invalid parameters." };
                }
                final ItemStack stack = new ItemStack(Item.func_111206_d((String)arguments[0]), 1, ((Double)arguments[1]).intValue());
                final Iterator<TransporterFilter> iter = this.filters.iterator();
                while (iter.hasNext()) {
                    final TransporterFilter filter2 = iter.next();
                    if (filter2 instanceof TItemStackFilter && StackUtils.equalsWildcard(((TItemStackFilter)filter2).getItemStack(), stack)) {
                        iter.remove();
                        return new Object[] { "Removed filter." };
                    }
                }
                return new Object[] { "Couldn't find filter." };
            }
            else if (method == 5) {
                if (arguments.length != 2 || !(arguments[0] instanceof String) || !(arguments[1] instanceof String)) {
                    return new Object[] { "Invalid parameters." };
                }
                final TOreDictFilter filter3 = new TOreDictFilter();
                filter3.setOreDictName((String)arguments[0]);
                filter3.color = EnumColor.getFromDyeName((String)arguments[1]);
                this.filters.add(filter3);
                return new Object[] { "Added filter." };
            }
            else if (method == 6) {
                if (arguments.length != 1 || !(arguments[0] instanceof String)) {
                    return new Object[] { "Invalid parameters." };
                }
                final String ore = (String)arguments[0];
                final Iterator<TransporterFilter> iter = this.filters.iterator();
                while (iter.hasNext()) {
                    final TransporterFilter filter2 = iter.next();
                    if (filter2 instanceof TOreDictFilter && ((TOreDictFilter)filter2).getOreDictName().equals(ore)) {
                        iter.remove();
                        return new Object[] { "Removed filter." };
                    }
                }
                return new Object[] { "Couldn't find filter." };
            }
            else if (method == 7) {
                if (!(arguments[0] instanceof Boolean)) {
                    return new Object[] { "Invalid parameters." };
                }
                this.singleItem = (boolean)arguments[0];
                return new Object[] { "Single-item mode set to " + this.singleItem };
            }
        }
        for (final EntityPlayer player : this.playersUsing) {
            Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(this, this.getGenericPacket(new TileNetworkList())), (EntityPlayerMP)player);
        }
        return null;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.CONFIG_CARD_CAPABILITY || capability == Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.CONFIG_CARD_CAPABILITY || capability == Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY) {
            return (T)this;
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side != null && side != this.facing && side != this.facing.func_176734_d();
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
    }
    
    @Override
    public int getRedstoneLevel() {
        return this.isActive ? 15 : 0;
    }
    
    private class StrictFilterFinder extends Finder
    {
        @Override
        public boolean modifies(final ItemStack stack) {
            for (final TransporterFilter filter : TileEntityLogisticalSorter.this.filters) {
                if (filter.canFilter(stack, false) && !filter.allowDefault) {
                    return false;
                }
            }
            return true;
        }
    }
}
