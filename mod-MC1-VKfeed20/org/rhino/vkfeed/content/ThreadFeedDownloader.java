// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.content;

import java.util.ArrayList;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import net.minecraft.client.gui.GuiScreen;
import org.rhino.vkfeed.gui.GuiVKFeed;
import org.rhino.vkfeed.util.DelayedSchedule;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.Minecraft;
import org.rhino.vkfeed.gui.RemoteTexture;
import java.util.List;
import org.rhino.vkfeed.VKFeedMod;
import java.net.URL;
import javax.xml.parsers.DocumentBuilderFactory;
import org.rhino.vkfeed.gui.Style;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ThreadFeedDownloader extends Thread
{
    private static final Style DEFAULT_STYLE;
    private final Feed feed;
    private final String url;
    
    public ThreadFeedDownloader(final Feed feed, final String url) {
        this.feed = feed;
        this.url = url;
    }
    
    @Override
    public void run() {
        try {
            final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            final DocumentBuilder builder = factory.newDocumentBuilder();
            final Document doc = builder.parse(new URL(this.url).openStream());
            final Element element = doc.getDocumentElement();
            if (element.getNodeName().equals("vk-feed")) {
                this.feed.setID(element.getAttribute("id"));
                if (this.feed.getID() == null || this.feed.getID().isEmpty()) {
                    this.feed.getLogger().warn("Attribute 'id' isnt defined in XML config");
                    return;
                }
                this.feed.setRepeatable(Boolean.parseBoolean(element.getAttribute("repeatable")));
                this.feed.setForce(Boolean.parseBoolean(element.getAttribute("force")));
                if (VKFeedMod.getLastFeedID().equals(this.feed.getID()) && !this.feed.isRepeatable()) {
                    return;
                }
                if (VKFeedMod.isIgnoreFeed() && !this.feed.isForce()) {
                    return;
                }
                final String styleName = element.getAttribute("style");
                Style style = null;
                if (styleName != null && !styleName.isEmpty()) {
                    style = new Style(styleName);
                    if (!style.isValid()) {
                        style = null;
                        this.feed.getLogger().warn("Style '" + styleName + "' isnt valid");
                    }
                }
                if (style == null) {
                    style = ThreadFeedDownloader.DEFAULT_STYLE;
                }
                this.feed.setStyle(style);
                final String logoPath = this.getStringOrDefault(element, "logo", false, null);
                final String imgPath = this.getStringOrDefault(element, "img", false, null);
                this.feed.setURL(this.getStringOrDefault(element, "url", false, null));
                this.feed.setTags(this.getListOrDefault(element, "tag", false, null));
                if (this.feed.getTags() != null && VKFeedMod.hasTags() && !VKFeedMod.containsTag(this.feed.getTags())) {
                    return;
                }
                if (logoPath == null) {
                    this.feed.getLogger().warn("Param 'logo' isnt defined in XML config");
                    return;
                }
                if (imgPath == null) {
                    this.feed.getLogger().warn("Param 'img' isnt defined in XML config");
                    return;
                }
                if (this.feed.getURL() == null) {
                    this.feed.getLogger().warn("Param 'url' isnt defined in XML config");
                    return;
                }
                final RemoteTexture logo = new RemoteTexture(logoPath);
                final RemoteTexture img = (imgPath == null || imgPath.isEmpty()) ? null : new RemoteTexture(imgPath);
                while (!logo.isFinished() || (img != null && !img.isFinished())) {
                    Thread.sleep(1L);
                }
                if (logo.getImage() == null) {
                    this.feed.getLogger().warn("Cannot download logo: " + logoPath);
                    return;
                }
                if (img != null && img.getImage() == null) {
                    this.feed.getLogger().warn("Cannot download image: " + imgPath);
                    return;
                }
                this.feed.setLogo(logo);
                this.feed.setImg(img);
                final Minecraft mc = Minecraft.func_71410_x();
                while (mc.field_71462_r instanceof GuiConnecting) {
                    Thread.sleep(50L);
                }
                new DelayedSchedule(40L) {
                    @Override
                    public void run() {
                        if (!ThreadFeedDownloader.this.feed.isCancelled() && (mc.field_71462_r == null || !VKFeedMod.hasIgnorableGuis() || !VKFeedMod.isIgnoreGui(mc.field_71462_r.getClass().getName()))) {
                            mc.func_147108_a((GuiScreen)new GuiVKFeed(ThreadFeedDownloader.this.feed));
                        }
                    }
                };
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private String getStringOrDefault(final Element element, final String tag, final boolean ignoreEmpty, final String def) {
        final NodeList nodes = element.getElementsByTagName(tag);
        if (nodes == null || nodes.getLength() == 0) {
            return def;
        }
        final String str = nodes.item(0).getTextContent();
        return (!str.isEmpty() || ignoreEmpty) ? str : def;
    }
    
    private List<String> getListOrDefault(final Element element, final String tag, final boolean ignoreEmpty, final List<String> def) {
        final NodeList nodes = element.getElementsByTagName(tag);
        if (nodes == null || nodes.getLength() == 0) {
            return def;
        }
        final List<String> result = new ArrayList<String>();
        for (int i = 0; i < nodes.getLength(); ++i) {
            final String line = nodes.item(i).getTextContent();
            if (!line.isEmpty() || ignoreEmpty) {
                result.add(line);
            }
        }
        return result;
    }
    
    static {
        DEFAULT_STYLE = new Style("default");
    }
}
