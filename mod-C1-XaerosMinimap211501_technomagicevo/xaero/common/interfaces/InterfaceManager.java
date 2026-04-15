// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces;

import java.util.Iterator;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.gui.GuiButton;
import xaero.common.gui.GuiEditMode;
import xaero.common.minimap.MinimapInterface;
import xaero.common.interfaces.pushbox.IBossHealthPushBox;
import xaero.common.interfaces.pushbox.IPotionEffectsPushBox;
import com.google.common.collect.Lists;
import xaero.common.interfaces.pushbox.BossHealthShiftPushBox;
import xaero.common.interfaces.pushbox.BossHealthPushBox;
import xaero.common.interfaces.pushbox.PotionEffectsShiftPushBox;
import xaero.common.interfaces.pushbox.PotionEffectsPushBox;
import xaero.common.interfaces.pushbox.PushBox;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;

public class InterfaceManager
{
    private IXaeroMinimap modMain;
    private Minecraft mc;
    private ArrayList<Preset> presets;
    private ArrayList<Interface> list;
    public ArrayList<PushBox> pushBoxes;
    private int actionTimer;
    private int selectedId;
    private int draggingId;
    private int draggingOffX;
    private int draggingOffY;
    private long lastFlip;
    public PotionEffectsPushBox normalPotionEffectsPushBox;
    public PotionEffectsShiftPushBox shiftPotionEffectsPushBox;
    private BossHealthPushBox normalBossHealthPushBox;
    private BossHealthShiftPushBox shiftBossHealthPushBox;
    
    public InterfaceManager(final IXaeroMinimap modMain, final IInterfaceLoader loader) {
        this.modMain = modMain;
        this.presets = new ArrayList<Preset>();
        this.list = new ArrayList<Interface>();
        this.mc = Minecraft.func_71410_x();
        this.selectedId = -1;
        this.draggingId = -1;
        this.normalPotionEffectsPushBox = new PotionEffectsPushBox();
        this.shiftPotionEffectsPushBox = new PotionEffectsShiftPushBox();
        this.normalBossHealthPushBox = new BossHealthPushBox();
        this.shiftBossHealthPushBox = new BossHealthShiftPushBox();
        this.pushBoxes = Lists.newArrayList((Object[])new PushBox[] { this.normalPotionEffectsPushBox, this.shiftPotionEffectsPushBox, this.normalBossHealthPushBox, this.shiftBossHealthPushBox });
        loader.loadPresets(this);
        loader.load(modMain, this);
    }
    
    public IPotionEffectsPushBox getPotionEffectPushBox() {
        final int boxType = this.modMain.getSettings().potionEffectPushBox;
        return (boxType == 0) ? null : ((boxType == 2) ? this.shiftPotionEffectsPushBox : this.normalPotionEffectsPushBox);
    }
    
    public IBossHealthPushBox getBossHealthPushBox() {
        final int boxType = this.modMain.getSettings().bossHealthPushBox;
        return (boxType == 0) ? null : ((boxType == 2) ? this.shiftBossHealthPushBox : this.normalBossHealthPushBox);
    }
    
    public MinimapInterface getMinimapInterface() {
        return this.list.get(4);
    }
    
    public boolean overAButton(final int mouseX, final int mouseY) {
        if (this.mc.field_71462_r instanceof GuiEditMode) {
            for (int k = 0; k < ((GuiEditMode)this.mc.field_71462_r).getButtons().size(); ++k) {
                final GuiButton b = ((GuiEditMode)this.mc.field_71462_r).getButtons().get(k);
                if (mouseX >= b.field_146128_h && mouseY >= b.field_146129_i && mouseX < b.field_146128_h + 150 && mouseY < b.field_146129_i + 20) {
                    return true;
                }
            }
        }
        return false;
    }
    
    protected void updateBlinkingOverridable() {
    }
    
    public void updateInterfaces(final XaeroMinimapSession minimapSession, final int mouseX, final int mouseY, final int width, final int height, final double scale) {
        final GuiScreen screen = (GuiScreen)this.modMain.getEvents().getLastGuiOpen();
        if (this.actionTimer <= 0) {
            this.updateBlinkingOverridable();
            if (screen instanceof GuiEditMode) {
                if (Mouse.isButtonDown(1)) {
                    this.selectedId = -1;
                }
                int i = this.getInterfaceId(minimapSession, mouseX, mouseY, width, height, scale);
                if (i == -1) {
                    i = this.selectedId;
                }
                if (i != -1) {
                    if (Mouse.isButtonDown(0) && this.draggingId == -1) {
                        this.draggingId = i;
                        this.selectedId = i;
                        this.draggingOffX = this.list.get(i).getX() - mouseX;
                        this.draggingOffY = this.list.get(i).getY() - mouseY;
                    }
                    else if (!Mouse.isButtonDown(0) && this.draggingId != -1) {
                        this.draggingId = -1;
                        this.draggingOffX = 0;
                        this.draggingOffY = 0;
                    }
                    if (this.selectedId != -1) {
                        i = this.selectedId;
                    }
                    if (Keyboard.isKeyDown(33) && System.currentTimeMillis() - this.lastFlip > 300L) {
                        this.lastFlip = System.currentTimeMillis();
                        this.list.get(i).setFlipped(!this.list.get(i).isFlipped());
                    }
                    if (Keyboard.isKeyDown(46) && System.currentTimeMillis() - this.lastFlip > 300L) {
                        this.lastFlip = System.currentTimeMillis();
                        this.list.get(i).setCentered(!this.list.get(i).isCentered());
                    }
                    if (Keyboard.isKeyDown(31)) {
                        this.selectedId = -1;
                        this.draggingId = -1;
                        this.modMain.getGuiHelper().openInterfaceSettings(i);
                    }
                }
                if (this.draggingId != -1) {
                    final Interface dragged = this.list.get(this.draggingId);
                    if (!dragged.isCentered()) {
                        dragged.setActualx(mouseX + this.draggingOffX);
                        if (dragged.isFromRight()) {
                            dragged.setActualx(width - dragged.getActualx());
                        }
                    }
                    int centerX = dragged.getActualx() + dragged.getW() / 2 * (dragged.isFromRight() ? -1 : 1);
                    if (dragged.isFromRight() && (width & 0x1) == 0x0) {
                        ++centerX;
                    }
                    if (centerX > width / 2) {
                        dragged.setFromRight(!dragged.isFromRight());
                        dragged.setActualx(width - dragged.getActualx());
                    }
                    dragged.setActualy(mouseY + this.draggingOffY);
                    if (dragged.isFromBottom()) {
                        dragged.setActualy(height - dragged.getActualy());
                    }
                    int centerY = dragged.getActualy() + dragged.getH() / 2 * (dragged.isFromBottom() ? -1 : 1);
                    if (dragged.isFromBottom() && (height & 0x1) == 0x0) {
                        ++centerY;
                    }
                    if (centerY > height / 2) {
                        dragged.setFromBottom(!dragged.isFromBottom());
                        dragged.setActualy(height - dragged.getActualy());
                    }
                }
            }
        }
        else {
            --this.actionTimer;
        }
        for (final Interface j : this.list) {
            final InterfaceInstance ji = minimapSession.getInterfaceInstances().get(j);
            j.setX(j.getActualx());
            j.setY(j.getActualy());
            if (j.isFromRight()) {
                j.setX(width - j.getX());
            }
            if (j.isFromBottom()) {
                j.setY(height - j.getY());
            }
            if (j.isCentered()) {
                if (j.isMulti()) {
                    j.setW(ji.getWC(scale));
                    j.setH(ji.getHC(scale));
                }
                j.setX(width / 2 - ji.getW(scale) / 2);
            }
            else if (j.isMulti()) {
                j.setW(ji.getW0(scale));
                j.setH(ji.getH0(scale));
            }
            if (j.getX() < 5) {
                j.setX(0);
            }
            if (j.getY() < 5) {
                j.setY(0);
            }
            if (j.getX() + ji.getW(scale) > width - 5) {
                j.setX(width - ji.getW(scale));
            }
            if (j.getY() + ji.getH(scale) > height - 5) {
                j.setY(height - ji.getH(scale));
            }
        }
        for (final PushBox pb : this.pushBoxes) {
            pb.update();
        }
    }
    
    public void pushInterface(final Interface j, final InterfaceInstance ji, final double scale, final int width, final int height) {
        for (final PushBox pb : this.pushBoxes) {
            if (!pb.isActive()) {
                continue;
            }
            final int interfaceX = j.getX();
            final int interfaceY = j.getY();
            final int interfaceW = ji.getW(scale);
            final int interfaceH = ji.getH(scale);
            final int pushBoxX = (int)(width * pb.getAnchorX()) + pb.getX(width, height);
            final int pushBoxY = (int)(height * pb.getAnchorY()) + pb.getY(width, height);
            final int pushBoxW = pb.getW(width, height);
            final int pushBoxH = pb.getH(width, height);
            int minPushX = 0;
            int minPushY = 0;
            final int overLeftSide = interfaceX + interfaceW - pushBoxX;
            final int overRightSide = interfaceX - (pushBoxX + pushBoxW);
            final int overTopSide = interfaceY + interfaceH - pushBoxY;
            final int overBottomSide = interfaceY - (pushBoxY + pushBoxH);
            if (overLeftSide <= 0 || overRightSide >= 0 || overTopSide <= 0 || overBottomSide >= 0) {
                continue;
            }
            final boolean leftBlocked = interfaceX - overLeftSide < 0;
            final boolean rightBlocked = interfaceX - overRightSide + interfaceW > width;
            if (leftBlocked == rightBlocked) {
                minPushX = ((-overRightSide < overLeftSide) ? overRightSide : overLeftSide);
            }
            else {
                minPushX = (leftBlocked ? overRightSide : overLeftSide);
            }
            final boolean topBlocked = interfaceY - overTopSide < 0;
            final boolean bottomBlocked = interfaceY - overBottomSide + interfaceH > height;
            if (topBlocked == bottomBlocked) {
                minPushY = ((-overBottomSide < overTopSide) ? overBottomSide : overTopSide);
            }
            else {
                minPushY = (topBlocked ? overBottomSide : overTopSide);
            }
            if ((!leftBlocked || !rightBlocked || (topBlocked && bottomBlocked)) && Math.abs(minPushX) < Math.abs(minPushY) - pb.getVerticalBias()) {
                pb.push(ji, j, interfaceX, interfaceY, interfaceW, interfaceH, -minPushX, 0, width, height);
            }
            else {
                pb.push(ji, j, interfaceX, interfaceY, interfaceW, interfaceH, 0, -minPushY, width, height);
            }
        }
    }
    
    public int getInterfaceId(final XaeroMinimapSession minimapSession, final int mouseX, final int mouseY, final int width, final int height, final double scale) {
        int toReturn = -1;
        int size = 0;
        for (int i = 0; i < this.list.size(); ++i) {
            final Interface l = this.list.get(i);
            if (this.modMain.getSettings().getBooleanValue(l.getOption())) {
                final InterfaceInstance li = minimapSession.getInterfaceInstances().get(l);
                final int x = l.getX();
                final int y = l.getY();
                final int x2 = x + li.getW(scale);
                final int y2 = y + li.getH(scale);
                final int isize = li.getSize(scale);
                if (!l.getIname().equals("dummy") && (size == 0 || isize < size) && !this.overAButton(mouseX, mouseY) && mouseX >= x && mouseX < x2 && mouseY >= y && mouseY < y2) {
                    size = isize;
                    toReturn = i;
                }
            }
        }
        return toReturn;
    }
    
    public void add(final Interface i) {
        this.list.add(i);
    }
    
    public Preset getDefaultPreset() {
        return this.presets.get(0);
    }
    
    public Preset getPreset(final int id) {
        return this.presets.get(id);
    }
    
    public int getNextId() {
        return this.list.size();
    }
    
    public void addPreset(final Preset preset) {
        this.presets.add(preset);
    }
    
    public int getSelectedId() {
        return this.selectedId;
    }
    
    public void setSelectedId(final int selectedId) {
        this.selectedId = selectedId;
    }
    
    public int getDraggingId() {
        return this.draggingId;
    }
    
    public void setDraggingId(final int draggingId) {
        this.draggingId = draggingId;
    }
    
    public Iterator<Interface> getInterfaceIterator() {
        return this.list.iterator();
    }
    
    public Iterator<Preset> getPresetsIterator() {
        return this.presets.iterator();
    }
    
    public int getActionTimer() {
        return this.actionTimer;
    }
    
    public void setActionTimer(final int actionTimer) {
        this.actionTimer = actionTimer;
    }
}
