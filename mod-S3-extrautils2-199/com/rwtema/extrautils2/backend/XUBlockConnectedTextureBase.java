// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import java.util.Iterator;
import java.util.List;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.textures.TextureComponent;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.textures.ISolidWorldTexture;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import java.util.HashMap;
import com.rwtema.extrautils2.backend.model.BoxModel;

public abstract class XUBlockConnectedTextureBase extends XUBlock
{
    public final BoxModel worldModel;
    public HashMap<IBlockState, BoxModel> invModels;
    
    public XUBlockConnectedTextureBase(final Material materialIn) {
        super(materialIn);
        this.invModels = new HashMap<IBlockState, BoxModel>();
        this.worldModel = this.createBaseModel();
        if (!this.field_149764_J.func_76228_b()) {
            this.worldModel.renderAsNormalBlock = false;
        }
    }
    
    @Override
    public void clearCaches() {
        this.invModels.clear();
    }
    
    @Override
    public abstract boolean func_149662_c(final IBlockState p0);
    
    public boolean func_176225_a(final IBlockState blockState, @Nonnull final IBlockAccess blockAccess, @Nonnull final BlockPos pos, final EnumFacing side) {
        final IBlockState state = blockAccess.func_180495_p(pos.func_177972_a(side));
        return state != blockState && !state.doesSideBlockRendering(blockAccess, pos.func_177972_a(side), side.func_176734_d());
    }
    
    @SideOnly(Side.CLIENT)
    public abstract ISolidWorldTexture getConnectedTexture(final IBlockState p0, final EnumFacing p1);
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        return this.worldModel;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        final IBlockState state = (IBlockState)this.xuBlockState.getStateFromItemStack(item);
        BoxModel model = this.invModels.get(state);
        if (model == null) {
            model = this.createBaseModel();
            for (final EnumFacing facing : EnumFacing.values()) {
                model.forEach(box -> box.setTextureSides(facing, this.getConnectedTexture(state, facing).getItemTexture(facing)));
            }
            this.invModels.put(state, model);
        }
        return model;
    }
    
    public BlockRenderLayer renderLayer(final IBlockState state) {
        return this.func_180664_k();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        final IBlockState state2 = (state == null) ? world.func_180495_p(pos) : state;
        final BoxModel boxes = this.createBaseModel();
        boxes.clear();
        final BlockRenderLayer layer = this.renderLayer(state);
        final EnumFacing[] values = EnumFacing.values();
        for (int side_index = 0; side_index < 6; ++side_index) {
            final EnumFacing side = values[side_index];
            final boolean renderSide = this.func_176225_a(state2, world, pos, side);
            if (renderSide) {
                final ISolidWorldTexture texture = this.getConnectedTexture(state2, side);
                final List<TextureComponent> composites = texture.getComposites(world, pos, side);
                for (final TextureComponent composite : composites) {
                    final String texture2 = (String)Textures.spritesInverse.get((Object)composite.sprite);
                    final float[] tex = { (float)composite.u0, (float)composite.v1, (float)composite.u1, (float)composite.v0 };
                    Box box = null;
                    switch (side) {
                        case DOWN: {
                            box = boxes.addBoxI(composite.u0, 0, composite.v0, composite.u1, 0, composite.v1, texture2);
                            break;
                        }
                        case UP: {
                            box = boxes.addBoxI(composite.u0, 16, composite.v0, composite.u1, 16, composite.v1, texture2);
                            break;
                        }
                        case NORTH: {
                            box = boxes.addBoxI(composite.u0, 16 - composite.v0, 0, composite.u1, 16 - composite.v1, 0, texture2);
                            break;
                        }
                        case SOUTH: {
                            box = boxes.addBoxI(composite.u0, 16 - composite.v0, 16, composite.u1, 16 - composite.v1, 16, texture2);
                            break;
                        }
                        case WEST: {
                            box = boxes.addBoxI(0, 16 - composite.v0, composite.u0, 0, 16 - composite.v1, composite.u1, texture2);
                            break;
                        }
                        case EAST: {
                            box = boxes.addBoxI(16, 16 - composite.v0, composite.u0, 16, 16 - composite.v1, composite.u1, texture2);
                            break;
                        }
                        default: {
                            box = new Box(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                            break;
                        }
                    }
                    final float[][] bbfloats = { null, null, null, null, null, null };
                    bbfloats[side_index] = tex;
                    box.setTextureBounds(bbfloats);
                    box.layer = layer;
                    box.invisible[side_index ^ 0x1] = true;
                }
            }
        }
        return boxes;
    }
    
    public boolean isDoubleSided(final IBlockState state) {
        return false;
    }
    
    protected BoxModel createBaseModel() {
        return BoxModel.newStandardBlock();
    }
    
    public boolean shouldCheckWeakPower(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return super.shouldCheckWeakPower(state, world, pos, side);
    }
}
