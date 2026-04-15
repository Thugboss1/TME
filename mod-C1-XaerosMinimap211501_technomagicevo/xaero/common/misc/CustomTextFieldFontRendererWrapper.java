// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.misc;

import net.minecraft.client.resources.data.IMetadataSection;
import java.io.InputStream;
import java.io.IOException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.gui.FontRenderer;

public abstract class CustomTextFieldFontRendererWrapper extends FontRenderer
{
    private FontRenderer actualRenderer;
    private static final IResource placeholderResource;
    
    public CustomTextFieldFontRendererWrapper(final Minecraft mc) {
        super(mc.field_71474_y, new ResourceLocation("xaerominimap", "placeholder"), mc.func_110434_K(), false);
        this.actualRenderer = mc.field_71466_p;
    }
    
    public abstract String censor(final String p0);
    
    public String func_78269_a(final String text, final int width) {
        return this.actualRenderer.func_78269_a(this.censor(text), width);
    }
    
    public String func_78262_a(final String text, final int width, final boolean reverse) {
        return this.actualRenderer.func_78262_a(this.censor(text), width, reverse);
    }
    
    public int func_175063_a(final String text, final float x, final float y, final int color) {
        return this.actualRenderer.func_175063_a(this.censor(text), x, y, color);
    }
    
    public int func_78256_a(final String text) {
        return this.actualRenderer.func_78256_a(this.censor(text));
    }
    
    protected void bindTexture(final ResourceLocation location) {
    }
    
    protected IResource getResource(final ResourceLocation location) throws IOException {
        return CustomTextFieldFontRendererWrapper.placeholderResource;
    }
    
    static {
        placeholderResource = (IResource)new IResource() {
            private final InputStream placeholderInputStream = new InputStream() {
                @Override
                public int read() throws IOException {
                    return 0;
                }
                
                @Override
                public int read(final byte[] bytes) throws IOException {
                    return 0;
                }
                
                @Override
                public int read(final byte[] bytes, final int a, final int b) throws IOException {
                    return 0;
                }
            };
            
            public void close() throws IOException {
            }
            
            public ResourceLocation func_177241_a() {
                return null;
            }
            
            public InputStream func_110527_b() {
                return this.placeholderInputStream;
            }
            
            public boolean func_110528_c() {
                return false;
            }
            
            public <T extends IMetadataSection> T func_110526_a(final String sectionName) {
                return null;
            }
            
            public String func_177240_d() {
                return null;
            }
        };
    }
}
