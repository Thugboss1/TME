// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import blusunrize.immersiveengineering.client.models.ModelConveyor;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.util.vector.Vector3f;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import blusunrize.immersiveengineering.client.ClientUtils;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;

public class ConveyorSplit extends ConveyorBasic
{
    EnumFacing outputFace;
    public static ResourceLocation texture_on;
    public static ResourceLocation texture_off;
    public static ResourceLocation texture_casing;
    
    public ConveyorSplit(final EnumFacing startingOutputFace) {
        this.outputFace = EnumFacing.NORTH;
        this.outputFace = startingOutputFace.func_176746_e();
    }
    
    @Override
    public ConveyorHandler.ConveyorDirection getConveyorDirection() {
        return ConveyorHandler.ConveyorDirection.HORIZONTAL;
    }
    
    @Override
    public boolean changeConveyorDirection() {
        return false;
    }
    
    @Override
    public boolean setConveyorDirection(final ConveyorHandler.ConveyorDirection dir) {
        return false;
    }
    
    @Override
    public void afterRotation(final EnumFacing oldDir, final EnumFacing newDir) {
        this.outputFace = newDir.func_176746_e();
    }
    
    @Override
    public void handleInsertion(final TileEntity tile, final EntityItem entity, final EnumFacing facing, final ConveyorHandler.ConveyorDirection conDir, final double distX, final double distZ) {
        final String nbtKey = "immersiveengineering:conveyorDir" + Integer.toHexString(tile.func_174877_v().hashCode());
        if (entity.getEntityData().func_74764_b(nbtKey)) {
            final EnumFacing redirect = EnumFacing.values()[entity.getEntityData().func_74762_e(nbtKey)];
            final BlockPos nextPos = tile.func_174877_v().func_177972_a(redirect);
            final double distNext = Math.abs(((redirect.func_176740_k() == EnumFacing.Axis.Z) ? nextPos.func_177952_p() : nextPos.func_177958_n()) + 0.5 - ((redirect.func_176740_k() == EnumFacing.Axis.Z) ? entity.field_70161_v : entity.field_70165_t));
            if (distNext < 0.7) {
                super.handleInsertion(tile, entity, redirect, conDir, distX, distZ);
            }
        }
    }
    
    @Override
    public void onEntityCollision(final TileEntity tile, final Entity entity, final EnumFacing facing) {
        if (!this.isActive(tile)) {
            return;
        }
        EnumFacing redirect = null;
        if (entity != null && !entity.field_70128_L) {
            final String nbtKey = "immersiveengineering:conveyorDir" + Integer.toHexString(tile.func_174877_v().hashCode());
            if (entity.getEntityData().func_74764_b(nbtKey)) {
                redirect = EnumFacing.values()[entity.getEntityData().func_74762_e(nbtKey)];
            }
            else {
                redirect = this.outputFace;
                entity.getEntityData().func_74768_a(nbtKey, redirect.ordinal());
                final BlockPos nextPos = tile.func_174877_v().func_177972_a(this.outputFace.func_176734_d());
                if (tile.func_145831_w().func_175667_e(nextPos)) {
                    final TileEntity nextTile = tile.func_145831_w().func_175625_s(nextPos);
                    if (!(nextTile instanceof ConveyorHandler.IConveyorTile)) {
                        this.outputFace = this.outputFace.func_176734_d();
                    }
                    else if (((ConveyorHandler.IConveyorTile)nextTile).getFacing() != this.outputFace) {
                        this.outputFace = this.outputFace.func_176734_d();
                    }
                }
            }
        }
        super.onEntityCollision(tile, entity, facing);
        if (redirect != null) {
            final String nbtKey = "immersiveengineering:conveyorDir" + Integer.toHexString(tile.func_174877_v().hashCode());
            final BlockPos nextPos = tile.func_174877_v().func_177972_a(redirect);
            final double distNext = Math.abs(((redirect.func_176740_k() == EnumFacing.Axis.Z) ? nextPos.func_177952_p() : nextPos.func_177958_n()) + 0.5 - ((redirect.func_176740_k() == EnumFacing.Axis.Z) ? entity.field_70161_v : entity.field_70165_t));
            final double treshold = 0.4;
            final boolean contact = distNext < treshold;
            if (contact) {
                entity.getEntityData().func_82580_o(nbtKey);
            }
        }
    }
    
    @Override
    public boolean renderWall(final TileEntity tile, final EnumFacing facing, final int wall) {
        return false;
    }
    
    @Override
    public EnumFacing[] sigTransportDirections(final TileEntity conveyorTile, final EnumFacing facing) {
        return new EnumFacing[] { facing.func_176746_e(), facing.func_176735_f() };
    }
    
    @Override
    public Vec3d getDirection(final TileEntity conveyorTile, final Entity entity, final EnumFacing facing) {
        Vec3d vec = super.getDirection(conveyorTile, entity, facing);
        final String nbtKey = "immersiveengineering:conveyorDir" + Integer.toHexString(conveyorTile.func_174877_v().hashCode());
        if (!entity.getEntityData().func_74764_b(nbtKey)) {
            return vec;
        }
        final EnumFacing redirect = EnumFacing.func_82600_a(entity.getEntityData().func_74762_e(nbtKey));
        final BlockPos wallPos = conveyorTile.func_174877_v().func_177972_a(facing);
        final double distNext = Math.abs(((facing.func_176740_k() == EnumFacing.Axis.Z) ? wallPos.func_177952_p() : wallPos.func_177958_n()) + 0.5 - ((facing.func_176740_k() == EnumFacing.Axis.Z) ? entity.field_70161_v : entity.field_70165_t));
        if (distNext < 1.33) {
            final double sideMove = Math.pow(1.0 + distNext, 0.1) * 0.2;
            if (distNext < 0.8) {
                vec = new Vec3d((facing.func_176740_k() == EnumFacing.Axis.X) ? 0.0 : vec.field_72450_a, vec.field_72448_b, (facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.0 : vec.field_72449_c);
            }
            vec = vec.func_72441_c(redirect.func_82601_c() * sideMove, 0.0, redirect.func_82599_e() * sideMove);
        }
        return vec;
    }
    
    @Override
    public NBTTagCompound writeConveyorNBT() {
        final NBTTagCompound nbt = super.writeConveyorNBT();
        nbt.func_74768_a("outputFace", this.outputFace.ordinal());
        return nbt;
    }
    
    @Override
    public void readConveyorNBT(final NBTTagCompound nbt) {
        super.readConveyorNBT(nbt);
        this.outputFace = EnumFacing.values()[nbt.func_74762_e("outputFace")];
    }
    
    @Override
    public ResourceLocation getActiveTexture() {
        return ConveyorSplit.texture_on;
    }
    
    @Override
    public ResourceLocation getInactiveTexture() {
        return ConveyorSplit.texture_off;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
        final TextureAtlasSprite tex_casing0 = ClientUtils.getSprite(ConveyorSplit.texture_casing);
        final Matrix4 matrix = new Matrix4(facing);
        final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
        Vector3f[] vertices = { new Vector3f(0.0625f, 0.1875f, 0.0f), new Vector3f(0.0625f, 0.1875f, 1.0f), new Vector3f(0.9375f, 0.1875f, 1.0f), new Vector3f(0.9375f, 0.1875f, 0.0f) };
        baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), EnumFacing.UP, tex_casing0, new double[] { 1.0, 16.0, 15.0, 0.0 }, colour, false));
        vertices = new Vector3f[] { new Vector3f(0.0625f, 0.0f, 0.0f), new Vector3f(0.0625f, 0.1875f, 0.0f), new Vector3f(0.9375f, 0.1875f, 0.0f), new Vector3f(0.9375f, 0.0f, 0.0f) };
        baseModel.set(15, ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing, ClientUtils.getSprite(ModelConveyor.rl_casing[1]), new double[] { 1.0, 16.0, 15.0, 13.0 }, colour, false));
        vertices = new Vector3f[] { new Vector3f(0.0625f, 0.125f, 0.0f), new Vector3f(0.0625f, 0.1875f, 0.0f), new Vector3f(0.9375f, 0.1875f, 0.0f), new Vector3f(0.9375f, 0.125f, 0.0f) };
        final Vector3f[] vertices2 = { new Vector3f(0.5f, 0.125f, 0.0f), new Vector3f(0.5f, 0.125f, 0.5f), new Vector3f(0.5f, 0.1875f, 0.5f), new Vector3f(0.5f, 0.1875f, 0.0f) };
        final Vector3f[] vertices3 = { new Vector3f(0.5f, 0.125f, 0.0f), new Vector3f(0.5f, 0.125f, 0.5f), new Vector3f(0.5f, 0.1875f, 0.5f), new Vector3f(0.5f, 0.1875f, 0.0f) };
        for (int i = 0; i < 8; ++i) {
            for (int iv = 0; iv < vertices.length; ++iv) {
                vertices[iv].setZ((i + 1) * 0.0625f);
                vertices2[iv].setX(vertices2[iv].getX() + 0.0625f);
                vertices3[iv].setX(vertices3[iv].getX() - 0.0625f);
            }
            final double v = 16 - i;
            baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing, tex_casing0, new double[] { 1.0, v - 1.0, 15.0, v }, colour, true));
            if (i < 7) {
                final double u = 8 - i;
                baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices2), facing, tex_casing0, new double[] { u - 1.0, 16.0, u, 8.0 }, colour, true));
                baseModel.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices3), facing, tex_casing0, new double[] { u - 1.0, 16.0, u, 8.0 }, colour, false));
            }
        }
        return baseModel;
    }
    
    static {
        ConveyorSplit.texture_on = new ResourceLocation("immersiveengineering:blocks/conveyor_split");
        ConveyorSplit.texture_off = new ResourceLocation("immersiveengineering:blocks/conveyor_split_off");
        ConveyorSplit.texture_casing = new ResourceLocation("immersiveengineering:blocks/conveyor_split_wall");
    }
}
