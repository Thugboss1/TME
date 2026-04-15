// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.covers;

import scala.collection.immutable.List$;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.collection.immutable.List;
import scala.Function0;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.Tuple2;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import net.bdew.lib.render.primitive.Quad;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.bdew.lib.render.models.ModelEnhancer;

public final class CoverModelEnhancer$ extends ModelEnhancer
{
    public static final CoverModelEnhancer$ MODULE$;
    private Map<EnumFacing, Quad> faceQuads;
    private volatile boolean bitmap$0;
    
    static {
        new CoverModelEnhancer$();
    }
    
    private Map faceQuads$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.faceQuads = (Map<EnumFacing, Quad>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new CoverModelEnhancer$$anonfun$faceQuads.CoverModelEnhancer$$anonfun$faceQuads$1(), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.faceQuads;
        }
    }
    
    public Map<EnumFacing, Quad> faceQuads() {
        return (Map<EnumFacing, Quad>)(this.bitmap$0 ? this.faceQuads : this.faceQuads$lzycompute());
    }
    
    @Override
    public List<BakedQuad> processBlockQuads(final IBlockState state, final EnumFacing side, final long rand, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        final BlockRenderLayer renderLayer = MinecraftForgeClient.getRenderLayer();
        final BlockRenderLayer cutout = BlockRenderLayer.CUTOUT;
        if (renderLayer == null) {
            if (cutout != null) {
                return super.processBlockQuads(state, side, rand, textures, base);
            }
        }
        else if (!renderLayer.equals(cutout)) {
            return super.processBlockQuads(state, side, rand, textures, base);
        }
        List processBlockQuads = (List)CoversProperty$.MODULE$.get(state).toList().flatMap((Function1)new CoverModelEnhancer$$anonfun$processBlockQuads.CoverModelEnhancer$$anonfun$processBlockQuads$1(side, rand), List$.MODULE$.canBuildFrom());
        return (List<BakedQuad>)processBlockQuads;
        processBlockQuads = super.processBlockQuads(state, side, rand, textures, base);
        return (List<BakedQuad>)processBlockQuads;
    }
    
    private CoverModelEnhancer$() {
        MODULE$ = this;
    }
}
