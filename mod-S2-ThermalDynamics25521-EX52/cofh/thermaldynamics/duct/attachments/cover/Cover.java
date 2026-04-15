// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.cover;

import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Rotation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import cofh.core.network.PacketBase;
import java.util.LinkedList;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.CCRenderState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.block.BlockDuct;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.init.Blocks;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.vec.Cuboid6;
import cofh.thermaldynamics.duct.Attachment;

public class Cover extends Attachment
{
    private static Cuboid6 bound;
    public static Cuboid6[] bounds;
    public IBlockState state;
    
    public Cover(final TileGrid tile, final byte side, final IBlockState state) {
        super(tile, side);
        this.state = state;
    }
    
    public Cover(final TileGrid tile, final byte side) {
        super(tile, side);
        this.state = Blocks.field_150350_a.func_176223_P();
    }
    
    @Override
    public String getName() {
        return "item.thermalfoundation.cover.name";
    }
    
    @Override
    public ResourceLocation getId() {
        return AttachmentRegistry.FACADE;
    }
    
    @Override
    public Cuboid6 getCuboid() {
        return Cover.bounds[this.side].copy();
    }
    
    @Override
    public boolean canSend() {
        return false;
    }
    
    @Override
    public boolean onWrenched() {
        this.baseTile.removeCover(this.side);
        for (final ItemStack stack : this.getDrops()) {
            this.dropItemStack(stack);
        }
        return true;
    }
    
    @Nonnull
    @Override
    public BlockDuct.ConnectionType getNeighborType() {
        return BlockDuct.ConnectionType.NONE;
    }
    
    @Override
    public boolean isNode() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean render(final IBlockAccess world, final BlockRenderLayer layer, final CCRenderState ccrs) {
        if (!this.state.func_177230_c().canRenderInLayer(this.state, layer)) {
            return false;
        }
        final Attachment attachment = this.baseTile.getAttachment(this.side);
        CoverHoleRender.CoverTransformer transformer = null;
        if (attachment != null) {
            transformer = attachment.getHollowMask();
        }
        if (transformer == null) {
            transformer = this.baseTile.getHollowMask(this.side);
        }
        return CoverRenderer.renderBlockCover(ccrs, world, this.baseTile.func_174877_v(), this.side, this.state, this.getCuboid(), transformer);
    }
    
    @Override
    public boolean makesSideSolid() {
        return true;
    }
    
    @Override
    public ItemStack getPickBlock() {
        return CoverHelper.getCoverStack(this.state);
    }
    
    @Override
    public List<ItemStack> getDrops() {
        final LinkedList<ItemStack> itemStacks = new LinkedList<ItemStack>();
        itemStacks.add(this.getPickBlock());
        return itemStacks;
    }
    
    @Override
    public boolean addToTile() {
        return this.baseTile.addCover(this);
    }
    
    @Override
    public void addDescriptionToPacket(final PacketBase packet) {
        packet.addShort(Block.func_149682_b(this.state.func_177230_c()));
        packet.addByte(this.state.func_177230_c().func_176201_c(this.state));
    }
    
    @Override
    public void getDescriptionFromPacket(final PacketBase packet) {
        final Block block = Block.func_149729_e((int)packet.getShort());
        final int meta = packet.getByte();
        this.state = block.func_176203_a(meta);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74778_a("block", ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)this.state.func_177230_c()).toString());
        tag.func_74774_a("meta", (byte)this.state.func_177230_c().func_176201_c(this.state));
    }
    
    @Override
    public boolean canAddToTile(final TileGrid tile) {
        return tile.getCover(this.side) == null;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        final Block block = Block.func_149684_b(tag.func_74779_i("block"));
        if (block == null) {
            this.state = Blocks.field_150350_a.func_176223_P();
        }
        else {
            this.state = block.func_176203_a((int)tag.func_74771_c("meta"));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawSelectionExtra(final EntityPlayer player, final RayTraceResult target, final float partialTicks) {
        super.drawSelectionExtra(player, target, partialTicks);
        RenderHelper.setBlockTextureSheet();
        net.minecraft.client.renderer.RenderHelper.func_74519_b();
        GlStateManager.func_179141_d();
        GlStateManager.func_179142_g();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179098_w();
        GlStateManager.func_179132_a(false);
        final double d0 = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double d2 = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double d3 = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(-d0, -d2, -d3);
        GlStateManager.func_179137_b(this.baseTile.x() + 0.5, this.baseTile.y() + 0.5, this.baseTile.z() + 0.5);
        GlStateManager.func_179139_a(1.001953125, 1.001953125, 1.001953125);
        GlStateManager.func_179137_b(-this.baseTile.x() - 0.5, -this.baseTile.y() - 0.5, -this.baseTile.z() - 0.5);
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.reset();
        ccrs.startDrawing(7, DefaultVertexFormats.field_176600_a);
        ccrs.alphaOverride = 80;
        CoverRenderer.renderBlockCover(ccrs, (IBlockAccess)this.baseTile.world(), this.baseTile.func_174877_v(), this.side, this.state, this.getCuboid(), null);
        ccrs.draw();
        GlStateManager.func_179121_F();
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179118_c();
        GlStateManager.func_179119_h();
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
    }
    
    static {
        Cover.bound = new Cuboid6(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
        Cover.bounds = new Cuboid6[] { Cover.bound, Cover.bound.copy().apply(Rotation.sideRotations[1].at(Vector3.center)), Cover.bound.copy().apply(Rotation.sideRotations[2].at(Vector3.center)), Cover.bound.copy().apply(Rotation.sideRotations[3].at(Vector3.center)), Cover.bound.copy().apply(Rotation.sideRotations[4].at(Vector3.center)), Cover.bound.copy().apply(Rotation.sideRotations[5].at(Vector3.center)) };
    }
}
