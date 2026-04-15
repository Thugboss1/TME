// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import net.bdew.lib.Event0;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00052q!\u0001\u0002\u0011\u0002G\u0005QB\u0001\rECR\f7\u000b\\8u\u0007>tG/Y5oKJ$\u0016nY6j]\u001eT!a\u0001\u0003\u0002\t\t\f7/\u001a\u0006\u0003\u000b\u0019\tA\u0001Z1uC*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u00192\u0001\u0001\b\u0015!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011QCF\u0007\u0002\u0005%\u0011qC\u0001\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014\bbB\r\u0001\u0005\u00045\tAG\u0001\u000bg\u0016\u0014h/\u001a:US\u000e\\W#A\u000e\u0011\u0005qiR\"\u0001\u0004\n\u0005y1!AB#wK:$\b\u0007C\u0004!\u0001\t\u0007i\u0011\u0001\u000e\u0002\u0015\rd\u0017.\u001a8u)&\u001c7\u000e")
public interface DataSlotContainerTicking extends DataSlotContainer
{
    Event0 serverTick();
    
    Event0 clientTick();
}
