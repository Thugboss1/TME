// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import net.minecraft.entity.player.EntityPlayer;
import scala.runtime.TraitSetter;
import net.minecraft.inventory.IContainerListener;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001e3q!\u0001\u0002\u0011\u0002\u0007\u0005QB\u0001\nD_:$\u0018-\u001b8fe\u0012\u000bG/Y*m_R\u001c(BA\u0002\u0005\u0003\u0011\u0011\u0017m]3\u000b\u0005\u00151\u0011\u0001\u00023bi\u0006T!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011C\u0001\u0001\u000f!\ty!#D\u0001\u0011\u0015\t\tb!A\u0002hk&L!a\u0005\t\u0003\u001d9{\u0017J\u001c<D_:$\u0018-\u001b8fe\")Q\u0003\u0001C\u0001-\u00051A%\u001b8ji\u0012\"\u0012a\u0006\t\u00031mi\u0011!\u0007\u0006\u00025\u0005)1oY1mC&\u0011A$\u0007\u0002\u0005+:LG\u000fC\u0004\u001f\u0001\t\u0007i\u0011A\u0010\u0002\u0015\u0011\fG/Y*pkJ\u001cW-F\u0001!!\t\t#%D\u0001\u0003\u0013\t\u0019#AA\u0007US2,G)\u0019;b'2|Go\u001d\u0005\bK\u0001\u0001\r\u0011\"\u0001'\u00039a\u0017m\u001d;TK:$8\t[1oO\u0016,\u0012a\n\t\u00031!J!!K\r\u0003\t1{gn\u001a\u0005\bW\u0001\u0001\r\u0011\"\u0001-\u0003Ia\u0017m\u001d;TK:$8\t[1oO\u0016|F%Z9\u0015\u0005]i\u0003b\u0002\u0018+\u0003\u0003\u0005\raJ\u0001\u0004q\u0012\n\u0004B\u0002\u0019\u0001A\u0003&q%A\bmCN$8+\u001a8u\u0007\"\fgnZ3!\u0011\u0015\u0011\u0004\u0001\"\u00114\u0003-\tG\r\u001a'jgR,g.\u001a:\u0015\u0005]!\u0004\"B\u001b2\u0001\u00041\u0014aB2sC\u001a$XM\u001d\t\u0003oqj\u0011\u0001\u000f\u0006\u0003si\n\u0011\"\u001b8wK:$xN]=\u000b\u0005mR\u0011!C7j]\u0016\u001c'/\u00194u\u0013\ti\u0004H\u0001\nJ\u0007>tG/Y5oKJd\u0015n\u001d;f]\u0016\u0014\b\"B \u0001\t\u00032\u0012\u0001\u00063fi\u0016\u001cG/\u00118e'\u0016tGm\u00115b]\u001e,7\u000fC\u0003B\u0001\u0011\u0005#)A\bdC:Le\u000e^3sC\u000e$x+\u001b;i)\t\u0019e\t\u0005\u0002\u0019\t&\u0011Q)\u0007\u0002\b\u0005>|G.Z1o\u0011\u00159\u0005\t1\u0001I\u0003\u0019\u0001H.Y=feB\u0011\u0011*T\u0007\u0002\u0015*\u0011qi\u0013\u0006\u0003\u0019j\na!\u001a8uSRL\u0018B\u0001(K\u00051)e\u000e^5usBc\u0017-_3s\u0011-\u0001\u0006\u0001%A\u0002\u0002\u0003%I!U*\u0002#M,\b/\u001a:%C\u0012$G*[:uK:,'\u000f\u0006\u0002\u0018%\"9afTA\u0001\u0002\u00041\u0014B\u0001\u001aU\u0013\t)\u0006HA\u0005D_:$\u0018-\u001b8fe\"Yq\u000b\u0001I\u0001\u0004\u0003\u0005I\u0011\u0002\fY\u0003i\u0019X\u000f]3sI\u0011,G/Z2u\u0003:$7+\u001a8e\u0007\"\fgnZ3t\u0013\tyD\u000b")
public interface ContainerDataSlots
{
    TileDataSlots dataSource();
    
    long lastSentChange();
    
    @TraitSetter
    void lastSentChange_$eq(final long p0);
    
    void addListener(final IContainerListener p0);
    
    void detectAndSendChanges();
    
    boolean canInteractWith(final EntityPlayer p0);
}
