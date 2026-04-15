// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.connected;

import net.bdew.lib.render.primitive.Texture;
import scala.Tuple2;
import net.bdew.lib.render.primitive.Quad;
import net.bdew.lib.render.QuadBakerDefault$;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import scala.Function1;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.Function0;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.collection.immutable.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3i;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.Predef$;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import net.minecraft.util.ResourceLocation;
import scala.reflect.ScalaSignature;
import net.bdew.lib.render.models.ModelEnhancer;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001dc\u0001B\u0001\u0003\u00015\u0011acQ8o]\u0016\u001cG/\u001a3N_\u0012,G.\u00128iC:\u001cWM\u001d\u0006\u0003\u0007\u0011\t\u0011bY8o]\u0016\u001cG/\u001a3\u000b\u0005\u00151\u0011A\u0002:f]\u0012,'O\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0003\u00019\u0001\"a\u0004\n\u000e\u0003AQ!!\u0005\u0003\u0002\r5|G-\u001a7t\u0013\t\u0019\u0002CA\u0007N_\u0012,G.\u00128iC:\u001cWM\u001d\u0005\t+\u0001\u0011\t\u0011)A\u0005-\u0005)aM]1nKB\u0011q\u0003H\u0007\u00021)\u0011\u0011DG\u0001\u0005kRLGN\u0003\u0002\u001c\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003;a\u0011\u0001CU3t_V\u00148-\u001a'pG\u0006$\u0018n\u001c8\t\u000b}\u0001A\u0011\u0001\u0011\u0002\rqJg.\u001b;?)\t\t3\u0005\u0005\u0002#\u00015\t!\u0001C\u0003\u0016=\u0001\u0007a\u0003C\u0003&\u0001\u0011\u0005c%\u0001\u000ebI\u0012LG/[8oC2$V\r\u001f;ve\u0016dunY1uS>t7/F\u0001(!\rAsFF\u0007\u0002S)\u0011!fK\u0001\nS6lW\u000f^1cY\u0016T!\u0001L\u0017\u0002\u0015\r|G\u000e\\3di&|gNC\u0001/\u0003\u0015\u00198-\u00197b\u0013\t\u0001\u0014F\u0001\u0003MSN$\b\"\u0002\u001a\u0001\t\u0003\u0019\u0014AB1eIZ+7\rF\u00025uq\u0002\"!\u000e\u001d\u000e\u0003YR!a\u000e\r\u0002\t5\fG\u000f[\u0005\u0003sY\u0012QAV3dg%DQaO\u0019A\u0002Q\n!A^\u0019\t\u000bu\n\u0004\u0019\u0001\u001b\u0002\u0005Y\u0014\u0004\"B \u0001\t\u0003\u0002\u0015!\u00059s_\u000e,7o\u001d\"m_\u000e\\\u0017+^1egR1\u0011\t\u00171fWj\u00042A\u0011&M\u001d\t\u0019\u0005J\u0004\u0002E\u000f6\tQI\u0003\u0002G\u0019\u00051AH]8pizJ\u0011AL\u0005\u0003\u00136\nq\u0001]1dW\u0006<W-\u0003\u00021\u0017*\u0011\u0011*\f\t\u0003\u001bZk\u0011A\u0014\u0006\u0003\u001fB\u000bQ!\\8eK2T!!\u0015*\u0002\u000b\tdwnY6\u000b\u0005M#\u0016\u0001\u0003:f]\u0012,'/\u001a:\u000b\u0005US\u0012AB2mS\u0016tG/\u0003\u0002X\u001d\nI!)Y6fIF+\u0018\r\u001a\u0005\u00063z\u0002\rAW\u0001\u0006gR\fG/\u001a\t\u00037zk\u0011\u0001\u0018\u0006\u00033vS!!\u0015\u000e\n\u0005}c&aC%CY>\u001c7n\u0015;bi\u0016DQ!\u0019 A\u0002\t\fAa]5eKB\u0011qcY\u0005\u0003Ib\u0011!\"\u00128v[\u001a\u000b7-\u001b8h\u0011\u00151g\b1\u0001h\u0003\u0011\u0011\u0018M\u001c3\u0011\u0005!LW\"A\u0017\n\u0005)l#\u0001\u0002'p]\u001eDQ\u0001\u001c A\u00025\f\u0001\u0002^3yiV\u0014Xm\u001d\t\u0005]F4BO\u0004\u0002i_&\u0011\u0001/L\u0001\u0007!J,G-\u001a4\n\u0005I\u001c(aA'ba*\u0011\u0001/\f\t\u0003kbl\u0011A\u001e\u0006\u0003oJ\u000bq\u0001^3yiV\u0014X-\u0003\u0002zm\n\u0011B+\u001a=ukJ,\u0017\t\u001e7bgN\u0003(/\u001b;f\u0011\u0015Yh\b1\u0001}\u0003\u0011\u0011\u0017m]3\u0011\u0007!l\u0018)\u0003\u0002\u007f[\tIa)\u001e8di&|g\u000e\r\u0005\b\u0003\u0003\u0001A\u0011IA\u0002\u0003A\u0001(o\\2fgNLE/Z7Rk\u0006$7\u000fF\u0007B\u0003\u000b\t)\"a\u0006\u0002\u001a\u0005\r\u0013Q\t\u0005\b\u0003\u000fy\b\u0019AA\u0005\u0003\u0015\u0019H/Y2l!\u0011\tY!!\u0005\u000e\u0005\u00055!bAA\b5\u0005!\u0011\u000e^3n\u0013\u0011\t\u0019\"!\u0004\u0003\u0013%#X-\\*uC\u000e\\\u0007\"B1\u0000\u0001\u0004\u0011\u0007\"\u00024\u0000\u0001\u00049\u0007bBA\u000e\u007f\u0002\u0007\u0011QD\u0001\u0005[>$W\r\u0005\u0003\u0002 \u0005ub\u0002BA\u0011\u0003sqA!a\t\u000289!\u0011QEA\u001b\u001d\u0011\t9#a\r\u000f\t\u0005%\u0012\u0011\u0007\b\u0005\u0003W\tyCD\u0002E\u0003[I\u0011aC\u0005\u00037)I!!\u0016\u000e\n\u0005M#\u0016BA)S\u0013\ty\u0005+C\u0002\u0002<9\u000bA#\u0013;f[\u000e\u000bW.\u001a:b)J\fgn\u001d4pe6\u001c\u0018\u0002BA \u0003\u0003\u0012Q\u0002\u0016:b]N4wN]7UsB,'bAA\u001e\u001d\")An a\u0001[\")1p a\u0001y\u0002")
public class ConnectedModelEnhancer extends ModelEnhancer
{
    public final ResourceLocation net$bdew$lib$render$connected$ConnectedModelEnhancer$$frame;
    
    @Override
    public List<ResourceLocation> additionalTextureLocations() {
        return (List<ResourceLocation>)super.additionalTextureLocations().$plus$plus((GenTraversableOnce)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new ResourceLocation[] { this.net$bdew$lib$render$connected$ConnectedModelEnhancer$$frame })), List$.MODULE$.canBuildFrom());
    }
    
    public Vec3i addVec(final Vec3i v1, final Vec3i v2) {
        return new Vec3i(v1.func_177958_n() + v2.func_177958_n(), v1.func_177956_o() + v2.func_177956_o(), v1.func_177952_p() + v2.func_177952_p());
    }
    
    @Override
    public List<BakedQuad> processBlockQuads(final IBlockState state, final EnumFacing side, final long rand, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        if (state != null && side != null) {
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
            final List processBlockQuads = (List)ConnectionsProperty$.MODULE$.get(state).map((Function1)new ConnectedModelEnhancer$$anonfun$processBlockQuads.ConnectedModelEnhancer$$anonfun$processBlockQuads$1(this, side, (Map)textures)).getOrElse((Function0)new ConnectedModelEnhancer$$anonfun$processBlockQuads.ConnectedModelEnhancer$$anonfun$processBlockQuads$2(this));
            return (List<BakedQuad>)processBlockQuads;
        }
        final List processBlockQuads = super.processBlockQuads(state, side, rand, textures, base);
        return (List<BakedQuad>)processBlockQuads;
    }
    
    @Override
    public List<BakedQuad> processItemQuads(final ItemStack stack, final EnumFacing side, final long rand, final ItemCameraTransforms.TransformType mode, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        List processItemQuads;
        if (stack == null || side == null) {
            processItemQuads = super.processItemQuads(stack, side, rand, mode, textures, base);
        }
        else {
            final TextureAtlasSprite frameSprite = (TextureAtlasSprite)textures.apply((Object)this.net$bdew$lib$render$connected$ConnectedModelEnhancer$$frame);
            final List<BakedQuad> processItemQuads2 = super.processItemQuads(stack, side, rand, mode, textures, base);
            final QuadBakerDefault$ module$ = QuadBakerDefault$.MODULE$;
            final Quad qual$2 = (Quad)ConnectedModelHelper$.MODULE$.faceQuads().apply((Object)new Tuple2((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.ALL(), (Object)side));
            final Texture x$5 = ((ConnectedModelHelper.Rect)ConnectedModelHelper$.MODULE$.faceEdges().apply((Object)ConnectedModelHelper.ConnectedModelHelper$Corner$.MODULE$.ALL())).texture(frameSprite);
            final int x$6 = qual$2.withTexture$default$2();
            final boolean x$7 = qual$2.withTexture$default$3();
            final boolean x$8 = qual$2.withTexture$default$4();
            processItemQuads = (List)processItemQuads2.$colon$plus((Object)module$.bakeQuad(qual$2.withTexture(x$5, x$6, x$7, x$8)), List$.MODULE$.canBuildFrom());
        }
        return (List<BakedQuad>)processItemQuads;
    }
    
    public ConnectedModelEnhancer(final ResourceLocation frame) {
        this.net$bdew$lib$render$connected$ConnectedModelEnhancer$$frame = frame;
    }
}
