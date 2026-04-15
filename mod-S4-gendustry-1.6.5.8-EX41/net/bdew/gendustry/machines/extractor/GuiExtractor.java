// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.extractor;

import net.bdew.lib.gui.Texture$;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.gendustry.gui.HintIcons$;
import net.minecraft.inventory.IInventory;
import net.bdew.lib.gui.widgets.WidgetLabel;
import net.bdew.lib.gui.Color$;
import net.bdew.lib.Misc$;
import net.bdew.lib.data.DataSlotTankBase;
import net.bdew.lib.gui.widgets.WidgetFluidGauge;
import net.bdew.gendustry.gui.WidgetPowerCustom;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.Texture;
import net.bdew.gendustry.gui.WidgetProgressBarNEI;
import net.bdew.gendustry.gui.Textures$;
import net.bdew.lib.gui.BaseRect;
import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.gui.Sprite;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.BaseScreen;

@ScalaSignature(bytes = "\u0006\u0001\u00053A!\u0001\u0002\u0001\u001b\taq)^5FqR\u0014\u0018m\u0019;pe*\u00111\u0001B\u0001\nKb$(/Y2u_JT!!\u0002\u0004\u0002\u00115\f7\r[5oKNT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\b\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012aA4vS*\u00111\u0003C\u0001\u0004Y&\u0014\u0017BA\u000b\u0011\u0005)\u0011\u0015m]3TGJ,WM\u001c\u0005\t/\u0001\u0011)\u0019!C\u00011\u0005\u0011A/Z\u000b\u00023A\u0011!dG\u0007\u0002\u0005%\u0011AD\u0001\u0002\u000e)&dW-\u0012=ue\u0006\u001cGo\u001c:\t\u0011y\u0001!\u0011!Q\u0001\ne\t1\u0001^3!\u0011!\u0001\u0003A!A!\u0002\u0013\t\u0013A\u00029mCf,'\u000f\u0005\u0002#Q5\t1E\u0003\u0002!I)\u0011QEJ\u0001\u0007K:$\u0018\u000e^=\u000b\u0005\u001dR\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tI3E\u0001\u0007F]RLG/\u001f)mCf,'\u000fC\u0003,\u0001\u0011\u0005A&\u0001\u0004=S:LGO\u0010\u000b\u0004[9z\u0003C\u0001\u000e\u0001\u0011\u00159\"\u00061\u0001\u001a\u0011\u0015\u0001#\u00061\u0001\"\u0011\u001d\t\u0004A1A\u0005\u0002I\n!BY1dW\u001e\u0014x.\u001e8e+\u0005\u0019\u0004CA\b5\u0013\t)\u0004C\u0001\u0004TaJLG/\u001a\u0005\u0007o\u0001\u0001\u000b\u0011B\u001a\u0002\u0017\t\f7m[4s_VtG\r\t\u0005\u0006s\u0001!\tEO\u0001\bS:LGoR;j)\u0005Y\u0004C\u0001\u001f@\u001b\u0005i$\"\u0001 \u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0001k$\u0001B+oSR\u0004")
public class GuiExtractor extends BaseScreen
{
    private final TileExtractor te;
    private final Sprite background;
    
    public TileExtractor te() {
        return this.te;
    }
    
    public Sprite background() {
        return this.background;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.widgets().add((BaseWidget)new WidgetProgressBarNEI((BaseRect<Object>)new BaseRect((Object)BoxesRunTime.boxToFloat(79.0f), (Object)BoxesRunTime.boxToFloat(41.0f), (Object)BoxesRunTime.boxToFloat(53.0f), (Object)BoxesRunTime.boxToFloat(15.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$), (Texture)Textures$.MODULE$.greenProgress(53.0f), this.te().progress(), "extractor"));
        this.widgets().add((BaseWidget)new WidgetPowerCustom((BaseRect<Object>)new BaseRect((Object)BoxesRunTime.boxToFloat(8.0f), (Object)BoxesRunTime.boxToFloat(19.0f), (Object)BoxesRunTime.boxToFloat(16.0f), (Object)BoxesRunTime.boxToFloat(58.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$), (Texture)Textures$.MODULE$.powerFill(), this.te().power()));
        this.widgets().add((BaseWidget)new WidgetFluidGauge(new BaseRect((Object)BoxesRunTime.boxToFloat(152.0f), (Object)BoxesRunTime.boxToFloat(19.0f), (Object)BoxesRunTime.boxToFloat(16.0f), (Object)BoxesRunTime.boxToFloat(58.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$), (Texture)Textures$.MODULE$.tankOverlay(), (DataSlotTankBase)this.te().tank()));
        this.widgets().add((BaseWidget)new WidgetLabel(Misc$.MODULE$.toLocal("tile.gendustry.extractor.name"), 8, 6, Color$.MODULE$.darkGray()));
        this.field_147002_h.func_75147_a((IInventory)this.te(), this.te().slots().inIndividual()).setBackgroundLocation(HintIcons$.MODULE$.droneOrSapling());
        this.field_147002_h.func_75147_a((IInventory)this.te(), this.te().slots().inLabware()).setBackgroundLocation(HintIcons$.MODULE$.labware());
    }
    
    public GuiExtractor(final TileExtractor te, final EntityPlayer player) {
        this.te = te;
        super((Container)new ContainerExtractor(te, player), 176, 166);
        this.background = Texture$.MODULE$.apply("gendustry", "textures/gui/extractor.png", this.rect());
    }
}
