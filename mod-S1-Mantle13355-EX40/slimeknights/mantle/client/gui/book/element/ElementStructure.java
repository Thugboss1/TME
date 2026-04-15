// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.FontRenderer;
import slimeknights.mantle.client.gui.book.GuiBook;
import java.util.stream.IntStream;
import slimeknights.mantle.client.book.data.element.BlockData;
import slimeknights.mantle.client.book.StructureBlockAccess;
import slimeknights.mantle.client.book.StructureInfo;

public class ElementStructure extends SizedBookElement implements IButtonClickHandler
{
    public static final int BUTTON_ID_LAYER_UP = 0;
    public static final int BUTTON_ID_LAYER_DOWN = 1;
    public static final int BUTTON_ID_ANIMATE = 2;
    private float scale;
    private float xTranslate;
    private float yTranslate;
    private float w;
    private float h;
    boolean canTick;
    int tick;
    float rotX;
    float rotY;
    float rotZ;
    public StructureInfo structureData;
    StructureBlockAccess blockAccess;
    int[] lastClick;
    private int fullStructureSteps;
    private int lastX;
    private int lastY;
    
    public ElementStructure(final int x, final int y, final int width, final int height, final int[] size, final BlockData[] structure) {
        super(x, y, width, height);
        this.scale = 50.0f;
        this.xTranslate = 0.0f;
        this.yTranslate = 0.0f;
        this.w = 0.0f;
        this.h = 0.0f;
        this.canTick = false;
        this.tick = 0;
        this.rotX = 0.0f;
        this.rotY = 0.0f;
        this.rotZ = 0.0f;
        this.lastClick = null;
        this.fullStructureSteps = 5;
        if (size.length == 3) {
            this.scale = 100.0f / IntStream.of(size).max().getAsInt();
            final float sx = width / (float)GuiBook.PAGE_WIDTH;
            final float sy = height / (float)GuiBook.PAGE_HEIGHT;
            this.scale *= Math.min(sx, sy);
            this.xTranslate = (float)(x + width / 2);
            this.yTranslate = (float)(y + height / 2);
            this.w = size[0] * this.scale;
            this.h = size[1] * this.scale;
        }
        this.init(size, structure);
    }
    
    public void init(final int[] size, final BlockData[] data) {
        final int yOff = 0;
        this.structureData = new StructureInfo(size[0], size[1], size[2], data);
        this.blockAccess = new StructureBlockAccess(this.structureData);
        this.rotX = 25.0f;
        this.rotY = -45.0f;
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        if (this.lastClick != null) {
            if (Mouse.isButtonDown(0) || Mouse.isButtonDown(1)) {
                final int dx = mouseX - this.lastClick[0];
                final int dy = mouseY - this.lastClick[1];
                final float maxSpeed = 10.0f;
                final float changeX = Math.min(maxSpeed, dx / 10.0f);
                final float changeY = Math.min(maxSpeed, dy / 10.0f);
                this.rotY += changeX;
                this.rotX += changeY;
            }
            else {
                this.lastClick = null;
            }
        }
        if (this.canTick) {
            if (++this.tick % 20 == 0 && (this.structureData.canStep() || ++this.fullStructureSteps >= 5)) {
                this.structureData.step();
                this.fullStructureSteps = 0;
            }
        }
        else {
            this.structureData.reset();
            this.structureData.setShowLayer(9);
        }
        final int structureLength = this.structureData.structureLength;
        final int structureWidth = this.structureData.structureWidth;
        final int structureHeight = this.structureData.structureHeight;
        final int xHalf = structureWidth * 5 - structureLength * 5;
        final int yOffPartial = (structureHeight - 1) * 16 + structureWidth * 8 + structureLength * 8;
        int yOffTotal = Math.max(52, yOffPartial + 16);
        GlStateManager.func_179091_B();
        GlStateManager.func_179094_E();
        RenderHelper.func_74518_a();
        final int i = 0;
        final ItemStack highlighted = null;
        final BlockRendererDispatcher blockRender = Minecraft.func_71410_x().func_175602_ab();
        final float f = (float)Math.sqrt(structureHeight * structureHeight + structureWidth * structureWidth + structureLength * structureLength);
        yOffTotal = 10 + Math.max(10 + ((structureHeight > 1) ? 36 : 0), (int)(f * this.scale));
        GlStateManager.func_179109_b(this.xTranslate, this.yTranslate, (float)Math.max(structureHeight, Math.max(structureWidth, structureLength)));
        GlStateManager.func_179152_a(this.scale, -this.scale, 1.0f);
        GlStateManager.func_179114_b(this.rotX, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(this.rotY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(structureLength / -2.0f, structureHeight / -2.0f, structureWidth / -2.0f);
        GlStateManager.func_179140_f();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        if (structureWidth % 2 == 1) {}
        final int iterator = 0;
        this.mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        for (int h = 0; h < this.structureData.structureHeight; ++h) {
            for (int l = 0; l < this.structureData.structureLength; ++l) {
                for (int w = 0; w < this.structureData.structureWidth; ++w) {
                    final BlockPos pos = new BlockPos(l, h, w);
                    if (!this.blockAccess.func_175623_d(pos)) {
                        final IBlockState state = this.blockAccess.func_180495_p(pos);
                        final Tessellator tessellator = Tessellator.func_178181_a();
                        final BufferBuilder buffer = tessellator.func_178180_c();
                        buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
                        blockRender.func_175018_a(state, pos, (IBlockAccess)this.blockAccess, buffer);
                        tessellator.func_78381_a();
                    }
                }
            }
        }
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179147_l();
        RenderHelper.func_74518_a();
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        this.lastClick = new int[] { mouseX, mouseY };
    }
    
    @Override
    public void mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton) {
        final int dx = mouseX - this.lastX;
        final int dy = mouseX - this.lastY;
        final float maxSpeed = 1.0f;
        final float changeX = Math.min(maxSpeed, dx / 100.0f);
        final float changeY = Math.min(maxSpeed, dy / 100.0f);
    }
    
    @Override
    public void mouseReleased(final int mouseX, final int mouseY, final int clickedMouseButton) {
        super.mouseReleased(mouseX, mouseY, clickedMouseButton);
        this.lastClick = null;
    }
    
    @Override
    public void mouseDragged(final int clickX, final int clickY, final int mx, final int my, final int lastX, final int lastY, final int button) {
        final int dx = mx - lastX;
        final int dy = my - lastY;
        this.rotY += dx / 104.0f;
        this.rotX += dy / 100.0f;
    }
    
    public void changeActiveLayer(final int direction) {
    }
    
    @Override
    public boolean onButtonClick(final int buttonId, final ElementButton button) {
        switch (buttonId) {
            case 2: {
                this.canTick = !this.canTick;
                return true;
            }
            default: {
                return false;
            }
        }
    }
}
