// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.PacketHandler;
import mekanism.common.content.filter.IFilter;
import java.util.Arrays;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.ItemDataUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.InventoryUtils;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import mekanism.common.util.StackUtils;
import net.minecraftforge.oredict.OreDictionary;
import mekanism.common.OreDictCache;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.HashList;
import java.util.List;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.ISustainedData;
import mekanism.api.IConfigCardAccess;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityOredictionificator extends TileEntityContainerBlock implements IRedstoneControl, IConfigCardAccess.ISpecialConfigData, ISustainedData, ISecurityTile
{
    public static final int MAX_LENGTH = 24;
    private static final int[] SLOTS;
    public static List<String> possibleFilters;
    public HashList<OredictionificatorFilter> filters;
    public RedstoneControl controlType;
    public boolean didProcess;
    public TileComponentSecurity securityComponent;
    
    public TileEntityOredictionificator() {
        super(BlockStateMachine.MachineType.OREDICTIONIFICATOR.getBlockName());
        this.filters = new HashList<OredictionificatorFilter>();
        this.controlType = RedstoneControl.DISABLED;
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.doAutoSync = false;
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.playersUsing.size() > 0) {
                for (final EntityPlayer player : this.playersUsing) {
                    Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(this, this.getGenericPacket(new TileNetworkList())), (EntityPlayerMP)player);
                }
            }
            this.didProcess = false;
            final ItemStack inputStack = (ItemStack)this.inventory.get(0);
            if (MekanismUtils.canFunction(this) && !inputStack.func_190926_b() && this.getValidName(inputStack) != null) {
                final ItemStack result = this.getResult(inputStack);
                if (!result.func_190926_b()) {
                    final ItemStack outputStack = (ItemStack)this.inventory.get(1);
                    if (outputStack.func_190926_b()) {
                        inputStack.func_190918_g(1);
                        if (inputStack.func_190916_E() <= 0) {
                            this.inventory.set(0, (Object)ItemStack.field_190927_a);
                        }
                        this.inventory.set(1, (Object)result);
                        this.didProcess = true;
                    }
                    else if (ItemHandlerHelper.canItemStacksStack(outputStack, result) && outputStack.func_190916_E() < outputStack.func_77976_d()) {
                        inputStack.func_190918_g(1);
                        if (inputStack.func_190916_E() <= 0) {
                            this.inventory.set(0, (Object)ItemStack.field_190927_a);
                        }
                        outputStack.func_190917_f(1);
                        this.didProcess = true;
                    }
                    this.func_70296_d();
                }
            }
        }
    }
    
    public String getValidName(final ItemStack stack) {
        final List<String> def = OreDictCache.getOreDictName(stack);
        for (final String s : def) {
            for (final String pre : TileEntityOredictionificator.possibleFilters) {
                if (s.startsWith(pre)) {
                    return s;
                }
            }
        }
        return null;
    }
    
    public ItemStack getResult(final ItemStack stack) {
        final String s = this.getValidName(stack);
        if (s == null) {
            return ItemStack.field_190927_a;
        }
        final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(s, false);
        for (final OredictionificatorFilter filter : this.filters) {
            if (filter.filter.equals(s)) {
                if (ores.size() - 1 >= filter.index) {
                    return StackUtils.size(ores.get(filter.index), 1);
                }
                return ItemStack.field_190927_a;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side != this.facing) {
            return TileEntityOredictionificator.SLOTS;
        }
        return InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return slotID == 1;
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        return slotID == 0 && !this.getResult(itemstack).func_190926_b();
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        final NBTTagList filterTags = new NBTTagList();
        for (final OredictionificatorFilter filter : this.filters) {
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
        if (nbtTags.func_74764_b("filters")) {
            final NBTTagList tagList = nbtTags.func_150295_c("filters", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.filters.add(OredictionificatorFilter.readFromNBT(tagList.func_150305_b(i)));
            }
        }
        if (this.facing.func_176740_k() == EnumFacing.Axis.Y) {
            this.facing = EnumFacing.NORTH;
        }
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                this.controlType = RedstoneControl.values()[dataStream.readInt()];
                this.didProcess = dataStream.readBoolean();
                this.filters.clear();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    this.filters.add(OredictionificatorFilter.readFromPacket(dataStream));
                }
            }
            else if (type == 1) {
                this.controlType = RedstoneControl.values()[dataStream.readInt()];
                this.didProcess = dataStream.readBoolean();
            }
            else if (type == 2) {
                this.filters.clear();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    this.filters.add(OredictionificatorFilter.readFromPacket(dataStream));
                }
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)0);
        data.add((Object)this.controlType.ordinal());
        data.add((Object)this.didProcess);
        data.add((Object)this.filters.size());
        for (final OredictionificatorFilter filter : this.filters) {
            filter.write(data);
        }
        return data;
    }
    
    public TileNetworkList getGenericPacket(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)1);
        data.add((Object)this.controlType.ordinal());
        data.add((Object)this.didProcess);
        return data;
    }
    
    public TileNetworkList getFilterPacket(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)2);
        data.add((Object)this.filters.size());
        for (final OredictionificatorFilter filter : this.filters) {
            filter.write(data);
        }
        return data;
    }
    
    @Override
    public void func_174889_b(@Nonnull final EntityPlayer player) {
        if (!this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendUpdatePacket(this);
        }
    }
    
    @Override
    public NBTTagCompound getConfigurationData(final NBTTagCompound nbtTags) {
        final NBTTagList filterTags = new NBTTagList();
        for (final OredictionificatorFilter filter : this.filters) {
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
        if (nbtTags.func_74764_b("filters")) {
            final NBTTagList tagList = nbtTags.func_150295_c("filters", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.filters.add(OredictionificatorFilter.readFromNBT(tagList.func_150305_b(i)));
            }
        }
    }
    
    @Override
    public String getDataType() {
        return this.func_145838_q().func_149739_a() + "." + this.fullName + ".name";
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        ItemDataUtils.setBoolean(itemStack, "hasOredictionificatorConfig", true);
        final NBTTagList filterTags = new NBTTagList();
        for (final OredictionificatorFilter filter : this.filters) {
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
        if (ItemDataUtils.hasData(itemStack, "hasOredictionificatorConfig") && ItemDataUtils.hasData(itemStack, "filters")) {
            final NBTTagList tagList = ItemDataUtils.getList(itemStack, "filters");
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.filters.add(OredictionificatorFilter.readFromNBT(tagList.func_150305_b(i)));
            }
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
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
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
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side == this.facing;
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    static {
        SLOTS = new int[] { 0, 1 };
        TileEntityOredictionificator.possibleFilters = Arrays.asList("ingot", "ore", "dust", "nugget");
    }
    
    public static class OredictionificatorFilter implements IFilter
    {
        public String filter;
        public int index;
        
        public static OredictionificatorFilter readFromNBT(final NBTTagCompound nbtTags) {
            final OredictionificatorFilter filter = new OredictionificatorFilter();
            filter.read(nbtTags);
            return filter;
        }
        
        public static OredictionificatorFilter readFromPacket(final ByteBuf dataStream) {
            final OredictionificatorFilter filter = new OredictionificatorFilter();
            filter.read(dataStream);
            return filter;
        }
        
        public void write(final NBTTagCompound nbtTags) {
            nbtTags.func_74778_a("filter", this.filter);
            nbtTags.func_74768_a("index", this.index);
        }
        
        protected void read(final NBTTagCompound nbtTags) {
            this.filter = nbtTags.func_74779_i("filter");
            this.index = nbtTags.func_74762_e("index");
        }
        
        public void write(final TileNetworkList data) {
            data.add((Object)this.filter);
            data.add((Object)this.index);
        }
        
        protected void read(final ByteBuf dataStream) {
            this.filter = PacketHandler.readString(dataStream);
            this.index = dataStream.readInt();
        }
        
        public OredictionificatorFilter clone() {
            final OredictionificatorFilter newFilter = new OredictionificatorFilter();
            newFilter.filter = this.filter;
            newFilter.index = this.index;
            return newFilter;
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.filter.hashCode();
            return code;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof OredictionificatorFilter && ((OredictionificatorFilter)obj).filter.equals(this.filter);
        }
    }
}
