// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import java.util.ArrayList;
import net.minecraft.block.state.BlockStateContainer;
import java.util.Random;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.AxisAlignedBB;
import com.rwtema.extrautils2.backend.model.BoxSingleQuad;
import com.rwtema.extrautils2.backend.model.UV;
import org.lwjgl.util.vector.Vector3f;
import com.rwtema.extrautils2.backend.model.BoxRotatable;
import java.util.Collection;
import com.rwtema.extrautils2.tile.TileSpotlight;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.tileentity.TileEntity;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.backend.XUBlock;

public class BlockSpotlight extends XUBlock
{
    public static final WeakHashMap<TileEntity, BoxModel> worldModelCache;
    public static final WeakHashMap<TileEntity, BoxModel> renderModelCache;
    BoxModel invCache;
    
    public BlockSpotlight() {
        super(Material.field_151576_e);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator(this, (IProperty<?>[])new IProperty[] { (IProperty)XUBlockStateCreator.ROTATION_ALL });
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.xuBlockState.getStateFromDropMeta(meta).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_ALL, (Comparable)facing);
    }
    
    @Override
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        super.registerTextures();
        Textures.register("spotlight", "spotlight_stand", "gradient_64");
    }
    
    public BoxModel getStandModel(final EnumFacing facing) {
        final BoxModel model = new BoxModel();
        model.addBoxI(2, 0, 2, 14, 1, 14, "spotlight_stand");
        final Box stand = model.addBox(0.46875f, 0.0625f, 0.46875f, 0.53125f, 0.5f, 0.53125f);
        model.setTexture("spotlight_stand");
        stand.setTextureBounds(new float[][] { { 15.0f, 15.0f, 16.0f, 16.0f }, { 15.0f, 15.0f, 16.0f, 16.0f }, { 15.0f, 8.0f, 16.0f, 16.0f }, { 15.0f, 8.0f, 16.0f, 16.0f }, { 15.0f, 8.0f, 16.0f, 16.0f }, { 15.0f, 8.0f, 16.0f, 16.0f } });
        model.rotateToSide(facing.func_176734_d());
        return model;
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @Override
    public void getSubBlocksBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> list) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof TileSpotlight)) {
            return this.invCache;
        }
        BoxModel model = BlockSpotlight.renderModelCache.get(tileEntity);
        if (model != null) {
            return model;
        }
        model = new BoxModel();
        model.addAll(super.getRenderModel(world, pos, state));
        final TileSpotlight spotlight = (TileSpotlight)tileEntity;
        final BoxRotatable lamp = ((ArrayList<BoxRotatable>)model).get(model.size() - 1);
        final float[] normal = spotlight.getBaseNormal(state).clone();
        if (tileEntity.func_145831_w().field_72995_K && spotlight.active) {
            final UV[] faceVec = lamp.faceVecs[5];
            final float d = -0.1f;
            final float d2 = 4.0f;
            final Vector3f v = new Vector3f(d * normal[0] + 0.5f, d * normal[1] + 0.5f, d * normal[2] + 0.5f);
            for (int i = 0; i < 4; ++i) {
                final UV a = faceVec[i];
                final UV b = faceVec[(i + 1) % 4];
                final BoxSingleQuad glow = new BoxSingleQuad(new UV[] { new UV(a.x, a.y, a.z, 1), new UV(b.x, b.y, b.z, 2), new UV(v.x + (b.x - v.x) * d2, v.y + (b.y - v.y) * d2, v.z + (b.z - v.z) * d2, 3), new UV(v.x + (a.x - v.x) * d2, v.y + (a.y - v.y) * d2, v.z + (a.z - v.z) * d2, 0) });
                glow.setTexture("gradient_64");
                glow.setDoubleSided(glow.noCollide = true);
                glow.addShading = false;
                glow.layer = BlockRenderLayer.TRANSLUCENT;
                ((ArrayList<BoxSingleQuad>)model).add(glow);
            }
        }
        BlockSpotlight.renderModelCache.put(tileEntity, model);
        return model;
    }
    
    @Nonnull
    @Override
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockSpotlight.field_185505_j;
    }
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof TileSpotlight)) {
            return this.getInventoryModel(null);
        }
        BoxModel model = BlockSpotlight.worldModelCache.get(tileEntity);
        if (model != null) {
            return model;
        }
        if (state == null) {
            state = world.func_180495_p(pos);
        }
        final TileSpotlight spotlight = (TileSpotlight)tileEntity;
        model = new BoxModel();
        model.addAll(this.getStandModel((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL)));
        final BoxRotatable lamp = new BoxRotatable(0.1875f, 0.3125f, 0.3125f, 0.8125f, 0.6875f, 0.6875f);
        lamp.setTexture("spotlight");
        lamp.setTextureBounds(new float[][] { { 10.0f, 10.0f, 0.0f, 16.0f }, { 0.0f, 10.0f, 10.0f, 16.0f }, { 0.0f, 10.0f, 10.0f, 16.0f }, { 10.0f, 10.0f, 0.0f, 16.0f }, { 10.0f, 10.0f, 16.0f, 16.0f }, { spotlight.active ? 10.0f : 0.0f, 0.0f, spotlight.active ? 16.0f : 6.0f, 6.0f } });
        final float[] normal = spotlight.getBaseNormal(state).clone();
        final float x = normal[0];
        final float y = normal[1];
        final float z = normal[2];
        lamp.rotate(MathHelper.func_76129_c(1.0f - y * y), y, 0.5f, 0.5f, 0.5f, 0.0f, 0.0f, 1.0f);
        lamp.rotate(x, -z, 0.5f, 0.5f, 0.5f, 0.0f, 1.0f, 0.0f);
        ((ArrayList<BoxRotatable>)model).add(lamp);
        BlockSpotlight.worldModelCache.put(tileEntity, model);
        return model;
    }
    
    @Override
    public void clearCaches() {
        this.invCache = null;
        BlockSpotlight.worldModelCache.clear();
        BlockSpotlight.renderModelCache.clear();
    }
    
    @Nonnull
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        BoxModel inv = this.invCache;
        if (inv != null) {
            return this.invCache;
        }
        inv = new BoxModel();
        inv.addAll(this.getStandModel(EnumFacing.UP));
        inv.addBoxI(3, 5, 5, 13, 11, 11, "spotlight").textureBounds = new float[][] { { 10.0f, 0.0f, 0.0f, 6.0f }, { 0.0f, 0.0f, 10.0f, 6.0f }, { 10.0f, 0.0f, 0.0f, 6.0f }, { 0.0f, 0.0f, 10.0f, 6.0f }, { 10.0f, 0.0f, 16.0f, 6.0f }, { 0.0f, 10.0f, 6.0f, 16.0f } };
        return this.invCache = inv;
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        tooltip.add(Lang.translateArgs("Power Required: %s GP", 4.0f));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileSpotlight();
    }
    
    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
    }
    
    static {
        worldModelCache = new WeakHashMap<TileEntity, BoxModel>();
        renderModelCache = new WeakHashMap<TileEntity, BoxModel>(1);
    }
}
