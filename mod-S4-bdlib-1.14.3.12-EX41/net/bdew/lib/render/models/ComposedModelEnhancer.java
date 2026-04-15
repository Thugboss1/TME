// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.Function0;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.collection.immutable.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import scala.collection.GenTraversableOnce;
import scala.collection.immutable.List$;
import net.minecraft.util.ResourceLocation;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005b\u0001B\u0001\u0003\u00015\u0011QcQ8na>\u001cX\rZ'pI\u0016dWI\u001c5b]\u000e,'O\u0003\u0002\u0004\t\u00051Qn\u001c3fYNT!!\u0002\u0004\u0002\rI,g\u000eZ3s\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001A\u0004\t\u0003\u001fAi\u0011AA\u0005\u0003#\t\u0011Q\"T8eK2,e\u000e[1oG\u0016\u0014\b\u0002C\n\u0001\u0005\u0003\u0005\u000b\u0011\u0002\b\u0002\u0005\u0015\f\u0004\u0002C\u000b\u0001\u0005\u0003\u0005\u000b\u0011\u0002\b\u0002\u0005\u0015\u0014\u0004\"B\f\u0001\t\u0003A\u0012A\u0002\u001fj]&$h\bF\u0002\u001a5m\u0001\"a\u0004\u0001\t\u000bM1\u0002\u0019\u0001\b\t\u000bU1\u0002\u0019\u0001\b\t\u000bu\u0001A\u0011\t\u0010\u00025\u0005$G-\u001b;j_:\fG\u000eV3yiV\u0014X\rT8dCRLwN\\:\u0016\u0003}\u00012\u0001\t\u0016.\u001d\t\tsE\u0004\u0002#K5\t1E\u0003\u0002%\u0019\u00051AH]8pizJ\u0011AJ\u0001\u0006g\u000e\fG.Y\u0005\u0003Q%\nq\u0001]1dW\u0006<WMC\u0001'\u0013\tYCF\u0001\u0003MSN$(B\u0001\u0015*!\tq3'D\u00010\u0015\t\u0001\u0014'\u0001\u0003vi&d'B\u0001\u001a\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u00025_\t\u0001\"+Z:pkJ\u001cW\rT8dCRLwN\u001c\u0005\u0006m\u0001!\teN\u0001\u0012aJ|7-Z:t\u00052|7m[)vC\u0012\u001cHC\u0002\u001dF\u001bJCv\rE\u0002!Ue\u0002\"AO\"\u000e\u0003mR!\u0001P\u001f\u0002\u000b5|G-\u001a7\u000b\u0005yz\u0014!\u00022m_\u000e\\'B\u0001!B\u0003!\u0011XM\u001c3fe\u0016\u0014(B\u0001\"2\u0003\u0019\u0019G.[3oi&\u0011Ai\u000f\u0002\n\u0005\u0006\\W\rZ)vC\u0012DQAR\u001bA\u0002\u001d\u000bQa\u001d;bi\u0016\u0004\"\u0001S&\u000e\u0003%S!A\u0012&\u000b\u0005y\n\u0014B\u0001'J\u0005-I%\t\\8dWN#\u0018\r^3\t\u000b9+\u0004\u0019A(\u0002\tMLG-\u001a\t\u0003]AK!!U\u0018\u0003\u0015\u0015sW/\u001c$bG&tw\rC\u0003Tk\u0001\u0007A+\u0001\u0003sC:$\u0007CA+W\u001b\u0005I\u0013BA,*\u0005\u0011auN\\4\t\u000be+\u0004\u0019\u0001.\u0002\u0011Q,\u0007\u0010^;sKN\u0004Ba\u00170.C:\u0011Q\u000bX\u0005\u0003;&\na\u0001\u0015:fI\u00164\u0017BA0a\u0005\ri\u0015\r\u001d\u0006\u0003;&\u0002\"AY3\u000e\u0003\rT!\u0001Z \u0002\u000fQ,\u0007\u0010^;sK&\u0011am\u0019\u0002\u0013)\u0016DH/\u001e:f\u0003Rd\u0017m]*qe&$X\rC\u0003ik\u0001\u0007\u0011.\u0001\u0003cCN,\u0007cA+kq%\u00111.\u000b\u0002\n\rVt7\r^5p]BBQ!\u001c\u0001\u0005B9\f\u0001\u0003\u001d:pG\u0016\u001c8/\u0013;f[F+\u0018\rZ:\u0015\u0013azw\u000f_=\u0002\u001e\u0005}\u0001\"\u00029m\u0001\u0004\t\u0018!B:uC\u000e\\\u0007C\u0001:v\u001b\u0005\u0019(B\u0001;2\u0003\u0011IG/Z7\n\u0005Y\u001c(!C%uK6\u001cF/Y2l\u0011\u0015qE\u000e1\u0001P\u0011\u0015\u0019F\u000e1\u0001U\u0011\u0015QH\u000e1\u0001|\u0003\u0011iw\u000eZ3\u0011\u0007q\f9BD\u0002~\u0003'q1A`A\t\u001d\ry\u0018q\u0002\b\u0005\u0003\u0003\tiA\u0004\u0003\u0002\u0004\u0005-a\u0002BA\u0003\u0003\u0013q1AIA\u0004\u0013\u0005Y\u0011B\u0001\u001a\u000b\u0013\t\u0011\u0015'\u0003\u0002A\u0003&\u0011ahP\u0005\u0003yuJ1!!\u0006<\u0003QIE/Z7DC6,'/\u0019+sC:\u001chm\u001c:ng&!\u0011\u0011DA\u000e\u00055!&/\u00198tM>\u0014X\u000eV=qK*\u0019\u0011QC\u001e\t\u000bec\u0007\u0019\u0001.\t\u000b!d\u0007\u0019A5")
public class ComposedModelEnhancer extends ModelEnhancer
{
    private final ModelEnhancer e1;
    public final ModelEnhancer net$bdew$lib$render$models$ComposedModelEnhancer$$e2;
    
    @Override
    public List<ResourceLocation> additionalTextureLocations() {
        return (List<ResourceLocation>)this.e1.additionalTextureLocations().$plus$plus((GenTraversableOnce)this.net$bdew$lib$render$models$ComposedModelEnhancer$$e2.additionalTextureLocations(), List$.MODULE$.canBuildFrom());
    }
    
    @Override
    public List<BakedQuad> processBlockQuads(final IBlockState state, final EnumFacing side, final long rand, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        return this.e1.processBlockQuads(state, side, rand, textures, (Function0<List<BakedQuad>>)new ComposedModelEnhancer$$anonfun$processBlockQuads.ComposedModelEnhancer$$anonfun$processBlockQuads$1(this, state, side, rand, (Map)textures, (Function0)base));
    }
    
    @Override
    public List<BakedQuad> processItemQuads(final ItemStack stack, final EnumFacing side, final long rand, final ItemCameraTransforms.TransformType mode, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        return this.e1.processItemQuads(stack, side, rand, mode, textures, (Function0<List<BakedQuad>>)new ComposedModelEnhancer$$anonfun$processItemQuads.ComposedModelEnhancer$$anonfun$processItemQuads$1(this, stack, side, rand, mode, (Map)textures, (Function0)base));
    }
    
    public ComposedModelEnhancer(final ModelEnhancer e1, final ModelEnhancer e2) {
        this.e1 = e1;
        this.net$bdew$lib$render$models$ComposedModelEnhancer$$e2 = e2;
    }
}
