// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.content;

import org.apache.logging.log4j.LogManager;
import org.rhino.vkfeed.gui.Style;
import java.util.List;
import org.rhino.vkfeed.gui.RemoteTexture;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Feed
{
    private static Feed current;
    private final Logger logger;
    private boolean cancelled;
    private boolean repeatable;
    private boolean force;
    private String ID;
    private String url;
    private RemoteTexture logo;
    private RemoteTexture img;
    private List<String> tags;
    private Style style;
    
    public static void destroy() {
        if (Feed.current != null) {
            Feed.current.cancelled = true;
            Feed.current = null;
        }
    }
    
    public static void show(final String url) {
        new ThreadFeedDownloader(new Feed(), url).start();
    }
    
    private Feed() {
        this.logger = LogManager.getLogger("VK Feed");
        this.cancelled = false;
        this.repeatable = false;
        this.force = false;
        Feed.current = this;
    }
    
    public Logger getLogger() {
        return this.logger;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public String getID() {
        return this.ID;
    }
    
    public void setID(final String ID) {
        this.ID = ID;
    }
    
    public boolean isRepeatable() {
        return this.repeatable;
    }
    
    public void setRepeatable(final boolean repeatable) {
        this.repeatable = repeatable;
    }
    
    public boolean isForce() {
        return this.force;
    }
    
    public void setForce(final boolean force) {
        this.force = force;
    }
    
    public Style getStyle() {
        return this.style;
    }
    
    public void setStyle(final Style style) {
        this.style = style;
    }
    
    public String getURL() {
        return this.url;
    }
    
    public void setURL(final String url) {
        this.url = url;
    }
    
    public RemoteTexture getLogo() {
        return this.logo;
    }
    
    public void setLogo(final RemoteTexture logo) {
        this.logo = logo;
    }
    
    public RemoteTexture getImg() {
        return this.img;
    }
    
    public void setImg(final RemoteTexture img) {
        this.img = img;
    }
    
    public List<String> getTags() {
        return this.tags;
    }
    
    public void setTags(final List<String> tags) {
        this.tags = tags;
    }
}
