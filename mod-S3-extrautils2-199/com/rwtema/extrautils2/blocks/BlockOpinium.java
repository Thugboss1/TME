// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import com.rwtema.extrautils2.items.ItemIngredients;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.FaceBakery;
import com.rwtema.extrautils2.transfernodes.FacingHelper;
import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import javax.vecmath.Matrix4f;
import javax.vecmath.Vector3f;
import java.util.ArrayList;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.BoxQuadListDeferred;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.init.Items;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.items.itemmatching.IMatcherMaker;
import com.rwtema.extrautils2.backend.XUBlockTESR;

public class BlockOpinium extends XUBlockTESR
{
    public static final int NUM_TIERS;
    static final IMatcherMaker[] tierList;
    static final int NUMBER_ORBITS = 4;
    static final int NUMBER_SUBORBITS = 0;
    static final float ORBIT_REDUCTION = 0.25f;
    static final float CORE_REDUCTION = 0.375f;
    static final float ORBIT_DISTANCE = 0.4375f;
    static final float SUB_ORBIT_DISTANCE = 0.25f;
    static final float SUB_ORBIT_REDUCTION = 0.0625f;
    
    public static void addRecipes() {
        CraftingHelper.addShaped("opinium_0", new ItemStack((Block)XU2Entries.openium.value, 1, 0), " o ", "oio", " o ", 'o', BlockOpinium.tierList[0].getCraftingObject(), 'i', BlockOpinium.tierList[1].getCraftingObject());
        for (int i = 1; i < BlockOpinium.NUM_TIERS; ++i) {
            final Object outside = new ItemStack((Block)XU2Entries.openium.value, 1, i - 1);
            final Object middle = BlockOpinium.tierList[i].getCraftingObject();
            final Object inside = BlockOpinium.tierList[i + 1].getCraftingObject();
            CraftingHelper.addShaped("opinium_" + i, new ItemStack((Block)XU2Entries.openium.value, 1, i), " o ", "mim", " o ", 'o', outside, 'i', inside, 'm', middle);
        }
    }
    
    @Override
    public BoxModel getWorldModel(@Nullable final ItemStack stack, final IBlockState state, final float timer) {
        return new BoxModel(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public String getSuffix(final ItemStack stack) {
        return String.valueOf(stack.func_77960_j());
    }
    
    @Override
    public void getSubBlocksBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> list) {
        for (int i = 0; i < BlockOpinium.NUM_TIERS; ++i) {
            list.add(new ItemStack(itemIn, 1, i));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getRenderModel(final ItemStack raw, final IBlockState state, final float renderTimer) {
        final BoxModel model = new BoxModel();
        model.sprite = this.getModel(new ItemStack(Items.field_151042_j)).func_177554_e();
        if (StackHelper.isEmpty(raw)) {
            return model;
        }
        final int tier = raw.func_77960_j();
        if (tier < 0 || tier >= BlockOpinium.NUM_TIERS) {
            return model;
        }
        ((ArrayList<BoxQuadListDeferred>)model).add(new BoxQuadListDeferred(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, () -> this.getModel(BlockOpinium.tierList[tier + 1].getMainStack()).func_177554_e(), side -> (side == null) ? this.createQuads(tier) : ImmutableList.of()));
        return model;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public List<BakedQuad> createQuads(final int tier) {
        float renderTimer = MCTimer.renderTimer;
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        renderTimer /= 2.0f;
        renderTimer += tier * tier + tier * 1.21f;
        final IBakedModel centerModel = this.getModel(BlockOpinium.tierList[tier + 1].getMainStack());
        final IBakedModel orbitModel = this.getModel(BlockOpinium.tierList[tier].getMainStack());
        final IBakedModel subOrbitModel = (tier == 0) ? null : this.getModel(BlockOpinium.tierList[tier - 1].getMainStack());
        final Vector3f ring_axis_a = new Vector3f(0.0f, 1.0f, 0.0f);
        final Vector3f ring_axis_b = new Vector3f(1.0f, 0.0f, 0.0f);
        final Vector3f ring_axis_c = new Vector3f(0.0f, 0.0f, 1.0f);
        final Matrix4f mat = new Matrix4f();
        mat.setIdentity();
        float r = renderTimer / 5.0f;
        final Vector3f[] array;
        final Vector3f[] vecs = array = new Vector3f[] { new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f) };
        for (final Vector3f subAxis : array) {
            QuadHelper.rotate(r, subAxis.x, subAxis.y, subAxis.z, mat, mat);
            r *= 0.546f;
        }
        mat.transform(ring_axis_a);
        mat.transform(ring_axis_b);
        mat.transform(ring_axis_c);
        mat.setIdentity();
        r = renderTimer / 2.0f;
        for (final Vector3f subAxis : vecs) {
            QuadHelper.rotate(r, subAxis.x, subAxis.y, subAxis.z, mat, mat);
            r /= 2.0f;
        }
        final Vector3f orbit_axis = new Vector3f(0.0f, 1.0f, 0.0f);
        mat.transform(orbit_axis);
        mat.setIdentity();
        QuadHelper.translate(mat, -0.5f, -0.5f, -0.5f);
        mat.mul(0.375f);
        QuadHelper.rotate(MCTimer.renderTimer / 15.0f, 0.0f, 1.0f, 0.0f, mat, mat);
        QuadHelper.translate(mat, 0.5f, 0.5f, 0.5f);
        if (centerModel != null) {
            for (final EnumFacing facing : FacingHelper.facingPlusNull) {
                for (final BakedQuad bakedQuad : centerModel.func_188616_a((IBlockState)null, facing, 0L)) {
                    quads.add(QuadHelper.applyMatrixTransform(bakedQuad, mat));
                }
            }
        }
        for (int i = 0; i < 4; ++i) {
            final float ang = (float)(i * 3.141592653589793 * 2.0) / 4.0f;
            mat.setIdentity();
            QuadHelper.translate(mat, -0.5f, -0.5f, -0.5f);
            QuadHelper.scale(mat, 0.25f);
            QuadHelper.rotate(renderTimer / 6.0f + ang, orbit_axis, mat);
            final float ca = (float)Math.cos(ang);
            final float sa = (float)Math.sin(ang);
            QuadHelper.translate(mat, (ring_axis_a.x * ca + ring_axis_b.x * sa) * 0.4375f, (ring_axis_a.y * ca + ring_axis_b.y * sa) * 0.4375f, (ring_axis_a.z * ca + ring_axis_b.z * sa) * 0.4375f);
            QuadHelper.translate(mat, 0.5f, 0.5f, 0.5f);
            if (orbitModel != null) {
                for (final EnumFacing facing2 : FacingHelper.facingPlusNull) {
                    for (final BakedQuad bakedQuad2 : orbitModel.func_188616_a((IBlockState)null, facing2, 0L)) {
                        quads.add(QuadHelper.applyMatrixTransform(bakedQuad2, mat));
                    }
                }
            }
            if (subOrbitModel != null) {
                for (int j = 0; j < 0; ++j) {
                    final float ang2 = (float)(j * 3.141592653589793 * 2.0) / 0.0f + renderTimer / 4.6f + ang * 24.434f + i * i;
                    mat.setIdentity();
                    QuadHelper.translate(mat, -0.5f, -0.5f, -0.5f);
                    QuadHelper.scale(mat, 0.0625f);
                    final float ca2 = (float)Math.cos(ang2);
                    final float sa2 = (float)Math.sin(ang2);
                    QuadHelper.translate(mat, (ring_axis_c.x * ca2 + ring_axis_b.x * sa2) * 0.25f, (ring_axis_c.y * ca2 + ring_axis_b.y * sa2) * 0.25f, (ring_axis_c.z * ca2 + ring_axis_b.z * sa2) * 0.25f);
                    QuadHelper.rotate(renderTimer / 6.0f + ang2 + ang + i, orbit_axis, mat);
                    QuadHelper.translate(mat, (ring_axis_a.x * ca + ring_axis_b.x * sa) * 0.4375f, (ring_axis_a.y * ca + ring_axis_b.y * sa) * 0.4375f, (ring_axis_a.z * ca + ring_axis_b.z * sa) * 0.4375f);
                    QuadHelper.translate(mat, 0.5f, 0.5f, 0.5f);
                    for (final EnumFacing facing3 : FacingHelper.facingPlusNull) {
                        for (final BakedQuad bakedQuad3 : subOrbitModel.func_188616_a((IBlockState)null, facing3, 0L)) {
                            quads.add(QuadHelper.applyMatrixTransform(bakedQuad3, mat));
                        }
                    }
                }
            }
        }
        for (final BakedQuad quad : quads) {
            final int[] vertexData = quad.func_178209_a();
            final EnumFacing enumfacing = FaceBakery.func_178410_a(vertexData);
            ForgeHooksClient.fillNormal(vertexData, enumfacing);
        }
        return quads;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    private IBakedModel getModel(final ItemStack stack) {
        final IBakedModel duplicateModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(stack);
        return duplicateModel.func_188617_f().handleItemState(duplicateModel, stack, (World)null, (EntityLivingBase)null);
    }
    
    static {
        tierList = new IMatcherMaker[] { ItemRef.wrap(ItemIngredients.Type.RED_COAL.newStack()), new IMatcherMaker.MatcherMakerOreDic("blockIron"), new IMatcherMaker.MatcherMakerOreDic("blockGold"), new IMatcherMaker.MatcherMakerOreDic("blockDiamond"), new IMatcherMaker.MatcherMakerOreDic("blockEmerald"), ItemRef.wrap(Blocks.field_185766_cS), ItemRef.wrap(Items.field_151062_by), ItemRef.wrap(Items.field_185160_cR), ItemRef.wrap(Items.field_151156_bN), new IMatcherMaker.MatcherMakerOreDic("ingotIron") };
        NUM_TIERS = BlockOpinium.tierList.length - 1;
    }
}
