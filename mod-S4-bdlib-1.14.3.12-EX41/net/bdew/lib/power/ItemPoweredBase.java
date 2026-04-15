// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001-4q!\u0001\u0002\u0011\u0002\u0007\u00051BA\bJi\u0016l\u0007k\\<fe\u0016$')Y:f\u0015\t\u0019A!A\u0003q_^,'O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\n\u000e\u00039Q!a\u0004\t\u0002\t%$X-\u001c\u0006\u0003#!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005Mq!\u0001B%uK6DQ!\u0006\u0001\u0005\u0002Y\ta\u0001J5oSR$C#A\f\u0011\u0005aYR\"A\r\u000b\u0003i\tQa]2bY\u0006L!\u0001H\r\u0003\tUs\u0017\u000e\u001e\u0005\u0006=\u00011\taH\u0001\n[\u0006D8\t[1sO\u0016,\u0012\u0001\t\t\u00031\u0005J!AI\r\u0003\u0007%sG\u000fC\u0003%\u0001\u0019\u0005q$A\u0006nUB+'o\u00115be\u001e,\u0007\"\u0002\u0014\u0001\t\u00039\u0013!C4fi\u000eC\u0017M]4f)\t\u0001\u0003\u0006C\u0003*K\u0001\u0007!&A\u0003ti\u0006\u001c7\u000e\u0005\u0002\u000eW%\u0011AF\u0004\u0002\n\u0013R,Wn\u0015;bG.DQA\f\u0001\u0005\u0002=\n\u0011\"^:f\u0007\"\f'oZ3\u0015\t]\u0001\u0014g\r\u0005\u0006S5\u0002\rA\u000b\u0005\be5\u0002\n\u00111\u0001!\u0003\u0011)8/Z:\t\u000bQj\u0003\u0019A\u001b\u0002\rAd\u0017-_3s!\t1\u0014(D\u00018\u0015\tA\u0004#\u0001\u0004f]RLG/_\u0005\u0003u]\u0012\u0001#\u00128uSRLH*\u001b<j]\u001e\u0014\u0015m]3\t\u000bq\u0002A\u0011A\u001f\u0002\u0015!\f7o\u00115be\u001e,7\u000f\u0006\u0002?\u0003B\u0011\u0001dP\u0005\u0003\u0001f\u0011qAQ8pY\u0016\fg\u000eC\u0003*w\u0001\u0007!\u0006C\u0003D\u0001\u0011\u0005A)A\u0005tKR\u001c\u0005.\u0019:hKR\u0019q#\u0012$\t\u000b%\u0012\u0005\u0019\u0001\u0016\t\u000b\u001d\u0013\u0005\u0019\u0001\u0011\u0002\r\rD\u0017M]4f\u0011\u0015I\u0005\u0001\"\u0001K\u00031)\b\u000fZ1uK\u0012\u000bW.Y4f)\t92\nC\u0003*\u0011\u0002\u0007!\u0006C\u0003N\u0001\u0011\u0005a*A\bti\u0006\u001c7nV5uQ\u000eC\u0017M]4f)\tQs\nC\u0003H\u0019\u0002\u0007\u0001\u0005C\u0003R\u0001\u0011\u0005#+A\u0005tKR$\u0015-\\1hKR\u0019qc\u0015+\t\u000b%\u0002\u0006\u0019\u0001\u0016\t\u000bU\u0003\u0006\u0019\u0001\u0011\u0002\r\u0011\fW.Y4f\u0011\u001d9\u0006!%A\u0005\u0002a\u000b1#^:f\u0007\"\f'oZ3%I\u00164\u0017-\u001e7uII*\u0012!\u0017\u0016\u0003Ai[\u0013a\u0017\t\u00039\u0006l\u0011!\u0018\u0006\u0003=~\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005\u0001L\u0012AC1o]>$\u0018\r^5p]&\u0011!-\u0018\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u00033\u0001!\u0003\r\t\u0011!C\u0005K*\fqb];qKJ$3/\u001a;EC6\fw-\u001a\u000b\u0004/\u0019D\u0007bB4d\u0003\u0003\u0005\rAK\u0001\u0004q\u0012\n\u0004bB5d\u0003\u0003\u0005\r\u0001I\u0001\u0004q\u0012\u0012\u0014BA)\u0013\u0001")
public interface ItemPoweredBase
{
    int maxCharge();
    
    int mjPerCharge();
    
    int getCharge(final ItemStack p0);
    
    void useCharge(final ItemStack p0, final int p1, final EntityLivingBase p2);
    
    int useCharge$default$2();
    
    boolean hasCharges(final ItemStack p0);
    
    void setCharge(final ItemStack p0, final int p1);
    
    void updateDamage(final ItemStack p0);
    
    ItemStack stackWithCharge(final int p0);
    
    void setDamage(final ItemStack p0, final int p1);
}
