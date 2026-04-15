// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import cofh.core.init.CoreTextures;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.gui.GuiContainerCore;
import java.util.UUID;
import cofh.api.core.ISecurable;

public class TabSecurity extends TabBase
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColor;
    private ISecurable myContainer;
    private UUID myPlayer;
    
    public TabSecurity(final GuiContainerCore gui, final ISecurable container, final UUID playerName) {
        this(gui, TabSecurity.defaultSide, container, playerName);
    }
    
    public TabSecurity(final GuiContainerCore gui, final int side, final ISecurable container, final UUID playerName) {
        super(gui, side);
        this.headerColor = TabSecurity.defaultHeaderColor;
        this.subheaderColor = TabSecurity.defaultSubHeaderColor;
        this.textColor = TabSecurity.defaultTextColor;
        this.backgroundColor = TabSecurity.defaultBackgroundColor;
        this.maxHeight = 92;
        this.maxWidth = 112;
        this.myContainer = container;
        this.myPlayer = playerName;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isFullyOpened()) {
            list.add(StringHelper.localize("info.cofh.owner") + ": " + this.myContainer.getOwnerName());
            return;
        }
        final int x = this.gui.getMouseX() - this.currentShiftX;
        final int y = this.gui.getMouseY() - this.currentShiftY;
        if (28 <= x && x < 44 && 20 <= y && y < 36) {
            list.add(StringHelper.localize("info.cofh.accessPublic"));
        }
        else if (48 <= x && x < 64 && 20 <= y && y < 36) {
            list.add(StringHelper.localize("info.cofh.accessRestricted"));
        }
        else if (68 <= x && x < 84 && 20 <= y && y < 36) {
            list.add(StringHelper.localize("info.cofh.accessPrivate"));
        }
    }
    
    @Override
    public boolean onMousePressed(int mouseX, int mouseY, final int mouseButton) {
        if (!this.myPlayer.equals(this.myContainer.getOwner().getId())) {
            return true;
        }
        if (!this.isFullyOpened()) {
            return false;
        }
        if (this.side == 0) {
            mouseX += this.currentWidth;
        }
        mouseX -= this.currentShiftX;
        mouseY -= this.currentShiftY;
        if (mouseX < 24 || mouseX >= 88 || mouseY < 16 || mouseY >= 40) {
            return false;
        }
        if (28 <= mouseX && mouseX < 44 && 20 <= mouseY && mouseY < 36) {
            if (!this.myContainer.getAccess().isPublic()) {
                this.myContainer.setAccess(ISecurable.AccessMode.PUBLIC);
                GuiContainerCore.playClickSound(0.4f);
            }
        }
        else if (48 <= mouseX && mouseX < 64 && 20 <= mouseY && mouseY < 36) {
            if (!this.myContainer.getAccess().isFriendsOnly()) {
                this.myContainer.setAccess(ISecurable.AccessMode.FRIENDS);
                GuiContainerCore.playClickSound(0.6f);
            }
        }
        else if (68 <= mouseX && mouseX < 84 && 20 <= mouseY && mouseY < 36 && !this.myContainer.getAccess().isPrivate()) {
            this.myContainer.setAccess(ISecurable.AccessMode.PRIVATE);
            GuiContainerCore.playClickSound(0.8f);
        }
        return true;
    }
    
    @Override
    protected void drawBackground() {
        super.drawBackground();
        if (!this.isFullyOpened()) {
            return;
        }
        final float colorR = (this.backgroundColor >> 16 & 0xFF) / 255.0f * 0.6f;
        final float colorG = (this.backgroundColor >> 8 & 0xFF) / 255.0f * 0.6f;
        final float colorB = (this.backgroundColor & 0xFF) / 255.0f * 0.6f;
        GlStateManager.func_179131_c(colorR, colorG, colorB, 1.0f);
        this.gui.func_73729_b(24, 16, 16, 20, 64, 24);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    protected void drawForeground() {
        if (this.myContainer.getAccess().isPublic()) {
            this.drawTabIcon(CoreTextures.ICON_ACCESS_PUBLIC);
        }
        else if (this.myContainer.getAccess().isFriendsOnly()) {
            this.drawTabIcon(CoreTextures.ICON_ACCESS_FRIENDS);
        }
        else if (this.myContainer.getAccess().isPrivate()) {
            this.drawTabIcon(CoreTextures.ICON_ACCESS_PRIVATE);
        }
        if (!this.isFullyOpened()) {
            return;
        }
        this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.security"), (float)(this.sideOffset() + 18), 6.0f, this.headerColor);
        this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.access") + ":", (float)(this.sideOffset() + 6), 42.0f, this.subheaderColor);
        if (this.myContainer.getAccess().isPublic()) {
            this.gui.drawButton(CoreTextures.ICON_ACCESS_PUBLIC, 28, 20, 1);
            this.gui.drawButton(CoreTextures.ICON_ACCESS_FRIENDS, 48, 20, 0);
            this.gui.drawButton(CoreTextures.ICON_ACCESS_PRIVATE, 68, 20, 0);
            this.getFontRenderer().func_78276_b(StringHelper.localize("info.cofh.accessPublic"), this.sideOffset() + 14, 54, this.textColor);
        }
        else if (this.myContainer.getAccess().isFriendsOnly()) {
            this.gui.drawButton(CoreTextures.ICON_ACCESS_PUBLIC, 28, 20, 0);
            this.gui.drawButton(CoreTextures.ICON_ACCESS_FRIENDS, 48, 20, 1);
            this.gui.drawButton(CoreTextures.ICON_ACCESS_PRIVATE, 68, 20, 0);
            this.getFontRenderer().func_78276_b(StringHelper.localize("info.cofh.accessRestricted"), this.sideOffset() + 14, 54, this.textColor);
        }
        else if (this.myContainer.getAccess().isPrivate()) {
            this.gui.drawButton(CoreTextures.ICON_ACCESS_PUBLIC, 28, 20, 0);
            this.gui.drawButton(CoreTextures.ICON_ACCESS_FRIENDS, 48, 20, 0);
            this.gui.drawButton(CoreTextures.ICON_ACCESS_PRIVATE, 68, 20, 1);
            this.getFontRenderer().func_78276_b(StringHelper.localize("info.cofh.accessPrivate"), this.sideOffset() + 14, 54, this.textColor);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void setFullyOpen() {
        if (!this.myPlayer.equals(this.myContainer.getOwner().getId())) {
            return;
        }
        super.setFullyOpen();
    }
    
    static {
        TabSecurity.defaultSide = 0;
        TabSecurity.defaultHeaderColor = 14797103;
        TabSecurity.defaultSubHeaderColor = 11186104;
        TabSecurity.defaultTextColor = 0;
        TabSecurity.defaultBackgroundColor = 8947848;
    }
}
