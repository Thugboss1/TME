// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.textures;

import net.minecraft.crash.CrashReportCategory;
import net.minecraft.client.resources.IResource;
import java.util.Iterator;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.texture.TextureUtil;
import mezz.jei.util.Log;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.renderer.texture.PngSizeInfo;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Map;
import net.minecraftforge.fml.common.ProgressManager;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.ITextureMapPopulator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureMap;

@SideOnly(Side.CLIENT)
public class JeiTextureMap extends TextureMap
{
    private final ResourceLocation location;
    
    public JeiTextureMap(final String basePathIn) {
        super(basePathIn, (ITextureMapPopulator)null, true);
        this.location = new ResourceLocation("jei", basePathIn);
    }
    
    public ResourceLocation getLocation() {
        return this.location;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) {
        this.func_110569_e();
        this.func_147631_c();
        this.func_110571_b(resourceManager);
    }
    
    public void func_110571_b(final IResourceManager resourceManager) {
        final int i = Minecraft.func_71369_N();
        final Stitcher stitcher = new Stitcher(i, i, 0, 0);
        this.field_94252_e.clear();
        this.field_94258_i.clear();
        ProgressManager.ProgressBar bar = ProgressManager.push("Texture stitching", this.field_110574_e.size());
        for (final Map.Entry<String, TextureAtlasSprite> entry : this.field_110574_e.entrySet()) {
            final TextureAtlasSprite textureatlassprite = entry.getValue();
            final ResourceLocation resourcelocation = this.getResourceLocation(textureatlassprite);
            bar.step(resourcelocation.func_110623_a());
            IResource iresource = null;
            if (textureatlassprite.hasCustomLoader(resourceManager, resourcelocation)) {
                if (textureatlassprite.load(resourceManager, resourcelocation, l -> this.field_110574_e.get(l.toString()))) {
                    continue;
                }
            }
            else {
                try {
                    final PngSizeInfo pngsizeinfo = PngSizeInfo.func_188532_a(resourceManager.func_110536_a(resourcelocation));
                    iresource = resourceManager.func_110536_a(resourcelocation);
                    final boolean flag = iresource.func_110526_a("animation") != null;
                    textureatlassprite.func_188538_a(pngsizeinfo, flag);
                }
                catch (final RuntimeException runtimeexception) {
                    FMLClientHandler.instance().trackBrokenTexture(resourcelocation, runtimeexception.getMessage());
                }
                catch (final IOException ioexception) {
                    FMLClientHandler.instance().trackMissingTexture(resourcelocation);
                }
                finally {
                    IOUtils.closeQuietly((Closeable)iresource);
                }
            }
            stitcher.func_110934_a(textureatlassprite);
        }
        ProgressManager.pop(bar);
        this.field_94249_f.func_147963_d(0);
        stitcher.func_110934_a(this.field_94249_f);
        bar = ProgressManager.push("Texture creation", 2);
        bar.step("Stitching");
        stitcher.func_94305_f();
        Log.get().info("Created: {}x{} {}-atlas", (Object)stitcher.func_110935_a(), (Object)stitcher.func_110936_b(), (Object)this.field_94254_c);
        bar.step("Allocating GL texture");
        TextureUtil.func_180600_a(this.func_110552_b(), 0, stitcher.func_110935_a(), stitcher.func_110936_b());
        final Map<String, TextureAtlasSprite> map = Maps.newHashMap(this.field_110574_e);
        ProgressManager.pop(bar);
        bar = ProgressManager.push("Texture mipmap and upload", stitcher.func_94309_g().size());
        for (final TextureAtlasSprite textureatlassprite2 : stitcher.func_94309_g()) {
            bar.step(textureatlassprite2.func_94215_i());
            if (textureatlassprite2 == this.field_94249_f || this.generateMipmaps(resourceManager, textureatlassprite2)) {
                final String s = textureatlassprite2.func_94215_i();
                map.remove(s);
                this.field_94252_e.put(s, textureatlassprite2);
                try {
                    TextureUtil.func_147955_a(textureatlassprite2.func_147965_a(0), textureatlassprite2.func_94211_a(), textureatlassprite2.func_94216_b(), textureatlassprite2.func_130010_a(), textureatlassprite2.func_110967_i(), false, false);
                }
                catch (final Throwable throwable) {
                    final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Stitching texture atlas");
                    final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Texture being stitched together");
                    crashreportcategory.func_71507_a("Atlas path", (Object)this.field_94254_c);
                    crashreportcategory.func_71507_a("Sprite", (Object)textureatlassprite2);
                    throw new ReportedException(crashreport);
                }
                if (!textureatlassprite2.func_130098_m()) {
                    continue;
                }
                this.field_94258_i.add(textureatlassprite2);
            }
        }
        for (final TextureAtlasSprite textureatlassprite3 : map.values()) {
            textureatlassprite3.func_94217_a(this.field_94249_f);
        }
        ProgressManager.pop(bar);
    }
    
    private boolean generateMipmaps(final IResourceManager resourceManager, final TextureAtlasSprite texture) {
        final ResourceLocation resourcelocation = this.getResourceLocation(texture);
        IResource iresource = null;
        if (!texture.hasCustomLoader(resourceManager, resourcelocation)) {
            boolean flag = false;
            try {
                iresource = resourceManager.func_110536_a(resourcelocation);
                texture.func_188539_a(iresource, 1);
            }
            catch (final RuntimeException runtimeexception) {
                Log.get().error("Unable to parse metadata from {}", (Object)resourcelocation, (Object)runtimeexception);
                flag = false;
            }
            catch (final IOException ioexception) {
                Log.get().error("Using missing texture, unable to load {}", (Object)resourcelocation, (Object)ioexception);
                flag = false;
                return flag;
            }
            finally {
                IOUtils.closeQuietly((Closeable)iresource);
            }
            return flag;
        }
        try {
            texture.func_147963_d(0);
            return true;
        }
        catch (final Throwable throwable) {
            final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Applying mipmap");
            final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Sprite being mipmapped");
            crashreportcategory.func_189529_a("Sprite name", texture::func_94215_i);
            crashreportcategory.func_189529_a("Sprite size", () -> texture.func_94211_a() + " x " + texture.func_94216_b());
            crashreportcategory.func_189529_a("Sprite frames", () -> texture.func_110970_k() + " frames");
            crashreportcategory.func_71507_a("Mipmap levels", (Object)0);
            throw new ReportedException(crashreport);
        }
    }
    
    private ResourceLocation getResourceLocation(final TextureAtlasSprite p_184396_1_) {
        final ResourceLocation resourcelocation = new ResourceLocation(p_184396_1_.func_94215_i());
        return new ResourceLocation(resourcelocation.func_110624_b(), String.format("%s/%s%s", this.field_94254_c, resourcelocation.func_110623_a(), ".png"));
    }
}
