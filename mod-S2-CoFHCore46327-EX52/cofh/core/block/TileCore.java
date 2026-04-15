// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.world.EnumSkyBlock;
import net.minecraftforge.fml.relauncher.Side;
import cofh.core.network.PacketTile;
import cofh.core.network.PacketTileInfo;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import cofh.core.network.PacketHandler;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import cofh.core.util.RegistrySocial;
import cofh.core.util.helpers.SecurityHelper;
import cofh.core.util.CoreUtils;
import cofh.core.init.CoreProps;
import cofh.api.core.ISecurable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.block.state.IBlockState;
import cofh.core.network.ITileInfoPacketHandler;
import net.minecraft.tileentity.TileEntity;

public abstract class TileCore extends TileEntity implements ITileInfoPacketHandler
{
    public void blockBroken() {
    }
    
    public void blockDismantled() {
        this.blockBroken();
    }
    
    public void blockPlaced() {
    }
    
    public void callBlockUpdate() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
    }
    
    public void callNeighborStateChange() {
        this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), false);
    }
    
    public void callNeighborTileChange() {
        this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
    }
    
    public void markChunkDirty() {
        this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
    }
    
    public void onChunkUnload() {
        if (!this.field_145846_f) {
            this.func_145843_s();
        }
    }
    
    public void onLoad() {
        if (ServerHelper.isClientWorld(this.field_145850_b) && !this.hasClientUpdate()) {
            this.field_145850_b.field_175730_i.remove(this);
        }
        this.func_145829_t();
    }
    
    public void onNeighborBlockChange() {
    }
    
    public void onNeighborTileChange(final BlockPos pos) {
    }
    
    public boolean canPlayerAccess(final EntityPlayer player) {
        if (!(this instanceof ISecurable)) {
            return true;
        }
        final ISecurable.AccessMode access = ((ISecurable)this).getAccess();
        final String name = player.func_70005_c_();
        if (access.isPublic() || (CoreProps.enableOpSecureAccess && CoreUtils.isOp(name))) {
            return true;
        }
        final GameProfile profile = ((ISecurable)this).getOwner();
        final UUID ownerID = profile.getId();
        if (SecurityHelper.isDefaultUUID(ownerID)) {
            return true;
        }
        final UUID otherID = SecurityHelper.getID(player);
        return ownerID.equals(otherID) || (access.isFriendsOnly() && RegistrySocial.playerHasAccess(name, profile));
    }
    
    public boolean canPlayerDismantle(final EntityPlayer player) {
        return true;
    }
    
    public boolean hasClientUpdate() {
        return false;
    }
    
    public boolean isUsable(final EntityPlayer player) {
        return player.func_174818_b(this.field_174879_c) <= 64.0 && this.field_145850_b.func_175625_s(this.field_174879_c) == this;
    }
    
    public boolean onWrench(final EntityPlayer player, final EnumFacing side) {
        return false;
    }
    
    public int getComparatorInputOverride() {
        return 0;
    }
    
    public int getLightValue() {
        return 0;
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state;
    }
    
    protected final boolean timeCheck() {
        return this.field_145850_b.func_82737_E() % 32L == 0L;
    }
    
    protected final boolean timeCheckHalf() {
        return this.field_145850_b.func_82737_E() % 16L == 0L;
    }
    
    protected final boolean timeCheckQuarter() {
        return this.field_145850_b.func_82737_E() % 8L == 0L;
    }
    
    protected final boolean timeCheckEighth() {
        return this.field_145850_b.func_82737_E() % 4L == 0L;
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return PacketHandler.toTilePacket(this.getTilePacket(), this.func_174877_v());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        PacketHandler.handleNBTPacket(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        return PacketHandler.toNBTTag(this.getTilePacket(), super.func_189517_E_());
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        PacketHandler.handleNBTPacket(tag);
    }
    
    public PacketBase getAccessPacket() {
        final PacketBase payload = PacketTileInfo.newPacket(this);
        payload.addByte(TilePacketID.C_ACCESS.ordinal());
        return payload;
    }
    
    public PacketBase getConfigPacket() {
        final PacketBase payload = PacketTileInfo.newPacket(this);
        payload.addByte(TilePacketID.C_CONFIG.ordinal());
        return payload;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = PacketTileInfo.newPacket(this);
        payload.addByte(TilePacketID.C_MODE.ordinal());
        return payload;
    }
    
    protected void handleAccessPacket(final PacketBase payload) {
        this.markChunkDirty();
    }
    
    protected void handleConfigPacket(final PacketBase payload) {
        this.markChunkDirty();
    }
    
    protected void handleModePacket(final PacketBase payload) {
        this.markChunkDirty();
        this.callNeighborTileChange();
    }
    
    public void sendAccessPacket() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            PacketHandler.sendToServer(this.getAccessPacket());
        }
    }
    
    public void sendConfigPacket() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            PacketHandler.sendToServer(this.getConfigPacket());
        }
    }
    
    public void sendModePacket() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            PacketHandler.sendToServer(this.getModePacket());
        }
    }
    
    public PacketBase getFluidPacket() {
        final PacketBase payload = PacketTileInfo.newPacket(this);
        payload.addByte(TilePacketID.S_FLUID.ordinal());
        return payload;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = PacketTileInfo.newPacket(this);
        payload.addByte(TilePacketID.S_GUI.ordinal());
        return payload;
    }
    
    public PacketBase getTilePacket() {
        return new PacketTile(this);
    }
    
    protected void handleFluidPacket(final PacketBase payload) {
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
    }
    
    public void sendFluidPacket() {
        PacketHandler.sendToDimension(this.getFluidPacket(), this.field_145850_b.field_73011_w.getDimension());
    }
    
    public void sendTilePacket(final Side side) {
        if (this.field_145850_b == null) {
            return;
        }
        if (side == Side.CLIENT && ServerHelper.isServerWorld(this.field_145850_b)) {
            PacketHandler.sendToAllAround(this.getTilePacket(), this);
        }
        else if (side == Side.SERVER && ServerHelper.isClientWorld(this.field_145850_b)) {
            PacketHandler.sendToServer(this.getTilePacket());
        }
    }
    
    protected void updateLighting() {
        final int light2 = this.field_145850_b.func_175642_b(EnumSkyBlock.BLOCK, this.field_174879_c);
        final int light3 = this.getLightValue();
        if (light3 != light2 && this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.field_174879_c)) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
        }
    }
    
    public void handleTileInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer thePlayer) {
        switch (TilePacketID.values()[payload.getByte()]) {
            case S_GUI: {
                this.handleGuiPacket(payload);
                return;
            }
            case S_FLUID: {
                this.handleFluidPacket(payload);
                return;
            }
            case C_ACCESS: {
                this.handleAccessPacket(payload);
                return;
            }
            case C_CONFIG: {
                this.handleConfigPacket(payload);
                return;
            }
            case C_MODE: {
                this.handleModePacket(payload);
            }
            default: {}
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return null;
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return null;
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        return null;
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        return null;
    }
    
    public int getInvSlotCount() {
        return 0;
    }
    
    public boolean hasGui() {
        return false;
    }
    
    public boolean hasConfigGui() {
        return false;
    }
    
    public boolean openGui(final EntityPlayer player) {
        return false;
    }
    
    public boolean openConfigGui(final EntityPlayer player) {
        return false;
    }
    
    public void receiveGuiNetworkData(final int id, final int data) {
    }
    
    public void sendGuiNetworkData(final Container container, final IContainerListener player) {
    }
    
    public enum TilePacketID
    {
        C_ACCESS, 
        C_CONFIG, 
        C_MODE, 
        S_FLUID, 
        S_GUI;
    }
}
