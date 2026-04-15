// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import appeng.api.parts.BusSupport;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import java.util.Optional;
import appeng.api.definitions.IDefinitions;
import appeng.api.implementations.items.MemoryCardMessages;
import appeng.api.AEApi;
import appeng.api.implementations.items.IMemoryCard;
import net.minecraft.entity.player.EntityPlayer;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.helpers.IPriorityHost;
import appeng.util.SettingsFrom;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.parts.PartItemStack;
import net.minecraft.crash.CrashReportCategory;
import appeng.api.util.DimensionalCoord;
import appeng.api.config.Upgrades;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.util.AEColor;
import java.util.List;
import appeng.util.Platform;
import java.util.ArrayList;
import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.items.parts.ItemPart;
import appeng.items.parts.PartType;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.parts.networking.PartCable;
import com.google.common.base.Preconditions;
import appeng.api.util.AEPartLocation;
import appeng.api.parts.IPartHost;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import appeng.me.helpers.AENetworkProxy;
import appeng.helpers.ICustomNameObject;
import appeng.api.implementations.IUpgradeableHost;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.IGridProxyable;
import appeng.api.parts.IPart;

public abstract class AEBasePart implements IPart, IGridProxyable, IActionHost, IUpgradeableHost, ICustomNameObject
{
    private final AENetworkProxy proxy;
    private final ItemStack is;
    private TileEntity tile;
    private IPartHost host;
    private AEPartLocation side;
    
    public AEBasePart(final ItemStack is) {
        this.tile = null;
        this.host = null;
        this.side = null;
        Preconditions.checkNotNull((Object)is);
        this.is = is;
        (this.proxy = new AENetworkProxy(this, "part", is, this instanceof PartCable)).setValidSides(EnumSet.noneOf(EnumFacing.class));
    }
    
    public IPartHost getHost() {
        return this.host;
    }
    
    public PartType getType() {
        return ItemPart.instance.getTypeByStack(this.is);
    }
    
    @Override
    public IGridNode getGridNode(final AEPartLocation dir) {
        return this.proxy.getNode();
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.GLASS;
    }
    
    @Override
    public void securityBreak() {
        if (this.getItemStack().func_190916_E() > 0 && this.getGridNode() != null) {
            final List<ItemStack> items = new ArrayList<ItemStack>();
            items.add(this.is.func_77946_l());
            this.host.removePart(this.side, false);
            Platform.spawnDrops(this.tile.func_145831_w(), this.tile.func_174877_v(), items);
            this.is.func_190920_e(0);
        }
    }
    
    protected AEColor getColor() {
        if (this.host == null) {
            return AEColor.TRANSPARENT;
        }
        return this.host.getColor();
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return 0;
    }
    
    @Override
    public TileEntity getTile() {
        return this.tile;
    }
    
    @Override
    public AENetworkProxy getProxy() {
        return this.proxy;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this.tile);
    }
    
    @Override
    public void gridChanged() {
    }
    
    @Override
    public IGridNode getActionableNode() {
        return this.proxy.getNode();
    }
    
    public void saveChanges() {
        this.host.markForSave();
    }
    
    @Override
    public String getCustomInventoryName() {
        return this.getItemStack().func_82833_r();
    }
    
    @Override
    public boolean hasCustomInventoryName() {
        return this.getItemStack().func_82837_s();
    }
    
    public void addEntityCrashInfo(final CrashReportCategory crashreportcategory) {
        crashreportcategory.func_71507_a("Part Side", (Object)this.getSide());
    }
    
    @Override
    public ItemStack getItemStack(final PartItemStack type) {
        if (type == PartItemStack.NETWORK) {
            final ItemStack copy = this.is.func_77946_l();
            copy.func_77982_d((NBTTagCompound)null);
            return copy;
        }
        return this.is;
    }
    
    @Override
    public boolean isSolid() {
        return false;
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
    }
    
    @Override
    public boolean canConnectRedstone() {
        return false;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        this.proxy.readFromNBT(data);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        this.proxy.writeToNBT(data);
    }
    
    @Override
    public int isProvidingStrongPower() {
        return 0;
    }
    
    @Override
    public int isProvidingWeakPower() {
        return 0;
    }
    
    @Override
    public void writeToStream(final ByteBuf data) throws IOException {
    }
    
    @Override
    public boolean readFromStream(final ByteBuf data) throws IOException {
        return false;
    }
    
    @Override
    public IGridNode getGridNode() {
        return this.proxy.getNode();
    }
    
    @Override
    public void onEntityCollision(final Entity entity) {
    }
    
    @Override
    public void removeFromWorld() {
        this.proxy.invalidate();
    }
    
    @Override
    public void addToWorld() {
        this.proxy.onReady();
    }
    
    @Override
    public void setPartHostInfo(final AEPartLocation side, final IPartHost host, final TileEntity tile) {
        this.setSide(side);
        this.tile = tile;
        this.host = host;
    }
    
    @Override
    public IGridNode getExternalFacingNode() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void randomDisplayTick(final World world, final BlockPos pos, final Random r) {
    }
    
    @Override
    public int getLightLevel() {
        return 0;
    }
    
    @Override
    public void getDrops(final List<ItemStack> drops, final boolean wrenched) {
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 3.0f;
    }
    
    @Override
    public boolean isLadder(final EntityLivingBase entity) {
        return false;
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return null;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        return null;
    }
    
    private void uploadSettings(final SettingsFrom from, final NBTTagCompound compound) {
        if (compound != null) {
            final IConfigManager cm = this.getConfigManager();
            if (cm != null) {
                cm.readFromNBT(compound);
            }
        }
        if (this instanceof IPriorityHost) {
            final IPriorityHost pHost = (IPriorityHost)this;
            pHost.setPriority(compound.func_74762_e("priority"));
        }
        final IItemHandler inv = this.getInventoryByName("config");
        if (inv instanceof AppEngInternalAEInventory) {
            final AppEngInternalAEInventory target = (AppEngInternalAEInventory)inv;
            final AppEngInternalAEInventory tmp = new AppEngInternalAEInventory(null, target.getSlots());
            tmp.readFromNBT(compound, "config");
            for (int x = 0; x < tmp.getSlots(); ++x) {
                target.setStackInSlot(x, tmp.getStackInSlot(x));
            }
        }
    }
    
    private NBTTagCompound downloadSettings(final SettingsFrom from) {
        final NBTTagCompound output = new NBTTagCompound();
        final IConfigManager cm = this.getConfigManager();
        if (cm != null) {
            cm.writeToNBT(output);
        }
        if (this instanceof IPriorityHost) {
            final IPriorityHost pHost = (IPriorityHost)this;
            output.func_74768_a("priority", pHost.getPriority());
        }
        final IItemHandler inv = this.getInventoryByName("config");
        if (inv instanceof AppEngInternalAEInventory) {
            ((AppEngInternalAEInventory)inv).writeToNBT(output, "config");
        }
        return output.func_82582_d() ? null : output;
    }
    
    public boolean useStandardMemoryCard() {
        return true;
    }
    
    private boolean useMemoryCard(final EntityPlayer player) {
        final ItemStack memCardIS = player.field_71071_by.func_70448_g();
        if (!memCardIS.func_190926_b() && this.useStandardMemoryCard() && memCardIS.func_77973_b() instanceof IMemoryCard) {
            final IMemoryCard memoryCard = (IMemoryCard)memCardIS.func_77973_b();
            ItemStack is = this.getItemStack(PartItemStack.NETWORK);
            final IDefinitions definitions = AEApi.instance().definitions();
            if (definitions.parts().iface().isSameAs(is)) {
                final Optional<ItemStack> iface = definitions.blocks().iface().maybeStack(1);
                if (iface.isPresent()) {
                    is = iface.get();
                }
            }
            final String name = is.func_77977_a();
            if (player.func_70093_af()) {
                final NBTTagCompound data = this.downloadSettings(SettingsFrom.MEMORY_CARD);
                if (data != null) {
                    memoryCard.setMemoryCardContents(memCardIS, name, data);
                    memoryCard.notifyUser(player, MemoryCardMessages.SETTINGS_SAVED);
                }
            }
            else {
                final String storedName = memoryCard.getSettingsName(memCardIS);
                final NBTTagCompound data2 = memoryCard.getData(memCardIS);
                if (name.equals(storedName)) {
                    this.uploadSettings(SettingsFrom.MEMORY_CARD, data2);
                    memoryCard.notifyUser(player, MemoryCardMessages.SETTINGS_LOADED);
                }
                else {
                    memoryCard.notifyUser(player, MemoryCardMessages.INVALID_MACHINE);
                }
            }
            return true;
        }
        return false;
    }
    
    @Override
    public final boolean onActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return this.useMemoryCard(player) || this.onPartActivate(player, hand, pos);
    }
    
    @Override
    public final boolean onShiftActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return this.useMemoryCard(player) || this.onPartShiftActivate(player, hand, pos);
    }
    
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return false;
    }
    
    public boolean onPartShiftActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return false;
    }
    
    @Override
    public void onPlacement(final EntityPlayer player, final EnumHand hand, final ItemStack held, final AEPartLocation side) {
        this.proxy.setOwner(player);
    }
    
    @Override
    public boolean canBePlacedOn(final BusSupport what) {
        return what == BusSupport.CABLE;
    }
    
    @Override
    public boolean requireDynamicRender() {
        return false;
    }
    
    public AEPartLocation getSide() {
        return this.side;
    }
    
    private void setSide(final AEPartLocation side) {
        this.side = side;
    }
    
    public ItemStack getItemStack() {
        return this.is;
    }
}
