// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.render;

public interface IScissorHook
{
    ScissorInfo transformScissor(final ScissorInfo p0);
    
    public static class ScissorInfo
    {
        public int x;
        public int y;
        public int width;
        public int height;
        
        public ScissorInfo(final int x, final int y, final int width, final int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
    }
}
