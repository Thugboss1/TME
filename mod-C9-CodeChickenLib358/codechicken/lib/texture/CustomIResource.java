// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.texture;

import java.io.IOException;
import javax.annotation.Nullable;
import net.minecraft.client.resources.data.IMetadataSection;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import java.io.ByteArrayOutputStream;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResource;

public class CustomIResource implements IResource
{
    private ResourceLocation location;
    private InputStream stream;
    private IResource wrapped;
    
    public CustomIResource(final ResourceLocation location, final BufferedImage image, final IResource wrapped) {
        try {
            this.location = location;
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            this.stream = new ByteArrayInputStream(baos.toByteArray());
            this.wrapped = wrapped;
        }
        catch (final Exception e) {
            throw new RuntimeException("Unable to create CustomIResource", e);
        }
    }
    
    public ResourceLocation func_177241_a() {
        return this.location;
    }
    
    public InputStream func_110527_b() {
        return this.stream;
    }
    
    public boolean func_110528_c() {
        return this.wrapped.func_110528_c();
    }
    
    @Nullable
    public <T extends IMetadataSection> T func_110526_a(final String sectionName) {
        return (T)this.wrapped.func_110526_a(sectionName);
    }
    
    public String func_177240_d() {
        return this.wrapped.func_177240_d();
    }
    
    public void close() throws IOException {
        this.wrapped.close();
        this.stream.close();
    }
}
