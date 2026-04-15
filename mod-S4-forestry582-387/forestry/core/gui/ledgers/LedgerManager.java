// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.ledgers;

import forestry.core.gui.tooltips.IToolTipProvider;
import forestry.core.gui.IGuiSizable;
import forestry.core.gui.GuiUtil;
import forestry.core.gui.tooltips.ToolTip;
import java.util.Collection;
import forestry.api.core.IErrorState;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Rectangle;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.core.config.SessionVars;
import forestry.core.errors.FakeErrorSource;
import java.util.ArrayList;
import forestry.core.gui.GuiForestry;
import forestry.api.core.IErrorSource;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class LedgerManager
{
    private final List<Ledger> ledgers;
    private final List<ErrorLedger> errorLedgers;
    private IErrorSource errorSource;
    private int maxWidth;
    public final GuiForestry gui;
    
    public LedgerManager(final GuiForestry gui) {
        this.ledgers = new ArrayList<Ledger>();
        this.errorLedgers = new ArrayList<ErrorLedger>();
        this.gui = gui;
        this.errorSource = FakeErrorSource.instance;
    }
    
    public void setMaxWidth(final int maxWidth) {
        this.maxWidth = maxWidth;
    }
    
    public void add(final IErrorSource errorSource) {
        this.errorSource = errorSource;
        for (int maxErrorLedgerCount = (this.gui.getSizeY() - 10) / 24, i = 0; i < maxErrorLedgerCount; ++i) {
            this.errorLedgers.add(new ErrorLedger(this));
        }
    }
    
    public void clear() {
        this.ledgers.clear();
    }
    
    public void add(final Ledger ledger) {
        this.ledgers.add(ledger);
        if (SessionVars.getOpenedLedger() != null && ledger.getClass().equals(SessionVars.getOpenedLedger())) {
            ledger.setFullyOpen();
        }
    }
    
    public void onGuiClosed() {
        for (final Ledger ledger : this.ledgers) {
            ledger.onGuiClosed();
        }
    }
    
    public void insert(final Ledger ledger) {
        this.ledgers.add(this.ledgers.size() - 1, ledger);
    }
    
    @Nullable
    private Ledger getAtPosition(final int mX, final int mY) {
        if (!this.ledgers.isEmpty()) {
            final int xShift = this.gui.getGuiLeft() + this.gui.getSizeX();
            int yShift = this.gui.getGuiTop() + 8;
            for (final Ledger ledger : this.ledgers) {
                if (!ledger.isVisible()) {
                    continue;
                }
                ledger.currentShiftX = xShift;
                ledger.currentShiftY = yShift;
                if (ledger.intersects(mX, mY)) {
                    return ledger;
                }
                yShift += ledger.getHeight();
            }
        }
        final int xShiftError = this.gui.getGuiLeft();
        int yShiftError = this.gui.getGuiTop() + 8;
        for (final ErrorLedger errorLedger : this.errorLedgers) {
            if (!errorLedger.isVisible()) {
                continue;
            }
            errorLedger.currentShiftX = xShiftError - errorLedger.getWidth();
            errorLedger.currentShiftY = yShiftError;
            if (errorLedger.intersects(mX, mY)) {
                return errorLedger;
            }
            yShiftError += errorLedger.getHeight();
        }
        return null;
    }
    
    public List<Rectangle> getLedgerAreas() {
        final List<Rectangle> areas = new ArrayList<Rectangle>();
        for (final Ledger ledger : this.ledgers) {
            if (ledger.isVisible()) {
                final Rectangle area = ledger.getArea();
                areas.add(area);
            }
        }
        return areas;
    }
    
    public void drawLedgers() {
        int yPos = 8;
        for (final Ledger ledger : this.ledgers) {
            ledger.update();
            if (!ledger.isVisible()) {
                continue;
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            ledger.setPosition(this.gui.getSizeX(), yPos);
            ledger.draw();
            yPos += ledger.getHeight();
        }
        final List<IErrorState> errorStates = new ArrayList<IErrorState>((Collection<? extends IErrorState>)this.errorSource.getErrorStates());
        yPos = 8;
        int index = 0;
        for (final ErrorLedger errorLedger : this.errorLedgers) {
            if (index >= errorStates.size()) {
                errorLedger.setState(null);
            }
            else {
                final IErrorState errorState = errorStates.get(index++);
                errorLedger.setState(errorState);
                errorLedger.update();
                if (!errorLedger.isVisible()) {
                    continue;
                }
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                errorLedger.draw(-errorLedger.getWidth(), yPos);
                yPos += errorLedger.getHeight();
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void drawTooltips(final int mouseX, final int mouseY) {
        final Ledger ledger = this.getAtPosition(mouseX, mouseY);
        if (ledger != null) {
            final ToolTip toolTip = new ToolTip();
            toolTip.add(ledger.getTooltip());
            GuiUtil.drawToolTips(this.gui, null, toolTip, mouseX, mouseY);
        }
    }
    
    public void handleMouseClicked(final int x, final int y, final int mouseButton) {
        if (mouseButton == 0) {
            final Ledger ledger = this.getAtPosition(x, y);
            if (ledger != null && !ledger.handleMouseClicked(x, y, mouseButton)) {
                List<? extends Ledger> toggleLedgers;
                if (this.ledgers.contains(ledger)) {
                    toggleLedgers = this.ledgers;
                }
                else {
                    toggleLedgers = this.errorLedgers;
                }
                for (final Ledger other : toggleLedgers) {
                    if (other != ledger && other.isOpen()) {
                        other.toggleOpen();
                    }
                }
                ledger.toggleOpen();
            }
        }
    }
    
    public boolean hasOpenedLedger() {
        for (final Ledger ledger : this.ledgers) {
            if (ledger.isOpen()) {
                return true;
            }
        }
        return false;
    }
    
    public int getMaxWidth() {
        return this.maxWidth;
    }
}
