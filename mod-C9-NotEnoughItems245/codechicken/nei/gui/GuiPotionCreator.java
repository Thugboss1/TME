// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.gui;

import codechicken.lib.gui.GuiCCTextField;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.potion.PotionEffect;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Dimension;
import java.util.Iterator;
import net.minecraft.potion.Potion;
import java.util.ArrayList;
import codechicken.lib.gui.GuiScrollSlot;
import codechicken.lib.gui.GuiWidget;
import codechicken.lib.util.FontUtils;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import codechicken.nei.container.ContainerPotionCreator;
import codechicken.lib.gui.GuiCCButton;
import codechicken.lib.inventory.container.GuiContainerWidget;

public class GuiPotionCreator extends GuiContainerWidget
{
    int amplifier;
    GuiCCButton ampDown;
    GuiCCButton ampUp;
    GuiSlotPotionEffects slotPotionEffects;
    GuiDurationField durationField;
    ContainerPotionCreator container;
    
    public GuiPotionCreator(final InventoryPlayer inventoryplayer) {
        super((Container)new ContainerPotionCreator(inventoryplayer, (IInventory)new ContainerPotionCreator.InventoryPotionStore()), 176, 208);
        this.amplifier = 0;
        this.container = (ContainerPotionCreator)this.field_147002_h;
    }
    
    public void applyEffect() {
        if (this.slotPotionEffects.selectedslot >= 0) {
            this.container.setPotionEffect(this.slotPotionEffects.selectedPotion(), this.durationField.getDurationTicks(), this.amplifier);
        }
    }
    
    public String translateAmplifier(final int amplifier) {
        switch (amplifier) {
            case 0: {
                return "I";
            }
            case 1: {
                return "II";
            }
            case 2: {
                return "III";
            }
            case 3: {
                return "IV";
            }
            case 4: {
                return "V";
            }
            default: {
                return Integer.toString(amplifier);
            }
        }
    }
    
    public void validateInputButtons() {
        this.ampDown.setEnabled(this.amplifier > 0);
        this.ampUp.setEnabled(this.amplifier < 3);
    }
    
    protected void func_146979_b(final int par1, final int par2) {
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void drawBackground() {
        TextureUtils.changeTexture("nei:textures/gui/potion.png");
        this.func_73729_b(0, 0, 0, 0, this.field_146999_f, this.field_147000_g);
        FontUtils.drawCenteredString("Favourite Potions", this.field_146999_f / 2, 4, 4210752);
        this.field_146289_q.func_78276_b("Duration", 12, 40, 4210752);
        this.field_146289_q.func_78276_b("Level", 19, 73, 4210752);
        FontUtils.drawCenteredString(this.translateAmplifier(this.amplifier), 33, 86, -10461088);
    }
    
    public void addWidgets() {
        this.add((GuiWidget)(this.ampDown = new GuiCCButton(10, 84, 12, 12, "<").setActionCommand("ampDown")));
        this.add((GuiWidget)(this.ampUp = new GuiCCButton(44, 84, 12, 12, ">").setActionCommand("ampUp")));
        this.add((GuiWidget)(this.durationField = new GuiDurationField(15, 53, 35, 12)));
        this.add((GuiWidget)(this.slotPotionEffects = new GuiSlotPotionEffects(60, 38)));
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.slotPotionEffects.setEnabled(!this.container.potionInv.func_70301_a(0).func_190926_b());
    }
    
    public void actionPerformed(final String ident, final Object... params) {
        if (ident.equals("ampDown")) {
            --this.amplifier;
        }
        else if (ident.equals("ampUp")) {
            ++this.amplifier;
        }
        this.applyEffect();
        this.validateInputButtons();
    }
    
    public class GuiSlotPotionEffects extends GuiScrollSlot
    {
        public int selectedslot;
        public boolean enabled;
        private ArrayList<Potion> validPotions;
        
        public GuiSlotPotionEffects(final int x, final int y) {
            super(x, y, 108, 76);
            this.selectedslot = -1;
            this.enabled = true;
            this.validPotions = new ArrayList<Potion>();
            for (final Potion p : Potion.field_188414_b) {
                if (p != null) {
                    this.validPotions.add(p);
                }
            }
            this.setSmoothScroll(false);
            this.setMargins(0, 0, 0, 0);
        }
        
        public int getSlotHeight(final int slot) {
            return 19;
        }
        
        public void drawBackground(final float frame) {
            super.drawBackground(frame);
            func_73734_a(this.x, this.y, this.x + this.width, this.y + this.height, -16777216);
        }
        
        public void drawOverlay(final float frame) {
        }
        
        public int scrollbarGuideAlignment() {
            return 0;
        }
        
        public Dimension scrollbarDim() {
            final Dimension dim = super.scrollbarDim();
            dim.width = 7;
            return dim;
        }
        
        protected void drawSlot(final int slot, final int x, final int y, final int mx, final int my, final float frame) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final Potion potion = this.validPotions.get(slot);
            PotionEffect effect = this.getEffect(potion);
            final boolean blank = effect == null;
            if (effect == null) {
                effect = new PotionEffect(potion, 1200, 0);
            }
            final int shade = (this.selectedslot == slot) ? 2 : (blank ? 1 : 0);
            TextureUtils.changeTexture("textures/gui/container/enchanting_table.png");
            this.func_73729_b(x, y, 0, 166 + this.getSlotHeight(slot) * shade, this.width - 30, this.getSlotHeight(slot));
            this.func_73729_b(x + this.width - 30, y, this.width - 23, 166 + this.getSlotHeight(slot) * shade, 30, this.getSlotHeight(slot));
            if (potion.func_76400_d()) {
                TextureUtils.changeTexture("textures/gui/container/inventory.png");
                final int icon = potion.func_76392_e();
                this.func_73729_b(x + 1, y + 1, icon % 8 * 18, 198 + icon / 8 * 18, 18, 18);
            }
            final String name = I18n.func_74838_a(potion.func_76393_a());
            final String amp = (effect.func_76458_c() > 0) ? (" " + GuiPotionCreator.this.translateAmplifier(effect.func_76458_c())) : "";
            int textColour = (shade == 0) ? 6839882 : ((shade == 1) ? 4226832 : 16777088);
            if (this.fontRenderer.func_78256_a(name + amp) < this.width - 20) {
                this.fontRenderer.func_78276_b(name + amp, x + 20, y + 1, textColour);
            }
            else {
                this.fontRenderer.func_78276_b(name, x + 20, y + 1, textColour);
                FontUtils.drawRightString(amp, x + this.width - 10, y + 10, textColour);
            }
            final String duration = Potion.func_188410_a(effect, 1.0f);
            textColour = ((shade == 0) ? 10526880 : ((shade == 1) ? 8421504 : 13421772));
            this.fontRenderer.func_175063_a(duration, (float)(x + 20), (float)(y + 10), textColour);
        }
        
        private PotionEffect getEffect(final Potion potion) {
            final ItemStack potionStack = GuiPotionCreator.this.container.potionInv.func_70301_a(0);
            if (!potionStack.func_190926_b() && potionStack.func_77942_o() && potionStack.func_77978_p().func_74764_b("CustomPotionEffects")) {
                final NBTTagList potionTagList = potionStack.func_77978_p().func_150295_c("CustomPotionEffects", 10);
                for (int i = 0; i < potionTagList.func_74745_c(); ++i) {
                    final PotionEffect effect = PotionEffect.func_82722_b(potionTagList.func_150305_b(i));
                    if (effect.func_188419_a() == potion) {
                        return effect;
                    }
                }
            }
            return null;
        }
        
        protected int getNumSlots() {
            return this.validPotions.size();
        }
        
        protected void slotClicked(final int slot, final int button, final int mx, final int my, final int count) {
            if (!this.enabled) {
                return;
            }
            if (button == 0) {
                this.select(slot);
                GuiPotionCreator.this.applyEffect();
            }
            else if (button == 1) {
                this.deselect();
                GuiPotionCreator.this.container.removePotionEffect(this.validPotions.get(slot));
            }
        }
        
        public void selectNext() {
            if (this.selectedslot >= 0 && this.selectedslot + 1 < this.getNumSlots()) {
                this.select(this.selectedslot + 1);
                this.showSlot(this.selectedslot);
            }
        }
        
        public void selectPrev() {
            if (this.selectedslot > 0) {
                this.select(this.selectedslot - 1);
                this.showSlot(this.selectedslot);
            }
        }
        
        public void setEnabled(final boolean b) {
            if (b == this.enabled) {
                return;
            }
            if (!(this.enabled = b)) {
                this.deselect();
            }
        }
        
        private void select(final int slot) {
            this.selectedslot = slot;
            GuiPotionCreator.this.durationField.setEnabled(true);
            PotionEffect effect = this.getEffect(this.validPotions.get(slot));
            if (effect == null) {
                effect = new PotionEffect((Potion)this.validPotions.get(slot), 1200, 0);
            }
            GuiPotionCreator.this.durationField.setDurationTicks(effect.func_76459_b());
            GuiPotionCreator.this.amplifier = effect.func_76458_c();
            GuiPotionCreator.this.validateInputButtons();
        }
        
        private void deselect() {
            this.selectedslot = -1;
            GuiPotionCreator.this.durationField.setEnabled(false);
            GuiPotionCreator.this.ampDown.setEnabled(false);
            GuiPotionCreator.this.ampUp.setEnabled(false);
        }
        
        public Potion selectedPotion() {
            return this.validPotions.get(this.selectedslot);
        }
    }
    
    public class GuiDurationField extends GuiCCTextField
    {
        private String baseValue;
        
        public GuiDurationField(final int x, final int y, final int width, final int height) {
            super(x, y, width, height, "100");
            this.setMaxStringLength(4);
            this.setAllowedCharacters("0123456789");
            this.baseValue = this.getText();
        }
        
        public void setDurationTicks(int i) {
            i /= 20;
            final String minutes = Integer.toString(i / 60);
            String seconds = Integer.toString(i % 60);
            if (seconds.length() == 1) {
                seconds = '0' + seconds;
            }
            this.setText(minutes + seconds);
        }
        
        public void setEnabled(final boolean b) {
            super.setEnabled(b);
            if (!this.isEnabled()) {
                this.setText("100");
            }
        }
        
        public void onFocusChanged() {
            if (this.isFocused()) {
                this.baseValue = this.getText();
            }
            else if (!this.validateValue()) {
                this.setText(this.baseValue);
            }
            else {
                GuiPotionCreator.this.applyEffect();
            }
        }
        
        public void onTextChanged(final String oldText) {
            GuiPotionCreator.this.validateInputButtons();
        }
        
        private boolean validateValue() {
            try {
                final int i = Integer.parseInt(this.getText());
                return i > 1 && this.getDurationTicks() < 32767 && i / 100 <= 60 && i % 100 < 60;
            }
            catch (final NumberFormatException nfe) {
                return false;
            }
        }
        
        public void drawText() {
            final String s = this.getText();
            final String seconds = s.substring(Math.max(0, s.length() - 2), Math.max(0, s.length() - 2) + Math.min(s.length(), 2));
            final String minutes = (s.length() < 3) ? "" : s.substring(0, s.length() - 2);
            final int ty = this.y + this.height / 2 - 4;
            final int tcolour = this.getTextColour();
            FontUtils.drawCenteredString(":", this.x + this.width / 2 + 1, ty, tcolour);
            FontUtils.drawRightString(seconds, this.x + this.width - 3, ty, tcolour);
            FontUtils.drawRightString(minutes, this.x + this.width / 2 - 1, ty, tcolour);
        }
        
        public int getTextColour() {
            return this.isFocused() ? 13421772 : 9474192;
        }
        
        public int getDurationTicks() {
            final int i = Integer.parseInt(this.getText());
            return (i / 100 * 60 + i % 100) * 20;
        }
    }
}
