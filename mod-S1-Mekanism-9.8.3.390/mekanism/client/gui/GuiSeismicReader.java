// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraft.util.ResourceLocation;
import mekanism.common.Mekanism;
import net.minecraft.client.renderer.RenderHelper;
import javax.annotation.Nonnull;
import java.io.IOException;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.LangUtils;
import java.util.Objects;
import mekanism.common.util.MekanismUtils;
import org.lwjgl.util.ReadableRectangle;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.client.gui.button.GuiButtonSeismicReader;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.util.Rectangle;
import net.minecraft.block.Block;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraft.world.World;
import mekanism.api.Coord4D;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiSeismicReader extends GuiScreen
{
    private final ItemStack itemStack;
    private Coord4D pos;
    private int xSize;
    private int ySize;
    private World worldObj;
    private List<Pair<Integer, Block>> blockList;
    private Rectangle tooltip;
    private GuiButton upButton;
    private GuiButton downButton;
    private int currentLayer;
    
    public GuiSeismicReader(final World world, final Coord4D coord, final ItemStack stack) {
        this.xSize = 137;
        this.ySize = 182;
        this.blockList = new ArrayList<Pair<Integer, Block>>();
        this.pos = new Coord4D(coord.x, Math.min(255, coord.y), coord.z, world.field_73011_w.getDimension());
        this.worldObj = world;
        this.itemStack = stack;
        this.calculate();
        this.currentLayer = Math.max(0, this.blockList.size() - 1);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int guiLeft = (this.field_146294_l - this.xSize) / 2;
        final int guiTop = (this.field_146295_m - this.ySize) / 2;
        this.field_146292_n.add(this.upButton = new GuiButtonSeismicReader(0, guiLeft + 70, guiTop + 75, 13, 13, 137, 0, this.getGuiLocation()));
        this.field_146292_n.add(this.downButton = new GuiButtonSeismicReader(1, guiLeft + 70, guiTop + 92, 13, 13, 150, 0, this.getGuiLocation()));
        this.tooltip = new Rectangle(guiLeft + 30, guiTop + 82, 16, 16);
        this.updateEnabledButtons();
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.updateEnabledButtons();
    }
    
    private void updateEnabledButtons() {
        this.upButton.field_146124_l = (this.currentLayer + 1 <= this.blockList.size() - 1);
        this.downButton.field_146124_l = (this.currentLayer - 1 >= 1);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTick) {
        final int guiLeft = (this.field_146294_l - this.xSize) / 2;
        final int guiTop = (this.field_146295_m - this.ySize) / 2;
        this.field_146297_k.field_71446_o.func_110577_a(this.getGuiLocation());
        this.func_73729_b(guiLeft, guiTop, 0, 0, this.xSize, this.ySize);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(guiLeft + 48), (float)(guiTop + 87), 0.0f);
        if (this.currentLayer >= 100) {
            GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(0.7f, 0.7f, 0.7f);
        }
        this.field_146289_q.func_78276_b(String.format("%s", this.currentLayer), 0, 0, 11513775);
        GlStateManager.func_179121_F();
        for (int i = 0; i < 9; ++i) {
            final int centralX = guiLeft + 32;
            final int centralY = guiTop + 103;
            final int layer = this.currentLayer + (i - 5);
            if (0 <= layer && layer < this.blockList.size()) {
                final Pair<Integer, Block> integerBlockPair = this.blockList.get(layer);
                final ItemStack stack = new ItemStack((Block)integerBlockPair.getRight(), 1, (int)integerBlockPair.getLeft());
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)(centralX - 2), (float)(centralY - i * 16 + 44), 0.0f);
                if (i < 4) {
                    GlStateManager.func_179109_b(0.2f, 2.5f, 0.0f);
                }
                if (i != 4) {
                    GlStateManager.func_179109_b(1.5f, 0.0f, 0.0f);
                    GlStateManager.func_179152_a(0.8f, 0.8f, 0.8f);
                }
                this.renderItem(stack, 0, 0);
                GlStateManager.func_179121_F();
            }
        }
        int frequency = 0;
        if (this.currentLayer - 1 >= 0) {
            final Pair<Integer, Block> integerBlockPair2 = this.blockList.get(this.currentLayer - 1);
            final ItemStack nameStack = new ItemStack((Block)integerBlockPair2.getRight(), 1, (int)integerBlockPair2.getLeft());
            final String renderString = nameStack.func_82833_r();
            final String capitalised = renderString.substring(0, 1).toUpperCase() + renderString.substring(1);
            final int lengthX = this.field_146289_q.func_78256_a(capitalised);
            final float renderScale = (lengthX > 53) ? (53.0f / lengthX) : 1.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(guiLeft + 72), (float)(guiTop + 16), 0.0f);
            GlStateManager.func_179152_a(renderScale, renderScale, renderScale);
            this.field_146289_q.func_78276_b(capitalised, 0, 0, 9539985);
            GlStateManager.func_179121_F();
            if (this.tooltip.intersects((ReadableRectangle)new Rectangle(mouseX, mouseY, 1, 1))) {
                this.field_146297_k.field_71446_o.func_110577_a(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiTooltips.png"));
                final int fontLengthX = this.field_146289_q.func_78256_a(capitalised) + 5;
                final int renderX = mouseX + 10;
                final int renderY = mouseY - 5;
                GlStateManager.func_179094_E();
                this.func_73729_b(renderX, renderY, 0, 0, fontLengthX, 16);
                this.func_73729_b(renderX + fontLengthX, renderY, 0, 16, 2, 16);
                this.field_146289_q.func_78276_b(capitalised, renderX + 4, renderY + 4, 9539985);
                GlStateManager.func_179121_F();
            }
            for (final Pair<Integer, Block> pair : this.blockList) {
                final Block block = (Block)integerBlockPair2.getRight();
                if (pair.getRight() == block && Objects.equals(pair.getLeft(), integerBlockPair2.getLeft())) {
                    ++frequency;
                }
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(guiLeft + 72), (float)(guiTop + 26), 0.0f);
        GlStateManager.func_179152_a(0.7f, 0.7f, 0.7f);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.abundancy") + ": " + frequency, 0, 0, 9539985);
        GlStateManager.func_179121_F();
        MekanismRenderer.resetColor();
        super.func_73863_a(mouseX, mouseY, partialTick);
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        this.blockList.clear();
    }
    
    public void calculate() {
        for (BlockPos p = new BlockPos(this.pos.x, 0, this.pos.z); p.func_177956_o() < this.pos.y; p = p.func_177984_a()) {
            final IBlockState state = this.worldObj.func_180495_p(p);
            final Block block = state.func_177230_c();
            final int metadata = block.func_176201_c(state);
            this.blockList.add((Pair<Integer, Block>)Pair.of((Object)metadata, (Object)block));
        }
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.upButton.field_146127_k) {
            ++this.currentLayer;
        }
        else if (guibutton.field_146127_k == this.downButton.field_146127_k) {
            --this.currentLayer;
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    protected void renderItem(@Nonnull final ItemStack stack, final int xAxis, final int yAxis) {
        if (!stack.func_190926_b()) {
            try {
                GlStateManager.func_179094_E();
                GlStateManager.func_179126_j();
                RenderHelper.func_74520_c();
                this.field_146296_j.func_180450_b(stack, xAxis, yAxis);
                RenderHelper.func_74518_a();
                GlStateManager.func_179097_i();
                GlStateManager.func_179121_F();
            }
            catch (final Exception e) {
                Mekanism.logger.error("Failed to render stack into gui: " + stack, (Throwable)e);
            }
        }
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiSeismicReader.png");
    }
}
