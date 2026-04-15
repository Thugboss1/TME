// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.texture;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.io.InputStream;
import codechicken.lib.util.ResourceUtils;
import java.awt.image.BufferedImage;
import codechicken.lib.colour.ColourARGB;
import codechicken.lib.colour.Colour;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import codechicken.lib.internal.CCLLog;
import org.apache.logging.log4j.Level;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Function;
import java.util.ArrayList;

public class TextureUtils
{
    private static ArrayList<IIconRegister> iconRegisters;
    @Deprecated
    public static Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter;
    
    public static void addIconRegister(final IIconRegister registrar) {
        TextureUtils.iconRegisters.add(registrar);
    }
    
    @SubscribeEvent
    public void textureLoad(final TextureStitchEvent.Pre event) {
        if (!event.getMap().getBasePath().equals("textures")) {
            CCLLog.log(Level.WARN, (Object)"Someone is calling the TextureStitchEvent.Pre for a texture map that is NOT vanillas.");
            CCLLog.log(Level.WARN, (Object)"This is a bug. There is no sense of different atlas's in vanilla so this event is NOT generic and is specific to the vanilla atlas.");
            CCLLog.log(Level.WARN, (Object)"Im catching this so things don't explode. Fix your shit!");
            CCLLog.big(Level.WARN, 100, "", new Object[0]);
            return;
        }
        for (final IIconRegister reg : TextureUtils.iconRegisters) {
            reg.registerIcons(event.getMap());
        }
    }
    
    public static int[] loadTextureData(final ResourceLocation resource) {
        return loadTexture(resource).data;
    }
    
    public static Colour[] loadTextureColours(final ResourceLocation resource) {
        final int[] idata = loadTextureData(resource);
        final Colour[] data = new Colour[idata.length];
        for (int i = 0; i < data.length; ++i) {
            data[i] = new ColourARGB(idata[i]);
        }
        return data;
    }
    
    public static BufferedImage loadBufferedImage(final ResourceLocation textureFile) {
        try {
            return loadBufferedImage(ResourceUtils.getResourceAsStream(textureFile));
        }
        catch (final Exception e) {
            System.err.println("Failed to load texture file: " + textureFile);
            e.printStackTrace();
            return null;
        }
    }
    
    public static BufferedImage loadBufferedImage(final InputStream in) throws IOException {
        final BufferedImage img = ImageIO.read(in);
        in.close();
        return img;
    }
    
    public static void copySubImg(final int[] fromTex, final int fromWidth, final int fromX, final int fromY, final int width, final int height, final int[] toTex, final int toWidth, final int toX, final int toY) {
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                final int fp = (y + fromY) * fromWidth + x + fromX;
                final int tp = (y + toX) * toWidth + x + toX;
                toTex[tp] = fromTex[fp];
            }
        }
    }
    
    public static TextureAtlasSprite getBlankIcon(final int size, final TextureMap textureMap) {
        final String s = "blank_" + size;
        TextureAtlasSprite icon = textureMap.getTextureExtry(s);
        if (icon == null) {
            icon = new TextureSpecial(s).blank(size);
            textureMap.setTextureEntry(icon);
        }
        return icon;
    }
    
    public static TextureSpecial getTextureSpecial(final TextureMap textureMap, final String name) {
        if (textureMap.getTextureExtry(name) != null) {
            throw new IllegalStateException("Texture: " + name + " is already registered");
        }
        final TextureSpecial icon = new TextureSpecial(name);
        textureMap.setTextureEntry((TextureAtlasSprite)icon);
        return icon;
    }
    
    public static void prepareTexture(final int target, final int texture, final int min_mag_filter, final int wrap) {
        GlStateManager.func_187421_b(target, 10241, min_mag_filter);
        GlStateManager.func_187421_b(target, 10240, min_mag_filter);
        if (target == 3553) {
            GlStateManager.func_179144_i(target);
        }
        else {
            GL11.glBindTexture(target, texture);
        }
        switch (target) {
            case 32879: {
                GlStateManager.func_187421_b(target, 32882, wrap);
            }
            case 3553: {
                GlStateManager.func_187421_b(target, 10243, wrap);
            }
            case 3552: {
                GlStateManager.func_187421_b(target, 10242, wrap);
                break;
            }
        }
    }
    
    public static TextureDataHolder loadTexture(final ResourceLocation resource) {
        final BufferedImage img = loadBufferedImage(resource);
        if (img == null) {
            throw new RuntimeException("Texture not found: " + resource);
        }
        return new TextureDataHolder(img);
    }
    
    public static boolean refreshTexture(final TextureMap map, final String name) {
        if (map.getTextureExtry(name) == null) {
            map.setTextureEntry((TextureAtlasSprite)new PlaceholderTexture(name));
            return true;
        }
        return false;
    }
    
    public static TextureManager getTextureManager() {
        return Minecraft.func_71410_x().field_71446_o;
    }
    
    public static TextureMap getTextureMap() {
        return Minecraft.func_71410_x().func_147117_R();
    }
    
    public static TextureAtlasSprite getMissingSprite() {
        return getTextureMap().func_174944_f();
    }
    
    public static TextureAtlasSprite getTexture(final String location) {
        return getTextureMap().func_110572_b(location);
    }
    
    public static TextureAtlasSprite getTexture(final ResourceLocation location) {
        return getTexture(location.toString());
    }
    
    public static TextureAtlasSprite getBlockTexture(final String string) {
        return getBlockTexture(new ResourceLocation(string));
    }
    
    public static TextureAtlasSprite getBlockTexture(final ResourceLocation location) {
        return getTexture(new ResourceLocation(location.func_110624_b(), "blocks/" + location.func_110623_a()));
    }
    
    public static TextureAtlasSprite getItemTexture(final String string) {
        return getItemTexture(new ResourceLocation(string));
    }
    
    public static TextureAtlasSprite getItemTexture(final ResourceLocation location) {
        return getTexture(new ResourceLocation(location.func_110624_b(), "items/" + location.func_110623_a()));
    }
    
    public static void changeTexture(final String texture) {
        changeTexture(new ResourceLocation(texture));
    }
    
    public static void changeTexture(final ResourceLocation texture) {
        getTextureManager().func_110577_a(texture);
    }
    
    public static void disableMipmap(final String texture) {
        disableMipmap(new ResourceLocation(texture));
    }
    
    public static void disableMipmap(final ResourceLocation texture) {
        getTextureManager().func_110581_b(texture).func_174936_b(false, false);
    }
    
    public static void restoreLastMipmap(final String texture) {
        restoreLastMipmap(new ResourceLocation(texture));
    }
    
    public static void restoreLastMipmap(final ResourceLocation location) {
        getTextureManager().func_110581_b(location).func_174935_a();
    }
    
    public static void bindBlockTexture() {
        changeTexture(TextureMap.field_110575_b);
    }
    
    public static void dissableBlockMipmap() {
        disableMipmap(TextureMap.field_110575_b);
    }
    
    public static void restoreBlockMipmap() {
        restoreLastMipmap(TextureMap.field_110575_b);
    }
    
    public static TextureAtlasSprite[] getSideIconsForBlock(final IBlockState state) {
        final TextureAtlasSprite[] sideSprites = new TextureAtlasSprite[6];
        final TextureAtlasSprite missingSprite = getMissingSprite();
        for (int i = 0; i < 6; ++i) {
            final TextureAtlasSprite[] sprites = getIconsForBlock(state, i);
            TextureAtlasSprite sideSprite = missingSprite;
            if (sprites.length != 0) {
                sideSprite = sprites[0];
            }
            sideSprites[i] = sideSprite;
        }
        return sideSprites;
    }
    
    public static TextureAtlasSprite[] getIconsForBlock(final IBlockState state, final int side) {
        return getIconsForBlock(state, EnumFacing.values()[side]);
    }
    
    public static TextureAtlasSprite[] getIconsForBlock(final IBlockState state, final EnumFacing side) {
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_184389_a(state);
        if (model != null) {
            final List<BakedQuad> quads = model.func_188616_a(state, side, 0L);
            if (quads != null && quads.size() > 0) {
                final TextureAtlasSprite[] sprites = new TextureAtlasSprite[quads.size()];
                for (int i = 0; i < quads.size(); ++i) {
                    sprites[i] = quads.get(i).func_187508_a();
                }
                return sprites;
            }
        }
        return new TextureAtlasSprite[0];
    }
    
    public static TextureAtlasSprite getParticleIconForBlock(final IBlockState state) {
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_184389_a(state);
        if (model != null) {
            return model.func_177554_e();
        }
        return null;
    }
    
    static {
        TextureUtils.iconRegisters = new ArrayList<IIconRegister>();
        TextureUtils.bakedTextureGetter = (Function<ResourceLocation, TextureAtlasSprite>)TextureUtils::getTexture;
    }
    
    public interface IIconRegister
    {
        @SideOnly(Side.CLIENT)
        void registerIcons(final TextureMap p0);
    }
}
