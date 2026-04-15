// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import cofh.thermaldynamics.duct.attachments.cover.CoverHoleRender;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.CCRenderState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.tileentity.TileEntity;
import cofh.core.network.PacketTileInfo;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.core.util.CoreUtils;
import codechicken.lib.vec.Vector3;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import codechicken.lib.vec.Cuboid6;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public abstract class Attachment
{
    public final TileGrid baseTile;
    public final byte side;
    
    public Attachment(final TileGrid tile, final byte side) {
        this.baseTile = tile;
        this.side = side;
    }
    
    public abstract String getName();
    
    public abstract ResourceLocation getId();
    
    public abstract boolean isNode();
    
    @Nonnull
    public abstract BlockDuct.ConnectionType getNeighborType();
    
    public abstract Cuboid6 getCuboid();
    
    public abstract boolean canSend();
    
    public void addCollisionBoxesToList(final AxisAlignedBB entityBox, final List<AxisAlignedBB> list, final Entity entity) {
        final Cuboid6 cuboid6 = this.getCuboid().add(this.baseTile.func_174877_v());
        if (cuboid6.intersects(new Cuboid6(entityBox))) {
            list.add(cuboid6.aabb());
        }
    }
    
    public void addInfo(final List<ITextComponent> info, final EntityPlayer player, final boolean debug) {
    }
    
    public void checkSignal() {
    }
    
    public void drawSelectionExtra(final EntityPlayer player, final RayTraceResult target, final float partialTicks) {
    }
    
    public void dropItemStack(final ItemStack item) {
        final Cuboid6 c = this.getCuboid();
        final Vector3 vec = Vector3.fromBlockPos(this.baseTile.func_174877_v()).add(c.min);
        CoreUtils.dropItemStackIntoWorld(item, this.baseTile.func_145831_w(), vec.vec3());
    }
    
    public void onNeighborChange() {
    }
    
    public void postNeighborChange() {
    }
    
    public void tick(final int pass) {
    }
    
    public DuctToken tickUnit() {
        return null;
    }
    
    public boolean addToTile() {
        return this.canAddToTile(this.baseTile) && this.baseTile.addAttachment(this);
    }
    
    public boolean allowDuctConnection() {
        return true;
    }
    
    public boolean allowEnergyConnection() {
        return true;
    }
    
    public boolean canAddToTile(final TileGrid tile) {
        return tile.getAttachment(this.side) == null;
    }
    
    public boolean isUseable(final EntityPlayer player) {
        return this.baseTile.isUsable(player);
    }
    
    public boolean makesSideSolid() {
        return false;
    }
    
    public boolean onWrenched() {
        this.baseTile.removeAttachment(this);
        for (final ItemStack stack : this.getDrops()) {
            this.dropItemStack(stack);
        }
        return true;
    }
    
    public boolean respondsToSignalum() {
        return false;
    }
    
    public boolean shouldRSConnect() {
        return false;
    }
    
    public int getRSOutput() {
        return 0;
    }
    
    public abstract List<ItemStack> getDrops();
    
    public abstract ItemStack getPickBlock();
    
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    public void addDescriptionToPacket(final PacketBase packet) {
    }
    
    public void getDescriptionFromPacket(final PacketBase packet) {
    }
    
    public void handleInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer player) {
    }
    
    public PacketTileInfo getNewPacket() {
        final PacketTileInfo packet = PacketTileInfo.newPacket((TileEntity)this.baseTile);
        packet.addByte(1 + this.side);
        return packet;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return null;
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return null;
    }
    
    public int getInvSlotCount() {
        return 0;
    }
    
    public boolean openGui(final EntityPlayer player) {
        return false;
    }
    
    public void receiveGuiNetworkData(final int i, final int j) {
    }
    
    public void sendGuiNetworkData(final Container container, final List<IContainerListener> player, final boolean newListener) {
    }
    
    @SideOnly(Side.CLIENT)
    public abstract boolean render(final IBlockAccess p0, final BlockRenderLayer p1, final CCRenderState p2);
    
    @SideOnly(Side.CLIENT)
    public CoverHoleRender.CoverTransformer getHollowMask() {
        return null;
    }
}
