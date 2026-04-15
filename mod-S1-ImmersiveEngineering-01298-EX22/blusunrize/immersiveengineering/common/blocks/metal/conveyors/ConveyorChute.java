// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import java.util.Collections;
import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.client.model.IModel;
import blusunrize.immersiveengineering.client.ClientUtils;
import org.lwjgl.util.vector.Vector3f;
import java.util.Collection;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraft.client.renderer.block.model.ModelRotation;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.ArrayList;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;

public class ConveyorChute extends ConveyorVertical
{
    private static final String NBT_POS = "immersiveengineering:chutePos";
    private static final String NBT_TIME = "immersiveengineering:chuteTime";
    private int sheetmetalType;
    private boolean diagonal;
    static final List<AxisAlignedBB> selectionBoxes;
    static final AxisAlignedBB[] bounds;
    @SideOnly(Side.CLIENT)
    private static IBakedModel[][] chuteModel;
    @SideOnly(Side.CLIENT)
    private static Function<ResourceLocation, TextureAtlasSprite>[] TEXTURE_GETTERS;
    @SideOnly(Side.CLIENT)
    private static boolean initTextures;
    
    private ConveyorChute(final int sheetmetalType) {
        this.sheetmetalType = BlockTypes_MetalsAll.IRON.getMeta();
        this.diagonal = false;
        this.sheetmetalType = sheetmetalType;
    }
    
    @Override
    public String getModelCacheKey(final TileEntity tile, final EnumFacing facing) {
        String key = ConveyorHandler.reverseClassRegistry.get(this.getClass()).toString();
        key = key + "f" + facing.ordinal();
        key = key + "a" + (this.isActive(tile) ? 1 : 0);
        key = key + "c" + this.getDyeColour();
        key = key + "t" + this.sheetmetalType;
        key = key + "d" + this.diagonal;
        key += "w";
        for (final EnumFacing d : EnumFacing.field_176754_o) {
            key += (this.renderWall(tile, d, facing) ? "1" : "0");
        }
        return key;
    }
    
    @Override
    public EnumFacing[] sigTransportDirections(final TileEntity conveyorTile, final EnumFacing facing) {
        return new EnumFacing[] { EnumFacing.DOWN, facing };
    }
    
    @Override
    public void onEntityCollision(final TileEntity tile, final Entity entity, final EnumFacing facing) {
        boolean contact = false;
        if (!this.diagonal) {
            contact = (entity.field_70163_u - tile.func_174877_v().func_177956_o() <= 0.125);
        }
        else if (facing == EnumFacing.NORTH) {
            contact = (entity.field_70161_v - tile.func_174877_v().func_177952_p() <= 0.125);
        }
        else if (facing == EnumFacing.SOUTH) {
            contact = (entity.field_70161_v - tile.func_174877_v().func_177952_p() >= 0.875);
        }
        else if (facing == EnumFacing.WEST) {
            contact = (entity.field_70165_t - tile.func_174877_v().func_177958_n() <= 0.125);
        }
        else if (facing == EnumFacing.EAST) {
            contact = (entity.field_70165_t - tile.func_174877_v().func_177958_n() >= 0.875);
        }
        if (this.diagonal && entity.field_70163_u - tile.func_174877_v().func_177956_o() <= 0.625) {
            final long time = System.currentTimeMillis();
            final String hash = Integer.toHexString(tile.func_174877_v().hashCode());
            if (entity.field_70130_N > 0.75 || entity.field_70131_O > 0.75) {
                final double py = (entity.field_70131_O > 1.0f) ? (tile.func_174877_v().func_177956_o() - (entity.field_70131_O - 1.0f)) : entity.field_70163_u;
                entity.func_70107_b(entity.field_70165_t + facing.func_82601_c(), py, entity.field_70161_v + facing.func_82599_e());
            }
            else {
                if (entity.field_70181_x == 0.0) {
                    entity.field_70181_x = 0.015;
                }
                entity.field_70159_w = facing.func_82601_c();
                entity.field_70179_y = facing.func_82599_e();
            }
            if (!contact && (!entity.getEntityData().func_74764_b("immersiveengineering:chutePos") || !hash.equals(entity.getEntityData().func_74779_i("immersiveengineering:chutePos")) || time - entity.getEntityData().func_74763_f("immersiveengineering:chuteTime") > 1000L)) {
                tile.func_145831_w().func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, IESounds.chute, SoundCategory.BLOCKS, 0.6f + 0.4f * tile.func_145831_w().field_73012_v.nextFloat(), 0.5f + 0.5f * tile.func_145831_w().field_73012_v.nextFloat());
                entity.getEntityData().func_74778_a("immersiveengineering:chutePos", hash);
                entity.getEntityData().func_74772_a("immersiveengineering:chuteTime", time);
            }
        }
        if (entity instanceof EntityItem) {
            final EntityItem item = (EntityItem)entity;
            item.func_174867_a(10);
            if (!contact) {
                item.func_174873_u();
                ConveyorHandler.applyMagnetSupression(entity, (ConveyorHandler.IConveyorTile)tile);
            }
            else {
                final TileEntity inventoryTile = Utils.getExistingTileEntity(tile.func_145831_w(), this.diagonal ? tile.func_174877_v().func_177972_a(facing) : tile.func_174877_v().func_177977_b());
                if (!(inventoryTile instanceof ConveyorHandler.IConveyorTile)) {
                    ConveyorHandler.revertMagnetSupression(entity, (ConveyorHandler.IConveyorTile)tile);
                    if (!tile.func_145831_w().field_72995_K && inventoryTile != null) {
                        final ItemStack stack = item.func_92059_d();
                        if (!stack.func_190926_b()) {
                            final ItemStack ret = Utils.insertStackIntoInventory(inventoryTile, stack, this.diagonal ? facing.func_176734_d() : EnumFacing.UP);
                            if (ret.func_190926_b()) {
                                entity.func_70106_y();
                            }
                            else if (ret.func_190916_E() < stack.func_190916_E()) {
                                item.func_92058_a(ret);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void onItemDeployed(final TileEntity tile, final EntityItem entity, final EnumFacing facing) {
        entity.func_174867_a(10);
    }
    
    @Override
    public boolean playerInteraction(final TileEntity tile, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ, final EnumFacing side) {
        if (Utils.isHammer(heldItem) && player.func_70093_af()) {
            this.diagonal = !this.diagonal;
            return true;
        }
        return false;
    }
    
    @Override
    public List<AxisAlignedBB> getSelectionBoxes(final TileEntity tile, final EnumFacing facing) {
        return ConveyorChute.selectionBoxes;
    }
    
    @Override
    public List<AxisAlignedBB> getColisionBoxes(final TileEntity tile, final EnumFacing facing) {
        final ArrayList<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>();
        for (final EnumFacing f : EnumFacing.field_176754_o) {
            if (!this.isInwardConveyor(tile, f) && (!this.diagonal || f != facing)) {
                list.add(ConveyorChute.bounds[f.ordinal() - 2]);
            }
        }
        if (this.diagonal) {
            list.add(ConveyorChute.conveyorBounds);
        }
        return list;
    }
    
    @SideOnly(Side.CLIENT)
    public static void clientInit() {
        ConveyorChute.chuteModel = new IBakedModel[BlockTypes_MetalsAll.values().length][];
        ConveyorChute.TEXTURE_GETTERS = new Function[BlockTypes_MetalsAll.values().length];
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
        if (!ConveyorChute.initTextures) {
            for (final BlockTypes_MetalsAll metal : BlockTypes_MetalsAll.values()) {
                ConveyorChute.TEXTURE_GETTERS[metal.getMeta()] = (Function<ResourceLocation, TextureAtlasSprite>)(rl -> Minecraft.func_71410_x().func_147117_R().func_110572_b("immersiveengineering:blocks/sheetmetal_" + metal.func_176610_l()));
            }
            ConveyorChute.initTextures = true;
        }
        if (this.sheetmetalType < 0 || this.sheetmetalType >= ConveyorChute.TEXTURE_GETTERS.length) {
            return baseModel;
        }
        final Function<ResourceLocation, TextureAtlasSprite> textureGetter = ConveyorChute.TEXTURE_GETTERS[this.sheetmetalType];
        if (ConveyorChute.chuteModel[this.sheetmetalType] == null) {
            try {
                final IModel iModel = ModelLoaderRegistry.getModel(new ResourceLocation("immersiveengineering:block/metal_device/chute.obj"));
                ConveyorChute.chuteModel[this.sheetmetalType] = new IBakedModel[] { iModel.bake((IModelState)new OBJModel.OBJState((List)ImmutableList.of((Object)"base"), true, (IModelState)ModelRotation.X0_Y180), DefaultVertexFormats.field_176599_b, (Function)textureGetter), iModel.bake((IModelState)new OBJModel.OBJState((List)ImmutableList.of((Object)"base"), true, (IModelState)ModelRotation.X0_Y0), DefaultVertexFormats.field_176599_b, (Function)textureGetter), iModel.bake((IModelState)new OBJModel.OBJState((List)ImmutableList.of((Object)"base"), true, (IModelState)ModelRotation.X0_Y90), DefaultVertexFormats.field_176599_b, (Function)textureGetter), iModel.bake((IModelState)new OBJModel.OBJState((List)ImmutableList.of((Object)"base"), true, (IModelState)ModelRotation.X0_Y270), DefaultVertexFormats.field_176599_b, (Function)textureGetter) };
            }
            catch (final Exception ex) {}
        }
        final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
        final Matrix4 matrix = new Matrix4(facing);
        baseModel.clear();
        if (this.diagonal) {
            final IBlockState bs = (tile != null && tile.func_145831_w() != null) ? tile.func_145831_w().func_180495_p(tile.func_174877_v()) : IEContent.blockConveyor.func_176223_P();
            if (ConveyorChute.chuteModel[this.sheetmetalType] != null && facing.ordinal() >= 2) {
                baseModel.addAll(ConveyorChute.chuteModel[this.sheetmetalType][facing.ordinal() - 2].func_188616_a(bs, (EnumFacing)null, 0L));
            }
        }
        else {
            final Function<EnumFacing, TextureAtlasSprite> getSprite = (Function<EnumFacing, TextureAtlasSprite>)(f -> textureGetter.apply(null));
            baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0625f, 1.0f, 0.0625f), matrix, facing, getSprite, colour));
            baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.0f, 0.9375f), new Vector3f(0.0625f, 1.0f, 1.0f), matrix, facing, getSprite, colour));
            baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0625f), matrix, facing, getSprite, colour));
            baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.0f, 0.9375f), new Vector3f(1.0f, 1.0f, 1.0f), matrix, facing, getSprite, colour));
            if (this.renderWall(tile, EnumFacing.NORTH, facing)) {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0625f, 0.0f, 0.0f), new Vector3f(0.9375f, 1.0f, 0.0625f), matrix, facing, getSprite, colour));
            }
            if (this.renderWall(tile, EnumFacing.SOUTH, facing)) {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0625f, 0.0f, 0.9375f), new Vector3f(0.9375f, 1.0f, 1.0f), matrix, facing, getSprite, colour));
            }
            if (this.renderWall(tile, EnumFacing.WEST, facing)) {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.0f, 0.0625f), new Vector3f(0.0625f, 1.0f, 0.9375f), matrix, facing, getSprite, colour));
            }
            if (this.renderWall(tile, EnumFacing.EAST, facing)) {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.0f, 0.0625f), new Vector3f(1.0f, 1.0f, 0.9375f), matrix, facing, getSprite, colour));
            }
        }
        return baseModel;
    }
    
    private boolean renderWall(@Nullable final TileEntity tile, final EnumFacing direction, final EnumFacing facing) {
        return tile == null || !this.isInwardConveyor(tile, Utils.rotateFacingTowardsDir(direction, facing));
    }
    
    @Override
    public NBTTagCompound writeConveyorNBT() {
        final NBTTagCompound nbt = super.writeConveyorNBT();
        nbt.func_74768_a("sheetmetalType", this.sheetmetalType);
        nbt.func_74757_a("diagonal", this.diagonal);
        return nbt;
    }
    
    @Override
    public void readConveyorNBT(final NBTTagCompound nbt) {
        super.readConveyorNBT(nbt);
        this.sheetmetalType = nbt.func_74762_e("sheetmetalType");
        this.diagonal = nbt.func_74767_n("diagonal");
    }
    
    static {
        selectionBoxes = Collections.singletonList(Block.field_185505_j);
        bounds = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625), new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 1.0, 1.0), new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 1.0, 1.0) };
    }
    
    public static class ConveyorChuteIron extends ConveyorChute
    {
        public ConveyorChuteIron() {
            super(BlockTypes_MetalsAll.IRON.getMeta(), null);
        }
    }
    
    public static class ConveyorChuteSteel extends ConveyorChute
    {
        public ConveyorChuteSteel() {
            super(BlockTypes_MetalsAll.STEEL.getMeta(), null);
        }
    }
    
    public static class ConveyorChuteAluminum extends ConveyorChute
    {
        public ConveyorChuteAluminum() {
            super(BlockTypes_MetalsAll.ALUMINUM.getMeta(), null);
        }
    }
    
    public static class ConveyorChuteCopper extends ConveyorChute
    {
        public ConveyorChuteCopper() {
            super(BlockTypes_MetalsAll.COPPER.getMeta(), null);
        }
    }
}
