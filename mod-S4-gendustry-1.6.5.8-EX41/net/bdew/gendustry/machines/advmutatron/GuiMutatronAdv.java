// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.advmutatron;

import net.bdew.lib.gui.Texture$;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.gendustry.gui.HintIcons$;
import net.minecraft.inventory.IInventory;
import net.bdew.lib.gui.widgets.WidgetLabel;
import net.bdew.lib.gui.Color$;
import net.bdew.lib.Misc$;
import net.bdew.lib.gui.BasePoint;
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

@ScalaSignature(bytes = "\u0006\u0001\u00053A!\u0001\u0002\u0001\u001b\tqq)^5NkR\fGO]8o\u0003\u00124(BA\u0002\u0005\u0003-\tGM^7vi\u0006$(o\u001c8\u000b\u0005\u00151\u0011\u0001C7bG\"Lg.Z:\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001q\u0001CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\r9W/\u001b\u0006\u0003'!\t1\u0001\\5c\u0013\t)\u0002C\u0001\u0006CCN,7k\u0019:fK:D\u0001b\u0006\u0001\u0003\u0006\u0004%\t\u0001G\u0001\u0003i\u0016,\u0012!\u0007\t\u00035mi\u0011AA\u0005\u00039\t\u0011q\u0002V5mK6+H/\u0019;s_:\fEM\u001e\u0005\t=\u0001\u0011\t\u0011)A\u00053\u0005\u0019A/\u001a\u0011\t\u0011\u0001\u0002!\u0011!Q\u0001\n\u0005\na\u0001\u001d7bs\u0016\u0014\bC\u0001\u0012)\u001b\u0005\u0019#B\u0001\u0011%\u0015\t)c%\u0001\u0004f]RLG/\u001f\u0006\u0003O)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005%\u001a#\u0001D#oi&$\u0018\u0010\u00157bs\u0016\u0014\b\"B\u0016\u0001\t\u0003a\u0013A\u0002\u001fj]&$h\bF\u0002.]=\u0002\"A\u0007\u0001\t\u000b]Q\u0003\u0019A\r\t\u000b\u0001R\u0003\u0019A\u0011\t\u000fE\u0002!\u0019!C\u0001e\u0005Q!-Y2lOJ|WO\u001c3\u0016\u0003M\u0002\"a\u0004\u001b\n\u0005U\u0002\"AB*qe&$X\r\u0003\u00048\u0001\u0001\u0006IaM\u0001\fE\u0006\u001c7n\u001a:pk:$\u0007\u0005C\u0003:\u0001\u0011\u0005#(A\u0004j]&$x)^5\u0015\u0003m\u0002\"\u0001P \u000e\u0003uR\u0011AP\u0001\u0006g\u000e\fG.Y\u0005\u0003\u0001v\u0012A!\u00168ji\u0002")
public class GuiMutatronAdv extends BaseScreen
{
    private final TileMutatronAdv te;
    private final Sprite background;
    
    public TileMutatronAdv te() {
        return this.te;
    }
    
    public Sprite background() {
        return this.background;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.widgets().add((BaseWidget)new WidgetProgressBarNEI((BaseRect<Object>)new BaseRect((Object)BoxesRunTime.boxToFloat(89.0f), (Object)BoxesRunTime.boxToFloat(41.0f), (Object)BoxesRunTime.boxToFloat(40.0f), (Object)BoxesRunTime.boxToFloat(15.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$), (Texture)Textures$.MODULE$.greenProgress(40.0f), this.te().progress(), "mutatron"));
        this.widgets().add((BaseWidget)new WidgetPowerCustom((BaseRect<Object>)new BaseRect((Object)BoxesRunTime.boxToFloat(8.0f), (Object)BoxesRunTime.boxToFloat(19.0f), (Object)BoxesRunTime.boxToFloat(16.0f), (Object)BoxesRunTime.boxToFloat(58.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$), (Texture)Textures$.MODULE$.powerFill(), this.te().power()));
        this.widgets().add((BaseWidget)new WidgetFluidGauge(new BaseRect((Object)BoxesRunTime.boxToFloat(32.0f), (Object)BoxesRunTime.boxToFloat(19.0f), (Object)BoxesRunTime.boxToFloat(16.0f), (Object)BoxesRunTime.boxToFloat(58.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$), (Texture)Textures$.MODULE$.tankOverlay(), (DataSlotTankBase)this.te().tank()));
        this.widgets().add((BaseWidget)new WidgetSelector((BasePoint<Object>)new BasePoint((Object)BoxesRunTime.boxToFloat(7.0f), (Object)BoxesRunTime.boxToFloat(84.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$), this.te().selectedMutation(), -1));
        this.widgets().add((BaseWidget)new WidgetLabel(Misc$.MODULE$.toLocal("tile.gendustry.mutatron_advanced.name"), 8, 6, Color$.MODULE$.darkGray()));
        this.widgets().add((BaseWidget)new WidgetLabel(Misc$.MODULE$.toLocal("gendustry.label.select"), 8, 89, Color$.MODULE$.darkGray()));
        this.field_147002_h.func_75147_a((IInventory)this.te(), this.te().slots().inIndividual1()).setBackgroundLocation(HintIcons$.MODULE$.queenOrSapling());
        this.field_147002_h.func_75147_a((IInventory)this.te(), this.te().slots().inIndividual2()).setBackgroundLocation(HintIcons$.MODULE$.droneOrPollen());
        this.field_147002_h.func_75147_a((IInventory)this.te(), this.te().slots().inLabware()).setBackgroundLocation(HintIcons$.MODULE$.labware());
    }
    
    public GuiMutatronAdv(final TileMutatronAdv te, final EntityPlayer player) {
        this.te = te;
        super((Container)new ContainerMutatronAdv(te, player), 176, 188);
        this.background = Texture$.MODULE$.apply("gendustry", "textures/gui/mutatron_advanced.png", this.rect());
    }
}
