// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.Function1;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.common.model.IModelState;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]4A!\u0001\u0002\u0001\u001b\ty!+\u001a;fqR,(/\u001a3N_\u0012,GN\u0003\u0002\u0004\t\u00051Qn\u001c3fYNT!!\u0002\u0004\u0002\rI,g\u000eZ3s\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001A\u0004\t\u0003\u001fAi\u0011AA\u0005\u0003#\t\u00111CQ1tKR+\u0007\u0010^;sC\ndW-T8eK2D\u0001b\u0005\u0001\u0003\u0002\u0003\u0006IAD\u0001\u0005E\u0006\u001cX\r\u0003\u0005\u0016\u0001\t\u0005\t\u0015!\u0003\u0017\u0003\u0019qWm\u001e+fqB!q#\b\u0011!\u001d\tA2$D\u0001\u001a\u0015\u0005Q\u0012!B:dC2\f\u0017B\u0001\u000f\u001a\u0003\u0019\u0001&/\u001a3fM&\u0011ad\b\u0002\u0004\u001b\u0006\u0004(B\u0001\u000f\u001a!\t9\u0012%\u0003\u0002#?\t11\u000b\u001e:j]\u001eDQ\u0001\n\u0001\u0005\u0002\u0015\na\u0001P5oSRtDc\u0001\u0014(QA\u0011q\u0002\u0001\u0005\u0006'\r\u0002\rA\u0004\u0005\u0006+\r\u0002\rA\u0006\u0005\bU\u0001\u0011\r\u0011\"\u0011,\u0003!!X\r\u001f;ve\u0016\u001cX#\u0001\u0017\u0011\t5\u0012\u0004\u0005I\u0007\u0002])\u0011q\u0006M\u0001\nS6lW\u000f^1cY\u0016T!!M\r\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002\u001f]!1A\u0007\u0001Q\u0001\n1\n\u0011\u0002^3yiV\u0014Xm\u001d\u0011\t\u000bY\u0002A\u0011I\u001c\u0002\u001f\u001d,G\u000fR3gCVdGo\u0015;bi\u0016$\u0012\u0001\u000f\t\u0003s\u0001k\u0011A\u000f\u0006\u0003wq\nQ!\\8eK2T!!\u0010 \u0002\r\r|W.\\8o\u0015\ty$\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0005\u0005S$aC%N_\u0012,Gn\u0015;bi\u0016DQa\u0011\u0001\u0005B\u0011\u000bqbZ3u\t\u0016\u0004XM\u001c3f]\u000eLWm\u001d\u000b\u0002\u000bB\u0019aiS'\u000e\u0003\u001dS!\u0001S%\u0002\tU$\u0018\u000e\u001c\u0006\u0002\u0015\u0006!!.\u0019<b\u0013\tauI\u0001\u0006D_2dWm\u0019;j_:\u0004\"A\u0014*\u000e\u0003=S!\u0001\u0013)\u000b\u0005ES\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0019vJ\u0001\tSKN|WO]2f\u0019>\u001c\u0017\r^5p]\")Q\u000b\u0001C!-\u0006A!/Z1m\u0005\u0006\\W\r\u0006\u0003XE\u0012d\u0007C\u0001-a\u001b\u0005I&BA\u001e[\u0015\tYF,A\u0003cY>\u001c7N\u0003\u0002^=\u0006A!/\u001a8eKJ,'O\u0003\u0002`!\u000611\r\\5f]RL!!Y-\u0003\u0017%\u0013\u0015m[3e\u001b>$W\r\u001c\u0005\u0006GR\u0003\r\u0001O\u0001\u0006gR\fG/\u001a\u0005\u0006KR\u0003\rAZ\u0001\u0007M>\u0014X.\u0019;\u0011\u0005\u001dTW\"\u00015\u000b\u0005%d\u0016A\u0002<feR,\u00070\u0003\u0002lQ\naa+\u001a:uKb4uN]7bi\")Q\u000e\u0016a\u0001]\u0006iA/\u001a=ukJ,w)\u001a;uKJ\u0004B\u0001G8!c&\u0011\u0001/\u0007\u0002\n\rVt7\r^5p]F\u0002\"A];\u000e\u0003MT!\u0001\u001e/\u0002\u000fQ,\u0007\u0010^;sK&\u0011ao\u001d\u0002\u0013)\u0016DH/\u001e:f\u0003Rd\u0017m]*qe&$X\r")
public class RetexturedModel extends BaseTexturableModel
{
    private final BaseTexturableModel base;
    private final Map<String, String> textures;
    
    @Override
    public Map<String, String> textures() {
        return this.textures;
    }
    
    public IModelState getDefaultState() {
        return this.base.getDefaultState();
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return this.base.getDependencies();
    }
    
    @Override
    public IBakedModel realBake(final IModelState state, final VertexFormat format, final Function1<String, TextureAtlasSprite> textureGetter) {
        return this.base.realBake(state, format, textureGetter);
    }
    
    public RetexturedModel(final BaseTexturableModel base, final Map<String, String> newTex) {
        this.base = base;
        this.textures = (Map<String, String>)newTex.withDefault((Function1)base.textures());
    }
}
