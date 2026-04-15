// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile;

import net.minecraft.util.math.RayTraceResult;
import java.util.Map;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.util.EnumFacing;
import com.zeitheron.hammercore.HammerCore;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.internal.PacketSyncSyncableTile;
import com.zeitheron.hammercore.net.HCNet;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandler;
import java.util.Random;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.props.NetPropertyAbstract;
import java.util.List;
import net.minecraft.world.World;
import com.zeitheron.hammercore.net.props.IPropertyChangeHandler;
import net.minecraft.tileentity.TileEntity;

public abstract class TileSyncable extends TileEntity implements IPropertyChangeHandler
{
    protected World readNBT_world;
    private final List<NetPropertyAbstract> properties;
    private NBTTagCompound lastSyncTag;
    protected WorldLocation loc;
    protected Random rand;
    public boolean escapeSyncIfIdentical;
    protected IItemHandler[] itemHandlers;
    
    public TileSyncable() {
        this.properties = new ArrayList<NetPropertyAbstract>();
        this.rand = new Random();
        this.escapeSyncIfIdentical = false;
        this.initProperties();
        this.itemHandlers = new IItemHandler[6];
    }
    
    public void initProperties() {
    }
    
    public Random getRNG() {
        if (this.rand == null) {
            this.rand = new Random();
        }
        return this.rand;
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        this.sync();
    }
    
    public void sync() {
        this.getLocation();
        if (this.escapeSyncIfIdentical) {
            final NBTTagCompound nbt = new NBTTagCompound();
            this.writeNBT(nbt);
            if (this.lastSyncTag != null && this.lastSyncTag.equals((Object)nbt)) {
                return;
            }
            this.lastSyncTag = nbt;
        }
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            HCNet.INSTANCE.sendToAllAround(new PacketSyncSyncableTile(this), this.getSyncPoint(260));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onPreSync(final NBTTagCompound nbt) {
    }
    
    @SideOnly(Side.CLIENT)
    public void onSynced() {
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.func_145839_a(pkt.func_148857_g());
    }
    
    public NetworkRegistry.TargetPoint getSyncPoint(final int range) {
        return new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)range);
    }
    
    public abstract void writeNBT(final NBTTagCompound p0);
    
    public abstract void readNBT(final NBTTagCompound p0);
    
    public final NBTTagCompound func_189515_b(NBTTagCompound nbt) {
        nbt = super.func_189515_b(nbt);
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeNBT(tag);
        nbt.func_74782_a("Tags", (NBTBase)tag);
        if (this instanceof TileSyncableTickable) {
            nbt.func_74768_a("TicksExisted", ((TileSyncableTickable)this).ticksExisted);
        }
        final NBTTagList props = new NBTTagList();
        for (final NetPropertyAbstract prop : this.properties) {
            final NBTTagCompound tag2 = new NBTTagCompound();
            prop.writeToNBT(tag2);
            tag2.func_74778_a("Class", prop.getClass().getName());
            tag2.func_74768_a("Id", this.properties.indexOf(prop));
            props.func_74742_a((NBTBase)tag2);
        }
        nbt.func_74782_a("Properties", (NBTBase)props);
        return nbt;
    }
    
    public final void func_145839_a(final NBTTagCompound nbt) {
        if (this.readNBT_world == null && this.field_145850_b != null) {
            this.readNBT_world = this.field_145850_b;
        }
        super.func_145839_a(nbt);
        if (!nbt.func_150297_b("Tags", 10)) {
            HammerCore.LOG.warn("TileEntity " + this + " tried to load old NBT Key: \"tags\". It is going to be renamed to \"Tags\"!");
        }
        this.readNBT(nbt.func_150297_b("Tags", 10) ? nbt.func_74775_l("Tags") : nbt.func_74775_l("tags"));
        if (this instanceof TileSyncableTickable) {
            ((TileSyncableTickable)this).ticksExisted = nbt.func_74762_e("TicksExisted");
        }
        final NBTTagList props = nbt.func_150295_c("Properties", 10);
        for (int i = 0; i < props.func_74745_c(); ++i) {
            try {
                final NBTTagCompound tag = props.func_150305_b(i);
                final int id = tag.func_74762_e("Id");
                if (this.properties.size() > id) {
                    final NetPropertyAbstract prop = this.properties.get(id);
                    prop.readFromNBT(tag);
                }
            }
            catch (final Throwable t) {}
        }
        this.readNBT_world = null;
    }
    
    public WorldLocation getLocation() {
        if ((this.loc == null && this.field_174879_c != null) || (this.loc != null && this.field_174879_c != null && !this.loc.getPos().equals((Object)this.field_174879_c))) {
            this.loc = new WorldLocation(this.field_145850_b, this.field_174879_c);
        }
        return this.loc;
    }
    
    protected void func_190201_b(final World worldIn) {
        this.readNBT_world = worldIn;
    }
    
    protected IItemHandler createSidedHandler(final EnumFacing side) {
        if (this instanceof ISidedInventory) {
            if (side == null) {
                return null;
            }
            return this.itemHandlers[side.ordinal()] = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, side);
        }
        else {
            if (this instanceof IInventory) {
                final int ord = (side == null) ? 0 : side.ordinal();
                return this.itemHandlers[ord] = (IItemHandler)new InvWrapper((IInventory)this);
            }
            return null;
        }
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && this instanceof IInventory) {
            return (T)this.createSidedHandler(facing);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && this instanceof IInventory) || super.hasCapability((Capability)capability, facing);
    }
    
    public boolean atTickRate(final int rate) {
        return (this.field_145850_b.func_82737_E() + this.field_174879_c.func_177986_g()) % rate == 0L;
    }
    
    public final void tryOpenGui(final EntityPlayer player, final World world) {
        if (!world.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)HammerCore.instance, 0, world, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
        }
    }
    
    public void onPlacedBy(final EntityPlayer player, final EnumHand hand) {
    }
    
    public boolean hasGui() {
        return false;
    }
    
    public Object getServerGuiElement(final EntityPlayer player) {
        return null;
    }
    
    public Object getClientGuiElement(final EntityPlayer player) {
        return null;
    }
    
    public int registerProperty(final NetPropertyAbstract prop) {
        if (this.properties.contains(prop)) {
            return this.properties.indexOf(prop);
        }
        this.properties.add(prop);
        return this.properties.size() - 1;
    }
    
    public void load(final int id, final NBTTagCompound nbt) {
        if (id >= 0 && id < this.properties.size()) {
            this.properties.get(id).readFromNBT(nbt);
        }
    }
    
    public void notifyOfChange(final NetPropertyAbstract prop) {
    }
    
    public void sendChangesToNearby() {
        this.sync();
    }
    
    @SideOnly(Side.CLIENT)
    public String getF3Registry() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void addProperties(final Map<String, Object> properties, final RayTraceResult trace) {
    }
}
