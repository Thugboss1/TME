// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import scala.runtime.BoxesRunTime;
import scala.collection.mutable.StringBuilder;
import net.bdew.lib.Misc$;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.DrawTarget;
import net.bdew.lib.gui.BaseRect;
import scala.runtime.BoxedUnit;
import net.bdew.lib.Client$;
import net.bdew.lib.gui.Texture$;
import net.bdew.lib.gui.IconWrapper;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001M4Q!\u0001\u0002\u0002\u0002-\u0011qBU3egR|g.Z*f]N|'o\u001d\u0006\u0003\u0007\u0011\tqa]3og>\u00148O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u0019M\u0019\"\u0001A\u0007\u0011\t9y\u0011cH\u0007\u0002\u0005%\u0011\u0001C\u0001\u0002\r'\u0016t7o\u001c:TsN$X-\u001c\t\u0003%Ma\u0001\u0001B\u0003\u0015\u0001\t\u0007QCA\u0001U#\t1B\u0004\u0005\u0002\u001855\t\u0001DC\u0001\u001a\u0003\u0015\u00198-\u00197b\u0013\tY\u0002DA\u0004O_RD\u0017N\\4\u0011\u0005]i\u0012B\u0001\u0010\u0019\u0005\r\te.\u001f\t\u0003/\u0001J!!\t\r\u0003\u000f\t{w\u000e\\3b]\")1\u0005\u0001C\u0001I\u00051A(\u001b8jiz\"\u0012!\n\t\u0004\u001d\u0001\t\u0002\u0002C\u0014\u0001\u0011\u000b\u0007I\u0011\u0001\u0015\u0002\tI\u001cxJ\\\u000b\u0002SA\u0011!&L\u0007\u0002W)\u0011A\u0006B\u0001\u0004OVL\u0017B\u0001\u0018,\u0005-I5m\u001c8Xe\u0006\u0004\b/\u001a:\t\u0011A\u0002\u0001\u0012!Q!\n%\nQA]:P]\u0002B\u0001B\r\u0001\t\u0006\u0004%\t\u0001K\u0001\u0006eN|eM\u001a\u0005\ti\u0001A\t\u0011)Q\u0005S\u00051!o](gM\u0002BQA\u000e\u0001\u0005B]\n!\u0002\u001a:boJ+7/\u001e7u)\u0011A4(P)\u0011\u0005]I\u0014B\u0001\u001e\u0019\u0005\u0011)f.\u001b;\t\u000bq*\u0004\u0019A\u0010\u0002\rI,7/\u001e7u\u0011\u0015qT\u00071\u0001@\u0003\u0011\u0011Xm\u0019;\u0011\u0005\u0001seBA!M\u001d\t\u00115J\u0004\u0002D\u0015:\u0011A)\u0013\b\u0003\u000b\"k\u0011A\u0012\u0006\u0003\u000f*\ta\u0001\u0010:p_Rt\u0014\"A\u0005\n\u0005\u001dA\u0011BA\u0003\u0007\u0013\taC!\u0003\u0002NW\u00059\u0001/Y2lC\u001e,\u0017BA(Q\u0005\u0011\u0011Vm\u0019;\u000b\u00055[\u0003\"\u0002*6\u0001\u0004\u0019\u0016A\u0002;be\u001e,G\u000f\u0005\u0002+)&\u0011Qk\u000b\u0002\u000b\tJ\fw\u000fV1sO\u0016$\b\u0006B\u001bXC\n\u0004\"\u0001W0\u000e\u0003eS!AW.\u0002\u0015I,G.Y;oG\",'O\u0003\u0002];\u0006\u0019a-\u001c7\u000b\u0005yC\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003Af\u0013\u0001bU5eK>sG._\u0001\u0006m\u0006dW/\u001a\u0013\u0002G&\u0011A-Z\u0001\u0007\u00072KUI\u0014+\u000b\u0005\u0019L\u0016\u0001B*jI\u0016DQ\u0001\u001b\u0001\u0005B%\facZ3u\u0019>\u001c\u0017\r\\5{K\u0012\u0014Vm];miR+\u0007\u0010\u001e\u000b\u0003UF\u0004\"a\u001b8\u000f\u0005]a\u0017BA7\u0019\u0003\u0019\u0001&/\u001a3fM&\u0011q\u000e\u001d\u0002\u0007'R\u0014\u0018N\\4\u000b\u00055D\u0002\"\u0002\u001fh\u0001\u0004y\u0002\u0006B4XC\n\u0004")
public abstract class RedstoneSensors<T> extends SensorSystem<T, Object>
{
    private IconWrapper rsOn;
    private IconWrapper rsOff;
    private volatile byte bitmap$0;
    
    private IconWrapper rsOn$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.rsOn = Texture$.MODULE$.apply(Texture$.MODULE$.BLOCKS(), Client$.MODULE$.textureMapBlocks().func_110572_b("minecraft:blocks/redstone_torch_on"));
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.rsOn;
        }
    }
    
    private IconWrapper rsOff$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.rsOff = Texture$.MODULE$.apply(Texture$.MODULE$.BLOCKS(), Client$.MODULE$.textureMapBlocks().func_110572_b("minecraft:blocks/redstone_torch_off"));
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.rsOff;
        }
    }
    
    public IconWrapper rsOn() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.rsOn$lzycompute() : this.rsOn;
    }
    
    public IconWrapper rsOff() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.rsOff$lzycompute() : this.rsOff;
    }
    
    @SideOnly(Side.CLIENT)
    public void drawResult(final boolean result, final BaseRect<Object> rect, final DrawTarget target) {
        if (result) {
            target.drawTexture(rect, this.rsOn(), target.drawTexture$default$3());
        }
        else {
            target.drawTexture(rect, this.rsOff(), target.drawTexture$default$3());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public String getLocalizedResultText(final boolean result) {
        return result ? Misc$.MODULE$.toLocal(new StringBuilder().append((Object)this.localizationPrefix()).append((Object)".on").toString()) : Misc$.MODULE$.toLocal(new StringBuilder().append((Object)this.localizationPrefix()).append((Object)".off").toString());
    }
    
    public RedstoneSensors() {
        super(BoxesRunTime.boxToBoolean(false));
    }
}
