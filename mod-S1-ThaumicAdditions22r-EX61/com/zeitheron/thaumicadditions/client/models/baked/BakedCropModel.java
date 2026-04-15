// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.models.baked;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import org.lwjgl.util.vector.Vector3f;
import com.zeitheron.hammercore.client.model.mc.BakedConnectModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import com.zeitheron.thaumicadditions.blocks.plants.BlockVisCrop;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class BakedCropModel implements IBakedModel
{
    public static final String[] textures0;
    public static final String[] textures1;
    IBlockState state;
    int age;
    
    public BakedCropModel(final IBlockState state) {
        this.state = state;
        if (!state.func_177227_a().contains(BlockVisCrop.AGE_5)) {
            return;
        }
        this.age = (int)state.func_177229_b((IProperty)BlockVisCrop.AGE_5);
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (side == null || !state.func_177227_a().contains(BlockVisCrop.AGE_5)) {
            return Collections.emptyList();
        }
        final int age = (int)state.func_177229_b((IProperty)BlockVisCrop.AGE_5);
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        final String tx0 = BakedCropModel.textures0[age];
        final String tx2 = BakedCropModel.textures1[age];
        final TextureAtlasSprite[] sprites = new TextureAtlasSprite[tx2.isEmpty() ? 1 : 2];
        sprites[0] = Minecraft.func_71410_x().func_147117_R().func_110572_b(tx0);
        if (sprites.length > 1) {
            sprites[1] = Minecraft.func_71410_x().func_147117_R().func_110572_b(tx2);
        }
        int index = 0;
        for (final TextureAtlasSprite sprite : sprites) {
            if (side.func_176740_k() == EnumFacing.Axis.X) {
                quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f(4.0f, -1.0f, 0.0f), new Vector3f(4.0f, 15.0f, 16.0f), new BlockPartFace((EnumFacing)null, index, "#crop", new BlockFaceUV(new float[] { 0.0f, 0.0f, 16.0f, 16.0f }, 0)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, false));
                quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f(12.0f, -1.0f, 0.0f), new Vector3f(12.0f, 15.0f, 16.0f), new BlockPartFace((EnumFacing)null, index, "#crop", new BlockFaceUV(new float[] { 0.0f, 0.0f, 16.0f, 16.0f }, 0)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, false));
            }
            if (side.func_176740_k() == EnumFacing.Axis.Z) {
                quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f(0.0f, -1.0f, 4.0f), new Vector3f(16.0f, 15.0f, 4.0f), new BlockPartFace((EnumFacing)null, index, "#crop", new BlockFaceUV(new float[] { 0.0f, 0.0f, 16.0f, 16.0f }, 0)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, false));
                quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f(0.0f, -1.0f, 12.0f), new Vector3f(16.0f, 15.0f, 12.0f), new BlockPartFace((EnumFacing)null, index, "#crop", new BlockFaceUV(new float[] { 0.0f, 0.0f, 16.0f, 16.0f }, 0)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, false));
            }
            ++index;
        }
        return quads;
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return true;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(BakedCropModel.textures0[this.age]);
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    static {
        textures0 = new String[] { "thaumadditions:blocks/vis_crop/10", "thaumadditions:blocks/vis_crop/20", "thaumadditions:blocks/vis_crop/30", "thaumadditions:blocks/vis_crop/40", "thaumadditions:blocks/vis_crop/50" };
        textures1 = new String[] { "", "", "thaumadditions:blocks/vis_crop/31", "thaumadditions:blocks/vis_crop/41", "thaumadditions:blocks/vis_crop/51" };
    }
}
