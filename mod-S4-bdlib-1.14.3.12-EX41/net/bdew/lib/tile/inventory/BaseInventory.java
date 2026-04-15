// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import scala.runtime.TraitSetter;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;
import net.minecraft.inventory.IInventory;

@ScalaSignature(bytes = "\u0006\u0001\u00055baB\u0001\u0003!\u0003\r\t!\u0004\u0002\u000e\u0005\u0006\u001cX-\u00138wK:$xN]=\u000b\u0005\r!\u0011!C5om\u0016tGo\u001c:z\u0015\t)a!\u0001\u0003uS2,'BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u001dY\u0001\"a\u0004\u000b\u000e\u0003AQ!!\u0005\n\u0002\t1\fgn\u001a\u0006\u0002'\u0005!!.\u0019<b\u0013\t)\u0002C\u0001\u0004PE*,7\r\u001e\t\u0003/mi\u0011\u0001\u0007\u0006\u0003\u0007eQ!A\u0007\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018B\u0001\u000f\u0019\u0005)I\u0015J\u001c<f]R|'/\u001f\u0005\u0006=\u0001!\taH\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003\u0001\u0002\"!\t\u0013\u000e\u0003\tR\u0011aI\u0001\u0006g\u000e\fG.Y\u0005\u0003K\t\u0012A!\u00168ji\"9q\u0005\u0001a\u0001\n\u0003A\u0013aA5omV\t\u0011\u0006E\u0002\"U1J!a\u000b\u0012\u0003\u000b\u0005\u0013(/Y=\u0011\u00055\u0002T\"\u0001\u0018\u000b\u0005=J\u0012\u0001B5uK6L!!\r\u0018\u0003\u0013%#X-\\*uC\u000e\\\u0007bB\u001a\u0001\u0001\u0004%\t\u0001N\u0001\bS:4x\fJ3r)\t\u0001S\u0007C\u00047e\u0005\u0005\t\u0019A\u0015\u0002\u0007a$\u0013\u0007\u0003\u00049\u0001\u0001\u0006K!K\u0001\u0005S:4\b\u0005C\u0003;\u0001\u0011\u00051(\u0001\fhKRLeN^3oi>\u0014\u0018p\u0015;bG.d\u0015.\\5u)\u0005a\u0004CA\u0011>\u0013\tq$EA\u0002J]RDQ\u0001\u0011\u0001\u0005B\u0005\u000bQ\u0002[1t\u0007V\u001cHo\\7OC6,G#\u0001\"\u0011\u0005\u0005\u001a\u0015B\u0001##\u0005\u001d\u0011un\u001c7fC:DQA\u0012\u0001\u0005B\u001d\u000babZ3u\t&\u001c\b\u000f\\1z\u001d\u0006lW\rF\u0001I!\tIe*D\u0001K\u0015\tYE*\u0001\u0003uKb$(BA'\u001a\u0003\u0011)H/\u001b7\n\u0005=S%AD%UKb$8i\\7q_:,g\u000e\u001e\u0005\u0006#\u0002!\tEU\u0001\bO\u0016$h*Y7f)\u0005\u0019\u0006CA\bU\u0013\t)\u0006C\u0001\u0004TiJLgn\u001a\u0005\u0006/\u0002!\t\u0005W\u0001\u0011SN,6/\u00192mK\nK\b\u000b\\1zKJ$\"AQ-\t\u000bi3\u0006\u0019A.\u0002\rAd\u0017-_3s!\ta\u0006-D\u0001^\u0015\tQfL\u0003\u0002`3\u00051QM\u001c;jifL!!Y/\u0003\u0019\u0015sG/\u001b;z!2\f\u00170\u001a:\t\u000b\r\u0004A\u0011\t3\u0002\u001d\rdwn]3J]Z,g\u000e^8ssR\u0011\u0001%\u001a\u0005\u00065\n\u0004\ra\u0017\u0005\u0006O\u0002!\t\u0005[\u0001\u000e_B,g.\u00138wK:$xN]=\u0015\u0005\u0001J\u0007\"\u0002.g\u0001\u0004Y\u0006\"B6\u0001\t\u0003\n\u0015aB5t\u000b6\u0004H/\u001f\u0005\u0006[\u0002!\tE\\\u0001\u000fO\u0016$8\u000b^1dW&s7\u000b\\8u)\tas\u000eC\u0003qY\u0002\u0007A(A\u0001j\u0011\u0015\u0011\b\u0001\"\u0011t\u0003II7/\u0013;f[Z\u000bG.\u001b3G_J\u001cFn\u001c;\u0015\u0007\t#h\u000fC\u0003vc\u0002\u0007A(\u0001\u0003tY>$\b\"B<r\u0001\u0004a\u0013!B:uC\u000e\\\u0007\"B=\u0001\t\u0003R\u0018\u0001G:fi&sg/\u001a8u_JL8\u000b\\8u\u0007>tG/\u001a8ugR\u0019\u0001e\u001f?\t\u000bUD\b\u0019\u0001\u001f\t\u000b]D\b\u0019\u0001\u0017\t\u000by\u0004A\u0011I@\u0002'I,Wn\u001c<f'R\f7m\u001b$s_6\u001cFn\u001c;\u0015\u00071\n\t\u0001C\u0003v{\u0002\u0007A\bC\u0004\u0002\u0006\u0001!\t%a\u0002\u0002\u001b\u0011,7M]*uC\u000e\\7+\u001b>f)\u0015a\u0013\u0011BA\u0006\u0011\u0019)\u00181\u0001a\u0001y!9\u0011QBA\u0002\u0001\u0004a\u0014!\u00018\t\r\u0005E\u0001\u0001\"\u0011 \u0003\u0015\u0019G.Z1s\u0011\u0019\t)\u0002\u0001C!w\u0005iq-\u001a;GS\u0016dGmQ8v]RDq!!\u0007\u0001\t\u0003\nY\"\u0001\u0005hKR4\u0015.\u001a7e)\ra\u0014Q\u0004\u0005\b\u0003?\t9\u00021\u0001=\u0003\tIG\rC\u0004\u0002$\u0001!\t%!\n\u0002\u0011M,GOR5fY\u0012$R\u0001IA\u0014\u0003SAq!a\b\u0002\"\u0001\u0007A\bC\u0004\u0002,\u0005\u0005\u0002\u0019\u0001\u001f\u0002\u000bY\fG.^3")
public interface BaseInventory extends IInventory
{
    ItemStack[] inv();
    
    @TraitSetter
    void inv_$eq(final ItemStack[] p0);
    
    int func_70297_j_();
    
    boolean func_145818_k_();
    
    ITextComponent func_145748_c_();
    
    String func_70005_c_();
    
    boolean func_70300_a(final EntityPlayer p0);
    
    void func_174886_c(final EntityPlayer p0);
    
    void func_174889_b(final EntityPlayer p0);
    
    boolean func_191420_l();
    
    ItemStack func_70301_a(final int p0);
    
    boolean func_94041_b(final int p0, final ItemStack p1);
    
    void func_70299_a(final int p0, final ItemStack p1);
    
    ItemStack func_70304_b(final int p0);
    
    ItemStack func_70298_a(final int p0, final int p1);
    
    void func_174888_l();
    
    int func_174890_g();
    
    int func_174887_a_(final int p0);
    
    void func_174885_b(final int p0, final int p1);
}
