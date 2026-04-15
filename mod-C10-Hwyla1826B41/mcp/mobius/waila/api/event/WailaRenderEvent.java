// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.event;

import mcp.mobius.waila.api.IWailaCommonAccessor;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

public class WailaRenderEvent extends Event
{
    private int xPos;
    private int yPos;
    private int width;
    private int height;
    
    public WailaRenderEvent(final int xPos, final int yPos, final int width, final int height) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.width = width;
        this.height = height;
    }
    
    public int getX() {
        return this.xPos;
    }
    
    protected void setxPos(final int xPos) {
        this.xPos = xPos;
    }
    
    public int getY() {
        return this.yPos;
    }
    
    protected void setyPos(final int yPos) {
        this.yPos = yPos;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    protected void setWidth(final int width) {
        this.width = width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    protected void setHeight(final int height) {
        this.height = height;
    }
    
    @Cancelable
    public static class Pre extends WailaRenderEvent
    {
        private final IWailaCommonAccessor accessor;
        
        public Pre(final IWailaCommonAccessor accessor, final int xPos, final int yPos, final int width, final int height) {
            super(xPos, yPos, width, height);
            this.accessor = accessor;
        }
        
        public IWailaCommonAccessor getAccessor() {
            return this.accessor;
        }
        
        public void setxPos(final int xPos) {
            super.setxPos(xPos);
        }
        
        public void setyPos(final int yPos) {
            super.setyPos(yPos);
        }
        
        public void setWidth(final int width) {
            super.setWidth(width);
        }
        
        public void setHeight(final int height) {
            super.setHeight(height);
        }
    }
    
    public static class Post extends WailaRenderEvent
    {
        public Post(final int xPos, final int yPos, final int width, final int height) {
            super(xPos, yPos, width, height);
        }
    }
}
