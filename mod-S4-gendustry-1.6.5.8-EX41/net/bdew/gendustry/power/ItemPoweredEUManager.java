// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.bdew.lib.DecFormat$;
import scala.collection.mutable.StringBuilder;
import scala.Function1;
import scala.collection.JavaConversions$;
import scala.runtime.BooleanRef;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import scala.runtime.RichFloat$;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.Misc$;
import scala.Predef$;
import scala.runtime.RichDouble$;
import net.minecraft.item.ItemStack;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.config.Tuning$;
import scala.reflect.ScalaSignature;
import ic2.api.item.IElectricItemManager;

@ScalaSignature(bytes = "\u0006\u0001\u00055a\u0001B\u0001\u0003\u0001-\u0011A#\u0013;f[B{w/\u001a:fI\u0016+V*\u00198bO\u0016\u0014(BA\u0002\u0005\u0003\u0015\u0001xn^3s\u0015\t)a!A\u0005hK:$Wo\u001d;ss*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001A\u0002\u0006\t\u0003\u001bIi\u0011A\u0004\u0006\u0003\u001fA\tA\u0001\\1oO*\t\u0011#\u0001\u0003kCZ\f\u0017BA\n\u000f\u0005\u0019y%M[3diB\u0011Q\u0003H\u0007\u0002-)\u0011q\u0003G\u0001\u0005SR,WN\u0003\u0002\u001a5\u0005\u0019\u0011\r]5\u000b\u0003m\t1![23\u0013\tibC\u0001\u000bJ\u000b2,7\r\u001e:jG&#X-\\'b]\u0006<WM\u001d\u0005\t/\u0001\u0011\t\u0011)A\u0005?A\u0011\u0001%I\u0007\u0002\u0005%\u0011!E\u0001\u0002\u000e\u0013R,W\u000eU8xKJ,G-R+\t\u000b\u0011\u0002A\u0011A\u0013\u0002\rqJg.\u001b;?)\t1s\u0005\u0005\u0002!\u0001!)qc\ta\u0001?!A\u0011\u0006\u0001EC\u0002\u0013%!&A\u0003sCRLw.F\u0001,!\tas&D\u0001.\u0015\u0005q\u0013!B:dC2\f\u0017B\u0001\u0019.\u0005\u00151En\\1u\u0011!\u0011\u0004\u0001#A!B\u0013Y\u0013A\u0002:bi&|\u0007\u0005C\u00035\u0001\u0011\u0005S'\u0001\u0004dQ\u0006\u0014x-\u001a\u000b\u0007me\u0012E)\u0013(\u0011\u00051:\u0014B\u0001\u001d.\u0005\u0019!u.\u001e2mK\")!h\ra\u0001w\u0005I\u0011\u000e^3n'R\f7m\u001b\t\u0003y\u0001k\u0011!\u0010\u0006\u0003/yR!a\u0010\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA!>\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0003Dg\u0001\u0007a'\u0001\u0004b[>,h\u000e\u001e\u0005\u0006\u000bN\u0002\rAR\u0001\u0005i&,'\u000f\u0005\u0002-\u000f&\u0011\u0001*\f\u0002\u0004\u0013:$\b\"\u0002&4\u0001\u0004Y\u0015aE5h]>\u0014X\r\u0016:b]N4WM\u001d'j[&$\bC\u0001\u0017M\u0013\tiUFA\u0004C_>dW-\u00198\t\u000b=\u001b\u0004\u0019A&\u0002\u0011MLW.\u001e7bi\u0016DQ!\u0015\u0001\u0005BI\u000b\u0011\u0002Z5tG\"\f'oZ3\u0015\u000fY\u001aF+\u0016,X3\")!\b\u0015a\u0001w!)1\t\u0015a\u0001m!)Q\t\u0015a\u0001\r\")!\n\u0015a\u0001\u0017\")\u0001\f\u0015a\u0001\u0017\u0006QQ\r\u001f;fe:\fG\u000e\\=\t\u000b=\u0003\u0006\u0019A&\t\u000bm\u0003A\u0011\t/\u0002\u0013\u001d,Go\u00115be\u001e,GC\u0001\u001c^\u0011\u0015Q$\f1\u0001<\u0011\u0015y\u0006\u0001\"\u0011a\u0003\u001d9W\r\u001e+jKJ$\"AR1\t\u000bir\u0006\u0019A\u001e\t\u000b\r\u0004A\u0011\t3\u0002\u0019\u001d,G/T1y\u0007\"\f'oZ3\u0015\u0005Y*\u0007\"\u0002\u001ec\u0001\u0004Y\u0004\"B4\u0001\t\u0003B\u0017aA;tKR!1*\u001b6l\u0011\u0015Qd\r1\u0001<\u0011\u0015\u0019e\r1\u00017\u0011\u0015ag\r1\u0001n\u0003\u0019)g\u000e^5usB\u0011a\u000e]\u0007\u0002_*\u0011ANP\u0005\u0003c>\u0014\u0001#\u00128uSRLH*\u001b<j]\u001e\u0014\u0015m]3\t\u000bM\u0004A\u0011\t;\u0002\r\r\fg.V:f)\rYUO\u001e\u0005\u0006uI\u0004\ra\u000f\u0005\u0006\u0007J\u0004\rA\u000e\u0005\u0006q\u0002!\t%_\u0001\u0010G\"\f'oZ3Ge>l\u0017I]7peR\u0019!0 @\u0011\u00051Z\u0018B\u0001?.\u0005\u0011)f.\u001b;\t\u000bi:\b\u0019A\u001e\t\u000b1<\b\u0019A7\t\u000f\u0005\u0005\u0001\u0001\"\u0011\u0002\u0004\u0005Qq-\u001a;U_>dG+\u001b9\u0015\t\u0005\u0015\u00111\u0002\t\u0004\u001b\u0005\u001d\u0011bAA\u0005\u001d\t11\u000b\u001e:j]\u001eDQAO@A\u0002m\u0002")
public class ItemPoweredEUManager implements IElectricItemManager
{
    public final ItemPoweredEU net$bdew$gendustry$power$ItemPoweredEUManager$$item;
    private float net$bdew$gendustry$power$ItemPoweredEUManager$$ratio;
    private volatile boolean bitmap$0;
    
    private float net$bdew$gendustry$power$ItemPoweredEUManager$$ratio$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio = Tuning$.MODULE$.getSection("Power").getFloat("EU_MJ_Ratio");
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$ItemPoweredEUManager$$ratio() {
        return this.bitmap$0 ? this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio : this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio$lzycompute();
    }
    
    public double charge(final ItemStack itemStack, final double amount, final int tier, final boolean ignoreTransferLimit, final boolean simulate) {
        if (amount == 1.0 && simulate && this.net$bdew$gendustry$power$ItemPoweredEUManager$$item.getCharge(itemStack) < this.net$bdew$gendustry$power$ItemPoweredEUManager$$item.maxCharge()) {
            return 1.0;
        }
        final int charge = this.net$bdew$gendustry$power$ItemPoweredEUManager$$item.getCharge(itemStack);
        final int canCharge = (int)RichDouble$.MODULE$.floor$extension(Predef$.MODULE$.doubleWrapper(BoxesRunTime.unboxToDouble(Misc$.MODULE$.clamp((Object)BoxesRunTime.boxToDouble(this.net$bdew$gendustry$power$ItemPoweredEUManager$$item.maxCharge() - (double)charge), (Object)BoxesRunTime.boxToDouble(0.0), (Object)BoxesRunTime.boxToDouble(amount / this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio()), (Ordering)Ordering.Ordering$Double$.MODULE$))));
        if (!simulate) {
            this.net$bdew$gendustry$power$ItemPoweredEUManager$$item.setCharge(itemStack, charge + canCharge);
        }
        return RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(canCharge * this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio()));
    }
    
    public double discharge(final ItemStack itemStack, final double amount, final int tier, final boolean ignoreTransferLimit, final boolean externally, final boolean simulate) {
        return 0.0;
    }
    
    public double getCharge(final ItemStack itemStack) {
        return RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.net$bdew$gendustry$power$ItemPoweredEUManager$$item.getCharge(itemStack) * this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio()));
    }
    
    public int getTier(final ItemStack itemStack) {
        return 2;
    }
    
    public double getMaxCharge(final ItemStack itemStack) {
        return this.net$bdew$gendustry$power$ItemPoweredEUManager$$item.maxCharge() * (double)this.net$bdew$gendustry$power$ItemPoweredEUManager$$ratio();
    }
    
    public boolean use(final ItemStack itemStack, final double amount, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canUse(final ItemStack itemStack, final double amount) {
        return false;
    }
    
    public void chargeFromArmor(final ItemStack itemStack, final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final BooleanRef charged = BooleanRef.create(false);
            JavaConversions$.MODULE$.iterableAsScalaIterable(player.func_184193_aE()).withFilter((Function1)new ItemPoweredEUManager$$anonfun$chargeFromArmor.ItemPoweredEUManager$$anonfun$chargeFromArmor$1(this)).foreach((Function1)new ItemPoweredEUManager$$anonfun$chargeFromArmor.ItemPoweredEUManager$$anonfun$chargeFromArmor$2(this, itemStack, charged));
            if (charged.elem) {
                ((EntityPlayer)entity).field_71069_bz.func_75142_b();
            }
        }
    }
    
    public String getToolTip(final ItemStack itemStack) {
        return new StringBuilder().append((Object)DecFormat$.MODULE$.round(this.getCharge(itemStack))).append((Object)" / ").append((Object)DecFormat$.MODULE$.round(this.getMaxCharge(itemStack))).append((Object)" EU").toString();
    }
    
    public ItemPoweredEUManager(final ItemPoweredEU item) {
        this.net$bdew$gendustry$power$ItemPoweredEUManager$$item = item;
    }
}
