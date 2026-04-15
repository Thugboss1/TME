// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.Lists;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Function;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.Collection;
import org.lwjgl.util.vector.Vector3f;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;

public class ConveyorExtract extends ConveyorBasic
{
    private EnumFacing extractDirection;
    private int transferCooldown;
    private int transferTickrate;
    private float extension;
    static final AxisAlignedBB topBox;
    
    public ConveyorExtract(final EnumFacing conveyorDir) {
        this.transferCooldown = -1;
        this.transferTickrate = 8;
        this.extension = -1.0f;
        this.extractDirection = conveyorDir.func_176734_d();
    }
    
    @Override
    public boolean changeConveyorDirection() {
        return false;
    }
    
    @Override
    public boolean setConveyorDirection(final ConveyorHandler.ConveyorDirection dir) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
        final TextureAtlasSprite texture_steel = ClientUtils.getSprite(new ResourceLocation("immersiveengineering:blocks/storage_steel"));
        final TextureAtlasSprite texture_casing = ClientUtils.getSprite(new ResourceLocation("immersiveengineering:blocks/wooden_device_turntable_bottom"));
        final TextureAtlasSprite texture_curtain = ClientUtils.getSprite(new ResourceLocation("immersiveengineering:blocks/cloth_device_stripcurtain"));
        final TextureAtlasSprite texture_assembler = ClientUtils.getSprite(new ResourceLocation("immersiveengineering:blocks/metal_multiblock_assembler"));
        final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
        final Matrix4 matrix = new Matrix4(this.extractDirection);
        final float extend = this.getExtensionIntoBlock(tile);
        this.extension = extend;
        final Function<EnumFacing, TextureAtlasSprite> getCasingSprite = (Function<EnumFacing, TextureAtlasSprite>)(enumFacing -> (enumFacing.func_176740_k() == EnumFacing.Axis.Z) ? texture_steel : texture_casing);
        Vector3f[] vertices = null;
        final Function<Vector3f[], Vector3f[]> vertexTransformer = (Function<Vector3f[], Vector3f[]>)(vertices -> {
            if (extend == 0.0f) {
                return vertices;
            }
            else {
                final Vector3f[] ret = new Vector3f[vertices.length];
                for (int l = 0; l < ret.length; ++l) {
                    ret[l] = new Vector3f(vertices[l].x, vertices[l].y, vertices[l].z - extend);
                }
                return ret;
            }
        });
        final Function<Vector3f[], Vector3f[]> casingTransformer = (Function<Vector3f[], Vector3f[]>)(vertices -> {
            final Vector3f[] ret2 = new Vector3f[vertices.length];
            for (int m = 0; m < ret2.length; ++m) {
                ret2[m] = new Vector3f(vertices[m].x, vertices[m].y - 0.25f, vertices[m].z - 0.625f - extend);
            }
            return ret2;
        });
        baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0625f, 0.375f, 0.625f), new Vector3f(0.1875f, 1.0f, 1.0f), matrix, facing, casingTransformer, getCasingSprite, colour));
        baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.8125f, 0.375f, 0.625f), new Vector3f(0.9375f, 1.0f, 1.0f), matrix, facing, casingTransformer, getCasingSprite, colour));
        baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.1875f, 0.875f, 0.625f), new Vector3f(0.8125f, 1.0f, 1.0f), matrix, facing, casingTransformer, getCasingSprite, colour));
        if (tile != null && extend > 0.0f) {
            final TextureAtlasSprite tex_conveyor = ClientUtils.getSprite(this.isActive(tile) ? ConveyorBasic.texture_on : ConveyorBasic.texture_off);
            final Function<EnumFacing, TextureAtlasSprite> getExtensionSprite = (Function<EnumFacing, TextureAtlasSprite>)(enumFacing -> (enumFacing.func_176740_k() == EnumFacing.Axis.Y) ? null : ((enumFacing.func_176740_k() == EnumFacing.Axis.Z) ? texture_steel : texture_casing));
            vertices = new Vector3f[] { new Vector3f(0.0625f, 0.0f, -extend), new Vector3f(0.0625f, 0.0f, 0.0f), new Vector3f(0.9375f, 0.0f, 0.0f), new Vector3f(0.9375f, 0.0f, -extend) };
            baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.DOWN, facing), tex_conveyor, new double[] { 15.0, extend * 16.0f, 1.0, 0.0 }, colour, true));
            for (final Vector3f vec : vertices) {
                vec.setY(0.125f);
            }
            baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_conveyor, new double[] { 15.0, (1.0f - extend) * 16.0f, 1.0, 16.0 }, colour, false));
            baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0625f, 0.25f, 0.625f), new Vector3f(0.9375f, 0.375f, 0.625f + extend), matrix, facing, casingTransformer, getExtensionSprite, colour));
        }
        final Vector3f[] vertices2 = { new Vector3f(0.8125f, 0.625f, 0.03125f), new Vector3f(0.8125f, 0.125f, 0.03125f), new Vector3f(0.1875f, 0.125f, 0.03125f), new Vector3f(0.1875f, 0.625f, 0.03125f) };
        baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices2)), Utils.rotateFacingTowardsDir(EnumFacing.NORTH, facing), texture_assembler, new double[] { 15.25, 13.25, 12.75, 15.25 }, colour, false));
        for (final Vector3f vec2 : vertices2) {
            vec2.setZ(0.0625f);
        }
        baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices2)), Utils.rotateFacingTowardsDir(EnumFacing.SOUTH, facing), texture_assembler, new double[] { 12.75, 13.25, 15.25, 15.25 }, colour, true));
        for (int i = 0; i < 5; ++i) {
            final float off = i * 0.125f;
            baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.203125f + off, 0.1875f, 0.09375f), new Vector3f(0.296875f + off, 0.625f, 0.125f), matrix, facing, vertexTransformer, facing1 -> texture_curtain, colour));
        }
        return baseModel;
    }
    
    @Override
    public String getModelCacheKey(final TileEntity tile, final EnumFacing facing) {
        String key = super.getModelCacheKey(tile, facing);
        key = key + "e" + this.extractDirection.ordinal();
        key = key + "ex" + this.getExtensionIntoBlock(tile);
        return key;
    }
    
    @Override
    public boolean renderWall(final TileEntity tile, final EnumFacing facing, final int wall) {
        final EnumFacing side = (wall == 0) ? facing.func_176735_f() : facing.func_176746_e();
        return side != this.extractDirection && super.renderWall(tile, facing, wall);
    }
    
    private float getExtensionIntoBlock(final TileEntity tile) {
        float extend = 0.0f;
        if (tile == null || !tile.func_145830_o()) {
            return extend;
        }
        final World world = tile.func_145831_w();
        final BlockPos neighbour = tile.func_174877_v().func_177972_a(this.extractDirection);
        if (!world.func_175623_d(neighbour)) {
            final IBlockState connected = world.func_180495_p(neighbour);
            final TileEntity connectedTile = world.func_175625_s(neighbour);
            if (connectedTile != null && connectedTile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, this.extractDirection.func_176734_d()) && connected.func_193401_d((IBlockAccess)world, neighbour, this.extractDirection.func_176734_d()) != BlockFaceShape.SOLID) {
                final AxisAlignedBB aabb = connected.func_185900_c((IBlockAccess)world, neighbour);
                switch (this.extractDirection) {
                    case NORTH: {
                        extend = (float)(1.0 - aabb.field_72334_f);
                        break;
                    }
                    case SOUTH: {
                        extend = (float)aabb.field_72339_c;
                        break;
                    }
                    case WEST: {
                        extend = (float)(1.0 - aabb.field_72336_d);
                        break;
                    }
                    case EAST: {
                        extend = (float)aabb.field_72340_a;
                        break;
                    }
                }
                if (extend > 0.25f) {
                    return 0.25f;
                }
                final float round = extend % 0.0625f;
                if (round < extend) {
                    extend = round + 0.0625f;
                }
            }
        }
        return extend;
    }
    
    @Override
    public boolean isActive(final TileEntity tile) {
        return true;
    }
    
    private boolean isPowered(final TileEntity tile) {
        return tile.func_145831_w().func_175687_A(tile.func_174877_v()) > 0;
    }
    
    @Override
    public boolean isTicking(final TileEntity tile) {
        return true;
    }
    
    @Override
    public void onUpdate(final TileEntity tile, final EnumFacing facing) {
        if (!tile.func_145831_w().field_72995_K) {
            if (this.transferCooldown > 0) {
                --this.transferCooldown;
            }
            if (!this.isPowered(tile) && this.transferCooldown <= 0) {
                final World world = tile.func_145831_w();
                final BlockPos neighbour = tile.func_174877_v().func_177972_a(this.extractDirection);
                if (!world.func_175623_d(neighbour)) {
                    final TileEntity neighbourTile = world.func_175625_s(neighbour);
                    if (neighbourTile != null && neighbourTile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, this.extractDirection.func_176734_d())) {
                        final IItemHandler itemHandler = (IItemHandler)neighbourTile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, this.extractDirection.func_176734_d());
                        for (int i = 0; i < itemHandler.getSlots(); ++i) {
                            ItemStack extractItem = itemHandler.extractItem(i, 1, true);
                            if (!extractItem.func_190926_b()) {
                                extractItem = itemHandler.extractItem(i, 1, false);
                                final EntityItem entity = new EntityItem(world, tile.func_174877_v().func_177958_n() + 0.5, tile.func_174877_v().func_177956_o() + 0.1875, tile.func_174877_v().func_177952_p() + 0.5, extractItem);
                                entity.field_70159_w = 0.0;
                                entity.field_70181_x = 0.0;
                                entity.field_70179_y = 0.0;
                                world.func_72838_d((Entity)entity);
                                this.onItemDeployed(tile, entity, facing);
                                this.transferCooldown = this.transferTickrate;
                                return;
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public boolean playerInteraction(final TileEntity tile, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ, final EnumFacing side) {
        if (Utils.isHammer(heldItem) && player.func_70093_af()) {
            EnumFacing dir = this.extractDirection.func_176746_e();
            if (dir == ((ConveyorHandler.IConveyorTile)tile).getFacing()) {
                dir = dir.func_176746_e();
            }
            this.extractDirection = dir;
            return true;
        }
        if (Utils.isWirecutter(heldItem)) {
            if (this.transferTickrate == 4) {
                this.transferTickrate = 8;
            }
            else if (this.transferTickrate == 8) {
                this.transferTickrate = 16;
            }
            else if (this.transferTickrate == 16) {
                this.transferTickrate = 20;
            }
            else if (this.transferTickrate == 20) {
                this.transferTickrate = 4;
            }
            player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.tickrate", new Object[] { this.transferTickrate }), true);
            return true;
        }
        return false;
    }
    
    @Override
    public List<AxisAlignedBB> getColisionBoxes(final TileEntity tile, final EnumFacing facing) {
        final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { ConveyorExtract.conveyorBounds });
        return list;
    }
    
    @Override
    public List<AxisAlignedBB> getSelectionBoxes(final TileEntity tile, final EnumFacing facing) {
        final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { ConveyorExtract.conveyorBounds });
        if (this.extension < 0.0f) {
            this.extension = this.getExtensionIntoBlock(tile);
        }
        switch (this.extractDirection) {
            case NORTH: {
                list.add(new AxisAlignedBB(0.0625, 0.125, (double)(-this.extension), 0.9375, 0.75, 0.375 - this.extension));
                break;
            }
            case SOUTH: {
                list.add(new AxisAlignedBB(0.0625, 0.125, 0.625 + this.extension, 0.9375, 0.75, (double)(1.0f + this.extension)));
                break;
            }
            case WEST: {
                list.add(new AxisAlignedBB((double)(-this.extension), 0.125, 0.0625, 0.375 - this.extension, 0.75, 0.9375));
                break;
            }
            case EAST: {
                list.add(new AxisAlignedBB(0.625 + this.extension, 0.125, 0.0625, (double)(1.0f + this.extension), 0.75, 0.9375));
                break;
            }
        }
        return list;
    }
    
    @Override
    public NBTTagCompound writeConveyorNBT() {
        final NBTTagCompound nbt = super.writeConveyorNBT();
        nbt.func_74768_a("extractDirection", this.extractDirection.ordinal());
        nbt.func_74768_a("transferCooldown", this.transferCooldown);
        nbt.func_74768_a("transferTickrate", this.transferTickrate);
        return nbt;
    }
    
    @Override
    public void readConveyorNBT(final NBTTagCompound nbt) {
        super.readConveyorNBT(nbt);
        this.extractDirection = EnumFacing.values()[nbt.func_74762_e("extractDirection")];
        this.transferCooldown = nbt.func_74762_e("transferCooldown");
        this.transferTickrate = nbt.func_74762_e("transferTickrate");
    }
    
    static {
        topBox = new AxisAlignedBB(0.0, 0.75, 0.0, 1.0, 1.0, 1.0);
    }
}
