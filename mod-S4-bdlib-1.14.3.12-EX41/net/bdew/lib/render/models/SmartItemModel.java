// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;
import net.minecraft.client.renderer.block.model.IBakedModel;

@ScalaSignature(bytes = "\u0006\u0001\u0005MeaB\u0001\u0003!\u0003\r\t!\u0004\u0002\u000f'6\f'\u000f^%uK6lu\u000eZ3m\u0015\t\u0019A!\u0001\u0004n_\u0012,Gn\u001d\u0006\u0003\u000b\u0019\taA]3oI\u0016\u0014(BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u001dY\u0001\"a\u0004\u000b\u000e\u0003AQ!!\u0005\n\u0002\t1\fgn\u001a\u0006\u0002'\u0005!!.\u0019<b\u0013\t)\u0002C\u0001\u0004PE*,7\r\u001e\t\u0003/\tj\u0011\u0001\u0007\u0006\u00033i\tQ!\\8eK2T!a\u0007\u000f\u0002\u000b\tdwnY6\u000b\u0005uq\u0012\u0001\u0003:f]\u0012,'/\u001a:\u000b\u0005}\u0001\u0013AB2mS\u0016tGO\u0003\u0002\"\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003Ga\u00111\"\u0013\"bW\u0016$Wj\u001c3fY\")Q\u0005\u0001C\u0001M\u00051A%\u001b8ji\u0012\"\u0012a\n\t\u0003Q-j\u0011!\u000b\u0006\u0002U\u0005)1oY1mC&\u0011A&\u000b\u0002\u0005+:LG\u000fC\u0003/\u0001\u0019\u0005q&\u0001\u0007hKRLE/Z7Rk\u0006$7\u000fF\u00031s\u0005C\u0005\rE\u00022iYj\u0011A\r\u0006\u0003gI\tA!\u001e;jY&\u0011QG\r\u0002\u0005\u0019&\u001cH\u000f\u0005\u0002\u0018o%\u0011\u0001\b\u0007\u0002\n\u0005\u0006\\W\rZ)vC\u0012DQAO\u0017A\u0002m\nQa\u001d;bG.\u0004\"\u0001P \u000e\u0003uR!A\u0010\u0011\u0002\t%$X-\\\u0005\u0003\u0001v\u0012\u0011\"\u0013;f[N#\u0018mY6\t\u000b\tk\u0003\u0019A\"\u0002\tMLG-\u001a\t\u0003\t\u001ak\u0011!\u0012\u0006\u0003g\u0001J!aR#\u0003\u0015\u0015sW/\u001c$bG&tw\rC\u0003J[\u0001\u0007!*A\u0007ue\u0006t7OZ8s[RK\b/\u001a\t\u0003\u0017vs!\u0001T.\u000f\u00055SfB\u0001(Z\u001d\ty\u0005L\u0004\u0002Q/:\u0011\u0011K\u0016\b\u0003%Vk\u0011a\u0015\u0006\u0003)2\ta\u0001\u0010:p_Rt\u0014\"A\u0006\n\u0005\u0005R\u0011BA\u0010!\u0013\tib$\u0003\u0002\u001c9%\u0011\u0011DG\u0005\u00039b\tA#\u0013;f[\u000e\u000bW.\u001a:b)J\fgn\u001d4pe6\u001c\u0018B\u00010`\u00055!&/\u00198tM>\u0014X\u000eV=qK*\u0011A\f\u0007\u0005\u0006C6\u0002\rAY\u0001\u0005e\u0006tG\r\u0005\u0002)G&\u0011A-\u000b\u0002\u0005\u0019>tw\rC\u0003g\u0001\u0011\u0015s-\u0001\u0007hKR|e/\u001a:sS\u0012,7\u000fF\u0001i!\t9\u0012.\u0003\u0002k1\t\u0001\u0012\n^3n\u001fZ,'O]5eK2K7\u000f^\u0004\u0006Y\u0002AI!\\\u0001\u000e\u0013R,Wn\u0014<feJLG-Z:\u0011\u00059|W\"\u0001\u0001\u0007\u000bA\u0004\u0001\u0012B9\u0003\u001b%#X-\\(wKJ\u0014\u0018\u000eZ3t'\ty\u0007\u000eC\u0003t_\u0012\u0005A/\u0001\u0004=S:LGO\u0010\u000b\u0002[\")ao\u001cC!o\u0006y\u0001.\u00198eY\u0016LE/Z7Ti\u0006$X\r\u0006\u0004\u0017qj\\\u0018Q\u0001\u0005\u0006sV\u0004\rAF\u0001\u000e_JLw-\u001b8bY6{G-\u001a7\t\u000bi*\b\u0019A\u001e\t\u000bq,\b\u0019A?\u0002\u000b]|'\u000f\u001c3\u0011\u0007y\f\t!D\u0001\u0000\u0015\ta\b%C\u0002\u0002\u0004}\u0014QaV8sY\u0012Dq!a\u0002v\u0001\u0004\tI!\u0001\u0004f]RLG/\u001f\t\u0005\u0003\u0017\ty!\u0004\u0002\u0002\u000e)\u0019\u0011q\u0001\u0011\n\t\u0005E\u0011Q\u0002\u0002\u0011\u000b:$\u0018\u000e^=MSZLgn\u001a\"bg\u00164a!!\u0006\u0001\t\u0005]!!C%uK6lu\u000eZ3m'\u0011\t\u0019\"!\u0007\u0011\t\u0005m\u0011QD\u0007\u0002\u0005%\u0019\u0011q\u0004\u0002\u0003\u001f\t\u000b7.\u001a3N_\u0012,G\u000e\u0015:pqfD\u0011BOA\n\u0005\u0003\u0005\u000b\u0011B\u001e\t\u0015\u0005\u0015\u00121\u0003B\u0001B\u0003%!*\u0001\u0003n_\u0012,\u0007bB:\u0002\u0014\u0011\u0005\u0011\u0011\u0006\u000b\u0007\u0003W\ti#a\f\u0011\u00079\f\u0019\u0002\u0003\u0004;\u0003O\u0001\ra\u000f\u0005\b\u0003K\t9\u00031\u0001K\u0011!\t\u0019$a\u0005\u0005B\u0005U\u0012\u0001C4fiF+\u0018\rZ:\u0015\u000fA\n9$a\u0012\u0002J!A\u0011\u0011HA\u0019\u0001\u0004\tY$A\u0003ti\u0006$X\r\u0005\u0003\u0002>\u0005\rSBAA \u0015\u0011\tI$!\u0011\u000b\u0005m\u0001\u0013\u0002BA#\u0003\u007f\u00111\"\u0013\"m_\u000e\\7\u000b^1uK\"1!)!\rA\u0002\rCa!YA\u0019\u0001\u0004\u0011\u0007\u0002CA'\u0003'!\t%a\u0014\u0002#!\fg\u000e\u001a7f!\u0016\u00148\u000f]3di&4X\r\u0006\u0003\u0002R\u0005=\u0005\u0007BA*\u0003g\u0002\u0002\"!\u0016\u0002l\u0005=\u0014qP\u0007\u0003\u0003/RA!!\u0017\u0002\\\u0005)A/\u001e9mK*!\u0011QLA0\u0003\u0015a\u0017M\\44\u0015\u0011\t\t'a\u0019\u0002\u000f\r|W.\\8og*!\u0011QMA4\u0003\u0019\t\u0007/Y2iK*\u0011\u0011\u0011N\u0001\u0004_J<\u0017\u0002BA7\u0003/\u0012A\u0001U1jeB!\u0011\u0011OA:\u0019\u0001!A\"!\u001e\u0002L\u0005\u0005\t\u0011!B\u0001\u0003o\u00121a\u0018\u00132#\r\tIH\u0006\t\u0004Q\u0005m\u0014bAA?S\t9aj\u001c;iS:<\u0007\u0003BAA\u0003\u0017k!!a!\u000b\t\u0005\u0015\u0015qQ\u0001\bm\u0016\u001cW.\u0019;i\u0015\t\tI)A\u0003kCZ\f\u00070\u0003\u0003\u0002\u000e\u0006\r%\u0001C'biJL\u0007\u0010\u000e4\t\u000f\u0005E\u00151\na\u0001\u0015\u0006\u00192-Y7fe\u0006$&/\u00198tM>\u0014X\u000eV=qK\u0002")
public interface SmartItemModel extends IBakedModel
{
    List<BakedQuad> getItemQuads(final ItemStack p0, final EnumFacing p1, final ItemCameraTransforms.TransformType p2, final long p3);
    
    ItemOverrideList func_188617_f();
    
    SmartItemModel$ItemOverrides$ net$bdew$lib$render$models$SmartItemModel$$ItemOverrides();
    
    public class ItemModel extends BakedModelProxy
    {
        private final ItemStack stack;
        private final ItemCameraTransforms.TransformType mode;
        
        @Override
        public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
            return this.net$bdew$lib$render$models$SmartItemModel$ItemModel$$$outer().getItemQuads(this.stack, side, this.mode, rand);
        }
        
        @Override
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            final Pair ret = super.handlePerspective(cameraTransformType);
            if (ret != null) {
                final Object left = ret.getLeft();
                if (left == null) {
                    if (this != null) {
                        return (Pair<? extends IBakedModel, Matrix4f>)ret;
                    }
                }
                else if (!left.equals(this)) {
                    return (Pair<? extends IBakedModel, Matrix4f>)ret;
                }
                final Pair of = Pair.of((Object)this.net$bdew$lib$render$models$SmartItemModel$ItemModel$$$outer().new ItemModel(this.stack, cameraTransformType), ret.getRight());
                return (Pair<? extends IBakedModel, Matrix4f>)of;
            }
            final Pair of = ret;
            return (Pair<? extends IBakedModel, Matrix4f>)of;
        }
        
        public /* synthetic */ SmartItemModel net$bdew$lib$render$models$SmartItemModel$ItemModel$$$outer() {
            return SmartItemModel.this;
        }
        
        public ItemModel(final ItemStack stack, final ItemCameraTransforms.TransformType mode) {
            this.stack = stack;
            this.mode = mode;
            if (SmartItemModel.this == null) {
                throw null;
            }
            super((IBakedModel)SmartItemModel.this);
        }
    }
}
