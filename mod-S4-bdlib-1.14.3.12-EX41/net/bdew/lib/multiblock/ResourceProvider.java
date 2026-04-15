// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock;

import net.bdew.lib.gui.Color;
import scala.collection.immutable.Map;
import net.bdew.lib.gui.Texture;
import net.minecraft.util.ResourceLocation;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001I3q!\u0001\u0002\u0011\u0002G\u00051B\u0001\tSKN|WO]2f!J|g/\u001b3fe*\u00111\u0001B\u0001\u000b[VdG/\u001b2m_\u000e\\'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0002\u0001\u0019A\u0011Q\u0002E\u0007\u0002\u001d)\tq\"A\u0003tG\u0006d\u0017-\u0003\u0002\u0012\u001d\t1\u0011I\\=SK\u001aDQa\u0005\u0001\u0007\u0002Q\tA!\u001a3hKV\tQ\u0003\u0005\u0002\u001775\tqC\u0003\u0002\u00193\u0005!Q\u000f^5m\u0015\tQ\u0002\"A\u0005nS:,7M]1gi&\u0011Ad\u0006\u0002\u0011%\u0016\u001cx.\u001e:dK2{7-\u0019;j_:DQA\b\u0001\u0007\u0002Q\taa\\;uaV$\b\"\u0002\u0011\u0001\r\u0003!\u0012!B1se><\b\"\u0002\u0012\u0001\r\u0003!\u0012\u0001\u00033jg\u0006\u0014G.\u001a3\t\u000b\u0011\u0002a\u0011A\u0013\u0002\r\t$()Y:f+\u00051\u0003CA\u0014+\u001b\u0005A#BA\u0015\u0005\u0003\r9W/[\u0005\u0003W!\u0012q\u0001V3yiV\u0014X\rC\u0003.\u0001\u0019\u0005Q%A\u0004ci\"{g/\u001a:\t\u000b=\u0002a\u0011A\u0013\u0002\r\t$(k](o\u0011\u0015\t\u0004A\"\u0001&\u0003\u001d\u0011GOU:PM\u001aDQa\r\u0001\u0007\u0002\u0015\n\u0011B\u0019;F]\u0006\u0014G.\u001a3\t\u000bU\u0002a\u0011A\u0013\u0002\u0015\t$H)[:bE2,G\rC\u00048\u0001\t\u0007i\u0011\u0001\u001d\u0002\u0019=,H\u000f];u\u0007>dwN]:\u0016\u0003e\u0002BAO\u001fA\u0007:\u0011QbO\u0005\u0003y9\ta\u0001\u0015:fI\u00164\u0017B\u0001 @\u0005\ri\u0015\r\u001d\u0006\u0003y9\u0001\"!D!\n\u0005\ts!aA%oiB\u0011q\u0005R\u0005\u0003\u000b\"\u0012QaQ8m_JDqa\u0012\u0001C\u0002\u001b\u0005\u0001*A\u000bv]2|7-\u00197ju\u0016$w*\u001e;qkRt\u0015-\\3\u0016\u0003%\u0003BAO\u001fA\u0015B\u0011!hS\u0005\u0003\u0019~\u0012aa\u0015;sS:<\u0007\"\u0002(\u0001\r\u0003y\u0015!D4fi6{G-\u001e7f\u001d\u0006lW\r\u0006\u0002K!\")\u0011+\u0014a\u0001\u0015\u0006\t1\u000f")
public interface ResourceProvider
{
    ResourceLocation edge();
    
    ResourceLocation output();
    
    ResourceLocation arrow();
    
    ResourceLocation disabled();
    
    Texture btBase();
    
    Texture btHover();
    
    Texture btRsOn();
    
    Texture btRsOff();
    
    Texture btEnabled();
    
    Texture btDisabled();
    
    Map<Object, Color> outputColors();
    
    Map<Object, String> unlocalizedOutputName();
    
    String getModuleName(final String p0);
}
