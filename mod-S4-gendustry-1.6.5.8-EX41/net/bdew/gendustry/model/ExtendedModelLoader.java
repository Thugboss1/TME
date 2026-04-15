// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.model;

import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.bdew.lib.render.models.ModelEnhancer;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0011<Q!\u0001\u0002\t\u0002-\t1#\u0012=uK:$W\rZ'pI\u0016dGj\\1eKJT!a\u0001\u0003\u0002\u000b5|G-\u001a7\u000b\u0005\u00151\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0011\u00051iQ\"\u0001\u0002\u0007\u000b9\u0011\u0001\u0012A\b\u0003'\u0015CH/\u001a8eK\u0012lu\u000eZ3m\u0019>\fG-\u001a:\u0014\u00075\u0001\u0002\u0004\u0005\u0002\u0012-5\t!C\u0003\u0002\u0014)\u0005!A.\u00198h\u0015\u0005)\u0012\u0001\u00026bm\u0006L!a\u0006\n\u0003\r=\u0013'.Z2u!\tIr$D\u0001\u001b\u0015\t\u00191D\u0003\u0002\u001d;\u000511\r\\5f]RT!A\b\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0011\u0001E\u0007\u0002\u0013\u0013\u000e+8\u000f^8n\u001b>$W\r\u001c'pC\u0012,'\u000fC\u0003#\u001b\u0011\u00051%\u0001\u0004=S:LGO\u0010\u000b\u0002\u0017!)Q%\u0004C!M\u00059\u0011mY2faR\u001cHCA\u0014.!\tA3&D\u0001*\u0015\u0005Q\u0013!B:dC2\f\u0017B\u0001\u0017*\u0005\u001d\u0011un\u001c7fC:DQA\f\u0013A\u0002=\nQ\"\\8eK2dunY1uS>t\u0007C\u0001\u00196\u001b\u0005\t$B\u0001\u001a4\u0003\u0011)H/\u001b7\u000b\u0005QB\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t1\u0014G\u0001\tSKN|WO]2f\u0019>\u001c\u0017\r^5p]\")\u0001(\u0004C\u0001s\u0005!qO]1q)\rQT(\u0012\t\u00033mJ!\u0001\u0010\u000e\u0003\r%ku\u000eZ3m\u0011\u0015\u0019q\u00071\u0001?!\ty$I\u0004\u0002)\u0001&\u0011\u0011)K\u0001\u0007!J,G-\u001a4\n\u0005\r#%AB*ue&twM\u0003\u0002BS!)ai\u000ea\u0001\u000f\u0006AQM\u001c5b]\u000e,'\u000f\u0005\u0002I\u001f6\t\u0011J\u0003\u0002K\u0017\u00061Qn\u001c3fYNT!\u0001T'\u0002\rI,g\u000eZ3s\u0015\tqe!A\u0002mS\nL!\u0001U%\u0003\u001b5{G-\u001a7F]\"\fgnY3s\u0011\u0015\u0011V\u0002\"\u0011T\u0003%aw.\u00193N_\u0012,G\u000e\u0006\u0002;)\")a&\u0015a\u0001_!)a+\u0004C!/\u00069rN\u001c*fg>,(oY3NC:\fw-\u001a:SK2|\u0017\r\u001a\u000b\u00031n\u0003\"\u0001K-\n\u0005iK#\u0001B+oSRDQ\u0001X+A\u0002u\u000bqB]3t_V\u00148-Z'b]\u0006<WM\u001d\t\u0003=\nl\u0011a\u0018\u0006\u0003A\u0006\f\u0011B]3t_V\u00148-Z:\u000b\u0005q\u0019\u0014BA2`\u0005AI%+Z:pkJ\u001cW-T1oC\u001e,'\u000f")
public final class ExtendedModelLoader
{
    public static void onResourceManagerReload(final IResourceManager resourceManager) {
        ExtendedModelLoader$.MODULE$.func_110549_a(resourceManager);
    }
    
    public static IModel loadModel(final ResourceLocation modelLocation) {
        return ExtendedModelLoader$.MODULE$.loadModel(modelLocation);
    }
    
    public static IModel wrap(final String model, final ModelEnhancer enhancer) {
        return ExtendedModelLoader$.MODULE$.wrap(model, enhancer);
    }
    
    public static boolean accepts(final ResourceLocation modelLocation) {
        return ExtendedModelLoader$.MODULE$.accepts(modelLocation);
    }
    
    public static void onResourceManagerReload(final IResourceManager resourceManager, final Predicate<IResourceType> predicate) {
        ExtendedModelLoader$.MODULE$.onResourceManagerReload(resourceManager, (Predicate)predicate);
    }
}
