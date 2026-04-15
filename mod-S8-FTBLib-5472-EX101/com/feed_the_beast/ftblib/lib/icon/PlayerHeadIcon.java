// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import java.io.IOException;
import java.util.Iterator;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import java.net.URL;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.ImageBufferDownload;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.texture.SimpleTexture;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.client.resources.DefaultPlayerSkin;
import javax.annotation.Nullable;
import java.util.UUID;

public class PlayerHeadIcon extends ImageIcon
{
    public final UUID uuid;
    
    public PlayerHeadIcon(@Nullable final UUID id) {
        super((id == null) ? DefaultPlayerSkin.func_177335_a() : new ResourceLocation("skins/" + StringUtils.fromUUID(id)));
        this.uuid = id;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void bindTexture() {
        final TextureManager manager = Minecraft.func_71410_x().func_110434_K();
        ITextureObject img = manager.func_110581_b(this.texture);
        if (img == null) {
            img = (ITextureObject)new ThreadLoadSkin(this);
            manager.func_110579_a(this.texture, img);
        }
        GlStateManager.func_179144_i(img.func_110552_b());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        this.bindTexture();
        GuiHelper.drawTexturedRect(x, y, w, h, this.color, 0.125, 0.125, 0.25, 0.25);
        GuiHelper.drawTexturedRect(x, y, w, h, this.color, 0.625, 0.125, 0.75, 0.25);
    }
    
    @Override
    public String toString() {
        return "player:" + this.uuid;
    }
    
    private static class ThreadLoadSkin extends SimpleTexture
    {
        private final PlayerHeadIcon icon;
        private final IImageBuffer imageBuffer;
        private BufferedImage bufferedImage;
        private Thread imageThread;
        private boolean textureUploaded;
        
        public ThreadLoadSkin(final PlayerHeadIcon i) {
            super(DefaultPlayerSkin.func_177334_a(i.uuid));
            this.icon = i;
            this.imageBuffer = (IImageBuffer)new ImageBufferDownload();
        }
        
        public int func_110552_b() {
            if (!this.textureUploaded && this.bufferedImage != null) {
                this.func_147631_c();
                TextureUtil.func_110987_a(super.func_110552_b(), this.bufferedImage);
                this.textureUploaded = true;
            }
            return super.func_110552_b();
        }
        
        public void func_110551_a(final IResourceManager resourceManager) throws IOException {
            if (this.bufferedImage == null) {
                super.func_110551_a(resourceManager);
            }
            if (this.imageThread == null) {
                (this.imageThread = new Thread("Skin Downloader for " + this.icon.uuid) {
                    @Override
                    public void run() {
                        String imageUrl = "";
                        try {
                            final JsonObject json = DataReader.get(new URL("https://sessionserver.mojang.com/session/minecraft/profile/" + StringUtils.fromUUID(ThreadLoadSkin.this.icon.uuid)), "application/json; charset=utf-8", Minecraft.func_71410_x().func_110437_J()).json().getAsJsonObject();
                            for (final JsonElement element : json.get("properties").getAsJsonArray()) {
                                if (element.isJsonObject() && element.getAsJsonObject().get("name").getAsString().equals("textures")) {
                                    final String base64 = new String(Base64.getDecoder().decode(element.getAsJsonObject().get("value").getAsString()), StandardCharsets.UTF_8);
                                    final JsonObject json2 = DataReader.get(base64).json().getAsJsonObject().get("textures").getAsJsonObject();
                                    if (!json2.has("SKIN")) {
                                        continue;
                                    }
                                    imageUrl = json2.get("SKIN").getAsJsonObject().get("url").getAsString();
                                }
                            }
                        }
                        catch (final Exception ex) {}
                        if (imageUrl.isEmpty()) {
                            return;
                        }
                        try {
                            ThreadLoadSkin.this.bufferedImage = ThreadLoadSkin.this.imageBuffer.func_78432_a(DataReader.get(new URL(imageUrl), "image/png", Minecraft.func_71410_x().func_110437_J()).image());
                        }
                        catch (final Exception ex2) {}
                    }
                }).setDaemon(true);
                this.imageThread.start();
            }
        }
    }
}
