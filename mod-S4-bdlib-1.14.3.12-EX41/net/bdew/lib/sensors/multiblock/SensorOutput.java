// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors.multiblock;

import scala.collection.mutable.StringBuilder;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Serializable;
import scala.Product;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.DrawTarget;
import net.bdew.lib.gui.BaseRect;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.multiblock.interact.CIOutputFaces;
import net.bdew.lib.sensors.SensorSystem;
import scala.collection.immutable.List;
import net.bdew.lib.sensors.GenericSensorParameter;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\tUdaB\u0001\u0003!\u0003\r\t!\u0004\u0002\r'\u0016t7o\u001c:PkR\u0004X\u000f\u001e\u0006\u0003\u0007\u0011\t!\"\\;mi&\u0014Gn\\2l\u0015\t)a!A\u0004tK:\u001cxN]:\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\t\u0001a\u0002\u0005\u0003\u0010!IQR\"\u0001\u0003\n\u0005E!!!E$f]\u0016\u0014\u0018nY*f]N|'\u000fV=qKB\u00111\u0003G\u0007\u0002))\u0011QCF\u0001\u000bi&dW-\u001a8uSRL(BA\f\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002\u001a)\tQA+\u001b7f\u000b:$\u0018\u000e^=\u0011\u0005mqR\"\u0001\u000f\u000b\u0003u\tQa]2bY\u0006L!a\b\u000f\u0003\u000f\t{w\u000e\\3b]\")\u0011\u0005\u0001C\u0001E\u00051A%\u001b8ji\u0012\"\u0012a\t\t\u00037\u0011J!!\n\u000f\u0003\tUs\u0017\u000e\u001e\u0005\u0006O\u00011\t\u0001K\u0001\u0007gf\u001cH/Z7\u0016\u0003%\u0002Ba\u0004\u0016\u00135%\u00111\u0006\u0002\u0002\r'\u0016t7o\u001c:TsN$X-\u001c\u0005\u0006[\u0001!\tEL\u0001\u0011I\u00164\u0017-\u001e7u!\u0006\u0014\u0018-\\3uKJ,\u0012a\f\t\u0003SAR!!\r\u0016\u0002#\u0011K7/\u00192mK\u0012\u0004\u0016M]1nKR,'O\u0002\u00034\u0001\u0001#$!G*f]N|'oT;uaV$h\t\\8x!\u0006\u0014\u0018-\\3uKJ\u001cBAM\u001b9wA\u0011qBN\u0005\u0003o\u0011\u0011acR3oKJL7mU3og>\u0014\b+\u0019:b[\u0016$XM\u001d\t\u00037eJ!A\u000f\u000f\u0003\u000fA\u0013x\u000eZ;diB\u00111\u0004P\u0005\u0003{q\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001b\u0010\u001a\u0003\u0016\u0004%\t\u0001Q\u0001\u0007_V$\b/\u001e;\u0016\u0003\u0005\u0003\"a\u0007\"\n\u0005\rc\"aA%oi\"AQI\rB\tB\u0003%\u0011)A\u0004pkR\u0004X\u000f\u001e\u0011\t\u000b\u001d\u0013D\u0011\u0001%\u0002\rqJg.\u001b;?)\tI5\n\u0005\u0002Ke5\t\u0001\u0001C\u0003@\r\u0002\u0007\u0011\tC\u0004Ne\t\u0007I\u0011\t(\u0002\u0007ULG-F\u0001P!\t\u00016K\u0004\u0002\u001c#&\u0011!\u000bH\u0001\u0007!J,G-\u001a4\n\u0005Q+&AB*ue&twM\u0003\u0002S9!1qK\rQ\u0001\n=\u000bA!^5eA!9\u0011LMA\u0001\n\u0003Q\u0016\u0001B2paf$\"!S.\t\u000f}B\u0006\u0013!a\u0001\u0003\"9QLMI\u0001\n\u0003q\u0016AD2paf$C-\u001a4bk2$H%M\u000b\u0002?*\u0012\u0011\tY\u0016\u0002CB\u0011!mZ\u0007\u0002G*\u0011A-Z\u0001\nk:\u001c\u0007.Z2lK\u0012T!A\u001a\u000f\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002iG\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000f)\u0014\u0014\u0011!C!W\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012\u0001\u001c\t\u0003[Jl\u0011A\u001c\u0006\u0003_B\fA\u0001\\1oO*\t\u0011/\u0001\u0003kCZ\f\u0017B\u0001+o\u0011\u001d!('!A\u0005\u0002\u0001\u000bA\u0002\u001d:pIV\u001cG/\u0011:jifDqA\u001e\u001a\u0002\u0002\u0013\u0005q/\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005a\\\bCA\u000ez\u0013\tQHDA\u0002B]fDq\u0001`;\u0002\u0002\u0003\u0007\u0011)A\u0002yIEBqA \u001a\u0002\u0002\u0013\u0005s0A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\t\t\t\u0001E\u0003\u0002\u0004\u0005%\u00010\u0004\u0002\u0002\u0006)\u0019\u0011q\u0001\u000f\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002\f\u0005\u0015!\u0001C%uKJ\fGo\u001c:\t\u0013\u0005=!'!A\u0005\u0002\u0005E\u0011\u0001C2b]\u0016\u000bX/\u00197\u0015\u0007i\t\u0019\u0002\u0003\u0005}\u0003\u001b\t\t\u00111\u0001y\u0011%\t9BMA\u0001\n\u0003\nI\"\u0001\u0005iCND7i\u001c3f)\u0005\t\u0005\"CA\u000fe\u0005\u0005I\u0011IA\u0010\u0003!!xn\u0015;sS:<G#\u00017\t\u0013\u0005\r\"'!A\u0005B\u0005\u0015\u0012AB3rk\u0006d7\u000fF\u0002\u001b\u0003OA\u0001\u0002`A\u0011\u0003\u0003\u0005\r\u0001_\u0004\n\u0003W\u0001\u0011\u0011!E\u0001\u0003[\t\u0011dU3og>\u0014x*\u001e;qkR4En\\<QCJ\fW.\u001a;feB\u0019!*a\f\u0007\u0011M\u0002\u0011\u0011!E\u0001\u0003c\u0019R!a\f\u00024m\u0002b!!\u000e\u0002<\u0005KUBAA\u001c\u0015\r\tI\u0004H\u0001\beVtG/[7f\u0013\u0011\ti$a\u000e\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007C\u0004H\u0003_!\t!!\u0011\u0015\u0005\u00055\u0002BCA\u000f\u0003_\t\t\u0011\"\u0012\u0002 !Q\u0011qIA\u0018\u0003\u0003%\t)!\u0013\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0007%\u000bY\u0005\u0003\u0004@\u0003\u000b\u0002\r!\u0011\u0005\u000b\u0003\u001f\ny#!A\u0005\u0002\u0006E\u0013aB;oCB\u0004H.\u001f\u000b\u0005\u0003'\nI\u0006\u0005\u0003\u001c\u0003+\n\u0015bAA,9\t1q\n\u001d;j_:D\u0011\"a\u0017\u0002N\u0005\u0005\t\u0019A%\u0002\u0007a$\u0003\u0007\u0003\u0006\u0002`\u0005=\u0012\u0011!C\u0005\u0003C\n1B]3bIJ+7o\u001c7wKR\u0011\u00111\r\t\u0004[\u0006\u0015\u0014bAA4]\n1qJ\u00196fGRDq!a\u001b\u0001\r\u0003\ti'A\nhKR\u0014Vm];mi\u001a\u0013x.\\(viB,H\u000fF\u0003\u001b\u0003_\n\t\t\u0003\u0005\u0002r\u0005%\u0004\u0019AA:\u0003\t!X\r\u0005\u0003\u0002v\u0005uTBAA<\u0015\u0011\tI(a\u001f\u0002\u0011%tG/\u001a:bGRT!a\u0001\u0004\n\t\u0005}\u0014q\u000f\u0002\u000e\u0007&{U\u000f\u001e9vi\u001a\u000b7-Z:\t\r}\nI\u00071\u0001B\u0011\u001d\t)\t\u0001C!\u0003\u000f\u000bQ\u0002\\8bIB\u000b'/Y7fi\u0016\u0014HcA\u001b\u0002\n\"A\u00111RAB\u0001\u0004\ti)A\u0002uC\u001e\u0004B!a$\u0002\u00166\u0011\u0011\u0011\u0013\u0006\u0004\u0003'3\u0012a\u00018ci&!\u0011qSAI\u00059q%\t\u0016+bO\u000e{W\u000e]8v]\u0012Dq!a'\u0001\t\u0003\ni*A\u0007tCZ,\u0007+\u0019:b[\u0016$XM\u001d\u000b\u0006G\u0005}\u00151\u0015\u0005\b\u0003C\u000bI\n1\u00016\u0003\u0005\u0001\b\u0002CAF\u00033\u0003\r!!$\t\u000f\u0005\u001d\u0006\u0001\"\u0011\u0002*\u0006\u0001\u0012n\u001d,bY&$\u0007+\u0019:b[\u0016$XM\u001d\u000b\u00065\u0005-\u0016Q\u0016\u0005\b\u0003C\u000b)\u000b1\u00016\u0011\u001d\ty+!*A\u0002I\t1a\u001c2k\u0011\u001d\t\u0019\f\u0001C!\u0003k\u000b\u0011bZ3u%\u0016\u001cX\u000f\u001c;\u0015\u000bi\t9,a/\t\u000f\u0005e\u0016\u0011\u0017a\u0001k\u0005)\u0001/\u0019:b[\"9\u0011qVAY\u0001\u0004\u0011\u0002bBA`\u0001\u0011\u0005\u0013\u0011Y\u0001\ra\u0006\u0014\u0018-\\\"mS\u000e\\W\r\u001a\u000b\fk\u0005\r\u0017qYAk\u0003K\fI\u000fC\u0004\u0002F\u0006u\u0006\u0019A\u001b\u0002\u000f\r,(O]3oi\"A\u0011\u0011ZA_\u0001\u0004\tY-\u0001\u0003ji\u0016l\u0007\u0003BAg\u0003#l!!a4\u000b\u0007\u0005%g#\u0003\u0003\u0002T\u0006='!C%uK6\u001cF/Y2l\u0011!\t9.!0A\u0002\u0005e\u0017!C2mS\u000e\\G+\u001f9f!\u0011\tY.!9\u000e\u0005\u0005u'bAAp-\u0005I\u0011N\u001c<f]R|'/_\u0005\u0005\u0003G\fiNA\u0005DY&\u001c7\u000eV=qK\"9\u0011q]A_\u0001\u0004\t\u0015A\u00022viR|g\u000eC\u0004\u00020\u0006u\u0006\u0019\u0001\n\t\u000f\u00055\b\u0001\"\u0011\u0002p\u0006iAM]1x!\u0006\u0014\u0018-\\3uKJ$\u0012bIAy\u0005;\u0011ICa\u000b\t\u0011\u0005M\u00181\u001ea\u0001\u0003k\fAA]3diB!\u0011q\u001fB\f\u001d\u0011\tIP!\u0005\u000f\t\u0005m(Q\u0002\b\u0005\u0003{\u0014YA\u0004\u0003\u0002\u0000\n%a\u0002\u0002B\u0001\u0005\u000fi!Aa\u0001\u000b\u0007\t\u0015A\"\u0001\u0004=e>|GOP\u0005\u0002\u0017%\u0011\u0011BC\u0005\u0003\u000f!I1Aa\u0004\u0007\u0003\r9W/[\u0005\u0005\u0005'\u0011)\"A\u0004qC\u000e\\\u0017mZ3\u000b\u0007\t=a!\u0003\u0003\u0003\u001a\tm!\u0001\u0002*fGRTAAa\u0005\u0003\u0016!A!qDAv\u0001\u0004\u0011\t#\u0001\u0004uCJ<W\r\u001e\t\u0005\u0005G\u0011)#\u0004\u0002\u0003\u0016%!!q\u0005B\u000b\u0005)!%/Y<UCJ<W\r\u001e\u0005\b\u0003_\u000bY\u000f1\u0001\u0013\u0011\u001d\tI,a;A\u0002UB\u0003\"a;\u00030\t\r#Q\t\t\u0005\u0005c\u0011y$\u0004\u0002\u00034)!!Q\u0007B\u001c\u0003)\u0011X\r\\1v]\u000eDWM\u001d\u0006\u0005\u0005s\u0011Y$A\u0002g[2T1A!\u0010\u000b\u00039i\u0017N\\3de\u00064GOZ8sO\u0016LAA!\u0011\u00034\tA1+\u001b3f\u001f:d\u00170A\u0003wC2,X\r\n\u0002\u0003H%!!\u0011\nB&\u0003\u0019\u0019E*S#O)*!!Q\nB\u001a\u0003\u0011\u0019\u0016\u000eZ3\t\u000f\tE\u0003\u0001\"\u0011\u0003T\u0005yq-\u001a;QCJ\fW\u000eV8pYRL\u0007\u000f\u0006\u0004\u0003V\t\u0015$q\r\t\u0006\u0005/\u0012yf\u0014\b\u0005\u00053\u0012iF\u0004\u0003\u0003\u0002\tm\u0013\"A\u000f\n\u0007\tMA$\u0003\u0003\u0003b\t\r$\u0001\u0002'jgRT1Aa\u0005\u001d\u0011\u001d\tyKa\u0014A\u0002IAq!!/\u0003P\u0001\u0007Q\u0007\u0003\b\u0003l\u0001\u0001\n1!A\u0001\n\u0013\u0011iGa\u001d\u0002+M,\b/\u001a:%O\u0016$\b+\u0019:b[R{w\u000e\u001c;jaR1!Q\u000bB8\u0005cBq!a,\u0003j\u0001\u0007!\u0003C\u0004\u0002:\n%\u0004\u0019A\u001b\n\u0007\tE\u0003\u0003")
public interface SensorOutput
{
    SensorSystem<TileEntity, Object> system();
    
    SensorSystem.SensorSystem$DisabledParameter$ defaultParameter();
    
    SensorOutput$SensorOutputFlowParameter$ SensorOutputFlowParameter();
    
    boolean getResultFromOutput(final CIOutputFaces p0, final int p1);
    
    GenericSensorParameter loadParameter(final NBTTagCompound p0);
    
    void saveParameter(final GenericSensorParameter p0, final NBTTagCompound p1);
    
    boolean isValidParameter(final GenericSensorParameter p0, final TileEntity p1);
    
    boolean getResult(final GenericSensorParameter p0, final TileEntity p1);
    
    GenericSensorParameter paramClicked(final GenericSensorParameter p0, final ItemStack p1, final ClickType p2, final int p3, final TileEntity p4);
    
    @SideOnly(Side.CLIENT)
    void drawParameter(final BaseRect<Object> p0, final DrawTarget p1, final TileEntity p2, final GenericSensorParameter p3);
    
    List<String> getParamTooltip(final TileEntity p0, final GenericSensorParameter p1);
    
    public class SensorOutputFlowParameter extends GenericSensorParameter implements Product, Serializable
    {
        private final int output;
        private final String uid;
        
        public int output() {
            return this.output;
        }
        
        @Override
        public String uid() {
            return this.uid;
        }
        
        public SensorOutputFlowParameter copy(final int output) {
            return this.net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer().new SensorOutputFlowParameter(output);
        }
        
        public int copy$default$1() {
            return this.output();
        }
        
        public String productPrefix() {
            return "SensorOutputFlowParameter";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return BoxesRunTime.boxToInteger(this.output());
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof SensorOutputFlowParameter;
        }
        
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(-889275714, this.output()), 1);
        }
        
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof SensorOutputFlowParameter && ((SensorOutputFlowParameter)x$1).net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() == this.net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer()) {
                    final SensorOutputFlowParameter sensorOutputFlowParameter = (SensorOutputFlowParameter)x$1;
                    if (this.output() == sensorOutputFlowParameter.output() && sensorOutputFlowParameter.canEqual(this)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public /* synthetic */ SensorOutput net$bdew$lib$sensors$multiblock$SensorOutput$SensorOutputFlowParameter$$$outer() {
            return SensorOutput.this;
        }
        
        public SensorOutputFlowParameter(final int output) {
            this.output = output;
            if (SensorOutput.this == null) {
                throw null;
            }
            super(SensorOutput.this.system());
            Product$class.$init$((Product)this);
            this.uid = new StringBuilder().append((Object)"output.").append((Object)BoxesRunTime.boxToInteger(output)).toString();
        }
    }
}
