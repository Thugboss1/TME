// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Function;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public final class ChapterImage implements Movable
{
    public Chapter chapter;
    public double x;
    public double y;
    public double width;
    public double height;
    public double rotation;
    public Icon image;
    public List<String> hover;
    public String click;
    public boolean dev;
    
    public ChapterImage(final Chapter c) {
        this.chapter = c;
        final double n = 0.0;
        this.y = n;
        this.x = n;
        this.width = 1.0;
        this.height = 1.0;
        this.rotation = 0.0;
        this.image = Icon.getIcon("minecraft:textures/gui/presets/isles.png");
        this.hover = new ArrayList<String>();
        this.click = "";
        this.dev = false;
    }
    
    public void writeData(final NBTTagCompound nbt) {
        nbt.func_74780_a("x", this.x);
        nbt.func_74780_a("y", this.y);
        nbt.func_74780_a("width", this.width);
        nbt.func_74780_a("height", this.height);
        nbt.func_74780_a("rotation", this.rotation);
        nbt.func_74778_a("image", this.image.toString());
        final NBTTagList hoverTag = new NBTTagList();
        for (final String s : this.hover) {
            hoverTag.func_74742_a((NBTBase)new NBTTagString(s));
        }
        nbt.func_74782_a("hover", (NBTBase)hoverTag);
        nbt.func_74778_a("click", this.click);
        nbt.func_74757_a("dev", this.dev);
    }
    
    public void readData(final NBTTagCompound nbt) {
        this.x = nbt.func_74769_h("x");
        this.y = nbt.func_74769_h("y");
        this.width = nbt.func_74769_h("width");
        this.height = nbt.func_74769_h("height");
        this.rotation = nbt.func_74769_h("rotation");
        this.image = Icon.getIcon(nbt.func_74779_i("image"));
        this.hover.clear();
        final NBTTagList hoverTag = nbt.func_150295_c("hover", 8);
        for (int i = 0; i < hoverTag.func_74745_c(); ++i) {
            this.hover.add(hoverTag.func_150307_f(i));
        }
        this.click = nbt.func_74779_i("click");
        this.dev = nbt.func_74767_n("dev");
    }
    
    public void writeNetData(final DataOut data) {
        data.writeDouble(this.x);
        data.writeDouble(this.y);
        data.writeDouble(this.width);
        data.writeDouble(this.height);
        data.writeDouble(this.rotation);
        data.writeIcon(this.image);
        data.writeCollection((Collection)this.hover, DataOut.STRING);
        data.writeString(this.click);
        data.writeBoolean(this.dev);
    }
    
    public void readNetData(final DataIn data) {
        this.x = data.readDouble();
        this.y = data.readDouble();
        this.width = data.readDouble();
        this.height = data.readDouble();
        this.rotation = data.readDouble();
        this.image = data.readIcon();
        data.readCollection((Collection)this.hover, DataIn.STRING);
        this.click = data.readString();
        this.dev = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    public void getConfig(final ConfigGroup config) {
        config.addDouble("x", () -> this.x, v -> this.x = v, 0.0, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
        config.addDouble("y", () -> this.y, v -> this.y = v, 0.0, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
        config.addDouble("width", () -> this.width, v -> this.width = v, 1.0, 0.0, Double.POSITIVE_INFINITY);
        config.addDouble("height", () -> this.height, v -> this.height = v, 1.0, 0.0, Double.POSITIVE_INFINITY);
        config.addDouble("rotation", () -> this.rotation, v -> this.rotation = v, 0.0, -180.0, 180.0);
        config.addString("image", () -> this.image.toString(), v -> this.image = Icon.getIcon(v), "minecraft:textures/gui/presets/isles.png");
        config.addList("hover", (Collection)this.hover, (ConfigValue)new ConfigString(""), (Function)ConfigString::new, (Function)ConfigString::getString);
        config.addString("click", () -> this.click, v -> this.click = v, "");
        config.addBool("dev", () -> this.dev, v -> this.dev = v, false);
    }
    
    @Override
    public Chapter getChapter() {
        return this.chapter;
    }
    
    @Override
    public double getX() {
        return this.x;
    }
    
    @Override
    public double getY() {
        return this.y;
    }
    
    @Override
    public double getWidth() {
        return this.width;
    }
    
    @Override
    public double getHeight() {
        return this.height;
    }
    
    @Override
    public String getShape() {
        return "square";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void move(final Chapter to, final double _x, final double _y) {
        this.x = _x;
        this.y = _y;
        if (to != this.chapter) {
            this.chapter.images.remove(this);
            new MessageEditObject(this.chapter).sendToServer();
            this.chapter = to;
            this.chapter.images.add(this);
        }
        new MessageEditObject(this.chapter).sendToServer();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawMoved() {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, 0.5, 0.0);
        GlStateManager.func_179114_b((float)this.rotation, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179139_a(0.5, 0.5, 1.0);
        this.image.withColor(Color4I.WHITE.withAlpha(50)).draw(-1, -1, 2, 2);
        GlStateManager.func_179121_F();
        QuestShape.get(this.getShape()).outline.withColor(Color4I.WHITE.withAlpha(30)).draw(0, 0, 1, 1);
    }
}
