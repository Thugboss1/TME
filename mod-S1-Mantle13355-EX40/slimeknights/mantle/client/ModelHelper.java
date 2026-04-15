// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client;

import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.client.model.pipeline.VertexTransformer;
import net.minecraftforge.common.model.IModelPart;
import net.minecraftforge.client.model.SimpleModelState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.Block;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.common.model.IModelState;

public class ModelHelper
{
    public static final IModelState DEFAULT_ITEM_STATE;
    public static final IModelState DEFAULT_TOOL_STATE;
    public static final TRSRTransformation BLOCK_THIRD_PERSON_RIGHT;
    public static final TRSRTransformation BLOCK_THIRD_PERSON_LEFT;
    
    public static TextureAtlasSprite getTextureFromBlock(final Block block, final int meta) {
        final IBlockState state = block.func_176203_a(meta);
        return Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178122_a(state);
    }
    
    public static TextureAtlasSprite getTextureFromBlockstate(final IBlockState state) {
        return Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178122_a(state);
    }
    
    public static BakedQuad colorQuad(final int color, final BakedQuad quad) {
        final ColorTransformer transformer = new ColorTransformer(color, quad.getFormat());
        quad.pipe((IVertexConsumer)transformer);
        return (BakedQuad)transformer.build();
    }
    
    private static TRSRTransformation get(final float tx, final float ty, final float tz, final float ax, final float ay, final float az, final float s) {
        return TRSRTransformation.blockCenterToCorner(new TRSRTransformation(new Vector3f(tx / 16.0f, ty / 16.0f, tz / 16.0f), TRSRTransformation.quatFromXYZDegrees(new Vector3f(ax, ay, az)), new Vector3f(s, s, s), (Quat4f)null));
    }
    
    static {
        ImmutableMap.Builder<IModelPart, TRSRTransformation> builder = (ImmutableMap.Builder<IModelPart, TRSRTransformation>)ImmutableMap.builder();
        builder.put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)get(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        builder.put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)get(0.0f, 13.0f, 7.0f, 0.0f, 180.0f, 0.0f, 1.0f));
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)get(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f));
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)get(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f));
        builder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)get(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f));
        builder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)get(1.13f, 3.2f, 1.13f, 0.0f, 90.0f, -25.0f, 0.68f));
        DEFAULT_ITEM_STATE = (IModelState)new SimpleModelState(builder.build());
        builder = (ImmutableMap.Builder<IModelPart, TRSRTransformation>)ImmutableMap.builder();
        builder.put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)get(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        builder.put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)get(0.0f, 13.0f, 7.0f, 0.0f, 180.0f, 0.0f, 1.0f));
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)get(0.0f, 4.0f, 0.5f, 0.0f, -90.0f, 55.0f, 0.85f));
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)get(0.0f, 4.0f, 0.5f, 0.0f, 90.0f, -55.0f, 0.85f));
        builder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)get(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f));
        builder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)get(1.13f, 3.2f, 1.13f, 0.0f, 90.0f, -25.0f, 0.68f));
        DEFAULT_TOOL_STATE = (IModelState)new SimpleModelState(builder.build());
        BLOCK_THIRD_PERSON_RIGHT = get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f);
        BLOCK_THIRD_PERSON_LEFT = get(0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.4f);
    }
    
    private static class ColorTransformer extends VertexTransformer
    {
        private final float r;
        private final float g;
        private final float b;
        private final float a;
        
        public ColorTransformer(final int color, final VertexFormat format) {
            super((IVertexConsumer)new UnpackedBakedQuad.Builder(format));
            int a = color >> 24;
            if (a == 0) {
                a = 255;
            }
            final int r = color >> 16 & 0xFF;
            final int g = color >> 8 & 0xFF;
            final int b = color >> 0 & 0xFF;
            this.r = r / 255.0f;
            this.g = g / 255.0f;
            this.b = b / 255.0f;
            this.a = a / 255.0f;
        }
        
        public void put(final int element, final float... data) {
            final VertexFormatElement.EnumUsage usage = this.parent.getVertexFormat().func_177348_c(element).func_177375_c();
            if (usage == VertexFormatElement.EnumUsage.COLOR && data.length >= 4) {
                data[0] = this.r;
                data[1] = this.g;
                data[2] = this.b;
                data[3] = this.a;
            }
            super.put(element, data);
        }
        
        public UnpackedBakedQuad build() {
            return ((UnpackedBakedQuad.Builder)this.parent).build();
        }
    }
}
