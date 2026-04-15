// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.collection.mutable.MutableList$;
import scala.collection.mutable.MutableList;
import scala.runtime.BoxesRunTime;
import org.lwjgl.opengl.GL11;
import scala.runtime.NonLocalReturnControl;
import scala.Function1;
import net.bdew.lib.gui.widgets.BaseWidget;
import scala.collection.Iterable;

public abstract class WidgetContainer$class
{
    public static Iterable activeWidgets(final WidgetContainer $this) {
        return (Iterable)$this.widgets();
    }
    
    public static void clear(final WidgetContainer $this) {
        $this.widgets().clear();
    }
    
    public static BaseWidget add(final WidgetContainer $this, final BaseWidget w) {
        $this.widgets().$plus$eq((Object)w);
        w.init($this);
        return w;
    }
    
    public static void mouseClicked(final WidgetContainer $this, final BasePoint p, final int bt) {
        $this.activeWidgets().foreach((Function1)new WidgetContainer$$anonfun$mouseClicked.WidgetContainer$$anonfun$mouseClicked$1($this, p, bt));
    }
    
    public static boolean keyTyped(final WidgetContainer $this, final char c, final int i) {
        final Object o = new Object();
        try {
            $this.activeWidgets().foreach((Function1)new WidgetContainer$$anonfun$keyTyped.WidgetContainer$$anonfun$keyTyped$1($this, o, c, i));
            return false;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() == o) {
                return nonLocalReturnControl.value$mcZ$sp();
            }
            throw nonLocalReturnControl;
        }
    }
    
    public static void drawBackground(final WidgetContainer $this, final BasePoint mouse) {
        final BasePoint p = mouse.$minus($this.rect().origin());
        GL11.glPushMatrix();
        GL11.glTranslatef(BoxesRunTime.unboxToFloat($this.rect().origin().x()), BoxesRunTime.unboxToFloat($this.rect().origin().y()), 0.0f);
        $this.activeWidgets().foreach((Function1)new WidgetContainer$$anonfun$drawBackground.WidgetContainer$$anonfun$drawBackground$1($this, p));
        GL11.glPopMatrix();
    }
    
    public static void draw(final WidgetContainer $this, final BasePoint mouse, final float partial) {
        final BasePoint p = mouse.$minus($this.rect().origin());
        GL11.glPushMatrix();
        GL11.glTranslatef(BoxesRunTime.unboxToFloat($this.rect().origin().x()), BoxesRunTime.unboxToFloat($this.rect().origin().y()), 0.0f);
        $this.activeWidgets().foreach((Function1)new WidgetContainer$$anonfun$draw.WidgetContainer$$anonfun$draw$1($this, p, partial));
        GL11.glPopMatrix();
    }
    
    public static void handleTooltip(final WidgetContainer $this, final BasePoint p, final MutableList tip) {
        $this.activeWidgets().withFilter((Function1)new WidgetContainer$$anonfun$handleTooltip.WidgetContainer$$anonfun$handleTooltip$1($this, p)).foreach((Function1)new WidgetContainer$$anonfun$handleTooltip.WidgetContainer$$anonfun$handleTooltip$2($this, p, tip));
    }
    
    public static void looseFocus(final WidgetContainer $this) {
        $this.activeWidgets().foreach((Function1)new WidgetContainer$$anonfun$looseFocus.WidgetContainer$$anonfun$looseFocus$1($this));
    }
    
    public static void $init$(final WidgetContainer $this) {
        $this.net$bdew$lib$gui$WidgetContainer$_setter_$widgets_$eq((MutableList)MutableList$.MODULE$.empty());
    }
}
