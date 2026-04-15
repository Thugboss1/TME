// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import net.minecraft.client.gui.GuiButton;
import noppes.npcs.ai.EntityAIAnimation;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import noppes.npcs.entity.data.DataAI;
import noppes.npcs.client.gui.util.ITextfieldListener;
import noppes.npcs.client.gui.util.SubGuiInterface;

public class SubGuiNpcMovement extends SubGuiInterface implements ITextfieldListener
{
    private DataAI ai;
    
    public SubGuiNpcMovement(final DataAI ai) {
        this.ai = ai;
        this.setBackground("menubg.png");
        this.xSize = 256;
        this.ySize = 216;
        this.closeOnEsc = true;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        int y = this.guiTop + 4;
        this.addLabel(new GuiNpcLabel(0, "movement.type", this.guiLeft + 4, y + 5));
        this.addButton(new GuiNpcButton(0, this.guiLeft + 80, y, 100, 20, new String[] { "ai.standing", "ai.wandering", "ai.movingpath" }, this.ai.getMovingType()));
        final int i = 15;
        final int j = this.guiLeft + 80;
        y += 22;
        this.addButton(new GuiNpcButton(i, j, y, 100, 20, new String[] { "movement.ground", "movement.flying", "movement.swimming" }, this.ai.movementType));
        this.addLabel(new GuiNpcLabel(15, "movement.navigation", this.guiLeft + 4, y + 5));
        if (this.ai.getMovingType() == 1) {
            final int id = 4;
            final int k = this.guiLeft + 100;
            y += 22;
            this.addTextField(new GuiNpcTextField(id, this, k, y, 40, 20, this.ai.walkingRange + ""));
            this.getTextField(4).numbersOnly = true;
            this.getTextField(4).setMinMaxDefault(0, 1000, 10);
            this.addLabel(new GuiNpcLabel(4, "gui.range", this.guiLeft + 4, y + 5));
            final int l = 5;
            final int m = this.guiLeft + 100;
            y += 22;
            this.addButton(new GuiNpcButton(l, m, y, 50, 20, new String[] { "gui.no", "gui.yes" }, (int)(this.ai.npcInteracting ? 1 : 0)));
            this.addLabel(new GuiNpcLabel(5, "movement.wanderinteract", this.guiLeft + 4, y + 5));
            final int i2 = 9;
            final int j2 = this.guiLeft + 80;
            y += 22;
            this.addButton(new GuiNpcButton(i2, j2, y, 80, 20, new String[] { "gui.no", "gui.yes" }, (int)(this.ai.movingPause ? 1 : 0)));
            this.addLabel(new GuiNpcLabel(9, "movement.pauses", this.guiLeft + 4, y + 5));
        }
        else if (this.ai.getMovingType() == 0) {
            final int id2 = 7;
            final int i3 = this.guiLeft + 99;
            y += 22;
            this.addTextField(new GuiNpcTextField(id2, this, i3, y, 24, 20, (int)this.ai.bodyOffsetX + ""));
            this.addLabel(new GuiNpcLabel(17, "spawner.posoffset", this.guiLeft + 4, y + 5));
            this.addLabel(new GuiNpcLabel(7, "X:", this.guiLeft + 115, y + 5));
            this.getTextField(7).numbersOnly = true;
            this.getTextField(7).setMinMaxDefault(0, 10, 5);
            this.addLabel(new GuiNpcLabel(8, "Y:", this.guiLeft + 125, y + 5));
            this.addTextField(new GuiNpcTextField(8, this, this.guiLeft + 135, y, 24, 20, (int)this.ai.bodyOffsetY + ""));
            this.getTextField(8).numbersOnly = true;
            this.getTextField(8).setMinMaxDefault(0, 10, 5);
            this.addLabel(new GuiNpcLabel(9, "Z:", this.guiLeft + 161, y + 5));
            this.addTextField(new GuiNpcTextField(9, this, this.guiLeft + 171, y, 24, 20, (int)this.ai.bodyOffsetZ + ""));
            this.getTextField(9).numbersOnly = true;
            this.getTextField(9).setMinMaxDefault(0, 10, 5);
            final int i4 = 3;
            final int j3 = this.guiLeft + 80;
            y += 22;
            this.addButton(new GuiNpcButton(i4, j3, y, 100, 20, new String[] { "stats.normal", "movement.sitting", "movement.lying", "movement.hug", "movement.sneaking", "movement.dancing", "movement.aiming", "movement.crawling" }, this.ai.animationType));
            this.addLabel(new GuiNpcLabel(3, "movement.animation", this.guiLeft + 4, y + 5));
            if (this.ai.animationType != 2) {
                final int i5 = 4;
                final int j4 = this.guiLeft + 80;
                y += 22;
                this.addButton(new GuiNpcButton(i5, j4, y, 80, 20, new String[] { "movement.body", "movement.manual", "movement.stalking", "movement.head" }, this.ai.getStandingType()));
                this.addLabel(new GuiNpcLabel(1, "movement.rotation", this.guiLeft + 4, y + 5));
            }
            else {
                final int id3 = 5;
                final int i6 = this.guiLeft + 99;
                y += 22;
                this.addTextField(new GuiNpcTextField(id3, this, i6, y, 40, 20, this.ai.orientation + ""));
                this.getTextField(5).numbersOnly = true;
                this.getTextField(5).setMinMaxDefault(0, 359, 0);
                this.addLabel(new GuiNpcLabel(6, "movement.rotation", this.guiLeft + 4, y + 5));
                this.addLabel(new GuiNpcLabel(5, "(0-359)", this.guiLeft + 142, y + 5));
            }
            if (this.ai.getStandingType() == 1 || this.ai.getStandingType() == 3) {
                this.addTextField(new GuiNpcTextField(5, this, this.guiLeft + 165, y, 40, 20, this.ai.orientation + ""));
                this.getTextField(5).numbersOnly = true;
                this.getTextField(5).setMinMaxDefault(0, 359, 0);
                this.addLabel(new GuiNpcLabel(5, "(0-359)", this.guiLeft + 207, y + 5));
            }
        }
        if (this.ai.getMovingType() != 0) {
            final int i7 = 12;
            final int j5 = this.guiLeft + 80;
            y += 22;
            this.addButton(new GuiNpcButton(i7, j5, y, 100, 20, new String[] { "stats.normal", "movement.sneaking", "movement.aiming", "movement.dancing", "movement.crawling", "movement.hug" }, EntityAIAnimation.getWalkingAnimationGuiIndex(this.ai.animationType)));
            this.addLabel(new GuiNpcLabel(12, "movement.animation", this.guiLeft + 4, y + 5));
        }
        if (this.ai.getMovingType() == 2) {
            final int i8 = 8;
            final int j6 = this.guiLeft + 80;
            y += 22;
            this.addButton(new GuiNpcButton(i8, j6, y, 80, 20, new String[] { "ai.looping", "ai.backtracking" }, this.ai.movingPattern));
            this.addLabel(new GuiNpcLabel(8, "movement.name", this.guiLeft + 4, y + 5));
            final int i9 = 9;
            final int j7 = this.guiLeft + 80;
            y += 22;
            this.addButton(new GuiNpcButton(i9, j7, y, 80, 20, new String[] { "gui.no", "gui.yes" }, (int)(this.ai.movingPause ? 1 : 0)));
            this.addLabel(new GuiNpcLabel(9, "movement.pauses", this.guiLeft + 4, y + 5));
        }
        final int i10 = 13;
        final int j8 = this.guiLeft + 100;
        y += 22;
        this.addButton(new GuiNpcButton(i10, j8, y, 50, 20, new String[] { "gui.no", "gui.yes" }, (int)(this.ai.stopAndInteract ? 1 : 0)));
        this.addLabel(new GuiNpcLabel(13, "movement.stopinteract", this.guiLeft + 4, y + 5));
        final int id4 = 14;
        final int i11 = this.guiLeft + 80;
        y += 22;
        this.addTextField(new GuiNpcTextField(id4, this, i11, y, 50, 18, this.ai.getWalkingSpeed() + ""));
        this.getTextField(14).numbersOnly = true;
        this.getTextField(14).setMinMaxDefault(0, 10, 4);
        this.addLabel(new GuiNpcLabel(14, "stats.movespeed", this.guiLeft + 5, y + 5));
        this.addButton(new GuiNpcButton(66, this.guiLeft + 190, this.guiTop + 190, 60, 20, "gui.done"));
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        final GuiNpcButton button = (GuiNpcButton)guibutton;
        if (button.field_146127_k == 0) {
            this.ai.setMovingType(button.getValue());
            if (this.ai.getMovingType() != 0) {
                this.ai.animationType = 0;
                this.ai.setStandingType(0);
                final DataAI ai = this.ai;
                final DataAI ai2 = this.ai;
                final DataAI ai3 = this.ai;
                final float bodyOffsetX = 5.0f;
                ai3.bodyOffsetZ = bodyOffsetX;
                ai2.bodyOffsetY = bodyOffsetX;
                ai.bodyOffsetX = bodyOffsetX;
            }
            this.func_73866_w_();
        }
        else if (button.field_146127_k == 3) {
            this.ai.animationType = button.getValue();
            this.func_73866_w_();
        }
        else if (button.field_146127_k == 4) {
            this.ai.setStandingType(button.getValue());
            this.func_73866_w_();
        }
        else if (button.field_146127_k == 5) {
            this.ai.npcInteracting = (button.getValue() == 1);
        }
        else if (button.field_146127_k == 8) {
            this.ai.movingPattern = button.getValue();
        }
        else if (button.field_146127_k == 9) {
            this.ai.movingPause = (button.getValue() == 1);
        }
        else if (button.field_146127_k == 12) {
            if (button.getValue() == 0) {
                this.ai.animationType = 0;
            }
            if (button.getValue() == 1) {
                this.ai.animationType = 4;
            }
            if (button.getValue() == 2) {
                this.ai.animationType = 6;
            }
            if (button.getValue() == 3) {
                this.ai.animationType = 5;
            }
            if (button.getValue() == 4) {
                this.ai.animationType = 7;
            }
            if (button.getValue() == 5) {
                this.ai.animationType = 3;
            }
        }
        else if (button.field_146127_k == 13) {
            this.ai.stopAndInteract = (button.getValue() == 1);
        }
        else if (button.field_146127_k == 15) {
            this.ai.movementType = button.getValue();
        }
        else if (button.field_146127_k == 66) {
            this.close();
        }
    }
    
    @Override
    public void unFocused(final GuiNpcTextField textfield) {
        if (textfield.field_175208_g == 7) {
            this.ai.bodyOffsetX = (float)textfield.getInteger();
        }
        else if (textfield.field_175208_g == 8) {
            this.ai.bodyOffsetY = (float)textfield.getInteger();
        }
        else if (textfield.field_175208_g == 9) {
            this.ai.bodyOffsetZ = (float)textfield.getInteger();
        }
        else if (textfield.field_175208_g == 5) {
            this.ai.orientation = textfield.getInteger();
        }
        else if (textfield.field_175208_g == 4) {
            this.ai.walkingRange = textfield.getInteger();
        }
        else if (textfield.field_175208_g == 14) {
            this.ai.setWalkingSpeed(textfield.getInteger());
        }
    }
}
