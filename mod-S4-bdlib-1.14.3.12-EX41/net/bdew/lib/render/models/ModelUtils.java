// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.collection.immutable.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0015;Q!\u0001\u0002\t\u00025\t!\"T8eK2,F/\u001b7t\u0015\t\u0019A!\u0001\u0004n_\u0012,Gn\u001d\u0006\u0003\u000b\u0019\taA]3oI\u0016\u0014(BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000f\u001f5\t!AB\u0003\u0011\u0005!\u0005\u0011C\u0001\u0006N_\u0012,G.\u0016;jYN\u001c\"a\u0004\n\u0011\u0005M1R\"\u0001\u000b\u000b\u0003U\tQa]2bY\u0006L!a\u0006\u000b\u0003\r\u0005s\u0017PU3g\u0011\u0015Ir\u0002\"\u0001\u001b\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u0003\u001d\u001f\u0011\u0005Q$A\u0006hKR\fE\u000e\\)vC\u0012\u001cHc\u0001\u00109yA\u0019qd\n\u0016\u000f\u0005\u0001*cBA\u0011%\u001b\u0005\u0011#BA\u0012\r\u0003\u0019a$o\\8u}%\tQ#\u0003\u0002')\u00059\u0001/Y2lC\u001e,\u0017B\u0001\u0015*\u0005\u0011a\u0015n\u001d;\u000b\u0005\u0019\"\u0002CA\u00167\u001b\u0005a#BA\u0017/\u0003\u0015iw\u000eZ3m\u0015\ty\u0003'A\u0003cY>\u001c7N\u0003\u00022e\u0005A!/\u001a8eKJ,'O\u0003\u00024i\u000511\r\\5f]RT!!\u000e\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u001c-\u0005%\u0011\u0015m[3e#V\fG\rC\u0003.7\u0001\u0007\u0011\b\u0005\u0002,u%\u00111\b\f\u0002\f\u0013\n\u000b7.\u001a3N_\u0012,G\u000eC\u0003>7\u0001\u0007a(\u0001\u0002cgB\u0011qhQ\u0007\u0002\u0001*\u0011\u0011IQ\u0001\u0006gR\fG/\u001a\u0006\u0003_QJ!\u0001\u0012!\u0003\u0017%\u0013En\\2l'R\fG/\u001a")
public final class ModelUtils
{
    public static List<BakedQuad> getAllQuads(final IBakedModel model, final IBlockState bs) {
        return ModelUtils$.MODULE$.getAllQuads(model, bs);
    }
}
