// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui;

import java.io.IOException;
import org.lwjgl.input.Mouse;
import io.github.phantamanta44.threng.inventory.slot.IDisplayModeSlot;
import java.util.List;
import java.util.Arrays;
import io.github.phantamanta44.libnine.util.render.GuiUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import io.github.phantamanta44.threng.tile.TileBigAssemblerCore;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import io.github.phantamanta44.threng.ThrEngConfig;
import net.minecraft.client.resources.I18n;
import java.util.Iterator;
import io.github.phantamanta44.threng.util.ISearchable;
import net.minecraft.inventory.Slot;
import javax.annotation.Nullable;
import io.github.phantamanta44.threng.client.gui.component.GuiComponentPageNav;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;
import io.github.phantamanta44.threng.client.gui.component.GuiComponentSearchBar;
import io.github.phantamanta44.libnine.gui.L9Container;
import io.github.phantamanta44.threng.constant.ResConst;
import io.github.phantamanta44.threng.inventory.ContainerBigAssembler;
import io.github.phantamanta44.threng.util.ISearchHost;
import io.github.phantamanta44.threng.util.IPaginated;
import io.github.phantamanta44.libnine.client.gui.L9GuiContainer;

public class GuiBigAssembler extends L9GuiContainer implements IPaginated, ISearchHost
{
    private final ContainerBigAssembler cont;
    private int currentPage;
    
    public GuiBigAssembler(final ContainerBigAssembler cont) {
        super((L9Container)cont, ResConst.GUI_BIG_ASSEMBLER.getTexture(), 176, 217);
        this.currentPage = 0;
        this.cont = cont;
        for (int i = 1; i < cont.getPageCount(); ++i) {
            cont.getPage(i).setActive(false);
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addComponent((GuiComponent)new GuiComponentSearchBar(79, 4, 90, 12, this));
        this.addComponent((GuiComponent)new GuiComponentPageNav(108, 93, this));
    }
    
    public int getPageCount() {
        return this.cont.getPageCount();
    }
    
    public int getCurrentPage() {
        return this.currentPage;
    }
    
    public void setPage(final int pageNum) {
        this.cont.getPage(this.currentPage).setActive(false);
        this.currentPage = pageNum;
        this.cont.getPage(this.currentPage).setActive(true);
    }
    
    public void setSearchQuery(@Nullable final String query) {
        for (final Slot slot : this.cont.field_75151_b) {
            if (slot instanceof ISearchable) {
                ((ISearchable)slot).updateSearchQuery(query);
            }
        }
    }
    
    public void drawForeground(final float partialTicks, final int mX, final int mY) {
        super.drawForeground(partialTicks, mX, mY);
        this.drawContainerName(I18n.func_135052_a("threng.container.big_assembler", new Object[0]));
        final TileBigAssemblerCore tile = this.cont.getAssemblerCore();
        final int work = tile.getWork();
        if (work > 0) {
            ResConst.GUI_BIG_ASSEMBLER_PROGRESS.drawPartial(36, 113, 0.0f, 0.0f, work / (float)tile.getWorkPerJob(), 1.0f);
        }
        final int jobCount = tile.getJobCount();
        if (jobCount > 0) {
            ResConst.GUI_BIG_ASSEMBLER_QUEUE.drawPartial(58, 94, 0.0f, 1.0f - jobCount / (float)ThrEngConfig.massAssembler.jobQueueSize, 1.0f, 1.0f);
        }
        final int cpuCount = tile.getCpuCount();
        if (cpuCount > 0) {
            final int maxEffectiveCpus = tile.getMaxEffectiveCpus();
            float cpuBar;
            if (cpuCount >= maxEffectiveCpus) {
                cpuBar = 1.0f;
            }
            else {
                cpuBar = (float)(Math.log1p(cpuCount) / Math.log1p(maxEffectiveCpus));
            }
            ResConst.GUI_BIG_ASSEMBLER_CPUS.drawPartial(64, 94, 0.0f, 1.0f - cpuBar, 1.0f, 1.0f);
        }
        final TileBigAssemblerCore.IAssemblyJob job = tile.getActiveJob();
        if (job != null) {
            final int index = job.getJobIndex();
            final IItemHandler craftBuf = tile.getCraftingBuffer();
            this.field_73735_i = 100.0f;
            this.field_146296_j.field_77023_b = 100.0f;
            RenderHelper.func_74520_c();
            GlStateManager.func_179094_E();
            GlStateManager.func_179139_a(0.5, 0.5, 0.5);
            for (int row = 0; row < 3; ++row) {
                for (int col = 0; col < 3; ++col) {
                    this.drawStack(craftBuf.getStackInSlot(index * 9 + row * 3 + col), 15 + col * 18, 187 + row * 18);
                }
            }
            GlStateManager.func_179121_F();
            this.drawStack(job.getResult(), 36, 94);
            RenderHelper.func_74518_a();
            this.field_146296_j.field_77023_b = 0.0f;
            this.field_73735_i = 0.0f;
        }
        this.field_146289_q.func_78276_b(I18n.func_135052_a("threng.misc.tooltip.page_num", new Object[] { this.currentPage + 1, this.getPageCount() }), 108, 108, 4210752);
    }
    
    private void drawStack(final ItemStack stack, final int x, final int y) {
        this.field_146296_j.func_184391_a((EntityLivingBase)this.field_146297_k.field_71439_g, stack, x, y);
        this.field_146296_j.func_180453_a(this.field_146289_q, stack, x, y, (String)null);
    }
    
    public void drawOverlay(final float partialTicks, final int mX, final int mY) {
        final TileBigAssemblerCore tile = this.cont.getAssemblerCore();
        if (GuiUtils.isMouseOver(35, 112, 18, 4, mX, mY)) {
            this.drawTooltip(I18n.func_135052_a("threng.misc.tooltip.work_fraction", new Object[] { tile.getWork(), tile.getWorkPerJob() }), mX, mY);
        }
        else if (GuiUtils.isMouseOver(57, 93, 5, 27, mX, mY)) {
            this.drawTooltip(I18n.func_135052_a("threng.misc.tooltip.job_count", new Object[] { tile.getJobCount(), ThrEngConfig.massAssembler.jobQueueSize }), mX, mY);
        }
        else if (GuiUtils.isMouseOver(63, 93, 5, 27, mX, mY)) {
            this.drawTooltip((List)Arrays.asList(I18n.func_135052_a("threng.misc.tooltip.cpu_count", new Object[] { tile.getCpuCount() }), I18n.func_135052_a("threng.misc.tooltip.work_rate", new Object[] { tile.getWorkRate() })), mX, mY);
        }
    }
    
    public void func_146977_a(final Slot slot) {
        if (slot instanceof IDisplayModeSlot) {
            ((IDisplayModeSlot)slot).prepareDisplayMode();
        }
        super.func_146977_a(slot);
        if (slot instanceof ISearchable && !((ISearchable)slot).matchesQuery()) {
            GlStateManager.func_179097_i();
            GlStateManager.func_179140_f();
            func_73734_a(slot.field_75223_e, slot.field_75221_f, slot.field_75223_e + 16, slot.field_75221_f + 16, 2130706432);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int scroll = Mouse.getEventDWheel();
        if (scroll < 0) {
            if (this.currentPage < this.cont.getPageCount() - 1) {
                this.setPage(this.currentPage + 1);
            }
        }
        else if (scroll > 0 && this.currentPage > 0) {
            this.setPage(this.currentPage - 1);
        }
    }
}
