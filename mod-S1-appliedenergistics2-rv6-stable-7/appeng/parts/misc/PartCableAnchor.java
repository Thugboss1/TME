// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.misc;

import net.minecraft.util.ResourceLocation;
import appeng.api.parts.IPartModel;
import appeng.api.parts.BusSupport;
import java.util.Random;
import net.minecraft.world.World;
import appeng.api.util.AECableType;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import appeng.api.networking.IGridNode;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.parts.PartItemStack;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.util.AEPartLocation;
import appeng.api.parts.IPartHost;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.parts.PartModel;
import appeng.api.parts.IPart;

public class PartCableAnchor implements IPart
{
    @PartModels
    public static final PartModel DEFAULT_MODELS;
    @PartModels
    public static final PartModel FACADE_MODELS;
    private ItemStack is;
    private IPartHost host;
    private AEPartLocation mySide;
    
    public PartCableAnchor(final ItemStack is) {
        this.is = ItemStack.field_190927_a;
        this.host = null;
        this.mySide = AEPartLocation.UP;
        this.is = is;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        if (this.host != null && this.host.getFacadeContainer().getFacade(this.mySide) != null) {
            bch.addBox(7.0, 7.0, 10.0, 9.0, 9.0, 14.0);
        }
        else {
            bch.addBox(7.0, 7.0, 10.0, 9.0, 9.0, 16.0);
        }
    }
    
    @Override
    public ItemStack getItemStack(final PartItemStack wrenched) {
        return this.is;
    }
    
    @Override
    public boolean requireDynamicRender() {
        return false;
    }
    
    @Override
    public boolean isSolid() {
        return false;
    }
    
    @Override
    public boolean canConnectRedstone() {
        return false;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
    }
    
    @Override
    public int getLightLevel() {
        return 0;
    }
    
    @Override
    public boolean isLadder(final EntityLivingBase entity) {
        return this.mySide.yOffset == 0 && (entity.field_70123_F || !entity.field_70122_E);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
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
        return null;
    }
    
    @Override
    public void onEntityCollision(final Entity entity) {
    }
    
    @Override
    public void removeFromWorld() {
    }
    
    @Override
    public void addToWorld() {
    }
    
    @Override
    public IGridNode getExternalFacingNode() {
        return null;
    }
    
    @Override
    public void setPartHostInfo(final AEPartLocation side, final IPartHost host, final TileEntity tile) {
        this.host = host;
        this.mySide = side;
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return false;
    }
    
    @Override
    public boolean onShiftActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return false;
    }
    
    @Override
    public void getDrops(final List<ItemStack> drops, final boolean wrenched) {
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 0.0f;
    }
    
    @Override
    public void randomDisplayTick(final World world, final BlockPos pos, final Random r) {
    }
    
    @Override
    public void onPlacement(final EntityPlayer player, final EnumHand hand, final ItemStack held, final AEPartLocation side) {
    }
    
    @Override
    public boolean canBePlacedOn(final BusSupport what) {
        return what == BusSupport.CABLE || what == BusSupport.DENSE_CABLE;
    }
    
    @Override
    public IPartModel getStaticModels() {
        if (this.host != null && this.host.getFacadeContainer().getFacade(this.mySide) != null) {
            return PartCableAnchor.FACADE_MODELS;
        }
        return PartCableAnchor.DEFAULT_MODELS;
    }
    
    static {
        DEFAULT_MODELS = new PartModel(false, new ResourceLocation("appliedenergistics2", "part/cable_anchor"));
        FACADE_MODELS = new PartModel(false, new ResourceLocation("appliedenergistics2", "part/cable_anchor_short"));
    }
}
