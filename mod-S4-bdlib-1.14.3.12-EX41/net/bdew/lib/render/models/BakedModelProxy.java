// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import scala.reflect.ScalaSignature;
import net.minecraft.client.renderer.block.model.IBakedModel;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ec\u0001B\u0001\u0003\u00015\u0011qBQ1lK\u0012lu\u000eZ3m!J|\u00070\u001f\u0006\u0003\u0007\u0011\ta!\\8eK2\u001c(BA\u0003\u0007\u0003\u0019\u0011XM\u001c3fe*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u00192\u0001\u0001\b\u0017!\tyA#D\u0001\u0011\u0015\t\t\"#\u0001\u0003mC:<'\"A\n\u0002\t)\fg/Y\u0005\u0003+A\u0011aa\u00142kK\u000e$\bCA\f#\u001b\u0005A\"BA\r\u001b\u0003\u0015iw\u000eZ3m\u0015\tYB$A\u0003cY>\u001c7N\u0003\u0002\u001e=\u0005A!/\u001a8eKJ,'O\u0003\u0002 A\u000511\r\\5f]RT!!\t\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u0012\u0019\u0005-I%)Y6fI6{G-\u001a7\t\u0011\u0015\u0002!\u0011!Q\u0001\nY\tAAY1tK\")q\u0005\u0001C\u0001Q\u00051A(\u001b8jiz\"\"!K\u0016\u0011\u0005)\u0002Q\"\u0001\u0002\t\u000b\u00152\u0003\u0019\u0001\f\t\u000b5\u0002A\u0011\t\u0018\u0002#%\u001c()^5mi&s'+\u001a8eKJ,'\u000fF\u00010!\t\u00014'D\u00012\u0015\u0005\u0011\u0014!B:dC2\f\u0017B\u0001\u001b2\u0005\u001d\u0011un\u001c7fC:DQA\u000e\u0001\u0005B9\n!#[:B[\nLWM\u001c;PG\u000edWo]5p]\")\u0001\b\u0001C!]\u00059\u0011n]$vSN\"\u0007\"\u0002\u001e\u0001\t\u0003Z\u0014\u0001D4fi>3XM\u001d:jI\u0016\u001cH#\u0001\u001f\u0011\u0005]i\u0014B\u0001 \u0019\u0005AIE/Z7Pm\u0016\u0014(/\u001b3f\u0019&\u001cH\u000fC\u0003A\u0001\u0011\u0005\u0013)\u0001\u0005hKR\fV/\u00193t)\u0011\u00115j\u0015.\u0011\u0007\r3\u0005*D\u0001E\u0015\t)%#\u0001\u0003vi&d\u0017BA$E\u0005\u0011a\u0015n\u001d;\u0011\u0005]I\u0015B\u0001&\u0019\u0005%\u0011\u0015m[3e#V\fG\rC\u0003M\u007f\u0001\u0007Q*A\u0003ti\u0006$X\r\u0005\u0002O#6\tqJ\u0003\u0002M!*\u00111\u0004I\u0005\u0003%>\u00131\"\u0013\"m_\u000e\\7\u000b^1uK\")Ak\u0010a\u0001+\u0006!1/\u001b3f!\t1\u0006,D\u0001X\u0015\t)\u0005%\u0003\u0002Z/\nQQI\\;n\r\u0006\u001c\u0017N\\4\t\u000bm{\u0004\u0019\u0001/\u0002\tI\fg\u000e\u001a\t\u0003auK!AX\u0019\u0003\t1{gn\u001a\u0005\u0006A\u0002!\t%Y\u0001\u0013O\u0016$\b+\u0019:uS\u000edW\rV3yiV\u0014X\rF\u0001c!\t\u0019g-D\u0001e\u0015\t)G$A\u0004uKb$XO]3\n\u0005\u001d$'A\u0005+fqR,(/Z!uY\u0006\u001c8\u000b\u001d:ji\u0016DQ!\u001b\u0001\u0005B)\fqcZ3u\u0013R,WnQ1nKJ\fGK]1og\u001a|'/\\:\u0015\u0003-\u0004\"a\u00067\n\u00055D\"\u0001F%uK6\u001c\u0015-\\3sCR\u0013\u0018M\\:g_Jl7\u000fC\u0003p\u0001\u0011\u0005\u0003/A\tiC:$G.\u001a)feN\u0004Xm\u0019;jm\u0016$2!]A\u0011a\r\u0011\u0018Q\u0001\t\u0007gz\f\t!!\u0005\u000e\u0003QT!!\u001e<\u0002\u000bQ,\b\u000f\\3\u000b\u0005]D\u0018!\u00027b]\u001e\u001c$BA={\u0003\u001d\u0019w.\\7p]NT!a\u001f?\u0002\r\u0005\u0004\u0018m\u00195f\u0015\u0005i\u0018aA8sO&\u0011q\u0010\u001e\u0002\u0005!\u0006L'\u000f\u0005\u0003\u0002\u0004\u0005\u0015A\u0002\u0001\u0003\f\u0003\u000fq\u0017\u0011!A\u0001\u0006\u0003\tIAA\u0002`IE\n2!a\u0003\u0017!\r\u0001\u0014QB\u0005\u0004\u0003\u001f\t$a\u0002(pi\"Lgn\u001a\t\u0005\u0003'\ti\"\u0004\u0002\u0002\u0016)!\u0011qCA\r\u0003\u001d1XmY7bi\"T!!a\u0007\u0002\u000b)\fg/\u0019=\n\t\u0005}\u0011Q\u0003\u0002\t\u001b\u0006$(/\u001b=5M\"9\u00111\u00058A\u0002\u0005\u0015\u0012aE2b[\u0016\u0014\u0018\r\u0016:b]N4wN]7UsB,\u0007\u0003BA\u0014\u0003\u0017rA!!\u000b\u0002H9!\u00111FA#\u001d\u0011\ti#a\u0011\u000f\t\u0005=\u0012\u0011\t\b\u0005\u0003c\tyD\u0004\u0003\u00024\u0005ub\u0002BA\u001b\u0003wi!!a\u000e\u000b\u0007\u0005eB\"\u0001\u0004=e>|GOP\u0005\u0002\u0017%\u0011\u0011EC\u0005\u0003?\u0001J!!\b\u0010\n\u0005ma\u0012BA\r\u001b\u0013\r\tI\u0005G\u0001\u0015\u0013R,WnQ1nKJ\fGK]1og\u001a|'/\\:\n\t\u00055\u0013q\n\u0002\u000e)J\fgn\u001d4pe6$\u0016\u0010]3\u000b\u0007\u0005%\u0003\u0004")
public class BakedModelProxy implements IBakedModel
{
    private final IBakedModel base;
    
    public boolean func_188618_c() {
        return this.base.func_188618_c();
    }
    
    public boolean func_177555_b() {
        return this.base.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.base.func_177556_c();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.base.func_188617_f();
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return this.base.func_188616_a(state, side, rand);
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.base.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.base.func_177552_f();
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, this.base.handlePerspective(cameraTransformType).getRight());
    }
    
    public BakedModelProxy(final IBakedModel base) {
        this.base = base;
    }
}
