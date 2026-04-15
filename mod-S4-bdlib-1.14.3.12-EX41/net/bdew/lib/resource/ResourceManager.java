// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.collection.immutable.Map;
import scala.Option;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0019<Q!\u0001\u0002\t\u0002-\tqBU3t_V\u00148-Z'b]\u0006<WM\u001d\u0006\u0003\u0007\u0011\t\u0001B]3t_V\u00148-\u001a\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0011\u00051iQ\"\u0001\u0002\u0007\u000b9\u0011\u0001\u0012A\b\u0003\u001fI+7o\\;sG\u0016l\u0015M\\1hKJ\u001c\"!\u0004\t\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\r\u0005s\u0017PU3g\u0011\u00159R\u0002\"\u0001\u0019\u0003\u0019a\u0014N\\5u}Q\t1\u0002C\u0004\u001b\u001b\u0001\u0007I\u0011A\u000e\u0002\u001fI,7o\\;sG\u0016DU\r\u001c9feN,\u0012\u0001\b\t\u0005;\t\"3&D\u0001\u001f\u0015\ty\u0002%A\u0005j[6,H/\u00192mK*\u0011\u0011EE\u0001\u000bG>dG.Z2uS>t\u0017BA\u0012\u001f\u0005\ri\u0015\r\u001d\t\u0003K!r!!\u0005\u0014\n\u0005\u001d\u0012\u0012A\u0002)sK\u0012,g-\u0003\u0002*U\t11\u000b\u001e:j]\u001eT!a\n\n1\u00051\n\u0004c\u0001\u0007._%\u0011aF\u0001\u0002\u000f%\u0016\u001cx.\u001e:dK\"+G\u000e]3s!\t\u0001\u0014\u0007\u0004\u0001\u0005\u0013I\u001a\u0014\u0011!A\u0001\u0006\u0003)$aA0%e!1A'\u0004Q!\nq\t\u0001C]3t_V\u00148-\u001a%fYB,'o\u001d\u0011\u0012\u0005YJ\u0004CA\t8\u0013\tA$CA\u0004O_RD\u0017N\\4\u0011\u00051Q\u0014BA\u001e\u0003\u00051\u0011Vm]8ve\u000e,7*\u001b8e\u0011\u001diT\u00021A\u0005\u0002y\n1C]3t_V\u00148-\u001a%fYB,'o]0%KF$\"a\u0010\"\u0011\u0005E\u0001\u0015BA!\u0013\u0005\u0011)f.\u001b;\t\u000f\rc\u0014\u0011!a\u00019\u0005\u0019\u0001\u0010J\u0019\t\u000b\u0015kA\u0011\u0001$\u0002\u0011I,w-[:uKJ,\"a\u0012'\u0015\u0005}B\u0005\"B%E\u0001\u0004Q\u0015A\u00025fYB,'\u000fE\u0002\r[-\u0003\"\u0001\r'\u0005\u000b5#%\u0019A\u001b\u0003\u0003QCQaT\u0007\u0005\u0002A\u000b1\u0002\\8bI\u001a\u0013x.\u001c(C)R\u0011\u0011k\u0016\t\u0004#I#\u0016BA*\u0013\u0005\u0019y\u0005\u000f^5p]B\u0011A\"V\u0005\u0003-\n\u0011\u0001BU3t_V\u00148-\u001a\u0005\u00061:\u0003\r!W\u0001\u0004i\u0006<\u0007C\u0001.`\u001b\u0005Y&B\u0001/^\u0003\rq'\r\u001e\u0006\u0003=\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005\u0001\\&A\u0004(C)R\u000bwmQ8na>,h\u000e\u001a\u0005\u0006E6!\taY\u0001\ng\u00064X\rV8O\u0005R#\"!\u00173\t\u000b\u0015\f\u0007\u0019\u0001+\u0002\u0003I\u0004")
public final class ResourceManager
{
    public static NBTTagCompound saveToNBT(final Resource r) {
        return ResourceManager$.MODULE$.saveToNBT(r);
    }
    
    public static Option<Resource> loadFromNBT(final NBTTagCompound tag) {
        return ResourceManager$.MODULE$.loadFromNBT(tag);
    }
    
    public static <T extends ResourceKind> void register(final ResourceHelper<T> helper) {
        ResourceManager$.MODULE$.register(helper);
    }
    
    public static void resourceHelpers_$eq(final Map<String, ResourceHelper<? extends ResourceKind>> x$1) {
        ResourceManager$.MODULE$.resourceHelpers_$eq(x$1);
    }
    
    public static Map<String, ResourceHelper<? extends ResourceKind>> resourceHelpers() {
        return ResourceManager$.MODULE$.resourceHelpers();
    }
}
