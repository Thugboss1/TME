// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.loader;

import xaero.common.gui.widget.HoverAction;
import xaero.common.gui.widget.ClickAction;
import xaero.common.patreon.GuiUpdateAll;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.gui.GuiSettings;
import xaero.common.gui.widget.WidgetBuilder;
import java.io.IOException;
import xaero.common.gui.widget.Widget;
import java.util.Map;

public abstract class WidgetLoader
{
    public abstract Widget load(final Map<String, String> p0) throws IOException;
    
    protected void commonLoad(final WidgetBuilder builder, final Map<String, String> parsedArgs) {
        final String location = parsedArgs.get("location");
        final String anchor_hor = parsedArgs.get("anchor_hor");
        final String anchor_vert = parsedArgs.get("anchor_vert");
        final String on_click = parsedArgs.get("on_click");
        final String on_hover = parsedArgs.get("on_hover");
        final String x = parsedArgs.get("x");
        final String y = parsedArgs.get("y");
        final String url = parsedArgs.get("url");
        final String tooltip = parsedArgs.get("tooltip");
        if (location != null) {
            if (location.equals("SETTINGS")) {
                builder.setLocation(GuiSettings.class);
            }
            else if (location.equals("UPDATE")) {
                builder.setLocation((Class<? extends GuiScreen>)GuiUpdateAll.class);
            }
        }
        if (anchor_hor != null) {
            builder.setHorizontalAnchor(Float.parseFloat(anchor_hor));
        }
        if (anchor_vert != null) {
            builder.setVerticalAnchor(Float.parseFloat(anchor_vert));
        }
        if (on_click != null) {
            builder.setOnClick(ClickAction.valueOf(on_click));
        }
        if (on_hover != null) {
            builder.setOnHover(HoverAction.valueOf(on_hover));
        }
        if (x != null) {
            builder.setX(Integer.parseInt(x));
        }
        if (y != null) {
            builder.setY(Integer.parseInt(y));
        }
        if (url != null) {
            builder.setUrl(url.replace("%semi%", ";"));
        }
        if (tooltip != null) {
            builder.setTooltip(tooltip.replace("%semi%", ";"));
        }
    }
}
