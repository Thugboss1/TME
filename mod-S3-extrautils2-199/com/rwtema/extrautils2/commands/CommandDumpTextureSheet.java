// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.commands;

import java.awt.image.BufferedImage;
import java.nio.IntBuffer;
import java.io.IOException;
import com.rwtema.extrautils2.utils.LogHelper;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import java.io.File;
import javax.imageio.ImageTypeSpecifier;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.command.CommandException;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandDumpTextureSheet extends CommandBase
{
    @Nonnull
    public String func_71517_b() {
        return "dumpTextureAtlas";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender p_71518_1_) {
        return "dumpTextureAtlas";
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        this.outputTexture(TextureMap.field_110575_b, "textures");
    }
    
    public void outputTexture(final ResourceLocation locationTexture, final String s) {
        final int terrainTextureId = Minecraft.func_71410_x().field_71446_o.func_110581_b(locationTexture).func_110552_b();
        if (terrainTextureId == 0) {
            return;
        }
        final int w = GL11.glGetTexLevelParameteri(3553, 0, 4096);
        final int h = GL11.glGetTexLevelParameteri(3553, 0, 4097);
        final int[] pixels = new int[w * h];
        final IntBuffer pixelBuf = ByteBuffer.allocateDirect(w * h * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        GL11.glGetTexImage(3553, 0, 32993, 5121, pixelBuf);
        pixelBuf.limit(w * h);
        pixelBuf.get(pixels);
        final BufferedImage image = ImageTypeSpecifier.createFromBufferedImageType(2).createBufferedImage(w, h);
        image.setRGB(0, 0, w, h, pixels, 0, w);
        final File f = new File(new File(Minecraft.func_71410_x().field_71412_D, "xutexture"), s + ".png");
        try {
            if (!f.getParentFile().exists() && !f.getParentFile().mkdirs()) {
                return;
            }
            if (!f.exists() && !f.createNewFile()) {
                return;
            }
            ImageIO.write(image, "png", f);
        }
        catch (final IOException e) {
            LogHelper.info("Unable to output " + s, new Object[0]);
            e.printStackTrace();
        }
    }
}
