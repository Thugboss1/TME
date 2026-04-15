// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui.rscontrol;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.ContainerDataSlots;

@ScalaSignature(bytes = "\u0006\u0001}3q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\fD_:$\u0018-\u001b8feJ\u001b6i\u001c8ue>dG.\u00192mK*\u00111\u0001B\u0001\neN\u001cwN\u001c;s_2T!!\u0002\u0004\u0002\u0007\u001d,\u0018N\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u001dU\u0001\"aD\n\u000e\u0003AQ!!B\t\u000b\u0005IA\u0011a\u00017jE&\u0011A\u0003\u0005\u0002\u000f\u001d>LeN^\"p]R\f\u0017N\\3s!\t12$D\u0001\u0018\u0015\tA\u0012$\u0001\u0003cCN,'B\u0001\u000e\u0012\u0003\u0011!\u0017\r^1\n\u0005q9\"AE\"p]R\f\u0017N\\3s\t\u0006$\u0018m\u00157piNDQA\b\u0001\u0005\u0002}\ta\u0001J5oSR$C#\u0001\u0011\u0011\u0005\u0005\"S\"\u0001\u0012\u000b\u0003\r\nQa]2bY\u0006L!!\n\u0012\u0003\tUs\u0017\u000e\u001e\u0005\bO\u0001\u0011\rQ\"\u0001)\u0003)!\u0017\r^1T_V\u00148-Z\u000b\u0002SA\u0011!fK\u0007\u0002\u0005%\u0011AF\u0001\u0002\u0013)&dWMU*D_:$(o\u001c7mC\ndW\rC\u0004/\u0001\t\u0007IQA\u0018\u0002\u001fI\u001bVj\u0014#F?Ncu\nV0O+6+\u0012\u0001M\b\u0002cu\u00111\u0001;\u0005\u0007g\u0001\u0001\u000bQ\u0002\u0019\u0002!I\u001bVj\u0014#F?Ncu\nV0O+6\u0003\u0003\"B\u001b\u0001\t\u00032\u0014!C:m_R\u001cE.[2l)\u00159t\b\u0012$O!\tAT(D\u0001:\u0015\tQ4(\u0001\u0003ji\u0016l'B\u0001\u001f\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002?s\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006\u0001R\u0002\r!Q\u0001\bg2|GOT;n!\t\t#)\u0003\u0002DE\t\u0019\u0011J\u001c;\t\u000b\u0015#\u0004\u0019A!\u0002\r\t,H\u000f^8o\u0011\u00159E\u00071\u0001I\u0003%\u0019G.[2l)f\u0004X\r\u0005\u0002J\u00196\t!J\u0003\u0002Lw\u0005I\u0011N\u001c<f]R|'/_\u0005\u0003\u001b*\u0013\u0011b\u00117jG.$\u0016\u0010]3\t\u000b=#\u0004\u0019\u0001)\u0002\rAd\u0017-_3s!\t\tV+D\u0001S\u0015\ty5K\u0003\u0002Uw\u00051QM\u001c;jifL!A\u0016*\u0003\u0019\u0015sG/\u001b;z!2\f\u00170\u001a:\t\u0017a\u0003\u0001\u0013aA\u0001\u0002\u0013%\u0011LX\u0001\u0010gV\u0004XM\u001d\u0013tY>$8\t\\5dWR)qGW.];\")\u0001i\u0016a\u0001\u0003\")Qi\u0016a\u0001\u0003\")qi\u0016a\u0001\u0011\")qj\u0016a\u0001!&\u0011Qg\u0005")
public interface ContainerRSControllable extends ContainerDataSlots
{
    TileRSControllable dataSource();
    
    int RSMODE_SLOT_NUM();
    
    ItemStack slotClick(final int p0, final int p1, final ClickType p2, final EntityPlayer p3);
}
