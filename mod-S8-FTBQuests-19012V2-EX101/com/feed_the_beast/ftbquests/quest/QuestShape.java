// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import java.util.LinkedHashMap;
import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import java.util.List;
import com.feed_the_beast.ftblib.lib.client.PixelBuffer;
import com.feed_the_beast.ftblib.lib.icon.ImageIcon;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import java.util.Map;
import com.feed_the_beast.ftblib.lib.util.IWithID;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public final class QuestShape extends Icon implements IWithID
{
    public static final Map<String, QuestShape> MAP;
    private static QuestShape defaultShape;
    public static NameMap<String> idMap;
    public static NameMap<String> idMapWithDefault;
    public final String id;
    public final ImageIcon background;
    public final ImageIcon outline;
    public final ImageIcon shape;
    private PixelBuffer shapePixels;
    
    public static void reload(final List<String> list) {
        QuestShape.MAP.clear();
        for (final String s : list) {
            QuestShape.MAP.put(s, new QuestShape(s));
        }
        QuestShape.defaultShape = QuestShape.MAP.values().iterator().next();
        QuestShape.idMap = (NameMap<String>)NameMap.createWithBaseTranslationKey((Object)list.get(0), "ftbquests.quest.shape", (Object[])list.toArray(new String[0]));
        list.add(0, "default");
        QuestShape.idMapWithDefault = (NameMap<String>)NameMap.createWithBaseTranslationKey((Object)list.get(0), "ftbquests.quest.shape", (Object[])list.toArray(new String[0]));
    }
    
    public static QuestShape get(final String id) {
        return QuestShape.MAP.getOrDefault(id, QuestShape.defaultShape);
    }
    
    public QuestShape(final String i) {
        this.id = i;
        this.background = new ImageIcon(new ResourceLocation("ftbquests", "textures/shapes/" + this.id + "/background.png"));
        this.outline = new ImageIcon(new ResourceLocation("ftbquests", "textures/shapes/" + this.id + "/outline.png"));
        this.shape = new ImageIcon(new ResourceLocation("ftbquests", "textures/shapes/" + this.id + "/shape.png"));
    }
    
    public String getId() {
        return this.id;
    }
    
    public String toString() {
        return "quest_shape:" + this.id;
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int x, final int y, final int w, final int h) {
        this.background.draw(x, y, w, h);
        this.outline.draw(x, y, w, h);
    }
    
    public int hashCode() {
        return this.id.hashCode();
    }
    
    public boolean equals(final Object o) {
        return o == this;
    }
    
    public PixelBuffer getShapePixels() {
        if (this.shapePixels == null) {
            try {
                final IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("ftbquests", "textures/shapes/" + this.id + "/shape.png"));
                try (final InputStream stream = resource.func_110527_b()) {
                    this.shapePixels = PixelBuffer.from(stream);
                }
            }
            catch (final Exception ex) {
                (this.shapePixels = new PixelBuffer(1, 1)).setRGB(0, 0, -1);
            }
        }
        return this.shapePixels;
    }
    
    static {
        MAP = new LinkedHashMap<String, QuestShape>();
    }
}
