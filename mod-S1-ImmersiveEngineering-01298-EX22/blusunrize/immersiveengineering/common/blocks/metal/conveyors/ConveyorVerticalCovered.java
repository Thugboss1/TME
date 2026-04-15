// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import java.util.Collections;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Function;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import java.util.Collection;
import blusunrize.immersiveengineering.client.models.ModelConveyor;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import blusunrize.immersiveengineering.client.ClientUtils;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.ArrayList;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.item.ItemStack;

public class ConveyorVerticalCovered extends ConveyorVertical
{
    public ItemStack cover;
    static final List<AxisAlignedBB> selectionBoxes;
    static final AxisAlignedBB[] topBounds;
    static final AxisAlignedBB[] topBoundsCorner;
    
    public ConveyorVerticalCovered() {
        this.cover = ItemStack.field_190927_a;
    }
    
    @Override
    public String getModelCacheKey(final TileEntity tile, final EnumFacing facing) {
        String key = ConveyorHandler.reverseClassRegistry.get(this.getClass()).toString();
        key = key + "f" + facing.ordinal();
        key = key + "a" + (this.isActive(tile) ? 1 : 0);
        key = key + "b" + (this.renderBottomBelt(tile, facing) ? ("1" + (this.isInwardConveyor(tile, facing.func_176734_d()) ? "1" : "0") + (this.renderBottomWall(tile, facing, 0) ? "1" : "0") + (this.renderBottomWall(tile, facing, 1) ? "1" : "0")) : "0000");
        key = key + "c" + this.getDyeColour();
        if (!this.cover.func_190926_b()) {
            key = key + "s" + this.cover.func_77973_b().getRegistryName() + this.cover.func_77960_j();
        }
        return key;
    }
    
    @Override
    public void onEntityCollision(final TileEntity tile, final Entity entity, final EnumFacing facing) {
        super.onEntityCollision(tile, entity, facing);
        if (entity instanceof EntityItem) {
            ((EntityItem)entity).func_174867_a(10);
        }
    }
    
    @Override
    public void onItemDeployed(final TileEntity tile, final EntityItem entity, final EnumFacing facing) {
        entity.func_174867_a(10);
    }
    
    @Override
    public boolean playerInteraction(final TileEntity tile, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ, final EnumFacing side) {
        return ConveyorCovered.handleCoverInteraction(tile, player, hand, heldItem, () -> this.cover, itemStack -> this.cover = itemStack);
    }
    
    @Override
    public List<AxisAlignedBB> getSelectionBoxes(final TileEntity tile, final EnumFacing facing) {
        return ConveyorVerticalCovered.selectionBoxes;
    }
    
    @Override
    public List<AxisAlignedBB> getColisionBoxes(final TileEntity tile, final EnumFacing facing) {
        final ArrayList list = new ArrayList();
        final boolean bottom = this.renderBottomBelt(tile, facing);
        if (facing.ordinal() > 1) {
            list.add(ConveyorVerticalCovered.verticalBounds[facing.ordinal() - 2]);
            list.add((bottom ? ConveyorVerticalCovered.topBoundsCorner : ConveyorVerticalCovered.topBounds)[facing.ordinal() - 2]);
        }
        if (bottom || list.isEmpty()) {
            list.add(ConveyorVerticalCovered.conveyorBounds);
        }
        return list;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
        final boolean renderBottom = tile != null && this.renderBottomBelt(tile, facing);
        boolean[] walls;
        if (renderBottom) {
            final TextureAtlasSprite sprite = ClientUtils.getSprite(this.isActive(tile) ? ConveyorBasic.texture_on : ConveyorBasic.texture_off);
            final TextureAtlasSprite spriteColour = ClientUtils.getSprite(this.getColouredStripesTexture());
            walls = new boolean[] { this.renderBottomWall(tile, facing, 0), this.renderBottomWall(tile, facing, 1) };
            baseModel.addAll(ModelConveyor.getBaseConveyor(facing, 0.875f, new Matrix4(facing), ConveyorHandler.ConveyorDirection.HORIZONTAL, sprite, walls, new boolean[] { true, false }, spriteColour, this.getDyeColour()));
        }
        else {
            walls = new boolean[] { true, true };
        }
        final ItemStack cover = this.cover.func_190926_b() ? ConveyorCovered.defaultCover : this.cover;
        final Block b = Block.func_149634_a(cover.func_77973_b());
        final IBlockState state = cover.func_190926_b() ? Blocks.field_150348_b.func_176223_P() : b.func_176203_a(cover.func_77960_j());
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state);
        if (model != null) {
            final TextureAtlasSprite sprite2 = model.func_177554_e();
            final HashMap<EnumFacing, TextureAtlasSprite> sprites = new HashMap<EnumFacing, TextureAtlasSprite>();
            final EnumFacing[] field_82609_l = EnumFacing.field_82609_l;
            EnumFacing f = null;
            for (int length = field_82609_l.length, i = 0; i < length; ++i) {
                f = field_82609_l[i];
                for (final BakedQuad q : model.func_188616_a(state, f, 0L)) {
                    if (q != null && q.func_187508_a() != null) {
                        sprites.put(f, q.func_187508_a());
                    }
                }
            }
            for (final BakedQuad q2 : model.func_188616_a(state, (EnumFacing)null, 0L)) {
                if (q2 != null && q2.func_187508_a() != null && q2.func_178210_d() != null) {
                    sprites.put(q2.func_178210_d(), q2.func_187508_a());
                }
            }
            final TextureAtlasSprite sprite;
            final Function<EnumFacing, TextureAtlasSprite> getSprite = (Function<EnumFacing, TextureAtlasSprite>)(f -> sprites.containsKey(f) ? sprites.get(f) : sprite);
            final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
            final Matrix4 matrix = new Matrix4(facing);
            if (!renderBottom) {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.0f, 0.75f), new Vector3f(1.0f, 1.0f, 1.0f), matrix, facing, getSprite, colour));
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.0f, 0.1875f), new Vector3f(0.0625f, 1.0f, 0.75f), matrix, facing, getSprite, colour));
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.0f, 0.1875f), new Vector3f(1.0f, 1.0f, 0.75f), matrix, facing, getSprite, colour));
            }
            else {
                final boolean straightInput = tile != null && this.isInwardConveyor(tile, facing.func_176734_d());
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.9375f, 0.75f), new Vector3f(1.0f, 1.0f, 1.0f), matrix, facing, getSprite, colour));
                if (!straightInput) {
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.1875f, 0.9375f), new Vector3f(1.0f, 1.0f, 1.0f), matrix, facing, getSprite, colour));
                }
                else {
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.75f, 0.9375f), new Vector3f(1.0f, 1.0f, 1.0f), matrix, facing, getSprite, colour));
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.1875f, 0.9375f), new Vector3f(0.0625f, 0.75f, 1.0f), matrix, facing, getSprite, colour));
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.1875f, 0.9375f), new Vector3f(1.0f, 0.75f, 1.0f), matrix, facing, getSprite, colour));
                }
                if (walls[0]) {
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.1875f, 0.1875f), new Vector3f(0.0625f, 1.0f, 0.9375f), matrix, facing, getSprite, colour));
                }
                else {
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.75f, 0.1875f), new Vector3f(0.0625f, 1.0f, 0.9375f), matrix, facing, getSprite, colour));
                }
                if (walls[1]) {
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.1875f, 0.1875f), new Vector3f(1.0f, 1.0f, 0.9375f), matrix, facing, getSprite, colour));
                }
                else {
                    baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.75f, 0.1875f), new Vector3f(1.0f, 1.0f, 0.9375f), matrix, facing, getSprite, colour));
                }
            }
        }
        return baseModel;
    }
    
    @Override
    public NBTTagCompound writeConveyorNBT() {
        final NBTTagCompound nbt = super.writeConveyorNBT();
        if (this.cover != null) {
            nbt.func_74782_a("cover", (NBTBase)this.cover.func_77955_b(new NBTTagCompound()));
        }
        return nbt;
    }
    
    @Override
    public void readConveyorNBT(final NBTTagCompound nbt) {
        super.readConveyorNBT(nbt);
        this.cover = new ItemStack(nbt.func_74775_l("cover"));
    }
    
    static {
        selectionBoxes = Collections.singletonList(Block.field_185505_j);
        topBounds = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.75, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.25), new AxisAlignedBB(0.75, 0.0, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.25, 1.0, 1.0) };
        topBoundsCorner = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.75, 0.75, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.75, 0.0, 1.0, 1.0, 0.25), new AxisAlignedBB(0.75, 0.75, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.75, 0.0, 0.25, 1.0, 1.0) };
    }
}
