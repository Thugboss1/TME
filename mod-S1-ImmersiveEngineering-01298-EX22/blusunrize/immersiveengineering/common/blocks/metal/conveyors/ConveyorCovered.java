// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.oredict.OreDictionary;
import java.util.function.Consumer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import blusunrize.immersiveengineering.client.ClientUtils;
import org.lwjgl.util.vector.Vector3f;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import com.google.common.base.Function;
import java.util.ArrayList;

public class ConveyorCovered extends ConveyorBasic
{
    public static ArrayList<Function<ItemStack, Boolean>> validCoveyorCovers;
    public ItemStack cover;
    static final ItemStack defaultCover;
    static final AxisAlignedBB topBox;
    
    public ConveyorCovered() {
        this.cover = ItemStack.field_190927_a;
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
    public String getModelCacheKey(final TileEntity tile, final EnumFacing facing) {
        String key = super.getModelCacheKey(tile, facing);
        if (!this.cover.func_190926_b()) {
            key = key + "s" + this.cover.func_77973_b().getRegistryName() + this.cover.func_77960_j();
        }
        return key;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
        addCoverToQuads(baseModel, tile, facing, () -> this.cover, this.getConveyorDirection(), new boolean[] { tile == null || this.renderWall(tile, facing, 0), tile == null || this.renderWall(tile, facing, 1) });
        return baseModel;
    }
    
    static void addCoverToQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing, final Supplier<ItemStack> coverGet, final ConveyorHandler.ConveyorDirection conDir, final boolean[] walls) {
        final ItemStack cover = coverGet.get().func_190926_b() ? ConveyorCovered.defaultCover : coverGet.get();
        final Block b = Block.func_149634_a(cover.func_77973_b());
        final IBlockState state = cover.func_190926_b() ? Blocks.field_150348_b.func_176223_P() : b.func_176203_a(cover.func_77960_j());
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state);
        if (model != null) {
            final TextureAtlasSprite sprite = model.func_177554_e();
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
            final java.util.function.Function<EnumFacing, TextureAtlasSprite> getSprite = (java.util.function.Function<EnumFacing, TextureAtlasSprite>)(f -> sprites.containsKey(f) ? sprites.get(f) : sprite);
            final java.util.function.Function<EnumFacing, TextureAtlasSprite> getSpriteHorizontal = (java.util.function.Function<EnumFacing, TextureAtlasSprite>)(f -> (f.func_176740_k() == EnumFacing.Axis.Y) ? null : (sprites.containsKey(f) ? sprites.get(f) : sprite));
            final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
            final Matrix4 matrix = new Matrix4(facing);
            final java.util.function.Function<Vector3f[], Vector3f[]> vertexTransformer = (java.util.function.Function<Vector3f[], Vector3f[]>)((conDir == ConveyorHandler.ConveyorDirection.HORIZONTAL) ? (vertices -> vertices) : (vertices -> {
                final Vector3f[] ret = new Vector3f[vertices.length];
                for (int j = 0; j < ret.length; ++j) {
                    new Vector3f(vertices[j].x, vertices[j].y + ((vertices[j].z == ((conDir != ConveyorHandler.ConveyorDirection.UP) ? 1 : 0)) ? 1 : 0), vertices[j].z);
                    final Vector3f vector3f;
                    final Object o;
                    final int n;
                    o[n] = vector3f;
                }
                return ret;
            }));
            baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.75f, 0.0f), new Vector3f(1.0f, 1.0f, 1.0f), matrix, facing, vertexTransformer, getSprite, colour));
            if (walls[0]) {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.1875f, 0.0f), new Vector3f(0.0625f, 0.75f, 1.0f), matrix, facing, vertexTransformer, getSpriteHorizontal, colour));
            }
            else {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.1875f, 0.0f), new Vector3f(0.0625f, 0.75f, 0.0625f), matrix, facing, getSpriteHorizontal, colour));
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.0f, 0.1875f, 0.9375f), new Vector3f(0.0625f, 0.75f, 1.0f), matrix, facing, getSpriteHorizontal, colour));
            }
            if (walls[1]) {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.1875f, 0.0f), new Vector3f(1.0f, 0.75f, 1.0f), matrix, facing, vertexTransformer, getSpriteHorizontal, colour));
            }
            else {
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.1875f, 0.0f), new Vector3f(1.0f, 0.75f, 0.0625f), matrix, facing, getSpriteHorizontal, colour));
                baseModel.addAll(ClientUtils.createBakedBox(new Vector3f(0.9375f, 0.1875f, 0.9375f), new Vector3f(1.0f, 0.75f, 1.0f), matrix, facing, getSpriteHorizontal, colour));
            }
        }
    }
    
    @Override
    public boolean playerInteraction(final TileEntity tile, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ, final EnumFacing side) {
        return handleCoverInteraction(tile, player, hand, heldItem, () -> this.cover, itemStack -> this.cover = itemStack);
    }
    
    static boolean handleCoverInteraction(final TileEntity tile, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final Supplier<ItemStack> coverGet, final Consumer<ItemStack> coverSet) {
        final ItemStack cover = coverGet.get();
        if (heldItem.func_190926_b() && player.func_70093_af() && !cover.func_190926_b()) {
            if (!tile.func_145831_w().field_72995_K && tile.func_145831_w().func_82736_K().func_82766_b("doTileDrops")) {
                final EntityItem entityitem = player.func_71019_a(cover.func_77946_l(), false);
                if (entityitem != null) {
                    entityitem.func_174868_q();
                }
            }
            coverSet.accept(ItemStack.field_190927_a);
            return true;
        }
        if (!heldItem.func_190926_b() && !player.func_70093_af()) {
            for (final Function<ItemStack, Boolean> func : ConveyorCovered.validCoveyorCovers) {
                if (func.apply((Object)heldItem) == Boolean.TRUE && !OreDictionary.itemMatches(cover, heldItem, true)) {
                    if (!tile.func_145831_w().field_72995_K && !cover.func_190926_b() && tile.func_145831_w().func_82736_K().func_82766_b("doTileDrops")) {
                        final EntityItem entityitem2 = player.func_71019_a(cover.func_77946_l(), false);
                        if (entityitem2 != null) {
                            entityitem2.func_174868_q();
                        }
                    }
                    coverSet.accept(Utils.copyStackWithAmount(heldItem, 1));
                    heldItem.func_190918_g(1);
                    if (heldItem.func_190916_E() <= 0) {
                        player.func_184611_a(hand, heldItem);
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public List<AxisAlignedBB> getColisionBoxes(final TileEntity tile, final EnumFacing facing) {
        final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { ConveyorCovered.conveyorBounds });
        if (this.getConveyorDirection() == ConveyorHandler.ConveyorDirection.HORIZONTAL) {
            list.add(ConveyorCovered.topBox);
        }
        else {
            final boolean up = this.getConveyorDirection() == ConveyorHandler.ConveyorDirection.UP;
            list.add(new AxisAlignedBB(((facing == EnumFacing.WEST && !up) || (facing == EnumFacing.EAST && up)) ? 0.5 : 0.0, 1.75, ((facing == EnumFacing.NORTH && !up) || (facing == EnumFacing.SOUTH && up)) ? 0.5 : 0.0, ((facing == EnumFacing.WEST && up) || (facing == EnumFacing.EAST && !up)) ? 0.5 : 1.0, 2.0, ((facing == EnumFacing.NORTH && up) || (facing == EnumFacing.SOUTH && !up)) ? 0.5 : 1.0));
            list.add(new AxisAlignedBB(((facing == EnumFacing.WEST && up) || (facing == EnumFacing.EAST && !up)) ? 0.5 : 0.0, 1.25, ((facing == EnumFacing.NORTH && up) || (facing == EnumFacing.SOUTH && !up)) ? 0.5 : 0.0, ((facing == EnumFacing.WEST && !up) || (facing == EnumFacing.EAST && up)) ? 0.5 : 1.0, 1.5, ((facing == EnumFacing.NORTH && !up) || (facing == EnumFacing.SOUTH && up)) ? 0.5 : 1.0));
        }
        return list;
    }
    
    @Override
    public List<AxisAlignedBB> getSelectionBoxes(final TileEntity tile, final EnumFacing facing) {
        if (this.getConveyorDirection() == ConveyorHandler.ConveyorDirection.HORIZONTAL) {
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { Block.field_185505_j });
        }
        final boolean up = this.getConveyorDirection() == ConveyorHandler.ConveyorDirection.UP;
        final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(((facing == EnumFacing.WEST && !up) || (facing == EnumFacing.EAST && up)) ? 0.5 : 0.0, 0.5, ((facing == EnumFacing.NORTH && !up) || (facing == EnumFacing.SOUTH && up)) ? 0.5 : 0.0, ((facing == EnumFacing.WEST && up) || (facing == EnumFacing.EAST && !up)) ? 0.5 : 1.0, 2.0, ((facing == EnumFacing.NORTH && up) || (facing == EnumFacing.SOUTH && !up)) ? 0.5 : 1.0), new AxisAlignedBB(((facing == EnumFacing.WEST && up) || (facing == EnumFacing.EAST && !up)) ? 0.5 : 0.0, 0.0, ((facing == EnumFacing.NORTH && up) || (facing == EnumFacing.SOUTH && !up)) ? 0.5 : 0.0, ((facing == EnumFacing.WEST && !up) || (facing == EnumFacing.EAST && up)) ? 0.5 : 1.0, 1.5, ((facing == EnumFacing.NORTH && !up) || (facing == EnumFacing.SOUTH && up)) ? 0.5 : 1.0) });
        return list;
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
        ConveyorCovered.validCoveyorCovers = new ArrayList<Function<ItemStack, Boolean>>();
        final ArrayList<ItemStack> scaffolds = Lists.newArrayList((Object[])new ItemStack[] { new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_1.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_2.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_0.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_1.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_2.getMeta()) });
        ConveyorCovered.validCoveyorCovers.add((Function<ItemStack, Boolean>)new Function<ItemStack, Boolean>() {
            final /* synthetic */ ArrayList val$scaffolds = scaffolds;
            
            @Nullable
            public Boolean apply(@Nullable final ItemStack input) {
                if (input == null) {
                    return Boolean.FALSE;
                }
                for (final ItemStack stack : this.val$scaffolds) {
                    if (OreDictionary.itemMatches(stack, input, false)) {
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            }
        });
        ConveyorCovered.validCoveyorCovers.add((Function<ItemStack, Boolean>)(input -> (input == null) ? Boolean.FALSE : Utils.compareToOreName(input, "blockGlass")));
        defaultCover = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
        topBox = new AxisAlignedBB(0.0, 0.75, 0.0, 1.0, 1.0, 1.0);
    }
}
