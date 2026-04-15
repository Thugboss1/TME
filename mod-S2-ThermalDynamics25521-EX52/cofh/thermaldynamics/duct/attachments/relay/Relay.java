// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.relay;

import cofh.thermaldynamics.duct.tiles.DuctUnit;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.network.PacketTileInfo;
import cofh.thermaldynamics.gui.container.ContainerRelay;
import cofh.thermaldynamics.gui.client.GuiRelay;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermaldynamics.ThermalDynamics;
import cofh.core.network.PacketHandler;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermaldynamics.duct.attachments.cover.CoverHoleRender;
import cofh.thermaldynamics.duct.GridStructural;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.init.Blocks;
import cofh.thermaldynamics.duct.TDDucts;
import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.item.Item;
import cofh.thermaldynamics.init.TDItems;
import net.minecraft.item.ItemStack;
import codechicken.lib.vec.Translation;
import codechicken.lib.vec.uv.IconTransformation;
import cofh.thermaldynamics.init.TDTextures;
import codechicken.lib.render.pipeline.IVertexOperation;
import cofh.thermaldynamics.render.RenderDuct;
import net.minecraft.tileentity.TileEntity;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.CCRenderState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import codechicken.lib.vec.Cuboid6;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.block.BlockDuct;
import cofh.thermaldynamics.init.TDBlocks;
import net.minecraft.block.Block;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.DuctUnitStructural;
import cofh.api.core.IPortableData;
import cofh.api.block.IConfigGui;
import cofh.thermaldynamics.duct.Attachment;

public class Relay extends Attachment implements IConfigGui, IPortableData
{
    public final DuctUnitStructural structureUnit;
    public byte type;
    public int powerLevel;
    public byte color;
    public byte invert;
    public byte threshold;
    
    public Relay(final TileGrid tile, final byte side) {
        super(tile, side);
        this.type = 0;
        this.invert = 0;
        this.threshold = 0;
        this.structureUnit = tile.getDuct(DuctToken.STRUCTURAL);
    }
    
    public Relay(final TileGrid tile, final byte side, final int type) {
        super(tile, side);
        this.type = 0;
        this.invert = 0;
        this.threshold = 0;
        this.type = (byte)type;
        this.structureUnit = tile.getDuct(DuctToken.STRUCTURAL);
    }
    
    public static boolean isBlockDuct(final Block block) {
        for (final BlockDuct blockDuct : TDBlocks.blockDuct) {
            if (block == blockDuct) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getName() {
        return "item.thermaldynamics.relay.name";
    }
    
    @Override
    public ResourceLocation getId() {
        return AttachmentRegistry.RELAY;
    }
    
    @Override
    public Cuboid6 getCuboid() {
        return TileGrid.subSelection[this.side].copy();
    }
    
    @Override
    public boolean canSend() {
        return true;
    }
    
    @Nonnull
    @Override
    public BlockDuct.ConnectionType getNeighborType() {
        return BlockDuct.ConnectionType.DUCT;
    }
    
    @Override
    public boolean isNode() {
        return true;
    }
    
    @Override
    public boolean render(final IBlockAccess world, final BlockRenderLayer layer, final CCRenderState ccRenderState) {
        if (layer != BlockRenderLayer.CUTOUT) {
            return false;
        }
        final Translation trans = Vector3.fromTileCenter((TileEntity)this.baseTile).translation();
        RenderDuct.modelConnection[1 + (this.type & 0x1)][this.side].render(ccRenderState, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)new IconTransformation(TDTextures.SIGNALLER) });
        return true;
    }
    
    @Override
    public ItemStack getPickBlock() {
        return new ItemStack((Item)TDItems.itemRelay);
    }
    
    @Override
    public List<ItemStack> getDrops() {
        final LinkedList<ItemStack> drops = new LinkedList<ItemStack>();
        drops.add(this.getPickBlock());
        return drops;
    }
    
    @Override
    public void onNeighborChange() {
        super.onNeighborChange();
        if (this.type == 0 || this.type == 2) {
            int powerLevel = this.getRawRedstoneLevel();
            powerLevel = this.adjustPowerLevel(powerLevel);
            this.setPowerLevel(powerLevel);
        }
    }
    
    public int adjustPowerLevel(int powerLevel) {
        if (this.shouldThreshold()) {
            powerLevel = ((powerLevel >= this.threshold) ? 15 : 0);
        }
        if (this.shouldInvert()) {
            powerLevel = 15 - powerLevel;
        }
        return powerLevel;
    }
    
    public boolean shouldThreshold() {
        return (this.invert & 0x2) != 0x0;
    }
    
    public boolean shouldInvert() {
        return (this.invert & 0x1) == 0x1;
    }
    
    public int getRawRedstoneLevel() {
        final EnumFacing side = EnumFacing.field_82609_l[this.side];
        final BlockPos offsetPos = this.baseTile.func_174877_v().func_177972_a(side);
        int level = 0;
        final IBlockState state = this.baseTile.func_145831_w().func_180495_p(offsetPos);
        final Block block = state.func_177230_c();
        if (this.type == 0) {
            if (isBlockDuct(block)) {
                final TileGrid t = (TileGrid)this.baseTile.world().func_175625_s(offsetPos);
                final Attachment attachment = t.getAttachment(this.side ^ 0x1);
                if (attachment != null && (!(attachment instanceof Relay) || (t.getDuctType() != TDDucts.structure && t.getDuctType() != this.baseTile.getDuctType()))) {
                    level = attachment.getRSOutput();
                }
            }
            else {
                level = Math.max(level, this.baseTile.world().func_175651_c(offsetPos, side));
                if (block == Blocks.field_150488_af) {
                    level = Math.max(level, (int)state.func_177229_b((IProperty)BlockRedstoneWire.field_176351_O));
                }
            }
        }
        if (this.type == 2) {
            if (state.func_185912_n()) {
                level = state.func_185888_a(this.baseTile.world(), offsetPos);
            }
            else if (block.isNormalCube(state, (IBlockAccess)this.baseTile.world(), offsetPos)) {
                final BlockPos offset2 = offsetPos.func_177972_a(side);
                final IBlockState otherState = this.baseTile.func_145831_w().func_180495_p(offset2);
                if (otherState.func_185912_n()) {
                    level = otherState.func_185888_a(this.baseTile.world(), offset2);
                }
                else if (otherState.func_185904_a() == Material.field_151579_a) {
                    final EntityItemFrame entityitemframe = this.findItemFrame(this.baseTile.world(), side, offset2);
                    if (entityitemframe != null) {
                        level = entityitemframe.func_174866_q();
                    }
                }
            }
        }
        return level;
    }
    
    @Nullable
    private EntityItemFrame findItemFrame(final World worldIn, final EnumFacing facing, final BlockPos pos) {
        final List<EntityItemFrame> list = worldIn.func_175647_a((Class)EntityItemFrame.class, new AxisAlignedBB((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (double)(pos.func_177958_n() + 1), (double)(pos.func_177956_o() + 1), (double)(pos.func_177952_p() + 1)), e -> e != null && e.func_174811_aO() == facing);
        return (list.size() == 1) ? list.get(0) : null;
    }
    
    public boolean isInput() {
        return this.type == 0 || this.type == 2;
    }
    
    public boolean isOutput() {
        return this.type == 1;
    }
    
    public int getPowerLevel() {
        if (this.type == 1) {
            return this.adjustPowerLevel(this.powerLevel);
        }
        return this.powerLevel;
    }
    
    public void setPowerLevel(final int powerLevel) {
        if (this.powerLevel != powerLevel) {
            this.powerLevel = powerLevel;
            final GridStructural grid = ((DuctUnit<T, GridStructural, C>)this.structureUnit).getGrid();
            if (grid != null) {
                grid.signalsUpToDate = false;
            }
            if (this.isOutput()) {
                BlockPos offsetPos = this.baseTile.func_174877_v().func_177972_a(EnumFacing.field_82609_l[this.side]);
                this.baseTile.world().func_190524_a(offsetPos, this.baseTile.func_145838_q(), this.baseTile.func_174877_v());
                for (int i = 0; i < 6; ++i) {
                    if (this.side != (i ^ 0x1)) {
                        offsetPos = this.baseTile.func_174877_v().func_177972_a(EnumFacing.field_82609_l[this.side]);
                        this.baseTile.world().func_190524_a(offsetPos, this.baseTile.func_145838_q(), this.baseTile.func_174877_v());
                    }
                }
            }
        }
    }
    
    @Override
    public int getRSOutput() {
        return this.isOutput() ? this.getPowerLevel() : 0;
    }
    
    @Override
    public void checkSignal() {
        final GridStructural grid = ((DuctUnit<T, GridStructural, C>)this.structureUnit).getGrid();
        if (grid == null || grid.rs == null) {
            return;
        }
        this.setPowerLevel(grid.rs.redstoneLevels[this.color]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public CoverHoleRender.CoverTransformer getHollowMask() {
        return CoverHoleRender.hollowDuctTile;
    }
    
    @Override
    public boolean respondsToSignalum() {
        return true;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74774_a("type", this.type);
        tag.func_74774_a("invert", this.invert);
        tag.func_74774_a("threshold", this.threshold);
        tag.func_74774_a("color", this.color);
        tag.func_74774_a("power", (byte)this.powerLevel);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.type = tag.func_74771_c("type");
        if (tag.func_150297_b("invert", 1)) {
            this.setInvert(tag.func_74771_c("invert"));
        }
        if (tag.func_150297_b("threshold", 1)) {
            this.setThreshold(tag.func_74771_c("threshold"));
        }
        if (tag.func_150297_b("color", 1)) {
            this.setColor(tag.func_74771_c("color"));
        }
        this.powerLevel = tag.func_74771_c("power");
    }
    
    @Override
    public void addDescriptionToPacket(final PacketBase packet) {
        packet.addByte(this.type);
    }
    
    @Override
    public void getDescriptionFromPacket(final PacketBase packet) {
        this.type = packet.getByte();
    }
    
    @Override
    public boolean openGui(final EntityPlayer player) {
        if (ServerHelper.isClientWorld(this.baseTile.world())) {
            return true;
        }
        PacketHandler.sendTo((PacketBase)this.getPacket(), player);
        player.openGui((Object)ThermalDynamics.instance, 10 + this.side, this.baseTile.func_145831_w(), this.baseTile.func_174877_v().func_177958_n(), this.baseTile.func_174877_v().func_177956_o(), this.baseTile.func_174877_v().func_177952_p());
        return true;
    }
    
    @Override
    public boolean shouldRSConnect() {
        return true;
    }
    
    @Override
    public boolean canAddToTile(final TileGrid tile) {
        return !tile.getDuctType().isLargeTube();
    }
    
    public void setInvert(final byte invert) {
        this.invert = invert;
    }
    
    public void setThreshold(final byte threshold) {
        this.threshold = threshold;
    }
    
    public void setColor(final byte color) {
        this.color = color;
    }
    
    public boolean openConfigGui(final World world, final BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        return true;
    }
    
    @Override
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiRelay(this);
    }
    
    @Override
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerRelay(this);
    }
    
    public void sendUpdatePacket() {
        PacketHandler.sendToServer((PacketBase)this.getPacket());
    }
    
    public PacketTileInfo getPacket() {
        final PacketTileInfo pkt = this.getNewPacket();
        pkt.addByte(this.type);
        pkt.addByte(this.threshold);
        pkt.addByte(this.invert);
        pkt.addByte(this.color);
        return pkt;
    }
    
    @Override
    public void handleInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer player) {
        super.handleInfoPacket(payload, isServer, player);
        final byte prevType = this.type;
        final byte prevColor = this.color;
        this.type = payload.getByte();
        this.threshold = payload.getByte();
        this.invert = payload.getByte();
        this.color = payload.getByte();
        if (isServer) {
            this.baseTile.world().func_175685_c(this.baseTile.func_174877_v(), this.baseTile.func_145838_q(), false);
            this.onNeighborChange();
            final GridStructural grid = ((DuctUnit<T, GridStructural, C>)this.structureUnit).getGrid();
            if ((this.type != prevType || this.color != prevColor) && grid != null) {
                grid.resetRelays();
            }
        }
        BlockHelper.callBlockUpdate(this.baseTile.func_145831_w(), this.baseTile.func_174877_v());
    }
    
    @Override
    public void sendGuiNetworkData(final Container container, final List<IContainerListener> player, final boolean newListener) {
        super.sendGuiNetworkData(container, player, newListener);
        if (newListener) {
            for (final Object p : player) {
                if (p instanceof EntityPlayer) {
                    PacketHandler.sendTo((PacketBase)this.getPacket(), (EntityPlayer)p);
                }
            }
        }
    }
    
    public String getDataType() {
        return "RedstoneRelay";
    }
    
    public void readPortableData(final EntityPlayer player, final NBTTagCompound tag) {
        this.readFromNBT(tag);
        this.baseTile.world().func_175685_c(this.baseTile.func_174877_v(), this.baseTile.func_145838_q(), false);
        this.onNeighborChange();
        final GridStructural grid = ((DuctUnit<T, GridStructural, C>)this.structureUnit).getGrid();
        if (grid != null) {
            grid.resetRelays();
        }
        this.onNeighborChange();
        BlockHelper.callBlockUpdate(this.baseTile.func_145831_w(), this.baseTile.func_174877_v());
    }
    
    public void writePortableData(final EntityPlayer player, final NBTTagCompound tag) {
        this.writeToNBT(tag);
    }
}
