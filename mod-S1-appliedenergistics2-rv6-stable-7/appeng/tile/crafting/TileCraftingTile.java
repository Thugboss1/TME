// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.crafting;

import java.util.Iterator;
import appeng.api.storage.IMEInventory;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.channels.IItemStorageChannel;
import java.util.List;
import java.util.Collections;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import appeng.api.networking.IGridHost;
import java.util.LinkedList;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.cluster.IAECluster;
import appeng.util.Platform;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import appeng.api.util.WorldCoord;
import appeng.block.crafting.BlockCraftingUnit;
import appeng.api.AEApi;
import java.util.Optional;
import net.minecraft.item.ItemStack;
import appeng.me.helpers.IGridProxyable;
import appeng.me.helpers.AENetworkProxyMultiblock;
import appeng.me.helpers.AENetworkProxy;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.GridFlags;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import net.minecraft.nbt.NBTTagCompound;
import appeng.me.cluster.implementations.CraftingCPUCalculator;
import appeng.api.implementations.IPowerChannelState;
import appeng.me.cluster.IAEMultiBlock;
import appeng.tile.grid.AENetworkTile;

public class TileCraftingTile extends AENetworkTile implements IAEMultiBlock, IPowerChannelState
{
    private final CraftingCPUCalculator calc;
    private NBTTagCompound previousState;
    private boolean isCoreBlock;
    private CraftingCPUCluster cluster;
    
    public TileCraftingTile() {
        this.calc = new CraftingCPUCalculator(this);
        this.previousState = null;
        this.isCoreBlock = false;
        this.getProxy().setFlags(GridFlags.MULTIBLOCK, GridFlags.REQUIRE_CHANNEL);
        this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
    }
    
    @Override
    protected AENetworkProxy createProxy() {
        return new AENetworkProxyMultiblock(this, "proxy", this.getItemFromTile(this), true);
    }
    
    @Override
    protected ItemStack getItemFromTile(final Object obj) {
        Optional<ItemStack> is = Optional.empty();
        if (((TileCraftingTile)obj).isAccelerator()) {
            is = AEApi.instance().definitions().blocks().craftingAccelerator().maybeStack(1);
        }
        else {
            is = AEApi.instance().definitions().blocks().craftingUnit().maybeStack(1);
        }
        return is.orElseGet(() -> super.getItemFromTile(obj));
    }
    
    @Override
    public boolean canBeRotated() {
        return true;
    }
    
    @Override
    public void setName(final String name) {
        super.setName(name);
        if (this.cluster != null) {
            this.cluster.updateName();
        }
    }
    
    public boolean isAccelerator() {
        if (this.field_145850_b == null) {
            return false;
        }
        final BlockCraftingUnit unit = (BlockCraftingUnit)this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c();
        return unit.type == BlockCraftingUnit.CraftingUnitType.ACCELERATOR;
    }
    
    @Override
    public void onReady() {
        super.onReady();
        this.getProxy().setVisualRepresentation(this.getItemFromTile(this));
        this.updateMultiBlock();
    }
    
    public void updateMultiBlock() {
        this.calc.calculateMultiblock(this.field_145850_b, this.getLocation());
    }
    
    public void updateStatus(final CraftingCPUCluster c) {
        if (this.cluster != null && this.cluster != c) {
            this.cluster.breakCluster();
        }
        this.cluster = c;
        this.updateMeta(true);
    }
    
    public void updateMeta(final boolean updateFormed) {
        if (this.field_145850_b == null || this.notLoaded() || this.func_145837_r()) {
            return;
        }
        final boolean formed = this.isFormed();
        boolean power = false;
        if (this.getProxy().isReady()) {
            power = this.getProxy().isActive();
        }
        final IBlockState current = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (current.func_177230_c() instanceof BlockCraftingUnit) {
            final IBlockState newState = current.func_177226_a((IProperty)BlockCraftingUnit.POWERED, (Comparable)power).func_177226_a((IProperty)BlockCraftingUnit.FORMED, (Comparable)formed);
            if (current != newState) {
                this.field_145850_b.func_180501_a(this.field_174879_c, newState, 2);
            }
        }
        if (updateFormed) {
            if (formed) {
                this.getProxy().setValidSides(EnumSet.allOf(EnumFacing.class));
            }
            else {
                this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
            }
        }
    }
    
    public boolean isFormed() {
        if (Platform.isClient()) {
            return (boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)BlockCraftingUnit.FORMED);
        }
        return this.cluster != null;
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74757_a("core", this.isCoreBlock());
        if (this.isCoreBlock() && this.cluster != null) {
            this.cluster.writeToNBT(data);
        }
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.setCoreBlock(data.func_74767_n("core"));
        if (this.isCoreBlock()) {
            if (this.cluster != null) {
                this.cluster.readFromNBT(data);
            }
            else {
                this.setPreviousState(data.func_74737_b());
            }
        }
    }
    
    @Override
    public void disconnect(final boolean update) {
        if (this.cluster != null) {
            this.cluster.destroy();
            if (update) {
                this.updateMeta(true);
            }
        }
    }
    
    @Override
    public IAECluster getCluster() {
        return this.cluster;
    }
    
    @Override
    public boolean isValid() {
        return true;
    }
    
    @MENetworkEventSubscribe
    public void onPowerStateChange(final MENetworkChannelsChanged ev) {
        this.updateMeta(false);
    }
    
    @MENetworkEventSubscribe
    public void onPowerStateChange(final MENetworkPowerStatusChange ev) {
        this.updateMeta(false);
    }
    
    public boolean isStatus() {
        return false;
    }
    
    public boolean isStorage() {
        return false;
    }
    
    public int getStorageBytes() {
        return 0;
    }
    
    public void breakCluster() {
        if (this.cluster != null) {
            this.cluster.cancel();
            final IMEInventory<IAEItemStack> inv = this.cluster.getInventory();
            final LinkedList<WorldCoord> places = new LinkedList<WorldCoord>();
            final Iterator<IGridHost> i = this.cluster.getTiles();
            while (i.hasNext()) {
                final IGridHost h = i.next();
                if (h == this) {
                    places.add(new WorldCoord(this));
                }
                else {
                    final TileEntity te = (TileEntity)h;
                    for (final AEPartLocation d : AEPartLocation.SIDE_LOCATIONS) {
                        final WorldCoord wc = new WorldCoord(te);
                        wc.add(d, 1);
                        if (this.field_145850_b.func_175623_d(wc.getPos())) {
                            places.add(wc);
                        }
                    }
                }
            }
            Collections.shuffle(places);
            if (places.isEmpty()) {
                throw new IllegalStateException(this.cluster + " does not contain any kind of blocks, which were destroyed.");
            }
            for (IAEItemStack ais : inv.getAvailableItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList())) {
                ais = ais.copy();
                ais.setStackSize(ais.getDefinition().func_77976_d());
                while (true) {
                    final IAEItemStack g = inv.extractItems(ais.copy(), Actionable.MODULATE, this.cluster.getActionSource());
                    if (g == null) {
                        break;
                    }
                    final WorldCoord wc2 = places.poll();
                    places.add(wc2);
                    Platform.spawnDrops(this.field_145850_b, wc2.getPos(), Collections.singletonList(g.createItemStack()));
                }
            }
            this.cluster.destroy();
        }
    }
    
    @Override
    public boolean isPowered() {
        if (Platform.isClient()) {
            return (boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)BlockCraftingUnit.POWERED);
        }
        return this.getProxy().isActive();
    }
    
    @Override
    public boolean isActive() {
        if (Platform.isServer()) {
            return this.getProxy().isActive();
        }
        return this.isPowered() && this.isFormed();
    }
    
    public boolean isCoreBlock() {
        return this.isCoreBlock;
    }
    
    public void setCoreBlock(final boolean isCoreBlock) {
        this.isCoreBlock = isCoreBlock;
    }
    
    public NBTTagCompound getPreviousState() {
        return this.previousState;
    }
    
    public void setPreviousState(final NBTTagCompound previousState) {
        this.previousState = previousState;
    }
}
