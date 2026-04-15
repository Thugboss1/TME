// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.feed_the_beast.ftblib.lib.client.IPixelBuffer;
import java.util.Arrays;
import com.google.gson.JsonPrimitive;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import javax.annotation.Nullable;
import com.google.gson.JsonElement;

public abstract class Icon implements Drawable
{
    public static final Color4I EMPTY;
    
    public static Icon getIcon(@Nullable final JsonElement json) {
        if (JsonUtils.isNull(json)) {
            return Icon.EMPTY;
        }
        if (json.isJsonObject()) {
            final JsonObject o = json.getAsJsonObject();
            if (o.has("id")) {
                final String asString = o.get("id").getAsString();
                switch (asString) {
                    case "color": {
                        final Color4I color = Color4I.fromJson(o.get("color"));
                        return (o.has("mutable") && o.get("mutable").getAsBoolean()) ? color.mutable() : color;
                    }
                    case "padding": {
                        return getIcon(o.get("parent")).withPadding(o.has("padding") ? o.get("padding").getAsInt() : 0);
                    }
                    case "tint": {
                        return getIcon(o.get("parent")).withTint(Color4I.fromJson(o.get("color")));
                    }
                    case "animation": {
                        final List<Icon> icons = new ArrayList<Icon>();
                        for (final JsonElement e : o.get("icons").getAsJsonArray()) {
                            icons.add(getIcon(e));
                        }
                        return IconAnimation.fromList(icons, true);
                    }
                    case "border": {
                        Icon icon = Icon.EMPTY;
                        Color4I outline = Icon.EMPTY;
                        boolean roundEdges = false;
                        if (o.has("icon")) {
                            icon = getIcon(o.get("icon"));
                        }
                        if (o.has("color")) {
                            outline = Color4I.fromJson(o.get("color"));
                        }
                        if (o.has("round_edges")) {
                            roundEdges = o.get("round_edges").getAsBoolean();
                        }
                        return icon.withBorder(outline, roundEdges);
                    }
                    case "bullet": {
                        return new BulletIcon().withColor(o.has("color") ? Color4I.fromJson(o.get("color")) : Icon.EMPTY);
                    }
                    case "part": {
                        final PartIcon partIcon = new PartIcon(getIcon(o.get("parent")));
                        partIcon.posX = o.get("x").getAsInt();
                        partIcon.posY = o.get("y").getAsInt();
                        partIcon.width = o.get("width").getAsInt();
                        partIcon.height = o.get("height").getAsInt();
                        partIcon.corner = o.get("corner").getAsInt();
                        partIcon.textureWidth = o.get("texture_width").getAsInt();
                        partIcon.textureHeight = o.get("texture_height").getAsInt();
                        return partIcon;
                    }
                }
            }
        }
        else if (json.isJsonArray()) {
            final List<Icon> list = new ArrayList<Icon>();
            for (final JsonElement e2 : json.getAsJsonArray()) {
                list.add(getIcon(e2));
            }
            return CombinedIcon.getCombined(list);
        }
        final String s = json.getAsString();
        if (s.isEmpty()) {
            return Icon.EMPTY;
        }
        final Icon icon2 = IconPresets.MAP.get(s);
        return (icon2 == null) ? getIcon(s) : icon2;
    }
    
    public static Icon getIcon(final String id) {
        if (id.isEmpty()) {
            return Icon.EMPTY;
        }
        final String[] comb = id.split(" \\+ ");
        if (comb.length > 1) {
            final ArrayList<Icon> list = new ArrayList<Icon>(comb.length);
            for (final String s : comb) {
                list.add(getIcon(s));
            }
            return CombinedIcon.getCombined(list);
        }
        final String[] ids = id.split("; ");
        for (int i = 0; i < ids.length; ++i) {
            ids[i] = ids[i].trim();
        }
        Icon icon = getIcon0(ids[0]);
        if (ids.length > 1 && !icon.isEmpty()) {
            final IconProperties properties = new IconProperties();
            for (int j = 1; j < ids.length; ++j) {
                final String[] p = ids[j].split("=", 2);
                properties.set(p[0], (p.length == 1) ? "1" : p[1]);
            }
            icon.setProperties(properties);
            final int padding = properties.getInt("padding", 0);
            if (padding != 0) {
                icon = icon.withPadding(padding);
            }
            final Color4I border = properties.getColor("border");
            if (border != null) {
                icon = icon.withBorder(border, properties.getBoolean("border_round_edges", false));
            }
            final Color4I color = properties.getColor("color");
            if (color != null) {
                icon = icon.withColor(color);
            }
            final Color4I tint = properties.getColor("tint");
            if (tint != null) {
                icon = icon.withTint(tint);
            }
        }
        return icon;
    }
    
    private static Icon getIcon0(final String id) {
        if (id.isEmpty() || id.equals("none")) {
            return Icon.EMPTY;
        }
        final Color4I col = Color4I.fromString(id);
        if (!col.isEmpty()) {
            return col;
        }
        final String[] ida = id.split(":", 2);
        if (ida.length == 2) {
            final String s = ida[0];
            switch (s) {
                case "color": {
                    return Color4I.fromString(ida[1]);
                }
                case "item": {
                    return ItemIcon.getItemIcon(ida[1]);
                }
                case "bullet": {
                    return new BulletIcon().withColor(Color4I.fromString(ida[1]));
                }
                case "http":
                case "https":
                case "file": {
                    try {
                        return new URLImageIcon(new URI(id));
                    }
                    catch (final Exception ex) {}
                }
                case "player": {
                    return new PlayerHeadIcon(StringUtils.fromString(ida[1]));
                }
                case "hollow_rectangle": {
                    return new HollowRectangleIcon(Color4I.fromString(ida[1]), false);
                }
                case "part": {
                    return new PartIcon(getIcon(ida[1]));
                }
            }
        }
        return (id.endsWith(".png") || id.endsWith(".jpg")) ? new ImageIcon(new ResourceLocation(id)) : new AtlasSpriteIcon(id);
    }
    
    public boolean isEmpty() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void bindTexture() {
    }
    
    public Icon copy() {
        return this;
    }
    
    public JsonElement getJson() {
        return (JsonElement)new JsonPrimitive(this.toString());
    }
    
    public final Icon combineWith(final Icon icon) {
        if (icon.isEmpty()) {
            return this;
        }
        if (this.isEmpty()) {
            return icon;
        }
        return new CombinedIcon(this, icon);
    }
    
    public final Icon combineWith(final Icon... icons) {
        if (icons.length == 0) {
            return this;
        }
        if (icons.length == 1) {
            return this.combineWith(icons[0]);
        }
        final List<Icon> list = new ArrayList<Icon>(icons.length + 1);
        list.add(this);
        list.addAll(Arrays.asList(icons));
        return CombinedIcon.getCombined(list);
    }
    
    public Icon withColor(final Color4I color) {
        return this.copy();
    }
    
    public final Icon withBorder(final Color4I color, final boolean roundEdges) {
        if (color.isEmpty()) {
            return this.withPadding(1);
        }
        return new IconWithBorder(this, color, roundEdges);
    }
    
    public final Icon withPadding(final int padding) {
        return (padding == 0) ? this : new IconWithPadding(this, padding);
    }
    
    public Icon withTint(final Color4I color) {
        return this;
    }
    
    public Icon withUV(final double u0, final double v0, final double u1, final double v1) {
        return this;
    }
    
    public Icon withUV(final double x, final double y, final double w, final double h, final double tw, final double th) {
        return this.withUV(x / tw, y / th, (x + w) / tw, (y + h) / th);
    }
    
    @Override
    public int hashCode() {
        return this.getJson().hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof Icon && this.getJson().equals(((Icon)o).getJson()));
    }
    
    public boolean hasPixelBuffer() {
        return false;
    }
    
    @Nullable
    public IPixelBuffer createPixelBuffer() {
        return null;
    }
    
    @Nullable
    public Object getIngredient() {
        return null;
    }
    
    protected void setProperties(final IconProperties properties) {
    }
    
    static {
        EMPTY = new Color4I(255, 255, 255, 255) {
            @Override
            public boolean isEmpty() {
                return true;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void draw(final int x, final int y, final int w, final int h) {
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void draw3D() {
            }
            
            @Override
            public MutableColor4I mutable() {
                return new MutableColor4I.None();
            }
            
            @Nullable
            @Override
            public IPixelBuffer createPixelBuffer() {
                return null;
            }
            
            @Override
            public int hashCode() {
                return 0;
            }
            
            @Override
            public boolean equals(final Object o) {
                return o == this;
            }
        };
    }
}
