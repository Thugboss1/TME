// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.color;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraft.client.renderer.RenderItem;
import com.google.common.base.Preconditions;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import javax.annotation.Nullable;
import java.awt.image.BufferedImage;
import mezz.jei.util.MathUtil;
import java.util.ArrayList;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.Minecraft;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import java.util.Collections;
import java.awt.Color;
import java.util.List;
import net.minecraft.item.ItemStack;

public final class ColorGetter
{
    private static final String[] defaultColors;
    
    private ColorGetter() {
    }
    
    public static String[] getColorDefaults() {
        return ColorGetter.defaultColors;
    }
    
    public static List<Color> getColors(final ItemStack itemStack, final int colorCount) {
        try {
            return unsafeGetColors(itemStack, colorCount);
        }
        catch (final RuntimeException | LinkageError ignored) {
            return Collections.emptyList();
        }
    }
    
    private static List<Color> unsafeGetColors(final ItemStack itemStack, final int colorCount) {
        final Item item = itemStack.func_77973_b();
        if (itemStack.func_190926_b()) {
            return Collections.emptyList();
        }
        if (!(item instanceof ItemBlock)) {
            return getItemColors(itemStack, colorCount);
        }
        final ItemBlock itemBlock = (ItemBlock)item;
        final Block block = itemBlock.func_179223_d();
        if (block == null) {
            return Collections.emptyList();
        }
        return getBlockColors(itemStack, block, colorCount);
    }
    
    private static List<Color> getItemColors(final ItemStack itemStack, final int colorCount) {
        final ItemColors itemColors = Minecraft.func_71410_x().getItemColors();
        final int renderColor = itemColors.func_186728_a(itemStack, 0);
        final TextureAtlasSprite textureAtlasSprite = getTextureAtlasSprite(itemStack);
        return getColors(textureAtlasSprite, renderColor, colorCount);
    }
    
    private static List<Color> getBlockColors(final ItemStack itemStack, final Block block, final int colorCount) {
        final int meta = itemStack.func_77960_j();
        IBlockState blockState;
        try {
            blockState = block.func_176203_a(meta);
        }
        catch (final RuntimeException | LinkageError ignored) {
            blockState = block.func_176223_P();
        }
        final BlockColors blockColors = Minecraft.func_71410_x().func_184125_al();
        final int renderColor = blockColors.func_186724_a(blockState, (IBlockAccess)null, (BlockPos)null, 0);
        final TextureAtlasSprite textureAtlasSprite = getTextureAtlasSprite(blockState);
        if (textureAtlasSprite == null) {
            return Collections.emptyList();
        }
        return getColors(textureAtlasSprite, renderColor, colorCount);
    }
    
    public static List<Color> getColors(final TextureAtlasSprite textureAtlasSprite, final int renderColor, final int colorCount) {
        final BufferedImage bufferedImage = getBufferedImage(textureAtlasSprite);
        if (bufferedImage == null) {
            return Collections.emptyList();
        }
        final List<Color> colors = new ArrayList<Color>(colorCount);
        final int[][] palette = ColorThief.getPalette(bufferedImage, colorCount);
        if (palette != null) {
            for (final int[] colorInt : palette) {
                int red = (int)((colorInt[0] - 1) * (float)(renderColor >> 16 & 0xFF) / 255.0f);
                int green = (int)((colorInt[1] - 1) * (float)(renderColor >> 8 & 0xFF) / 255.0f);
                int blue = (int)((colorInt[2] - 1) * (float)(renderColor & 0xFF) / 255.0f);
                red = MathUtil.clamp(red, 0, 255);
                green = MathUtil.clamp(green, 0, 255);
                blue = MathUtil.clamp(blue, 0, 255);
                final Color color = new Color(red, green, blue);
                colors.add(color);
            }
        }
        return colors;
    }
    
    @Nullable
    private static BufferedImage getBufferedImage(final TextureAtlasSprite textureAtlasSprite) {
        final int iconWidth = textureAtlasSprite.func_94211_a();
        final int iconHeight = textureAtlasSprite.func_94216_b();
        final int frameCount = textureAtlasSprite.func_110970_k();
        if (iconWidth <= 0 || iconHeight <= 0 || frameCount <= 0) {
            return null;
        }
        final BufferedImage bufferedImage = new BufferedImage(iconWidth, iconHeight * frameCount, 6);
        for (int i = 0; i < frameCount; ++i) {
            final int[][] frameTextureData = textureAtlasSprite.func_147965_a(i);
            final int[] largestMipMapTextureData = frameTextureData[0];
            bufferedImage.setRGB(0, i * iconHeight, iconWidth, iconHeight, largestMipMapTextureData, 0, iconWidth);
        }
        return bufferedImage;
    }
    
    @Nullable
    private static TextureAtlasSprite getTextureAtlasSprite(final IBlockState blockState) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final BlockRendererDispatcher blockRendererDispatcher = minecraft.func_175602_ab();
        final BlockModelShapes blockModelShapes = blockRendererDispatcher.func_175023_a();
        final TextureAtlasSprite textureAtlasSprite = blockModelShapes.func_178122_a(blockState);
        if (textureAtlasSprite == minecraft.func_147117_R().func_174944_f()) {
            return null;
        }
        return textureAtlasSprite;
    }
    
    private static TextureAtlasSprite getTextureAtlasSprite(final ItemStack itemStack) {
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        final ItemModelMesher itemModelMesher = renderItem.func_175037_a();
        final IBakedModel itemModel = itemModelMesher.func_178089_a(itemStack);
        final TextureAtlasSprite particleTexture = itemModel.func_177554_e();
        return (TextureAtlasSprite)Preconditions.checkNotNull((Object)particleTexture);
    }
    
    static {
        defaultColors = new String[] { "White:EEEEEE", "LightBlue:7492cc", "Cyan:00EEEE", "Blue:2222dd", "LapisBlue:25418b", "Teal:008080", "Yellow:cacb58", "GoldenYellow:EED700", "Orange:d97634", "Pink:D1899D", "HotPink:FC0FC0", "Magenta:b24bbb", "Purple:813eb9", "JadedPurple:43324f", "EvilPurple:2e1649", "Lavender:B57EDC", "Indigo:480082", "Sand:dbd3a0", "Tan:bb9b63", "LightBrown:A0522D", "Brown:634b33", "DarkBrown:3a2d13", "LimeGreen:43b239", "SlimeGreen:83cb73", "Green:008000", "DarkGreen:224d22", "GrassGreen:548049", "Red:963430", "BrickRed:b0604b", "NetherBrick:2a1516", "Redstone:ce3e36", "Black:181515", "CharcoalGray:464646", "IronGray:646464", "Gray:808080", "Silver:C0C0C0" };
    }
}
