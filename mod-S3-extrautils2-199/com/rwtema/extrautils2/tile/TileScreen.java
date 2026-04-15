// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketClientToServer;
import net.minecraft.util.StringUtils;
import com.rwtema.extrautils2.utils.helpers.SideHelper;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.gui.GuiEditTileScreen;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import java.util.regex.Pattern;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class TileScreen extends TilePower implements IGuiHandler
{
    public static final Pattern illegalPatternControlCode;
    @Nonnull
    public String id;
    
    public TileScreen() {
        this.id = "";
    }
    
    @Override
    public void onPowerChanged() {
        this.markForUpdate();
    }
    
    public float getPower() {
        return 1.0f;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        compound.func_74778_a("image_id", this.id);
        return compound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.id = compound.func_74779_i("image_id");
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeString(this.id);
        packet.writeInt(this.frequency);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.id = packet.readString();
        this.frequency = packet.readInt();
        this.markForUpdate();
    }
    
    public boolean canRenderBreaking() {
        return false;
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return super.shouldRenderInPass(pass);
    }
    
    public boolean canJoinWith(final BlockPos pos) {
        final TileEntity tileEntity = this.func_145831_w().func_175625_s(pos);
        if (!(tileEntity instanceof TileScreen)) {
            return false;
        }
        final TileScreen te = (TileScreen)tileEntity;
        return this.getBlockState() == te.getBlockState() && this.id.equals(te.id) && this.field_145850_b.field_72995_K && this.frequency == te.frequency;
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            this.openGUI(playerIn);
        }
        return true;
    }
    
    @Nonnull
    public AxisAlignedBB getRenderBoundingBox() {
        return TileScreen.INFINITE_EXTENT_AABB;
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new GuiEditTileScreen(this);
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (placer instanceof EntityPlayerMP && ExtraUtils2.proxy.isAltSneaking((EntityPlayer)placer)) {
            return;
        }
        final EnumFacing side = (EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL);
        TileScreen toCopy = null;
        for (final EnumFacing enumFacing : SideHelper.perp_sides[side.ordinal()]) {
            final TileEntity te = worldIn.func_175625_s(pos.func_177972_a(enumFacing));
            if (te instanceof TileScreen) {
                final TileScreen otherScreen = (TileScreen)te;
                if (otherScreen.getBlockState() == state && otherScreen.frequency == this.frequency && !StringUtils.func_151246_b(otherScreen.id)) {
                    if (toCopy != null) {
                        if (!toCopy.id.equals(otherScreen.id)) {
                            toCopy = null;
                            break;
                        }
                    }
                    else {
                        toCopy = otherScreen;
                    }
                }
            }
        }
        if (toCopy != null) {
            this.id = toCopy.id;
            this.markForUpdate();
        }
    }
    
    static {
        illegalPatternControlCode = Pattern.compile("[^0-9A-Za-z]");
    }
    
    @NetworkHandler.XUPacket
    public static class PacketEditScreen extends XUPacketClientToServer
    {
        private String id;
        private BlockPos pos;
        private EntityPlayer player;
        
        public PacketEditScreen() {
        }
        
        public PacketEditScreen(final BlockPos pos, final String id) {
            this.pos = pos;
            this.id = id;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeString(this.id);
            this.writeBlockPos(this.pos);
            if (TileScreen.illegalPatternControlCode.matcher(this.id).find()) {
                throw new RuntimeException("Illegal ID");
            }
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.player = player;
            this.id = this.readString();
            this.pos = this.readBlockPos();
            if (TileScreen.illegalPatternControlCode.matcher(this.id).find()) {
                throw new RuntimeException("Illegal ID");
            }
        }
        
        @Override
        public Runnable doStuffServer() {
            return new Runnable() {
                @Override
                public void run() {
                    if ("error".equals(PacketEditScreen.this.id)) {
                        throw new RuntimeException("Artificial error");
                    }
                    final World worldObj1 = PacketEditScreen.this.player.field_70170_p;
                    final TileEntity t = worldObj1.func_175625_s(PacketEditScreen.this.pos);
                    if (!(t instanceof TileScreen)) {
                        return;
                    }
                    final TileScreen screen = (TileScreen)t;
                    if (!screen.isValidPlayer(PacketEditScreen.this.player)) {
                        return;
                    }
                    final String oldID = screen.id;
                    screen.id = PacketEditScreen.this.id;
                    screen.func_70296_d();
                    screen.markForUpdate();
                    final ArrayList<TileScreen> screens = new ArrayList<TileScreen>();
                    final LinkedHashSet<BlockPos> checkedPositions = new LinkedHashSet<BlockPos>();
                    final LinkedList<BlockPos> toCheck = new LinkedList<BlockPos>();
                    checkedPositions.add(PacketEditScreen.this.pos);
                    final EnumFacing[] array;
                    final EnumFacing[] perp_sides = array = SideHelper.perp_sides[((EnumFacing)screen.getBlockState().func_177229_b((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL)).ordinal()];
                    for (final EnumFacing perp_side : array) {
                        toCheck.add(PacketEditScreen.this.pos.func_177972_a(perp_side));
                    }
                    BlockPos next;
                    while ((next = toCheck.poll()) != null && checkedPositions.size() < 100) {
                        checkedPositions.add(next);
                        final TileEntity tileEntity = worldObj1.func_175625_s(next);
                        if (!(tileEntity instanceof TileScreen)) {
                            continue;
                        }
                        final TileScreen te = (TileScreen)tileEntity;
                        if (te.frequency != screen.frequency) {
                            continue;
                        }
                        if (te.getBlockState() != screen.getBlockState()) {
                            continue;
                        }
                        if (!oldID.equals(te.id)) {
                            continue;
                        }
                        screens.add(te);
                        for (final EnumFacing side : perp_sides) {
                            final BlockPos offset = next.func_177972_a(side);
                            if (!checkedPositions.contains(offset)) {
                                toCheck.offer(offset);
                            }
                        }
                    }
                    for (final TileScreen tileScreen : screens) {
                        tileScreen.id = PacketEditScreen.this.id;
                        tileScreen.func_70296_d();
                        tileScreen.markForUpdate();
                    }
                }
            };
        }
    }
}
