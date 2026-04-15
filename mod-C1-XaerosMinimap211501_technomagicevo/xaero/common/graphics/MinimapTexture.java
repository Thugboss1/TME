// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.graphics;

import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.Minecraft;
import org.lwjgl.BufferUtils;
import net.minecraft.util.ResourceLocation;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.texture.SimpleTexture;

public class MinimapTexture extends SimpleTexture
{
    public ByteBuffer buffer;
    boolean loaded;
    
    public MinimapTexture(final ResourceLocation location) {
        super(location);
        this.buffer = BufferUtils.createByteBuffer(786432);
        this.loaded = false;
        this.func_110551_a(Minecraft.func_71410_x().func_110442_L());
    }
    
    public void func_110551_a(final IResourceManager par1ResourceManager) {
        TextureUtil.func_180600_a(this.func_110552_b(), 0, 512, 512);
    }
}
