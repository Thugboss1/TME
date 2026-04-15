// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import forestry.api.gui.events.GuiEvent;
import java.util.stream.IntStream;
import forestry.book.data.structure.BlockData;
import javax.annotation.Nullable;
import forestry.book.data.structure.StructureBlockAccess;
import forestry.book.data.structure.StructureInfo;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.elements.GuiElement;

@SideOnly(Side.CLIENT)
public class MultiblockElement extends GuiElement
{
    private float scale;
    private float xTranslate;
    private float yTranslate;
    private boolean canTick;
    private int tick;
    private float rotX;
    private float rotY;
    private StructureInfo structureData;
    private StructureBlockAccess blockAccess;
    @Nullable
    private int[] lastClick;
    private int fullStructureSteps;
    
    public MultiblockElement(final int x, final int y, final int width, final int height, final int[] size, final BlockData[] structure) {
        super(x, y, width, height);
        this.scale = 50.0f;
        this.xTranslate = 0.0f;
        this.yTranslate = 0.0f;
        this.canTick = false;
        this.tick = 0;
        this.lastClick = null;
        this.fullStructureSteps = 5;
        if (size.length == 3) {
            this.scale = 100.0f / IntStream.of(size).max().getAsInt();
            final float sx = width / 108.0f;
            final float sy = height / 155.0f;
            this.scale *= Math.min(sx, sy);
            this.xTranslate = x + width / 2.0f;
            this.yTranslate = y + height / 2.0f;
        }
        this.structureData = new StructureInfo(size[0], size[1], size[2], structure);
        this.blockAccess = new StructureBlockAccess(this.structureData);
        this.rotX = 25.0f;
        this.rotY = -45.0f;
        this.addSelfEventHandler(GuiEvent.DownEvent.class, event -> this.lastClick = new int[] { event.getX(), event.getY() });
        this.addSelfEventHandler(GuiEvent.UpEvent.class, event -> this.lastClick = null);
    }
    
    public boolean canMouseOver() {
        return true;
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        if (this.lastClick != null) {
            if (Mouse.isButtonDown(0) || Mouse.isButtonDown(1)) {
                final int dx = mouseX - this.lastClick[0];
                final int dy = mouseY - this.lastClick[1];
                final float maxSpeed = 10.0f;
                final float changeY = Math.min(maxSpeed, dx / 10.0f);
                final float changeX = Math.min(maxSpeed, dy / 10.0f);
                this.rotY += changeY;
                this.rotX += changeX;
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
        GlStateManager.func_179091_B();
        GlStateManager.func_179094_E();
        RenderHelper.func_74518_a();
        final BlockRendererDispatcher blockRender = Minecraft.func_71410_x().func_175602_ab();
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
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
        textureManager.func_110577_a(TextureMap.field_110575_b);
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
}
