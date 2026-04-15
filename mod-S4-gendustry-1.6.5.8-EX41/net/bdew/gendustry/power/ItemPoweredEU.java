// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import ic2.api.item.IElectricItemManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.common.Optional;
import ic2.api.item.ISpecialElectricItem;
import net.bdew.lib.power.ItemPoweredBase;

@Optional.Interface(modid = "ic2", iface = "ic2.api.item.ISpecialElectricItem")
@ScalaSignature(bytes = "\u0006\u0001i4q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0007Ji\u0016l\u0007k\\<fe\u0016$W)\u0016\u0006\u0003\u0007\u0011\tQ\u0001]8xKJT!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u00157A\u0011QBE\u0007\u0002\u001d)\u0011q\u0002E\u0001\u0005SR,WN\u0003\u0002\u0012\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003'9\u0011A!\u0013;f[B\u0011Q#G\u0007\u0002-)\u00111a\u0006\u0006\u00031\u0019\t1\u0001\\5c\u0013\tQbCA\bJi\u0016l\u0007k\\<fe\u0016$')Y:f!\ta\"%D\u0001\u001e\u0015\tyaD\u0003\u0002 A\u0005\u0019\u0011\r]5\u000b\u0003\u0005\n1![23\u0013\t\u0019SD\u0001\u000bJ'B,7-[1m\u000b2,7\r\u001e:jG&#X-\u001c\u0005\u0006K\u0001!\tAJ\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003\u001d\u0002\"\u0001K\u0016\u000e\u0003%R\u0011AK\u0001\u0006g\u000e\fG.Y\u0005\u0003Y%\u0012A!\u00168ji\"Aa\u0006\u0001EC\u0002\u0013%q&A\u0003sCRLw.F\u00011!\tA\u0013'\u0003\u00023S\t)a\t\\8bi\"AA\u0007\u0001E\u0001B\u0003&\u0001'\u0001\u0004sCRLw\u000e\t\u0005\tm\u0001A)\u0019!C\u0005o\u00059Q.\u00198bO\u0016\u0014X#\u0001\u001d\u0011\u0005eRT\"\u0001\u0002\n\u0005m\u0012!\u0001F%uK6\u0004vn^3sK\u0012,U+T1oC\u001e,'\u000f\u0003\u0005>\u0001!\u0005\t\u0015)\u00039\u0003!i\u0017M\\1hKJ\u0004\u0003\"B \u0001\t\u0003\u0002\u0015!C;tK\u000eC\u0017M]4f)\u00119\u0013IR&\t\u000b\ts\u0004\u0019A\"\u0002\u000bM$\u0018mY6\u0011\u00055!\u0015BA#\u000f\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0004H}A\u0005\t\u0019\u0001%\u0002\tU\u001cXm\u001d\t\u0003Q%K!AS\u0015\u0003\u0007%sG\u000fC\u0003M}\u0001\u0007Q*\u0001\u0004qY\u0006LXM\u001d\t\u0003\u001dFk\u0011a\u0014\u0006\u0003!B\ta!\u001a8uSRL\u0018B\u0001*P\u0005A)e\u000e^5us2Kg/\u001b8h\u0005\u0006\u001cX\rC\u0003U\u0001\u0011\u0005S+\u0001\u0006hKRl\u0015M\\1hKJ$\"AV-\u0011\u0005q9\u0016B\u0001-\u001e\u0005QIU\t\\3diJL7-\u0013;f[6\u000bg.Y4fe\")!l\u0015a\u0001\u0007\u0006I\u0011\u000e^3n'R\f7m\u001b\u0015\u0005'rS7\u000e\u0005\u0002^O:\u0011a,Z\u0007\u0002?*\u0011\u0001-Y\u0001\u0007G>lWn\u001c8\u000b\u0005\t\u001c\u0017a\u00014nY*\u0011A\rC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\t1w,\u0001\u0005PaRLwN\\1m\u0013\tA\u0017N\u0001\u0004NKRDw\u000e\u001a\u0006\u0003M~\u000bQ!\\8eS\u0012\f\u0013!\t\u0005\f[\u0002\u0001\n1!A\u0001\n\u0013q'/A\btkB,'\u000fJ;tK\u000eC\u0017M]4f)\u00119s\u000e]9\t\u000b\tc\u0007\u0019A\"\t\u000f\u001dc\u0007\u0013!a\u0001\u0011\")A\n\u001ca\u0001\u001b&\u0011q(\u0007\u0015\u0007\u0001QT7n\u001e=\u0011\u0005u+\u0018B\u0001<j\u0005%Ie\u000e^3sM\u0006\u001cW-A\u0003jM\u0006\u001cW-I\u0001z\u0003\u0005J7M\r\u0018ba&t\u0013\u000e^3n]%\u001b\u0006/Z2jC2,E.Z2ue&\u001c\u0017\n^3n\u0001")
public interface ItemPoweredEU extends ItemPoweredBase, ISpecialElectricItem
{
    float net$bdew$gendustry$power$ItemPoweredEU$$ratio();
    
    ItemPoweredEUManager net$bdew$gendustry$power$ItemPoweredEU$$manager();
    
    void useCharge(final ItemStack p0, final int p1, final EntityLivingBase p2);
    
    @Optional.Method(modid = "ic2")
    IElectricItemManager getManager(final ItemStack p0);
}
