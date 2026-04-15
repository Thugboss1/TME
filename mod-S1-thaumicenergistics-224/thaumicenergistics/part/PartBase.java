// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import net.minecraftforge.items.IItemHandler;
import appeng.api.config.Upgrades;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.me.GridAccessException;
import appeng.api.networking.IGridHost;
import thaumicenergistics.integration.appeng.grid.GridUtil;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.BusSupport;
import java.util.Random;
import net.minecraft.world.World;
import appeng.api.util.AECableType;
import thaumicenergistics.util.ItemHandlerUtil;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import appeng.api.networking.IGridBlock;
import appeng.api.AEApi;
import thaumicenergistics.util.ForgeUtil;
import net.minecraft.entity.Entity;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import appeng.api.parts.PartItemStack;
import appeng.api.util.DimensionalCoord;
import thaumicenergistics.integration.appeng.util.ThEActionSource;
import appeng.api.networking.security.IActionSource;
import appeng.api.util.AEPartLocation;
import thaumicenergistics.item.ItemPartBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import appeng.api.networking.IGridNode;
import thaumicenergistics.integration.appeng.grid.ThEGridBlock;
import appeng.api.implementations.IPowerChannelState;
import appeng.api.networking.security.IActionHost;
import appeng.api.implementations.IUpgradeableHost;
import thaumicenergistics.integration.appeng.grid.IThEGridHost;
import appeng.api.parts.IPart;

public abstract class PartBase implements IPart, IThEGridHost, IUpgradeableHost, IActionHost, IPowerChannelState
{
    protected ThEGridBlock gridBlock;
    protected IGridNode gridNode;
    protected IPartHost host;
    protected TileEntity hostTile;
    protected EntityPlayer owner;
    protected ItemPartBase item;
    public AEPartLocation side;
    public IActionSource source;
    protected boolean isPowered;
    protected boolean isActive;
    
    public PartBase(final ItemPartBase item) {
        this.item = item;
        this.source = (IActionSource)new ThEActionSource((IActionHost)this);
    }
    
    public boolean canWork() {
        return false;
    }
    
    public double getIdlePowerUsage() {
        return 0.0;
    }
    
    public DimensionalCoord getLocation() {
        if (this.hostTile != null && this.hostTile.func_145830_o() && this.hostTile.func_145831_w().field_73011_w != null) {
            return new DimensionalCoord(this.hostTile.func_145831_w(), this.hostTile.func_174877_v());
        }
        return null;
    }
    
    public ItemStack getItemStack(final PartItemStack type) {
        return new ItemStack((Item)this.item);
    }
    
    public boolean requireDynamicRender() {
        return false;
    }
    
    public boolean isSolid() {
        return false;
    }
    
    public boolean canConnectRedstone() {
        return false;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        if (this.gridNode != null) {
            this.gridNode.saveToNBT("part", nbt);
        }
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        if (this.gridNode != null) {
            this.gridNode.loadFromNBT("part", nbt);
        }
    }
    
    public int getLightLevel() {
        return 0;
    }
    
    public boolean isLadder(final EntityLivingBase entityLivingBase) {
        return false;
    }
    
    public void onNeighborChanged(final IBlockAccess iBlockAccess, final BlockPos blockPos, final BlockPos blockPos1) {
    }
    
    public int isProvidingStrongPower() {
        return 0;
    }
    
    public int isProvidingWeakPower() {
        return 0;
    }
    
    public void writeToStream(final ByteBuf buf) {
        buf.writeBoolean(this.isActive());
        buf.writeBoolean(this.isPowered());
    }
    
    public boolean readFromStream(final ByteBuf buf) {
        this.isActive = buf.readBoolean();
        this.isPowered = buf.readBoolean();
        return true;
    }
    
    public IGridNode getGridNode() {
        return this.gridNode;
    }
    
    public void onEntityCollision(final Entity entity) {
    }
    
    public void removeFromWorld() {
        if (this.gridNode != null) {
            this.gridNode.destroy();
        }
    }
    
    public void addToWorld() {
        if (ForgeUtil.isClient()) {
            return;
        }
        this.gridBlock = new ThEGridBlock(this);
        this.gridNode = AEApi.instance().grid().createGridNode((IGridBlock)this.gridBlock);
        if (this.owner != null) {
            this.gridNode.setPlayerID(AEApi.instance().registries().players().getID(this.owner));
        }
        this.gridNode.updateState();
        final BlockPos pos = this.gridBlock.getLocation().getPos();
        this.onNeighborChanged(null, pos, pos.func_177972_a(this.side.getFacing()));
    }
    
    public IGridNode getExternalFacingNode() {
        return null;
    }
    
    public void setPartHostInfo(final AEPartLocation side, final IPartHost host, final TileEntity te) {
        this.side = side;
        this.host = host;
        this.hostTile = te;
    }
    
    public boolean onActivate(final EntityPlayer entityPlayer, final EnumHand enumHand, final Vec3d vec3d) {
        return false;
    }
    
    public boolean onShiftActivate(final EntityPlayer entityPlayer, final EnumHand enumHand, final Vec3d vec3d) {
        return false;
    }
    
    public void getDrops(final List<ItemStack> list, final boolean b) {
        ItemHandlerUtil.getInventoryAsList(this.getInventoryByName("upgrades"), list);
    }
    
    public float getCableConnectionLength(final AECableType aeCableType) {
        return 3.0f;
    }
    
    public void randomDisplayTick(final World world, final BlockPos blockPos, final Random random) {
    }
    
    public void onPlacement(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final AEPartLocation side) {
        this.owner = player;
    }
    
    public boolean canBePlacedOn(final BusSupport busSupport) {
        return busSupport == BusSupport.CABLE;
    }
    
    public void getBoxes(final IPartCollisionHelper box) {
        box.addBox(4.0, 4.0, 12.0, 12.0, 12.0, 14.0);
        box.addBox(6.0, 6.0, 11.0, 10.0, 10.0, 12.0);
    }
    
    @Nullable
    public IGridNode getGridNode(@Nonnull final AEPartLocation dir) {
        return this.gridNode;
    }
    
    @Nonnull
    public AECableType getCableConnectionType(@Nonnull final AEPartLocation dir) {
        return AECableType.GLASS;
    }
    
    public void securityBreak() {
    }
    
    public boolean isPowered() {
        return this.isPowered;
    }
    
    public boolean isActive() {
        return (this.gridNode != null) ? this.gridNode.isActive() : this.isActive;
    }
    
    @Nonnull
    public IGridNode getActionableNode() {
        return this.gridNode;
    }
    
    @MENetworkEventSubscribe
    public void updatePowerStatus(final MENetworkPowerStatusChange event) {
        try {
            this.isPowered = GridUtil.getEnergyGrid((IGridHost)this).isNetworkPowered();
        }
        catch (final GridAccessException e) {
            this.isPowered = false;
        }
    }
    
    public void gridChanged() {
    }
    
    public int getInstalledUpgrades(final Upgrades u) {
        return 0;
    }
    
    public TileEntity getTile() {
        return this.hostTile;
    }
    
    public IItemHandler getInventoryByName(final String name) {
        return null;
    }
}
