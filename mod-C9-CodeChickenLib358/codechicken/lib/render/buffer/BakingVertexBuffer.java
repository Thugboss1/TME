// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.buffer;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import codechicken.lib.vec.uv.UV;
import codechicken.lib.util.VectorUtils;
import net.minecraftforge.client.model.pipeline.LightUtil;
import codechicken.lib.util.VertexDataUtils;
import codechicken.lib.vec.Vector3;
import codechicken.lib.texture.TextureUtils;
import java.util.LinkedList;
import java.util.Arrays;
import codechicken.lib.internal.CCLLog;
import org.apache.logging.log4j.Level;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import codechicken.lib.math.MathHelper;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.HashMap;
import net.minecraft.client.renderer.BufferBuilder;

public class BakingVertexBuffer extends BufferBuilder
{
    private HashMap<Integer, TextureAtlasSprite> spriteMap;
    private boolean useSprites;
    private boolean useDiffuseLighting;
    private static ThreadLocal<BakingVertexBuffer> threadBuffers;
    
    public static BakingVertexBuffer create() {
        return BakingVertexBuffer.threadBuffers.get();
    }
    
    private BakingVertexBuffer(final int bufferSizeIn) {
        super(bufferSizeIn);
        this.useSprites = true;
        this.useDiffuseLighting = true;
    }
    
    public void func_181668_a(final int glMode, final VertexFormat format) {
        if (glMode != 7) {
            throw new IllegalArgumentException("Unable to bake GL Mode, only Quads supported! To bake triangles pipe through CCQuad then quadulate.");
        }
        super.func_181668_a(glMode, format);
    }
    
    public void func_178965_a() {
        this.spriteMap = new HashMap<Integer, TextureAtlasSprite>();
        this.useSprites = true;
        this.useDiffuseLighting = true;
        super.func_178965_a();
    }
    
    public BakingVertexBuffer setSprite(final TextureAtlasSprite sprite) {
        this.spriteMap.put(MathHelper.floor(this.func_178989_h() / 4.0), sprite);
        return this;
    }
    
    public BakingVertexBuffer ignoreSprites() {
        this.useSprites = false;
        return this;
    }
    
    public BakingVertexBuffer useSprites() {
        this.useSprites = true;
        return this;
    }
    
    public BakingVertexBuffer dissableDiffuseLighting() {
        this.useDiffuseLighting = false;
        return this;
    }
    
    public BakingVertexBuffer enableDiffuseLighting() {
        this.useDiffuseLighting = true;
        return this;
    }
    
    public List<BakedQuad> bake() {
        if (this.field_179010_r) {
            CCLLog.log(Level.WARN, new IllegalStateException("Bake called before finishDrawing!"), (Object)"Someone is calling bake before finishDrawing!");
            this.func_178977_d();
        }
        final BufferBuilder.State state = this.func_181672_a();
        final VertexFormat format = state.func_179016_d();
        if (!format.func_177347_a(0)) {
            throw new IllegalStateException("Unable to bake format that does not have UV mappings!");
        }
        final int[] rawBuffer = Arrays.copyOf(state.func_179013_a(), state.func_179013_a().length);
        final List<BakedQuad> quads = new LinkedList<BakedQuad>();
        TextureAtlasSprite sprite = TextureUtils.getMissingSprite();
        int curr = 0;
        for (int next = format.func_177338_f(), i = 0; rawBuffer.length >= next; next += format.func_177338_f(), ++i) {
            final int[] quadData = Arrays.copyOfRange(rawBuffer, curr, next);
            Vector3 normal = new Vector3();
            if (format.func_177350_b()) {
                final float[] normalData = new float[4];
                LightUtil.unpack(quadData, normalData, format, 0, VertexDataUtils.getNormalElement(format));
                normal = Vector3.fromArray(normalData);
            }
            else {
                final float[][] posData = new float[4][4];
                for (int v = 0; v < 4; ++v) {
                    LightUtil.unpack(quadData, posData[v], format, v, VertexDataUtils.getPositionElement(format));
                }
                normal.set(VectorUtils.calculateNormal(Vector3.fromArray(posData[0]), Vector3.fromArray(posData[1]), Vector3.fromArray(posData[3])));
            }
            if (this.useSprites) {
                if (this.spriteMap.containsKey(i)) {
                    sprite = this.spriteMap.get(i);
                }
                else {
                    final float[] uvData = new float[4];
                    LightUtil.unpack(quadData, uvData, format, 0, VertexDataUtils.getUVElement(format));
                    final UV uv = new UV(uvData[0], uvData[1]);
                    sprite = VertexDataUtils.getSpriteForUV(TextureUtils.getTextureMap(), uv);
                }
            }
            EnumFacing facing = VectorUtils.calcNormalSide(normal);
            if (facing == null) {
                facing = EnumFacing.UP;
            }
            final BakedQuad quad = new BakedQuad(quadData, -1, facing, sprite, this.useDiffuseLighting, format);
            quads.add(quad);
            curr = next;
        }
        return (List<BakedQuad>)ImmutableList.copyOf((Collection)quads);
    }
    
    static {
        BakingVertexBuffer.threadBuffers = new ThreadLocal<BakingVertexBuffer>() {
            @Override
            protected BakingVertexBuffer initialValue() {
                return new BakingVertexBuffer(2097152, null);
            }
        };
    }
}
