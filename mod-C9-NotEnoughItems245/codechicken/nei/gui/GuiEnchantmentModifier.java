// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.gui;

import net.minecraft.client.gui.FontRenderer;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import codechicken.nei.NEIClientConfig;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.nei.util.NEIClientUtils;
import net.minecraft.inventory.Container;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import codechicken.nei.container.ContainerEnchantmentModifier;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiEnchantmentModifier extends GuiContainer
{
    ContainerEnchantmentModifier container;
    
    public GuiEnchantmentModifier(final InventoryPlayer inventoryplayer, final World world) {
        super((Container)new ContainerEnchantmentModifier(inventoryplayer, world));
        this.container = (ContainerEnchantmentModifier)this.field_147002_h;
        this.container.parentscreen = this;
    }
    
    protected void func_146979_b(final int par1, final int par2) {
        this.field_146289_q.func_78276_b(NEIClientUtils.translate("enchant", new Object[0]), 12, 6, 4210752);
        this.field_146289_q.func_78276_b(NEIClientUtils.translate("enchant.level", new Object[0]), 19, 20, 4210752);
    }
    
    protected void func_146976_a(final float f, final int i, final int j) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        TextureUtils.changeTexture("textures/gui/container/enchanting_table.png");
        GlStateManager.func_179109_b((float)this.field_147003_i, (float)this.field_147009_r, 0.0f);
        this.func_73729_b(0, 0, 0, 0, this.field_146999_f, this.field_147000_g);
        this.container.onUpdate(i, j);
        this.container.drawSlots(this);
        this.container.drawScrollBar(this);
        final String levelstring = "" + this.container.level;
        this.field_146289_q.func_78276_b(levelstring, 33 - this.field_146289_q.func_78256_a(levelstring) / 2, 34, -10461088);
        GlStateManager.func_179109_b((float)(-this.field_147003_i), (float)(-this.field_147009_r), 0.0f);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(new GuiNEIButton(0, this.field_146294_l / 2 - 78, this.field_146295_m / 2 - 52, 12, 12, "<"));
        this.field_146292_n.add(new GuiNEIButton(1, this.field_146294_l / 2 - 44, this.field_146295_m / 2 - 52, 12, 12, ">"));
        this.field_146292_n.add(new GuiNEIButton(2, this.field_146294_l / 2 - 80, this.field_146295_m / 2 - 15, 50, 12, this.lockDisplayString()));
    }
    
    private String lockDisplayString() {
        return validateEnchantments() ? NEIClientUtils.translate("enchant.locked", new Object[0]) : NEIClientUtils.translate("enchant.unlocked", new Object[0]);
    }
    
    public static boolean validateEnchantments() {
        return NEIClientConfig.world.nbt.func_74767_n("validateenchantments");
    }
    
    public static void toggleEnchantmentValidation() {
        NEIClientConfig.world.nbt.func_74757_a("validateenchantments", !validateEnchantments());
        NEIClientConfig.world.saveNBT();
    }
    
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 0) {
            this.changeLevel(-1);
        }
        else if (guibutton.field_146127_k == 1) {
            this.changeLevel(1);
        }
        else if (guibutton.field_146127_k == 2) {
            toggleEnchantmentValidation();
            this.container.updateEnchantmentOptions(validateEnchantments());
            guibutton.field_146126_j = this.lockDisplayString();
        }
    }
    
    private void changeLevel(final int i) {
        final ContainerEnchantmentModifier container = this.container;
        container.level += i;
        this.field_146292_n.get(0).field_146124_l = (this.container.level != 1);
        this.field_146292_n.get(1).field_146124_l = (this.container.level != 10);
    }
    
    protected void func_73864_a(final int i, final int j, final int k) throws IOException {
        if (this.container.clickButton(i, j, k)) {
            return;
        }
        if (this.container.clickScrollBar(i, j, k)) {
            return;
        }
        super.func_73864_a(i, j, k);
    }
    
    protected void func_146286_b(final int i, final int j, final int k) {
        this.container.mouseUp(i, j, k);
        super.func_146286_b(i, j, k);
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
}
