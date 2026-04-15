// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import scala.Option;
import scala.reflect.ScalaSignature;
import net.minecraft.inventory.ISidedInventory;
import net.bdew.lib.capabilities.CapabilityProvider;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005caB\u0001\u0003!\u0003\r\t!\u0004\u0002\u000f\u0013:4XM\u001c;pef\u0004&o\u001c=z\u0015\t\u0019A!A\u0005j]Z,g\u000e^8ss*\u0011QAB\u0001\u0005i&dWM\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0005\u000191B\u0004\u0005\u0002\u0010)5\t\u0001C\u0003\u0002\u0012%\u0005QA/\u001b7fK:$\u0018\u000e^=\u000b\u0005MQ\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t)\u0002C\u0001\u0006US2,WI\u001c;jif\u0004\"a\u0006\u000e\u000e\u0003aQ!!\u0007\u0004\u0002\u0019\r\f\u0007/\u00192jY&$\u0018.Z:\n\u0005mA\"AE\"ba\u0006\u0014\u0017\u000e\\5usB\u0013xN^5eKJ\u0004\"!H\u0010\u000e\u0003yQ!a\u0001\n\n\u0005\u0001r\"aD%TS\u0012,G-\u00138wK:$xN]=\t\u000b\t\u0002A\u0011A\u0012\u0002\r\u0011Jg.\u001b;%)\u0005!\u0003CA\u0013)\u001b\u00051#\"A\u0014\u0002\u000bM\u001c\u0017\r\\1\n\u0005%2#\u0001B+oSRDQa\u000b\u0001\u0007\u00021\nq\u0002^1sO\u0016$\u0018J\u001c<f]R|'/_\u000b\u0002[A\u0019QE\f\u0019\n\u0005=2#AB(qi&|g\u000e\u0005\u0002\u001ec%\u0011!G\b\u0002\u000b\u0013&sg/\u001a8u_JL\b\"\u0002\u001b\u0001\t\u0003*\u0014!D8qK:LeN^3oi>\u0014\u0018\u0010\u0006\u0002%m!)qg\ra\u0001q\u00051\u0001\u000f\\1zKJ\u0004\"!O\u001f\u000e\u0003iR!aN\u001e\u000b\u0005q\u0012\u0012AB3oi&$\u00180\u0003\u0002?u\taQI\u001c;jif\u0004F.Y=fe\")\u0001\t\u0001C!\u0003\u0006q1\r\\8tK&sg/\u001a8u_JLHC\u0001\u0013C\u0011\u00159t\b1\u00019\u0011\u0015!\u0005\u0001\"\u0011$\u0003%i\u0017M]6ESJ$\u0018\u0010C\u0003G\u0001\u0011\u0005s)\u0001\thKR\u001c\u0016N_3J]Z,g\u000e^8ssR\t\u0001\n\u0005\u0002&\u0013&\u0011!J\n\u0002\u0004\u0013:$\b\"\u0002'\u0001\t\u0003:\u0015AF4fi&sg/\u001a8u_JL8\u000b^1dW2KW.\u001b;\t\u000b9\u0003A\u0011I(\u0002\u001d\u001d,Go\u0015;bG.Len\u00157piR\u0011\u0001K\u0016\t\u0003#Rk\u0011A\u0015\u0006\u0003'J\tA!\u001b;f[&\u0011QK\u0015\u0002\n\u0013R,Wn\u0015;bG.DQaV'A\u0002!\u000bAa\u001d7pi\")\u0011\f\u0001C!5\u0006A2/\u001a;J]Z,g\u000e^8ssNcw\u000e^\"p]R,g\u000e^:\u0015\u0007\u0011ZF\fC\u0003X1\u0002\u0007\u0001\nC\u0003T1\u0002\u0007\u0001\u000bC\u0003_\u0001\u0011\u0005s,A\u0007eK\u000e\u00148\u000b^1dWNK'0\u001a\u000b\u0004!\u0002\f\u0007\"B,^\u0001\u0004A\u0005\"\u00022^\u0001\u0004A\u0015a\u00018v[\")A\r\u0001C!K\u0006\u0019\"/Z7pm\u0016\u001cF/Y2l\rJ|Wn\u00157piR\u0011\u0001K\u001a\u0005\u0006/\u000e\u0004\r\u0001\u0013\u0005\u0006Q\u0002!\t%[\u0001\u0013SNLE/Z7WC2LGMR8s'2|G\u000fF\u0002k[:\u0004\"!J6\n\u000514#a\u0002\"p_2,\u0017M\u001c\u0005\u0006/\u001e\u0004\r\u0001\u0013\u0005\u0006'\u001e\u0004\r\u0001\u0015\u0005\u0006a\u0002!\t%]\u0001\u0011SN,6/\u00192mK\nK\b\u000b\\1zKJ$\"A\u001b:\t\u000b]z\u0007\u0019\u0001\u001d\t\u000bQ\u0004A\u0011I\u0012\u0002\u000b\rdW-\u0019:\t\u000bY\u0004A\u0011I<\u0002\u000f%\u001cX)\u001c9usR\t!\u000eC\u0003z\u0001\u0011\u0005s)A\u0007hKR4\u0015.\u001a7e\u0007>,h\u000e\u001e\u0005\u0006w\u0002!\t\u0005`\u0001\tO\u0016$h)[3mIR\u0011\u0001* \u0005\u0006}j\u0004\r\u0001S\u0001\u0003S\u0012Dq!!\u0001\u0001\t\u0003\n\u0019!\u0001\u0005tKR4\u0015.\u001a7e)\u0015!\u0013QAA\u0004\u0011\u0015qx\u00101\u0001I\u0011\u0019\tIa a\u0001\u0011\u0006)a/\u00197vK\"9\u0011Q\u0002\u0001\u0005B\u0005=\u0011AD4fi\u0012K7\u000f\u001d7bs:\u000bW.\u001a\u000b\u0003\u0003#\u0001B!a\u0005\u0002\u001e5\u0011\u0011Q\u0003\u0006\u0005\u0003/\tI\"\u0001\u0003uKb$(bAA\u000e%\u0005!Q\u000f^5m\u0013\u0011\ty\"!\u0006\u0003\u001d%#V\r\u001f;D_6\u0004xN\\3oi\"9\u00111\u0005\u0001\u0005B\u0005\u0015\u0012aB4fi:\u000bW.\u001a\u000b\u0003\u0003O\u0001B!!\u000b\u000245\u0011\u00111\u0006\u0006\u0005\u0003[\ty#\u0001\u0003mC:<'BAA\u0019\u0003\u0011Q\u0017M^1\n\t\u0005U\u00121\u0006\u0002\u0007'R\u0014\u0018N\\4\t\r\u0005e\u0002\u0001\"\u0011x\u00035A\u0017m]\"vgR|WNT1nK\"i\u0011Q\b\u0001\u0011\u0002\u0007\u0005\t\u0011\"\u0003$\u0003\u007f\tqb];qKJ$S.\u0019:l\t&\u0014H/_\u0005\u0003\tR\u0001")
public interface InventoryProxy extends CapabilityProvider, ISidedInventory
{
    Option<IInventory> targetInventory();
    
    void func_174889_b(final EntityPlayer p0);
    
    void func_174886_c(final EntityPlayer p0);
    
    void func_70296_d();
    
    int func_70302_i_();
    
    int func_70297_j_();
    
    ItemStack func_70301_a(final int p0);
    
    void func_70299_a(final int p0, final ItemStack p1);
    
    ItemStack func_70298_a(final int p0, final int p1);
    
    ItemStack func_70304_b(final int p0);
    
    boolean func_94041_b(final int p0, final ItemStack p1);
    
    boolean func_70300_a(final EntityPlayer p0);
    
    void func_174888_l();
    
    boolean func_191420_l();
    
    int func_174890_g();
    
    int func_174887_a_(final int p0);
    
    void func_174885_b(final int p0, final int p1);
    
    ITextComponent func_145748_c_();
    
    String func_70005_c_();
    
    boolean func_145818_k_();
}
