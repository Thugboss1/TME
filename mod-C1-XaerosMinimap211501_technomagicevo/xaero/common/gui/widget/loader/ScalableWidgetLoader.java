// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.loader;

import xaero.common.gui.widget.ScalableWidgetBuilder;
import java.util.Map;
import xaero.common.gui.widget.WidgetBuilder;

public abstract class ScalableWidgetLoader extends WidgetLoader
{
    @Override
    protected void commonLoad(final WidgetBuilder builder, final Map<String, String> parsedArgs) {
        final String scale = parsedArgs.get("scale");
        final String no_gui_scale = parsedArgs.get("no_gui_scale");
        final String scaled_offset_x = parsedArgs.get("scaled_offset_x");
        final String scaled_offset_y = parsedArgs.get("scaled_offset_y");
        if (scale != null) {
            ((ScalableWidgetBuilder)builder).setScale(Double.parseDouble(scale));
        }
        if (no_gui_scale != null) {
            ((ScalableWidgetBuilder)builder).setNoGuiScale(no_gui_scale.equals("true"));
        }
        if (scaled_offset_x != null) {
            ((ScalableWidgetBuilder)builder).setScaledOffsetX(Integer.parseInt(scaled_offset_x));
        }
        if (scaled_offset_y != null) {
            ((ScalableWidgetBuilder)builder).setScaledOffsetY(Integer.parseInt(scaled_offset_y));
        }
        super.commonLoad(builder, parsedArgs);
    }
}
