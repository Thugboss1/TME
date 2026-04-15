// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.loader;

import java.io.IOException;
import xaero.common.gui.widget.Alignment;
import xaero.common.gui.widget.WidgetBuilder;
import xaero.common.gui.widget.TextWidgetBuilder;
import xaero.common.gui.widget.Widget;
import java.util.Map;

public class TextWidgetLoader extends ScalableWidgetLoader
{
    @Override
    public Widget load(final Map<String, String> parsedArgs) throws IOException {
        final TextWidgetBuilder builder = new TextWidgetBuilder();
        this.commonLoad(builder, parsedArgs);
        final String text = parsedArgs.get("text");
        final String alignment = parsedArgs.get("alignment");
        if (text != null) {
            builder.setText(text.replace("%semi%", ";"));
        }
        if (alignment != null) {
            builder.setAlignment(Alignment.valueOf(alignment));
        }
        if (builder.validate()) {
            return builder.build();
        }
        return null;
    }
}
