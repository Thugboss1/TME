// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftbquests.quest.task.Task;
import java.util.List;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftbquests.net.edit.MessageCreateTaskAt;
import com.feed_the_beast.ftbquests.smit01.TaskTypeDisplayManager;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftbquests.quest.QuestShape;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftbquests.quest.Movable;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftbquests.quest.ChapterImage;
import com.feed_the_beast.ftbquests.quest.Quest;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.icon.ImageIcon;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class PanelQuests extends Panel
{
    private static final ImageIcon DEFAULT_DEPENDENCY_LINE_TEXTURE;
    public final GuiQuestTree treeGui;
    public double questX;
    public double questY;
    public double centerQuestX;
    public double centerQuestY;
    public ButtonQuest mouseOverQuest;
    public double questMinX;
    public double questMinY;
    public double questMaxX;
    public double questMaxY;
    
    public PanelQuests(final Panel panel) {
        super(panel);
        this.questX = 0.0;
        this.questY = 0.0;
        this.centerQuestX = 0.0;
        this.centerQuestY = 0.0;
        this.mouseOverQuest = null;
        this.treeGui = (GuiQuestTree)panel.getGui();
    }
    
    public void updateMinMax() {
        this.questMinX = Double.POSITIVE_INFINITY;
        this.questMinY = Double.POSITIVE_INFINITY;
        this.questMaxX = Double.NEGATIVE_INFINITY;
        this.questMaxY = Double.NEGATIVE_INFINITY;
        for (final Widget w : this.widgets) {
            double qx;
            double qy;
            double qw;
            double qh;
            if (w instanceof ButtonQuest) {
                final Quest q = ((ButtonQuest)w).quest;
                qx = q.x;
                qy = q.y;
                qw = q.size;
                qh = q.size;
            }
            else {
                if (!(w instanceof ButtonChapterImage)) {
                    continue;
                }
                final ChapterImage q2 = ((ButtonChapterImage)w).chapterImage;
                qx = q2.x;
                qy = q2.y;
                qw = q2.width;
                qh = q2.height;
            }
            this.questMinX = Math.min(this.questMinX, qx - qw / 2.0);
            this.questMinY = Math.min(this.questMinY, qy - qh / 2.0);
            this.questMaxX = Math.max(this.questMaxX, qx + qw / 2.0);
            this.questMaxY = Math.max(this.questMaxY, qy + qh / 2.0);
        }
        if (this.questMinX == Double.POSITIVE_INFINITY) {
            final double n = 0.0;
            this.questMaxY = n;
            this.questMaxX = n;
            this.questMinY = n;
            this.questMinX = n;
        }
        this.questMinX -= 40.0;
        this.questMinY -= 30.0;
        this.questMaxX += 40.0;
        this.questMaxY += 30.0;
    }
    
    public void scrollTo(final double x, final double y) {
        this.updateMinMax();
        final double dx = this.questMaxX - this.questMinX;
        final double dy = this.questMaxY - this.questMinY;
        this.setScrollX((x - this.questMinX) / dx * this.treeGui.scrollWidth - this.width / 2.0);
        this.setScrollY((y - this.questMinY) / dy * this.treeGui.scrollHeight - this.height / 2.0);
    }
    
    public void resetScroll() {
        this.alignWidgets();
        this.setScrollX((this.treeGui.scrollWidth - this.width) / 2.0);
        this.setScrollY((this.treeGui.scrollHeight - this.height) / 2.0);
    }
    
    public void addWidgets() {
        if (this.treeGui.selectedChapter == null) {
            return;
        }
        for (final ChapterImage image : this.treeGui.selectedChapter.images) {
            if (!image.dev || this.treeGui.file.canEdit()) {
                this.add((Widget)new ButtonChapterImage(this, image));
            }
        }
        for (final Quest quest : this.treeGui.selectedChapter.quests) {
            if (this.treeGui.file.canEdit() || quest.isVisible(ClientQuestFile.INSTANCE.self)) {
                this.add((Widget)new ButtonQuest(this, quest));
            }
        }
        this.alignWidgets();
    }
    
    public void alignWidgets() {
        if (this.treeGui.selectedChapter == null) {
            return;
        }
        this.treeGui.scrollWidth = 0.0;
        this.treeGui.scrollHeight = 0.0;
        this.updateMinMax();
        final double bs = this.treeGui.getQuestButtonSize();
        final double bp = this.treeGui.getQuestButtonSpacing();
        this.treeGui.scrollWidth = (this.questMaxX - this.questMinX) * (bs + bp);
        this.treeGui.scrollHeight = (this.questMaxY - this.questMinY) * (bs + bp);
        for (final Widget w : this.widgets) {
            double qx;
            double qy;
            double qw;
            double qh;
            if (w instanceof ButtonQuest) {
                final Quest q = ((ButtonQuest)w).quest;
                qx = q.x;
                qy = q.y;
                qw = q.size;
                qh = q.size;
            }
            else {
                if (!(w instanceof ButtonChapterImage)) {
                    continue;
                }
                final ChapterImage q2 = ((ButtonChapterImage)w).chapterImage;
                qx = q2.x;
                qy = q2.y;
                qw = q2.width;
                qh = q2.height;
            }
            final double x = (qx - this.questMinX - qw / 2.0) * (bs + bp) + bp / 2.0 + bp * (qw - 1.0) / 2.0;
            final double y = (qy - this.questMinY - qh / 2.0) * (bs + bp) + bp / 2.0 + bp * (qh - 1.0) / 2.0;
            w.setPosAndSize((int)x, (int)y, (int)(bs * qw), (int)(bs * qh));
        }
        this.setPosAndSize(20, 1, this.treeGui.width - 40, this.treeGui.height - 2);
    }
    
    public void drawOffsetBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        if (this.treeGui.selectedChapter == null) {
            return;
        }
        for (final Widget widget : this.widgets) {
            if (widget instanceof ButtonChapterImage) {
                widget.draw(theme, widget.getX(), widget.getY(), widget.width, widget.height);
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        final Icon icon = ThemeProperties.DEPENDENCY_LINE_TEXTURE.get(this.treeGui.selectedChapter);
        if (icon instanceof ImageIcon) {
            icon.bindTexture();
        }
        else {
            PanelQuests.DEFAULT_DEPENDENCY_LINE_TEXTURE.bindTexture();
        }
        final Quest selectedQuest = this.treeGui.getViewedQuest();
        GlStateManager.func_179103_j(7425);
        final double mt = -(System.currentTimeMillis() * 0.001);
        final double mu = mt * ThemeProperties.DEPENDENCY_LINE_UNSELECTED_SPEED.get(this.treeGui.selectedChapter) % 1.0;
        final double ms = mt * ThemeProperties.DEPENDENCY_LINE_SELECTED_SPEED.get(this.treeGui.selectedChapter) % 1.0;
        final double s = this.treeGui.getZoom() * ThemeProperties.DEPENDENCY_LINE_THICKNESS.get(this.treeGui.selectedChapter) / 4.0 * 3.0;
        for (final Widget widget2 : this.widgets) {
            if (!(widget2 instanceof ButtonQuest)) {
                continue;
            }
            final Quest wquest = ((ButtonQuest)widget2).quest;
            if (wquest.hideDependencyLines) {
                continue;
            }
            final boolean unavailable = this.treeGui.file.self == null || !wquest.canStartTasks(this.treeGui.file.self);
            final boolean complete = !unavailable && this.treeGui.file.self != null && wquest.isComplete(this.treeGui.file.self);
            for (final ButtonQuest button : ((ButtonQuest)widget2).getDependencies()) {
                if (button.quest != selectedQuest) {
                    if (wquest != selectedQuest) {
                        int r;
                        int g;
                        int b;
                        int a;
                        if (complete) {
                            final Color4I c = ThemeProperties.DEPENDENCY_LINE_COMPLETED_COLOR.get(this.treeGui.selectedChapter);
                            r = c.redi();
                            g = c.greeni();
                            b = c.bluei();
                            a = c.alphai();
                        }
                        else {
                            final Color4I c = Color4I.hsb(button.quest.id / 1000.0f, 0.2f, unavailable ? 0.3f : 0.8f);
                            r = c.redi();
                            g = c.greeni();
                            b = c.bluei();
                            a = 180;
                        }
                        final double sx = widget2.getX() + widget2.width / 2.0;
                        final double sy = widget2.getY() + widget2.height / 2.0;
                        final double ex = button.getX() + button.width / 2.0;
                        final double ey = button.getY() + button.height / 2.0;
                        final double len = MathUtils.dist(sx, sy, ex, ey);
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179137_b(sx, sy, 0.0);
                        GlStateManager.func_179114_b((float)(Math.atan2(ey - sy, ex - sx) * 180.0 / 3.141592653589793), 0.0f, 0.0f, 1.0f);
                        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                        buffer.func_181662_b(0.0, -s, 0.0).func_187315_a(len / s / 2.0 + mu, 0.0).func_181669_b(r, g, b, a).func_181675_d();
                        buffer.func_181662_b(0.0, s, 0.0).func_187315_a(len / s / 2.0 + mu, 1.0).func_181669_b(r, g, b, a).func_181675_d();
                        buffer.func_181662_b(len, s, 0.0).func_187315_a(mu, 1.0).func_181669_b(r * 3 / 4, g * 3 / 4, b * 3 / 4, a).func_181675_d();
                        buffer.func_181662_b(len, -s, 0.0).func_187315_a(mu, 0.0).func_181669_b(r * 3 / 4, g * 3 / 4, b * 3 / 4, a).func_181675_d();
                        tessellator.func_78381_a();
                        GlStateManager.func_179121_F();
                    }
                }
            }
        }
        for (final Widget widget2 : this.widgets) {
            if (!(widget2 instanceof ButtonQuest)) {
                continue;
            }
            final Quest wquest = ((ButtonQuest)widget2).quest;
            if (wquest.hideDependencyLines) {
                continue;
            }
            for (final ButtonQuest button2 : ((ButtonQuest)widget2).getDependencies()) {
                Label_1407: {
                    int r2;
                    int g2;
                    int b2;
                    int a2;
                    if (button2.quest == selectedQuest) {
                        final Color4I c2 = ThemeProperties.DEPENDENCY_LINE_REQUIRED_FOR_COLOR.get(this.treeGui.selectedChapter);
                        r2 = c2.redi();
                        g2 = c2.greeni();
                        b2 = c2.bluei();
                        a2 = c2.alphai();
                    }
                    else {
                        if (wquest != selectedQuest) {
                            break Label_1407;
                        }
                        final Color4I c2 = ThemeProperties.DEPENDENCY_LINE_REQUIRES_COLOR.get(this.treeGui.selectedChapter);
                        r2 = c2.redi();
                        g2 = c2.greeni();
                        b2 = c2.bluei();
                        a2 = c2.alphai();
                    }
                    final double sx2 = widget2.getX() + widget2.width / 2.0;
                    final double sy2 = widget2.getY() + widget2.height / 2.0;
                    final double ex2 = button2.getX() + button2.width / 2.0;
                    final double ey2 = button2.getY() + button2.height / 2.0;
                    final double len2 = MathUtils.dist(sx2, sy2, ex2, ey2);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(sx2, sy2, 0.0);
                    GlStateManager.func_179114_b((float)(Math.atan2(ey2 - sy2, ex2 - sx2) * 180.0 / 3.141592653589793), 0.0f, 0.0f, 1.0f);
                    buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                    buffer.func_181662_b(0.0, -s, 0.0).func_187315_a(len2 / s / 2.0 + ms, 0.0).func_181669_b(r2, g2, b2, a2).func_181675_d();
                    buffer.func_181662_b(0.0, s, 0.0).func_187315_a(len2 / s / 2.0 + ms, 1.0).func_181669_b(r2, g2, b2, a2).func_181675_d();
                    buffer.func_181662_b(len2, s, 0.0).func_187315_a(ms, 1.0).func_181669_b(r2 * 3 / 4, g2 * 3 / 4, b2 * 3 / 4, a2).func_181675_d();
                    buffer.func_181662_b(len2, -s, 0.0).func_187315_a(ms, 0.0).func_181669_b(r2 * 3 / 4, g2 * 3 / 4, b2 * 3 / 4, a2).func_181675_d();
                    tessellator.func_78381_a();
                    GlStateManager.func_179121_F();
                }
            }
        }
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        super.draw(theme, x, y, w, h);
        if (this.treeGui.selectedChapter != null && this.isMouseOver()) {
            final double dx = this.questMaxX - this.questMinX;
            final double dy = this.questMaxY - this.questMinY;
            final double px = this.getX() - this.getScrollX();
            final double py = this.getY() - this.getScrollY();
            final double qx = (this.treeGui.getMouseX() - px) / this.treeGui.scrollWidth * dx + this.questMinX;
            final double qy = (this.treeGui.getMouseY() - py) / this.treeGui.scrollHeight * dy + this.questMinY;
            this.centerQuestX = (this.treeGui.width / 2.0 - px) / this.treeGui.scrollWidth * dx + this.questMinX;
            this.centerQuestY = (this.treeGui.height / 2.0 - py) / this.treeGui.scrollHeight * dy + this.questMinY;
            if (isShiftKeyDown()) {
                this.questX = qx;
                this.questY = qy;
            }
            else if (this.treeGui.selectedObjects.size() == 1 && this.treeGui.selectedObjects.get(0) instanceof Quest) {
                final Quest q = this.treeGui.selectedObjects.get(0);
                final double s = 1.0 / this.treeGui.file.gridScale / q.size;
                this.questX = MathHelper.func_76128_c(qx * s + 0.5) / s;
                this.questY = MathHelper.func_76128_c(qy * s + 0.5) / s;
            }
            else {
                final double s2 = 1.0 / this.treeGui.file.gridScale;
                this.questX = MathHelper.func_76128_c(qx * s2 + 0.5) / s2;
                this.questY = MathHelper.func_76128_c(qy * s2 + 0.5) / s2;
            }
            if (this.treeGui.file.canEdit()) {
                theme.pushFontUnicode(true);
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(0.0, 0.0, 1000.0);
                theme.drawString("X:" + ((this.questX < 0.0) ? "" : " ") + StringUtils.DOUBLE_FORMATTER_00.format(this.questX), x + 3, y + h - 18, 2);
                theme.drawString("Y:" + ((this.questY < 0.0) ? "" : " ") + StringUtils.DOUBLE_FORMATTER_00.format(this.questY), x + 3, y + h - 10, 2);
                theme.drawString("CX:" + ((this.centerQuestX < 0.0) ? "" : " ") + StringUtils.DOUBLE_FORMATTER_00.format(this.centerQuestX), x + w - 30, y + h - 18, 2);
                theme.drawString("CY:" + ((this.centerQuestY < 0.0) ? "" : " ") + StringUtils.DOUBLE_FORMATTER_00.format(this.centerQuestY), x + w - 30, y + h - 10, 2);
                GlStateManager.func_179121_F();
                theme.popFontUnicode();
                if (this.treeGui.movingObjects && !this.treeGui.selectedObjects.isEmpty()) {
                    final double bs = this.treeGui.getQuestButtonSize();
                    double ominX = Double.POSITIVE_INFINITY;
                    double ominY = Double.POSITIVE_INFINITY;
                    double omaxX = Double.NEGATIVE_INFINITY;
                    double omaxY = Double.NEGATIVE_INFINITY;
                    for (final Movable q2 : this.treeGui.selectedObjects) {
                        ominX = Math.min(ominX, q2.getX());
                        ominY = Math.min(ominY, q2.getY());
                        omaxX = Math.max(omaxX, q2.getX());
                        omaxY = Math.max(omaxY, q2.getY());
                    }
                    for (final Movable m : this.treeGui.selectedObjects) {
                        final double ox = m.getX() - ominX;
                        final double oy = m.getY() - ominY;
                        final double sx = (this.questX + ox - this.questMinX) / dx * this.treeGui.scrollWidth + px;
                        final double sy = (this.questY + oy - this.questMinY) / dy * this.treeGui.scrollHeight + py;
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179137_b(sx - bs * m.getWidth() / 2.0, sy - bs * m.getHeight() / 2.0, 0.0);
                        GlStateManager.func_179139_a(bs * m.getWidth(), bs * m.getHeight(), 1.0);
                        GuiHelper.setupDrawing();
                        m.drawMoved();
                        GlStateManager.func_179121_F();
                    }
                    if (GuiQuestTree.grid && this.treeGui.viewQuestPanel.quest == null) {
                        final double boxX = ominX / dx * this.treeGui.scrollWidth + px;
                        final double boxY = ominY / dy * this.treeGui.scrollHeight + py;
                        final double boxW = omaxX / dx * this.treeGui.scrollWidth + px - boxX;
                        final double boxH = omaxY / dy * this.treeGui.scrollHeight + py - boxY;
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b(0.0f, 0.0f, 1000.0f);
                        GuiHelper.drawHollowRect((int)boxX, (int)boxY, (int)boxW, (int)boxH, Color4I.WHITE.withAlpha(30), false);
                        GlStateManager.func_179121_F();
                    }
                }
                else if (this.treeGui.viewQuestPanel.quest == null || !this.treeGui.viewQuestPanel.isMouseOver()) {
                    final int z = this.treeGui.getZoom();
                    final double bs2 = this.treeGui.getQuestButtonSize();
                    final double sx2 = (this.questX - this.questMinX) / dx * this.treeGui.scrollWidth + px;
                    final double sy2 = (this.questY - this.questMinY) / dy * this.treeGui.scrollHeight + py;
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(sx2 - bs2 / 2.0, sy2 - bs2 / 2.0, 0.0);
                    GlStateManager.func_179139_a(bs2, bs2, 1.0);
                    GuiHelper.setupDrawing();
                    QuestShape.get(this.treeGui.selectedChapter.getDefaultQuestShape()).shape.withColor(Color4I.WHITE.withAlpha(10)).draw(0, 0, 1, 1);
                    GlStateManager.func_179121_F();
                    if (GuiQuestTree.grid && this.treeGui.viewQuestPanel.quest == null) {
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b(0.0f, 0.0f, 1000.0f);
                        Color4I.WHITE.draw((int)sx2, (int)sy2, 1, 1);
                        Color4I.WHITE.withAlpha(30).draw(this.getX(), (int)sy2, this.width, 1);
                        Color4I.WHITE.withAlpha(30).draw((int)sx2, this.getY(), 1, this.height);
                        GlStateManager.func_179121_F();
                    }
                }
            }
        }
    }
    
    public boolean mousePressed(final MouseButton button) {
        if (this.treeGui.selectedChapter == null) {
            return false;
        }
        if (this.treeGui.movingObjects && this.treeGui.file.canEdit()) {
            if (this.treeGui.selectedChapter != null && !button.isRight() && !this.treeGui.selectedObjects.isEmpty()) {
                GuiHelper.playClickSound();
                double minX = Double.POSITIVE_INFINITY;
                double minY = Double.POSITIVE_INFINITY;
                for (final Movable q : this.treeGui.selectedObjects) {
                    minX = Math.min(minX, q.getX());
                    minY = Math.min(minY, q.getY());
                }
                for (final Movable q : this.treeGui.selectedObjects) {
                    q.move(this.treeGui.selectedChapter, this.questX + (q.getX() - minX), this.questY + (q.getY() - minY));
                }
            }
            this.treeGui.movingObjects = false;
            this.treeGui.selectedObjects.clear();
            return true;
        }
        if (super.mousePressed(button)) {
            return true;
        }
        if (!this.treeGui.viewQuestPanel.hidePanel && this.treeGui.getViewedQuest() != null) {
            this.treeGui.closeQuest();
            return true;
        }
        if (button.isLeft() && this.isMouseOver() && (this.treeGui.viewQuestPanel.hidePanel || this.treeGui.getViewedQuest() == null)) {
            this.treeGui.prevMouseX = this.getMouseX();
            this.treeGui.prevMouseY = this.getMouseY();
            this.treeGui.grabbed = 1;
            return true;
        }
        if (button.isRight() && this.treeGui.file.canEdit()) {
            GuiHelper.playClickSound();
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            final double qx = this.questX;
            final double qy = this.questY;
            for (final TaskType type : TaskType.getRegistry()) {
                if (TaskTypeDisplayManager.isActive(type)) {
                    contextMenu.add(new ContextMenuItem(type.getDisplayName(), type.getIcon(), () -> {
                        GuiHelper.playClickSound();
                        type.getGuiProvider().openCreationGui((IOpenableGui)this, new Quest(this.treeGui.selectedChapter), task -> new MessageCreateTaskAt(this.treeGui.selectedChapter, qx, qy, task).sendToServer());
                        return;
                    }));
                }
            }
            contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.chapter.image", new Object[0]), GuiIcons.ART, () -> {
                GuiHelper.playClickSound();
                final ChapterImage image = new ChapterImage(this.treeGui.selectedChapter);
                image.x = qx;
                image.y = qy;
                this.treeGui.selectedChapter.images.add(image);
                new MessageEditObject(this.treeGui.selectedChapter).sendToServer();
                return;
            }));
            this.treeGui.customOpenContextMenu(contextMenu);
            return true;
        }
        return false;
    }
    
    public void mouseReleased(final MouseButton button) {
        super.mouseReleased(button);
        this.treeGui.grabbed = 0;
    }
    
    public boolean checkMouseOver(final int mouseX, final int mouseY) {
        return this.treeGui.chapterHoverPanel.widgets.isEmpty() && super.checkMouseOver(mouseX, mouseY);
    }
    
    public void updateMouseOver(final int mouseX, final int mouseY) {
        this.mouseOverQuest = null;
        super.updateMouseOver(mouseX, mouseY);
        for (final Widget widget : this.widgets) {
            if (widget.isMouseOver() && widget instanceof ButtonQuest) {
                this.mouseOverQuest = (ButtonQuest)widget;
                break;
            }
        }
    }
    
    public boolean scrollPanel(final int scroll) {
        if (this.treeGui.selectedChapter != null && this.treeGui.getViewedQuest() == null && this.isMouseOver()) {
            this.treeGui.addZoom(scroll);
            return true;
        }
        return false;
    }
    
    static {
        DEFAULT_DEPENDENCY_LINE_TEXTURE = (ImageIcon)Icon.getIcon("ftbquests:textures/gui/dependency.png");
    }
}
