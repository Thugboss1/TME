// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import xaero.common.gui.widget.loader.WidgetLoader;
import java.util.Map;
import xaero.common.patreon.Patreon;
import java.util.HashMap;

public class WidgetLoadingHandler
{
    private static int CURRENT_VERSION;
    private WidgetScreenHandler handler;
    
    public WidgetLoadingHandler(final WidgetScreenHandler destination) {
        this.handler = destination;
    }
    
    public void loadWidget(final String serialized) {
        Widget widget = null;
        final String[] args = serialized.split(";");
        final Map<String, String> parsedArgs = new HashMap<String, String>();
        for (final String arg : args) {
            final int splitIndex = arg.indexOf(58);
            if (splitIndex != -1) {
                final String parameter = arg.substring(0, splitIndex);
                final String value = arg.substring(splitIndex + 1);
                parsedArgs.put(parameter, value);
            }
        }
        try {
            final String min_version = parsedArgs.remove("min_version");
            final String max_version = parsedArgs.remove("max_version");
            if ((min_version != null && WidgetLoadingHandler.CURRENT_VERSION < Integer.parseInt(min_version)) || (max_version != null && WidgetLoadingHandler.CURRENT_VERSION > Integer.parseInt(max_version))) {
                return;
            }
            final String min_patronage = parsedArgs.remove("min_patronage");
            final String max_patronage = parsedArgs.remove("max_patronage");
            if ((min_patronage != null && Patreon.getPatronPledge() < Integer.parseInt(min_patronage)) || (max_patronage != null && Patreon.getPatronPledge() > Integer.parseInt(max_patronage))) {
                return;
            }
            final WidgetType type = WidgetType.valueOf(parsedArgs.remove("type"));
            final WidgetLoader loader = type.widgetLoader;
            widget = loader.load(parsedArgs);
            this.handler.addWidget(widget);
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
    
    static {
        WidgetLoadingHandler.CURRENT_VERSION = 1;
    }
}
