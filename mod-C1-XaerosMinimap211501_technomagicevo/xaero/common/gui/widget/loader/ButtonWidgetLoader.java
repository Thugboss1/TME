// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.loader;

import xaero.common.gui.widget.WidgetBuilder;
import xaero.common.gui.widget.ButtonWidgetBuilder;
import xaero.common.gui.widget.Widget;
import java.util.Map;

public class ButtonWidgetLoader extends WidgetLoader
{
    @Override
    public Widget load(final Map<String, String> parsedArgs) {
        final ButtonWidgetBuilder builder = new ButtonWidgetBuilder();
        this.commonLoad(builder, parsedArgs);
        final String button_text = parsedArgs.get("button_text");
        final String button_w = parsedArgs.get("button_w");
        final String button_h = parsedArgs.get("button_h");
        if (button_text != null) {
            builder.setButtonText(button_text.replace("%semi%", ";"));
        }
        if (button_w != null) {
            builder.setButtonW(Integer.parseInt(button_w));
        }
        if (button_h != null) {
            builder.setButtonH(Integer.parseInt(button_h));
        }
        if (builder.validate()) {
            return builder.build();
        }
        return null;
    }
}
