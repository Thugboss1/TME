// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Blocks;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.util.text.TextFormatting;
import blusunrize.lib.manual.ManualUtils;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import blusunrize.lib.manual.gui.GuiButtonManualNavigation;
import net.minecraft.client.gui.GuiButton;
import blusunrize.lib.manual.gui.GuiManual;
import blusunrize.lib.manual.ManualInstance;
import java.util.List;
import blusunrize.lib.manual.ManualPages;

public class ManualPageMultiblock extends ManualPages
{
    MultiblockHandler.IMultiblock multiblock;
    boolean canTick;
    boolean showCompleted;
    int tick;
    float scale;
    float transX;
    float transY;
    float rotX;
    float rotY;
    List<String> componentTooltip;
    MultiblockRenderInfo renderInfo;
    MultiblockBlockAccess blockAccess;
    
    public ManualPageMultiblock(final ManualInstance manual, final String text, final MultiblockHandler.IMultiblock multiblock) {
        super(manual, text);
        this.canTick = true;
        this.showCompleted = false;
        this.tick = 0;
        this.scale = 50.0f;
        this.transX = 0.0f;
        this.transY = 0.0f;
        this.rotX = 0.0f;
        this.rotY = 0.0f;
        this.multiblock = multiblock;
        if (multiblock.getStructureManual() != null) {}
    }
    
    @Override
    public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
        int yOff = 0;
        if (this.multiblock.getStructureManual() != null) {
            this.renderInfo = new MultiblockRenderInfo(this.multiblock);
            this.blockAccess = new MultiblockBlockAccess(this.renderInfo);
            this.transX = (float)(x + 60 + this.renderInfo.structureWidth / 2);
            this.transY = y + 35 + (float)Math.sqrt(this.renderInfo.structureHeight * this.renderInfo.structureHeight + this.renderInfo.structureWidth * this.renderInfo.structureWidth + this.renderInfo.structureLength * this.renderInfo.structureLength) / 2.0f;
            this.rotX = 25.0f;
            this.rotY = -45.0f;
            this.scale = this.multiblock.getManualScale();
            final boolean canRenderFormed = this.multiblock.canRenderFormedStructure();
            yOff = (int)(this.transY + this.scale * Math.sqrt(this.renderInfo.structureHeight * this.renderInfo.structureHeight + this.renderInfo.structureWidth * this.renderInfo.structureWidth + this.renderInfo.structureLength * this.renderInfo.structureLength) / 2.0);
            pageButtons.add(new GuiButtonManualNavigation(gui, 100, x + 4, (int)this.transY - (canRenderFormed ? 11 : 5), 10, 10, 4));
            if (canRenderFormed) {
                pageButtons.add(new GuiButtonManualNavigation(gui, 103, x + 4, (int)this.transY + 1, 10, 10, 6));
            }
            if (this.renderInfo.structureHeight > 1) {
                pageButtons.add(new GuiButtonManualNavigation(gui, 101, x + 4, (int)this.transY - (canRenderFormed ? 14 : 8) - 16, 10, 16, 3));
                pageButtons.add(new GuiButtonManualNavigation(gui, 102, x + 4, (int)this.transY + (canRenderFormed ? 14 : 8), 10, 16, 2));
            }
        }
        final IngredientStack[] totalMaterials = this.multiblock.getTotalMaterials();
        if (totalMaterials != null) {
            (this.componentTooltip = new ArrayList<String>()).add(I18n.func_135052_a("desc.immersiveengineering.info.reqMaterial", new Object[0]));
            int maxOff = 1;
            boolean hasAnyItems = false;
            final boolean[] hasItems = new boolean[totalMaterials.length];
            for (int ss = 0; ss < totalMaterials.length; ++ss) {
                if (totalMaterials[ss] != null) {
                    final IngredientStack req = totalMaterials[ss];
                    int reqSize = req.inputSize;
                    for (int slot = 0; slot < ManualUtils.mc().field_71439_g.field_71071_by.func_70302_i_(); ++slot) {
                        final ItemStack inSlot = ManualUtils.mc().field_71439_g.field_71071_by.func_70301_a(slot);
                        if (!inSlot.func_190926_b() && req.matchesItemStackIgnoringSize(inSlot) && (reqSize -= inSlot.func_190916_E()) <= 0) {
                            break;
                        }
                    }
                    if (reqSize <= 0) {
                        hasItems[ss] = true;
                        if (!hasAnyItems) {
                            hasAnyItems = true;
                        }
                    }
                    maxOff = Math.max(maxOff, ("" + req.inputSize).length());
                }
            }
            for (int ss = 0; ss < totalMaterials.length; ++ss) {
                if (totalMaterials[ss] != null) {
                    final IngredientStack req = totalMaterials[ss];
                    final int indent = maxOff - ("" + req.inputSize).length();
                    String sIndent = "";
                    if (indent > 0) {
                        for (int ii = 0; ii < indent; ++ii) {
                            sIndent += "0";
                        }
                    }
                    String s = hasItems[ss] ? (TextFormatting.GREEN + TextFormatting.BOLD.toString() + "\u2713" + TextFormatting.RESET + " ") : (hasAnyItems ? "   " : "");
                    s = s + TextFormatting.GRAY + sIndent + req.inputSize + "x " + TextFormatting.RESET;
                    final ItemStack example = req.getExampleStack();
                    if (!example.func_190926_b()) {
                        s = s + example.func_77953_t().field_77937_e + example.func_82833_r();
                    }
                    else {
                        s += "???";
                    }
                    this.componentTooltip.add(s);
                }
            }
        }
        super.initPage(gui, x, yOff, pageButtons);
    }
    
    @Override
    public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
        boolean openBuffer = false;
        final int stackDepth = GL11.glGetInteger(2979);
        try {
            if (this.multiblock.getStructureManual() != null) {
                if (this.canTick) {
                    if (++this.tick % 20 == 0) {
                        this.renderInfo.step();
                    }
                }
                final int structureLength = this.renderInfo.structureLength;
                final int structureWidth = this.renderInfo.structureWidth;
                final int structureHeight = this.renderInfo.structureHeight;
                final int yOffTotal = (int)(this.transY - y + this.scale * Math.sqrt(this.renderInfo.structureHeight * this.renderInfo.structureHeight + this.renderInfo.structureWidth * this.renderInfo.structureWidth + this.renderInfo.structureLength * this.renderInfo.structureLength) / 2.0);
                GlStateManager.func_179091_B();
                GlStateManager.func_179094_E();
                RenderHelper.func_74518_a();
                final int i = 0;
                final ItemStack highlighted = ItemStack.field_190927_a;
                final BlockRendererDispatcher blockRender = Minecraft.func_71410_x().func_175602_ab();
                final float f = (float)Math.sqrt(structureHeight * structureHeight + structureWidth * structureWidth + structureLength * structureLength);
                GlStateManager.func_179109_b(this.transX, this.transY, (float)Math.max(structureHeight, Math.max(structureWidth, structureLength)));
                GlStateManager.func_179152_a(this.scale, -this.scale, 1.0f);
                GlStateManager.func_179114_b(this.rotX, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f + this.rotY, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(structureLength / -2.0f, structureHeight / -2.0f, structureWidth / -2.0f);
                GlStateManager.func_179140_f();
                if (Minecraft.func_71379_u()) {
                    GlStateManager.func_179103_j(7425);
                }
                else {
                    GlStateManager.func_179103_j(7424);
                }
                gui.field_146297_k.func_110434_K().func_110577_a(TextureMap.field_110575_b);
                int idx = 0;
                if (this.showCompleted && this.multiblock.canRenderFormedStructure()) {
                    this.multiblock.renderFormedStructure();
                }
                else {
                    for (int h = 0; h < structureHeight; ++h) {
                        for (int l = 0; l < structureLength; ++l) {
                            for (int w = 0; w < structureWidth; ++w) {
                                final BlockPos pos = new BlockPos(l, h, w);
                                if (!this.blockAccess.func_175623_d(pos)) {
                                    GlStateManager.func_179109_b((float)l, (float)h, (float)w);
                                    final boolean b = this.multiblock.overwriteBlockRender(this.renderInfo.data[h][l][w], idx++);
                                    GlStateManager.func_179109_b((float)(-l), (float)(-h), (float)(-w));
                                    if (!b) {
                                        final IBlockState state = this.blockAccess.func_180495_p(pos);
                                        final Tessellator tessellator = Tessellator.func_178181_a();
                                        final BufferBuilder buffer = tessellator.func_178180_c();
                                        buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
                                        openBuffer = true;
                                        blockRender.func_175018_a(state, pos, (IBlockAccess)this.blockAccess, buffer);
                                        tessellator.func_78381_a();
                                        openBuffer = false;
                                    }
                                }
                            }
                        }
                    }
                }
                GlStateManager.func_179121_F();
                RenderHelper.func_74518_a();
                GlStateManager.func_179101_C();
                GlStateManager.func_179147_l();
                RenderHelper.func_74518_a();
                this.manual.fontRenderer.func_78264_a(true);
                if (this.localizedText != null && !this.localizedText.isEmpty()) {
                    this.manual.fontRenderer.func_78279_b(this.localizedText, x, y + yOffTotal, 120, this.manual.getTextColour());
                }
                this.manual.fontRenderer.func_78264_a(false);
                if (this.componentTooltip != null) {
                    this.manual.fontRenderer.func_175065_a("?", (float)(x + 116), (float)(y + yOffTotal / 2 - 4), this.manual.getTextColour(), false);
                    if (mx >= x + 116 && mx < x + 122 && my >= y + yOffTotal / 2 - 4 && my < y + yOffTotal / 2 + 4) {
                        gui.drawHoveringText(this.componentTooltip, mx, my, this.manual.fontRenderer);
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        if (openBuffer) {
            try {
                Tessellator.func_178181_a().func_78381_a();
            }
            catch (final Exception ex) {}
        }
        for (int newStackDepth = GL11.glGetInteger(2979); newStackDepth > stackDepth; --newStackDepth) {
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public void mouseDragged(final int x, final int y, final int clickX, final int clickY, final int mx, final int my, final int lastX, final int lastY, final int button) {
        if (clickX >= 40 && clickX < 144 && mx >= 20 && mx < 164 && clickY >= 30 && clickY < 130 && my >= 30 && my < 180) {
            final int dx = mx - lastX;
            final int dy = my - lastY;
            this.rotY += dx / 104.0f * 80.0f;
            this.rotX += dy / 100.0f * 80.0f;
        }
    }
    
    @Override
    public void buttonPressed(final GuiManual gui, final GuiButton button) {
        if (button.field_146127_k == 100) {
            this.canTick = !this.canTick;
            ((GuiButtonManualNavigation)button).type = ((((GuiButtonManualNavigation)button).type == 4) ? 5 : 4);
        }
        else if (button.field_146127_k == 101) {
            this.renderInfo.setShowLayer(Math.min(this.renderInfo.showLayer + 1, this.renderInfo.structureHeight - 1));
        }
        else if (button.field_146127_k == 102) {
            this.renderInfo.setShowLayer(Math.max(this.renderInfo.showLayer - 1, -1));
        }
        else if (button.field_146127_k == 103) {
            this.showCompleted = !this.showCompleted;
        }
        super.buttonPressed(gui, button);
    }
    
    @Override
    public boolean listForSearch(final String searchTag) {
        return false;
    }
    
    static class MultiblockBlockAccess implements IBlockAccess
    {
        private final MultiblockRenderInfo data;
        private final IBlockState[][][] structure;
        
        public MultiblockBlockAccess(final MultiblockRenderInfo data) {
            this.data = data;
            final int[] index = { 0 };
            this.structure = Arrays.stream(data.data).map(layer -> Arrays.stream(layer).map(row -> Arrays.stream(row).map(itemstack -> this.convert(index[0]++, itemstack)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(new IBlockState[0])).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(new IBlockState[0][])).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(new IBlockState[0][][]);
        }
        
        private IBlockState convert(final int index, final ItemStack itemstack) {
            if (itemstack == null) {
                return Blocks.field_150350_a.func_176223_P();
            }
            final IBlockState state = this.data.multiblock.getBlockstateFromStack(index, itemstack);
            if (state != null) {
                return state;
            }
            return Blocks.field_150350_a.func_176223_P();
        }
        
        @Nullable
        public TileEntity func_175625_s(final BlockPos pos) {
            return null;
        }
        
        public int func_175626_b(final BlockPos pos, final int lightValue) {
            return 15728880;
        }
        
        public IBlockState func_180495_p(final BlockPos pos) {
            final int x = pos.func_177958_n();
            final int y = pos.func_177956_o();
            final int z = pos.func_177952_p();
            if (y >= 0 && y < this.structure.length && x >= 0 && x < this.structure[y].length && z >= 0 && z < this.structure[y][x].length) {
                final int index = y * (this.data.structureLength * this.data.structureWidth) + x * this.data.structureWidth + z;
                if (index <= this.data.getLimiter()) {
                    return this.structure[y][x][z];
                }
            }
            return Blocks.field_150350_a.func_176223_P();
        }
        
        public boolean func_175623_d(final BlockPos pos) {
            return this.func_180495_p(pos).func_177230_c() == Blocks.field_150350_a;
        }
        
        public Biome func_180494_b(final BlockPos pos) {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            if (world != null) {
                return world.func_180494_b(pos);
            }
            return Biomes.field_150583_P;
        }
        
        public int func_175627_a(final BlockPos pos, final EnumFacing direction) {
            return 0;
        }
        
        public WorldType func_175624_G() {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            if (world != null) {
                return world.func_175624_G();
            }
            return WorldType.field_77137_b;
        }
        
        public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _default) {
            return false;
        }
    }
    
    static class MultiblockRenderInfo
    {
        public MultiblockHandler.IMultiblock multiblock;
        public ItemStack[][][] data;
        public int blockCount;
        public int[] countPerLevel;
        public int structureHeight;
        public int structureLength;
        public int structureWidth;
        public int showLayer;
        private int blockIndex;
        private int maxBlockIndex;
        
        public MultiblockRenderInfo(final MultiblockHandler.IMultiblock multiblock) {
            this.blockCount = 0;
            this.structureHeight = 0;
            this.structureLength = 0;
            this.structureWidth = 0;
            this.showLayer = -1;
            this.blockIndex = -1;
            this.multiblock = multiblock;
            this.init(multiblock.getStructureManual());
            final int n = this.structureHeight * this.structureLength * this.structureWidth;
            this.blockIndex = n;
            this.maxBlockIndex = n;
        }
        
        public void init(final ItemStack[][][] structure) {
            this.data = structure;
            this.structureHeight = structure.length;
            this.structureWidth = 0;
            this.structureLength = 0;
            this.countPerLevel = new int[this.structureHeight];
            this.blockCount = 0;
            for (int h = 0; h < structure.length; ++h) {
                if (structure[h].length > this.structureLength) {
                    this.structureLength = structure[h].length;
                }
                int perLvl = 0;
                for (int l = 0; l < structure[h].length; ++l) {
                    if (structure[h][l].length > this.structureWidth) {
                        this.structureWidth = structure[h][l].length;
                    }
                    for (final ItemStack ss : structure[h][l]) {
                        if (ss != null && !ss.func_190926_b()) {
                            ++perLvl;
                        }
                    }
                }
                this.countPerLevel[h] = perLvl;
                this.blockCount += perLvl;
            }
        }
        
        public void setShowLayer(final int layer) {
            this.showLayer = layer;
            if (layer < 0) {
                this.reset();
            }
            else {
                this.blockIndex = (layer + 1) * (this.structureLength * this.structureWidth) - 1;
            }
        }
        
        public void reset() {
            this.blockIndex = this.maxBlockIndex;
        }
        
        public void step() {
            final int start = this.blockIndex;
            do {
                if (++this.blockIndex >= this.maxBlockIndex) {
                    this.blockIndex = 0;
                }
            } while (this.isEmpty(this.blockIndex) && this.blockIndex != start);
        }
        
        private boolean isEmpty(final int index) {
            final int y = index / (this.structureLength * this.structureWidth);
            final int r = index % (this.structureLength * this.structureWidth);
            final int x = r / this.structureWidth;
            final int z = r % this.structureWidth;
            final ItemStack stack = this.data[y][x][z];
            return stack == null || stack.func_190926_b();
        }
        
        public int getLimiter() {
            return this.blockIndex;
        }
    }
}
