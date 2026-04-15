// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import net.minecraftforge.client.model.pipeline.QuadGatheringTransformer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.world.ChunkCache;
import net.minecraftforge.client.model.pipeline.BlockInfo;
import net.minecraftforge.client.model.pipeline.VertexLighterFlat;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.lang.reflect.Field;
import net.minecraft.client.renderer.block.model.BakedQuad;

public class SmartLightingQuad extends BakedQuad
{
    private static Field parent;
    private static Field blockInfo;
    BlockPos blockPos;
    int[][] relativePos;
    boolean ignoreLight;
    public static int staticBrightness;
    
    public SmartLightingQuad(final int[] vertexDataIn, final int tintIndexIn, final EnumFacing faceIn, final TextureAtlasSprite spriteIn, final VertexFormat format, final BlockPos p) {
        super(vertexDataIn, tintIndexIn, faceIn, spriteIn, false, format);
        this.blockPos = p;
        this.relativePos = new int[4][];
        this.ignoreLight = false;
        for (int i = 0; i < 4; ++i) {
            this.relativePos[i] = new int[] { (int)Math.floor(Float.intBitsToFloat(vertexDataIn[7 * i])), (int)Math.floor(Float.intBitsToFloat(vertexDataIn[7 * i + 1])), (int)Math.floor(Float.intBitsToFloat(vertexDataIn[7 * i + 2])) };
        }
    }
    
    public SmartLightingQuad(final int[] vertexDataIn, final int tintIndexIn, final EnumFacing faceIn, final TextureAtlasSprite spriteIn, final VertexFormat format) {
        super(vertexDataIn, tintIndexIn, faceIn, spriteIn, false, format);
        this.ignoreLight = true;
    }
    
    public void pipe(IVertexConsumer consumer) {
        IBlockAccess world = null;
        BlockInfo info = null;
        if (consumer instanceof VertexLighterFlat) {
            try {
                info = (BlockInfo)SmartLightingQuad.blockInfo.get(consumer);
                world = info.getWorld();
                if (world instanceof ChunkCache) {
                    world = (IBlockAccess)((ChunkCache)world).field_72815_e;
                }
                consumer = (IVertexConsumer)SmartLightingQuad.parent.get(consumer);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        consumer.setQuadOrientation(this.func_178210_d());
        if (this.func_178212_b()) {
            consumer.setQuadTint(this.func_178211_c());
        }
        final float[] data = new float[4];
        final VertexFormat format = consumer.getVertexFormat();
        final int count = format.func_177345_h();
        final int[] eMap = LightUtil.mapFormats(format, DefaultVertexFormats.field_176599_b);
        final int itemCount = DefaultVertexFormats.field_176599_b.func_177345_h();
        eMap[eMap.length - 1] = 2;
        for (int v = 0; v < 4; ++v) {
            for (int e2 = 0; e2 < count; ++e2) {
                if (eMap[e2] != itemCount) {
                    if (format.func_177348_c(e2).func_177375_c() == VertexFormatElement.EnumUsage.UV && format.func_177348_c(e2).func_177367_b() == VertexFormatElement.EnumType.SHORT) {
                        int brightness;
                        if (!this.ignoreLight && world != null && !(world instanceof ChunkCache)) {
                            final BlockPos here = this.blockPos.func_177982_a(this.relativePos[v][0], this.relativePos[v][1], this.relativePos[v][2]);
                            brightness = world.func_175626_b(here, 0);
                        }
                        else {
                            brightness = SmartLightingQuad.staticBrightness;
                        }
                        data[0] = (brightness >> 4 & 0xF) * 32.0f / 65535.0f;
                        data[1] = (brightness >> 20 & 0xF) * 32.0f / 65535.0f;
                    }
                    else {
                        LightUtil.unpack(this.func_178209_a(), data, DefaultVertexFormats.field_176599_b, v, eMap[e2]);
                    }
                    consumer.put(e2, data);
                }
                else {
                    consumer.put(e2, new float[] { 0.0f });
                }
            }
        }
    }
    
    static {
        try {
            (SmartLightingQuad.blockInfo = VertexLighterFlat.class.getDeclaredField("blockInfo")).setAccessible(true);
            (SmartLightingQuad.parent = QuadGatheringTransformer.class.getDeclaredField("parent")).setAccessible(true);
        }
        catch (final Exception x) {
            x.printStackTrace();
        }
    }
}
