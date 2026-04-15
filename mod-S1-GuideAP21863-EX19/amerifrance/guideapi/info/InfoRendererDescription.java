// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.info;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import java.awt.Color;
import org.apache.commons.lang3.StringEscapeUtils;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.IInfoRenderer;

public class InfoRendererDescription implements IInfoRenderer
{
    private final ItemStack stack;
    private final ITextComponent description;
    private boolean tiny;
    private int yOffset;
    
    public InfoRendererDescription(final ItemStack stack, final ITextComponent description) {
        this.stack = stack;
        this.description = description;
    }
    
    @Override
    public void drawInformation(final Book book, final World world, final BlockPos pos, final IBlockState state, final RayTraceResult rayTrace, final EntityPlayer player) {
        if (this.tiny) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        }
        final ScaledResolution resolution = new ScaledResolution(Minecraft.func_71410_x());
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final int scaleMulti = this.tiny ? 2 : 1;
        GuiHelper.drawItemStack(this.stack, (resolution.func_78326_a() / 2 + 55) * scaleMulti, (resolution.func_78328_b() / 2 - (this.tiny ? 20 : 30) + this.yOffset) * scaleMulti);
        int y = 0;
        final String toDraw = StringEscapeUtils.unescapeJava(this.description.func_150254_d()).replaceAll("\\t", "     ");
        final String[] split;
        final String[] lines = split = toDraw.split("\n");
        for (final String line : split) {
            final List<String> cutLines = fontRenderer.func_78271_c(line, 100 * scaleMulti);
            for (final String cut : cutLines) {
                fontRenderer.func_175063_a(cut, (float)((resolution.func_78326_a() / 2 + 20) * scaleMulti), (float)((resolution.func_78328_b() / 2 - 10 - y) * scaleMulti + this.yOffset), Color.WHITE.getRGB());
                y -= 10 / scaleMulti;
            }
        }
        if (this.tiny) {
            GlStateManager.func_179121_F();
        }
    }
    
    public InfoRendererDescription setTiny(final boolean tiny) {
        this.tiny = tiny;
        return this;
    }
    
    public InfoRendererDescription setOffsetY(final int yOffset) {
        this.yOffset = yOffset;
        return this;
    }
}
