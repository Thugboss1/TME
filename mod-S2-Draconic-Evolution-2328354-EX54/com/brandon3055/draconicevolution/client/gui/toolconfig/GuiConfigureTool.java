// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.toolconfig;

import com.brandon3055.draconicevolution.network.PacketConfigureTool;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import java.util.Map;
import java.util.ArrayList;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.Minecraft;
import java.io.IOException;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.RenderHelper;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.draconicevolution.network.PacketToolProfile;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import net.minecraft.client.gui.GuiTextField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import com.brandon3055.brandonscore.inventory.PlayerSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiPageButtonList;
import net.minecraft.client.gui.GuiScreen;

public class GuiConfigureTool extends GuiScreen implements GuiPageButtonList.GuiResponder
{
    private GuiToolConfig parent;
    private final EntityPlayer player;
    private final ItemStack stack;
    private final PlayerSlot slot;
    private ItemConfigFieldRegistry fieldRegistry;
    public FieldButton[] fieldButtons;
    public int selected;
    public float partialTick;
    public GuiTextField profileField;
    
    public GuiConfigureTool(final GuiToolConfig parent, final EntityPlayer player, final ItemStack stack, final PlayerSlot slot) {
        this.fieldRegistry = new ItemConfigFieldRegistry();
        this.selected = -1;
        this.parent = parent;
        this.player = player;
        this.stack = stack;
        this.slot = slot;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        if (!this.confirmValidation()) {
            return;
        }
        final int centerX = this.field_146294_l / 2;
        final int centerY = this.field_146295_m / 2;
        this.fieldRegistry.clear();
        final IConfigurableItem item = (IConfigurableItem)this.stack.func_77973_b();
        item.getFields(this.stack, this.fieldRegistry);
        this.fieldButtons = new FieldButton[this.fieldRegistry.size()];
        int i = 0;
        for (final IItemConfigField field : this.fieldRegistry.getFields()) {
            int bHeight = 180 / this.fieldRegistry.size();
            if (bHeight > 20) {
                bHeight = 20;
            }
            final int x = -159 + centerX + i % 2 * 180;
            final int y = -103 + centerY + i / 2 * bHeight;
            this.field_146292_n.add(this.fieldButtons[i] = new FieldButton(i, x, y, 138, bHeight - 1, field, this));
            ++i;
        }
        this.field_146292_n.add(new AdjusterButton(i, centerX - 160, centerY - 6, 320, 18, this));
        (this.profileField = new GuiTextField(0, this.field_146289_q, centerX + 50, centerY - 115, 105, 14)).func_146185_a(false);
        this.profileField.func_146180_a(ToolConfigHelper.getProfileName(this.stack, ToolConfigHelper.getProfile(this.stack)));
        this.profileField.func_146203_f(20);
        this.profileField.func_175207_a((GuiPageButtonList.GuiResponder)this);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.confirmValidation() && this.fieldButtons != null && this.selected >= 0 && this.selected < this.fieldButtons.length) {
            this.fieldButtons[this.selected].field.readFromNBT(ToolConfigHelper.getFieldStorage(this.slot.getStackInSlot(this.player)));
        }
        for (final GuiButton button : this.field_146292_n) {
            if (button instanceof AdjusterButton) {
                ((AdjusterButton)button).onUpdate();
            }
        }
    }
    
    private boolean confirmValidation() {
        if (!this.parent.isItemValid(this.stack) || !this.stack.func_77969_a(this.slot.getStackInSlot(this.player))) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
            return false;
        }
        return true;
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_175321_a(final int id, final boolean value) {
    }
    
    public void func_175320_a(final int id, final float value) {
    }
    
    public void func_175319_a(final int id, final String value) {
        DraconicEvolution.network.sendToServer((IMessage)new PacketToolProfile(this.slot, value));
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.partialTick = partialTicks;
        this.func_146276_q_();
        final int centerX = this.field_146294_l / 2;
        final int centerY = this.field_146295_m / 2;
        GuiHelper.drawColouredRect(centerX - 160, centerY - 120, 320, 235, -1358954496);
        final int border = -16759740;
        GuiHelper.drawColouredRect(centerX - 160, centerY - 122, 320, 2, border);
        GuiHelper.drawColouredRect(centerX - 160, centerY + 115, 320, 2, border);
        GuiHelper.drawColouredRect(centerX - 162, centerY - 122, 2, 239, border);
        GuiHelper.drawColouredRect(centerX + 160, centerY - 122, 2, 239, border);
        GuiHelper.drawColouredRect(centerX - 160, centerY - 8, 320, 2, border);
        GuiHelper.drawColouredRect(centerX - 160, centerY + 12, 320, 2, border);
        GuiHelper.drawColouredRect(centerX - 20, centerY - 103, 40, 92, -65536);
        GuiHelper.drawColouredRect(centerX - 19, centerY - 102, 38, 90, -16777216);
        this.renderItem(centerX, centerY - 60, partialTicks);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.de.configureItem.txt", new Object[0]), centerX, centerY - 116, 65535);
        if (this.selected != -1 && this.fieldButtons != null && this.selected >= 0 && this.selected < this.fieldButtons.length) {
            final List<String> lines = this.field_146289_q.func_78271_c(I18n.func_135052_a(this.fieldButtons[this.selected].field.getDescription(), new Object[0]), 310);
            for (final String line : lines) {
                this.field_146289_q.func_78276_b(line, centerX - 159, centerY + 16 + lines.indexOf(line) * 12, 16777215);
            }
        }
        GuiHelper.drawColouredRect(centerX + 47, centerY - 118, 108, 14, 1345335344);
        this.profileField.func_146194_f();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        for (final GuiButton button : this.field_146292_n) {
            if (button instanceof FieldButton) {
                ((FieldButton)button).drawToolTips(this.field_146297_k, mouseX, mouseY);
            }
            if (button instanceof AdjusterButton) {
                ((AdjusterButton)button).drawToolTips(this.field_146297_k, mouseX, mouseY);
            }
        }
    }
    
    private void renderItem(final int x, final int y, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, 500.0f);
        GlStateManager.func_179129_p();
        GlStateManager.func_179152_a(24.0f, 24.0f, 24.0f);
        GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + partialTicks) * 2.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(45.0f, 0.0f, 0.0f, 1.0f);
        RenderHelper.func_74519_b();
        this.field_146297_k.func_175599_af().func_181564_a(this.stack, ItemCameraTransforms.TransformType.NONE);
        RenderHelper.func_74518_a();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button instanceof FieldButton) {
            this.selected = button.field_146127_k;
        }
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.profileField.func_146201_a(typedChar, keyCode)) {
            return;
        }
        super.func_73869_a(typedChar, keyCode);
        if (this.field_146297_k.field_71474_y.field_151445_Q.isActiveAndMatches(keyCode)) {
            this.field_146297_k.func_147108_a((GuiScreen)this.parent);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.profileField.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    public class FieldButton extends GuiButton
    {
        public final IItemConfigField field;
        private final GuiConfigureTool gui;
        
        public FieldButton(final int buttonId, final int x, final int y, final int width, final int height, final IItemConfigField field, final GuiConfigureTool gui) {
            super(buttonId, x, y, width, height, "");
            this.field = field;
            this.gui = gui;
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float pt) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            final int back = -16777216;
            GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 1, this.field_146120_f - 2, this.field_146121_g - 2, back);
            final int border = (this.field_146123_n || this.gui.selected == this.field_146127_k) ? -16737895 : -14548941;
            GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i, this.field_146120_f, 1, border);
            GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i + this.field_146121_g - 1, this.field_146120_f, 1, border);
            GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i, 1, this.field_146121_g, border);
            GuiHelper.drawColouredRect(this.field_146128_h + this.field_146120_f - 1, this.field_146129_i, 1, this.field_146121_g, border);
            GuiHelper.drawCenteredString(mc.field_71466_p, I18n.func_135052_a(this.field.getUnlocalizedName(), new Object[0]), this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + this.field_146121_g / 2 - mc.field_71466_p.field_78288_b / 2, 16777215, false);
        }
        
        public void drawToolTips(final Minecraft mc, final int mouseX, final int mouseY) {
        }
        
        public void func_146113_a(final SoundHandler soundHandlerIn) {
            if (this.gui.selected != this.field_146127_k) {
                super.func_146113_a(soundHandlerIn);
            }
        }
    }
    
    public class AdjusterButton extends GuiButton
    {
        private final GuiConfigureTool gui;
        private FieldButton activeButton;
        private List<Button> buttonList;
        private boolean dropDownActive;
        private float dropDownPos;
        private boolean isDragging;
        private double dragPos;
        private double releasePos;
        private int dragTick;
        
        public AdjusterButton(final int buttonId, final int x, final int y, final int width, final int height, final GuiConfigureTool gui) {
            super(buttonId, x, y, width, height, "");
            this.activeButton = null;
            this.buttonList = new ArrayList<Button>();
            this.dropDownActive = false;
            this.dropDownPos = 0.0f;
            this.isDragging = false;
            this.dragPos = 0.0;
            this.releasePos = 0.0;
            this.dragTick = 0;
            this.gui = gui;
        }
        
        private void initSubButtons() {
            this.buttonList.clear();
            if (this.activeButton != null && this.activeButton.field != null) {
                switch (this.activeButton.field.getType()) {
                    case PLUS3_MINUS3: {
                        this.buttonList.add(new Button(0, this.field_146128_h + 31, this.field_146129_i + 1, 18, 16, "<<<", IItemConfigField.EnumButton.MINUS3));
                        this.buttonList.add(new Button(1, this.field_146128_h + this.field_146120_f - 49, this.field_146129_i + 1, 18, 16, ">>>", IItemConfigField.EnumButton.PLUS3));
                    }
                    case PLUS2_MINUS2: {
                        this.buttonList.add(new Button(2, this.field_146128_h + 50, this.field_146129_i + 1, 14, 16, "<<", IItemConfigField.EnumButton.MINUS2));
                        this.buttonList.add(new Button(3, this.field_146128_h + this.field_146120_f - 64, this.field_146129_i + 1, 14, 16, ">>", IItemConfigField.EnumButton.PLUS2));
                    }
                    case PLUS1_MINUS1: {
                        this.buttonList.add(new Button(4, this.field_146128_h + 65, this.field_146129_i + 1, 10, 16, "<", IItemConfigField.EnumButton.MINUS1));
                        this.buttonList.add(new Button(5, this.field_146128_h + this.field_146120_f - 75, this.field_146129_i + 1, 10, 16, ">", IItemConfigField.EnumButton.PLUS1));
                        this.buttonList.add(new Button(6, this.field_146128_h + 1, this.field_146129_i + 1, 16, 16, "<*", IItemConfigField.EnumButton.MIN));
                        this.buttonList.add(new Button(7, this.field_146128_h + this.field_146120_f - 17, this.field_146129_i + 1, 16, 16, "*>", IItemConfigField.EnumButton.MAX));
                    }
                    case SELECTIONS: {
                        if (this.dropDownPos == 1.0f) {
                            final Map<Integer, String> values = this.activeButton.field.getValues();
                            int i = 0;
                            for (final Integer index : values.keySet()) {
                                int cols = values.size() / 8 + ((values.size() % 8 > 0) ? 1 : 0);
                                if (this.field_146120_f - this.field_146120_f / cols * cols >= this.field_146120_f / cols) {
                                    ++cols;
                                }
                                final int col = i % cols;
                                final int xPos = this.field_146128_h + this.field_146120_f / cols * col;
                                final int xSize = this.field_146120_f / cols + 1;
                                final int yp = 5 + this.field_146129_i + 18 + i / cols * 12;
                                this.buttonList.add(new Button(9 + i, xPos + 1, yp, xSize - 2, 11, values.get(index), IItemConfigField.EnumButton.SELECTION, index));
                                ++i;
                            }
                            break;
                        }
                        break;
                    }
                    case TOGGLE: {
                        this.buttonList.add(new Button(8, this.field_146128_h + this.field_146120_f / 2 - 159, this.field_146129_i + 1, 318, 16, "", IItemConfigField.EnumButton.TOGGLE));
                        break;
                    }
                }
            }
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float pt) {
            this.updateActiveButton();
            if (this.activeButton == null) {
                return;
            }
            final IItemConfigField field = this.activeButton.field;
            switch (this.activeButton.field.getType()) {
                case PLUS3_MINUS3:
                case PLUS2_MINUS2:
                case PLUS1_MINUS1: {
                    GuiHelper.drawCenteredString(mc.field_71466_p, field.getReadableValue(), this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + 1, 16777215, false);
                    GuiHelper.drawCenteredString(mc.field_71466_p, I18n.func_135052_a("gui.de.min.txt", new Object[0]) + ": " + field.getMin() + " - " + I18n.func_135052_a("gui.de.max.txt", new Object[0]) + ": " + field.getMax(), this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + 10, 16777215, false);
                    break;
                }
                case SLIDER: {
                    double sliderPos = field.getFractionalValue();
                    if (this.isDragging) {
                        sliderPos = (mouseX - 3 - (this.field_146128_h + 4.0)) / (this.field_146120_f - 14.0);
                        if (sliderPos > 1.0) {
                            sliderPos = 1.0;
                        }
                        else if (sliderPos < 0.0) {
                            sliderPos = 0.0;
                        }
                        final double n = sliderPos;
                        this.releasePos = n;
                        this.dragPos = n;
                        this.dragTick = 20;
                    }
                    if (this.dragTick > 0) {
                        if (this.dragTick < 10) {
                            final double trans = 1.0 - this.dragTick / 10.0;
                            sliderPos = this.dragPos + trans * (sliderPos - this.dragPos);
                        }
                        else {
                            sliderPos = this.dragPos;
                        }
                        --this.dragTick;
                    }
                    final int pos = (int)((this.field_146120_f - 14) * sliderPos);
                    final boolean mouseOver = GuiHelper.isInRect(this.field_146128_h + 3, this.field_146129_i + 3, this.field_146120_f - 6, 12, mouseX, mouseY) || this.isDragging;
                    GuiHelper.drawColouredRect(this.field_146128_h + 4, this.field_146129_i + 8, this.field_146120_f - 8, 2, -14540254);
                    GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 2, 3, 14, -8978432);
                    GuiHelper.drawColouredRect(this.field_146128_h + this.field_146120_f - 4, this.field_146129_i + 2, 3, 14, -8978432);
                    GuiHelper.drawColouredRect(this.field_146128_h + 4 + pos, this.field_146129_i + 3, 6, 12, mouseOver ? -16711936 : -65536);
                    GuiHelper.drawColouredRect(this.field_146128_h + 5 + pos, this.field_146129_i + 4, 4, 10, -16777216);
                    final int txtWidth = mc.field_71466_p.func_78256_a(this.isDragging ? field.getValueFraction(sliderPos) : field.getReadableValue());
                    GuiHelper.drawColouredRect(this.field_146128_h + this.field_146120_f / 2 - txtWidth / 2, this.field_146129_i, txtWidth, 8, -2013265920);
                    GuiHelper.drawCenteredString(mc.field_71466_p, this.isDragging ? field.getValueFraction(sliderPos) : field.getReadableValue(), this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + 1, 16777215, false);
                    break;
                }
                case SELECTIONS: {
                    final boolean mouseOver = GuiHelper.isInRect(this.field_146128_h + 1, this.field_146129_i + 1, this.field_146120_f - 2, 16, mouseX, mouseY);
                    final int border = mouseOver ? -16737895 : -14548941;
                    GuiHelper.drawColouredRect(this.field_146128_h + 1, this.field_146129_i + 1, this.field_146120_f - 2, 16, border);
                    GuiHelper.drawColouredRect(this.field_146128_h + 2, this.field_146129_i + 2, this.field_146120_f - 4, 14, -16777216);
                    GuiHelper.drawCenteredString(mc.field_71466_p, field.getReadableValue(), this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + 5, 16777215, false);
                    break;
                }
            }
            if (this.dropDownPos > 0.0f) {
                final int h = ((this.dropDownPos < 1.0f) ? ((int)(this.field_146121_g + GuiConfigureTool.this.partialTick)) : this.field_146121_g) - 20;
                GuiHelper.drawColouredRect(this.field_146128_h, this.field_146129_i + 20, this.field_146120_f, h, -16777216);
            }
            for (final Button button : this.buttonList) {
                button.drawButton(mc, mouseX, mouseY);
            }
        }
        
        public void drawToolTips(final Minecraft mc, final int mouseX, final int mouseY) {
            if (this.activeButton == null) {
                return;
            }
            final IItemConfigField field = this.activeButton.field;
            switch (this.activeButton.field.getType()) {
                case TOGGLE: {
                    GuiHelper.drawCenteredString(mc.field_71466_p, field.getReadableValue(), this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + 5, 16777215, false);
                    break;
                }
            }
        }
        
        private void updateActiveButton() {
            final int currentButton = (this.activeButton == null) ? -1 : this.activeButton.field_146127_k;
            if (this.gui.selected >= 0 && this.gui.selected < this.gui.fieldButtons.length && this.gui.fieldButtons[this.gui.selected].field != null) {
                this.activeButton = this.gui.fieldButtons[this.gui.selected];
                if (currentButton != this.activeButton.field_146127_k) {
                    this.dropDownActive = false;
                    this.initSubButtons();
                }
            }
            else {
                this.activeButton = null;
                this.buttonList.clear();
            }
        }
        
        public void onUpdate() {
            if (this.dropDownActive && this.dropDownPos < 1.0f) {
                this.dropDownPos += 0.2f;
                if (this.dropDownPos > 1.0f) {
                    this.dropDownPos = 1.0f;
                }
                this.field_146121_g = 18 + (int)(this.dropDownPos * 103.0);
                this.initSubButtons();
            }
            else if (!this.dropDownActive && this.dropDownPos > 0.0f) {
                this.dropDownPos -= 0.2f;
                if (this.dropDownPos < 0.0f) {
                    this.dropDownPos = 0.0f;
                }
                this.field_146121_g = 18 + (int)(this.dropDownPos * 100.0);
                this.initSubButtons();
            }
        }
        
        public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
            if (this.activeButton == null || this.activeButton.field == null) {
                return super.func_146116_c(mc, mouseX, mouseY);
            }
            for (final Button button : this.buttonList) {
                if (button.enabled && button.buttonPressed(mc, mouseX, mouseY)) {
                    this.buttonClicked(button);
                }
            }
            switch (this.activeButton.field.getType()) {
                case SLIDER: {
                    this.isDragging = GuiHelper.isInRect(this.field_146128_h + 3, this.field_146129_i + 3, this.field_146120_f - 6, 12, mouseX, mouseY);
                    if (this.isDragging) {
                        mc.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
                        break;
                    }
                    break;
                }
                case SELECTIONS: {
                    if (GuiHelper.isInRect(this.field_146128_h, this.field_146129_i, this.field_146120_f, 18, mouseX, mouseY)) {
                        this.dropDownActive = !this.dropDownActive;
                        super.func_146113_a(mc.func_147118_V());
                        break;
                    }
                    break;
                }
            }
            return super.func_146116_c(mc, mouseX, mouseY);
        }
        
        protected void func_146119_b(final Minecraft mc, final int mouseX, final int mouseY) {
            if (this.activeButton == null) {
                return;
            }
            switch (this.activeButton.field.getType()) {
                case PLUS3_MINUS3:
                case PLUS2_MINUS2:
                case PLUS1_MINUS1: {}
            }
        }
        
        public void func_146118_a(final int mouseX, final int mouseY) {
            if (this.activeButton != null && this.activeButton.field != null) {
                switch (this.activeButton.field.getType()) {
                    case SLIDER: {
                        if (this.isDragging) {
                            final double pos = (mouseX - 3 - (this.field_146128_h + 4.0)) / (this.field_146120_f - 14.0);
                            DraconicEvolution.network.sendToServer((IMessage)new PacketConfigureTool(GuiConfigureTool.this.slot, this.activeButton.field.getName(), IItemConfigField.EnumButton.SLIDER.index, (int)(pos * 10000.0)));
                            GuiConfigureTool.this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 0.9f));
                            break;
                        }
                        break;
                    }
                }
            }
            this.isDragging = false;
        }
        
        public void func_146113_a(final SoundHandler soundHandlerIn) {
        }
        
        private void buttonClicked(final Button button) {
            this.updateActiveButton();
            if (this.activeButton == null) {
                return;
            }
            DraconicEvolution.network.sendToServer((IMessage)new PacketConfigureTool(GuiConfigureTool.this.slot, this.activeButton.field.getName(), button.enumButton.index, button.selectionIndex));
            GuiConfigureTool.this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
        
        public class Button
        {
            public final int id;
            public final int x;
            public final int y;
            public final int width;
            public final int height;
            public final String text;
            public boolean enabled;
            public final IItemConfigField.EnumButton enumButton;
            public int selectionIndex;
            
            public Button(final int id, final int x, final int y, final int width, final int height, final String text, final IItemConfigField.EnumButton enumButton) {
                this.enabled = true;
                this.id = id;
                this.x = x;
                this.y = y;
                this.width = width;
                this.height = height;
                this.text = text;
                this.enumButton = enumButton;
                this.selectionIndex = 0;
            }
            
            public Button(final AdjusterButton this$1, final int id, final int x, final int y, final int width, final int height, final String text, final IItemConfigField.EnumButton enumButton, final int selectionIndex) {
                this(this$1, id, x, y, width, height, text, enumButton);
                this.selectionIndex = selectionIndex;
            }
            
            public void drawButton(final Minecraft mc, final int mouseX, final int mouseY) {
                if (this.enabled) {
                    final boolean mouseOver = GuiHelper.isInRect(this.x, this.y, this.width, this.height, mouseX, mouseY);
                    final int border = mouseOver ? -16736256 : -6291456;
                    GuiHelper.drawColouredRect(this.x, this.y, this.width, this.height, border);
                    GuiHelper.drawColouredRect(this.x + 1, this.y + 1, this.width - 2, this.height - 2, -16777216);
                    GuiHelper.drawCenteredString(mc.field_71466_p, this.text, this.x + this.width / 2, this.y + this.height / 2 - mc.field_71466_p.field_78288_b / 2 + 1, 16777215, false);
                }
            }
            
            public boolean buttonPressed(final Minecraft mc, final int mouseX, final int mouseY) {
                return GuiHelper.isInRect(this.x, this.y, this.width, this.height, mouseX, mouseY);
            }
        }
    }
}
