// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui;

import net.minecraft.client.gui.ScaledResolution;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;

public class ConfirmationScreen extends Screen
{
    protected GuiScreen parentScreen;
    protected String[] text;
    protected Consumer<Boolean> callback;
    protected AdvancedButton confirmButton;
    protected AdvancedButton cancelButton;
    
    public ConfirmationScreen(final GuiScreen parentScreen, final Consumer<Boolean> callback, final String... text) {
        super((ITextComponent)Component.literal(""));
        this.parentScreen = parentScreen;
        this.callback = callback;
        this.text = text;
        UIBase.applyDefaultButtonSkinTo(this.confirmButton = new AdvancedButton(0, 0, 150, 20, "§a" + Locals.localize("fancymenu.guicomponents.confirm", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            this.callback.accept(true);
            return;
        }));
        UIBase.applyDefaultButtonSkinTo(this.cancelButton = new AdvancedButton(0, 0, 150, 20, "§c" + Locals.localize("fancymenu.guicomponents.cancel", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            this.callback.accept(false);
        }));
    }
    
    @Override
    protected void init() {
        if (this.parentScreen != null && this.parentScreen instanceof LayoutEditorScreen && ((LayoutEditorScreen)this.parentScreen).oriscale != -1) {
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = ((LayoutEditorScreen)this.parentScreen).oriscale;
            ((LayoutEditorScreen)this.parentScreen).oriscale = -1;
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            this.field_146294_l = res.func_78326_a();
            this.field_146295_m = res.func_78328_b();
        }
        super.init();
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partial) {
        Screen.fill(0, 0, this.field_146294_l, this.field_146295_m, UIBase.SCREEN_BACKGROUND_COLOR.getRGB());
        int y = this.field_146295_m / 2 - this.text.length * 14 / 2;
        for (final String s : this.text) {
            if (s.length() > 0) {
                final int textWidth = this.font.func_78256_a(s);
                this.drawString(this.font, (ITextComponent)Component.literal(s), this.field_146294_l / 2 - textWidth / 2, y, -1);
            }
            y += 14;
        }
        this.confirmButton.setX(this.field_146294_l / 2 - this.confirmButton.getWidth() - 5);
        this.confirmButton.setY(this.field_146295_m - 40);
        this.confirmButton.render(mouseX, mouseY, partial);
        this.cancelButton.setX(this.field_146294_l / 2 + 5);
        this.cancelButton.setY(this.field_146295_m - 40);
        this.cancelButton.render(mouseX, mouseY, partial);
        super.render(mouseX, mouseY, partial);
    }
    
    public boolean keyPressed(final int button, final int p_96553_, final int p_96554_) {
        if (button == 257) {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            this.callback.accept(true);
            return true;
        }
        return super.keyPressed(button, p_96553_, p_96554_);
    }
    
    @Override
    public void onClose() {
        Minecraft.func_71410_x().func_147108_a(this.parentScreen);
        this.callback.accept(false);
    }
}
