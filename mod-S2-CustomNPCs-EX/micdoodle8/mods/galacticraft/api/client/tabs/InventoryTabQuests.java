// 
// Decompiled by Procyon v0.6.0
// 

package micdoodle8.mods.galacticraft.api.client.tabs;

import java.util.Iterator;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import java.util.Arrays;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.util.CustomNPCsScheduler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.gui.player.GuiQuestLog;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import noppes.npcs.client.ClientProxy;
import noppes.npcs.NoppesStringUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;

public class InventoryTabQuests extends AbstractTab
{
    public InventoryTabQuests() {
        super(0, 0, 0, new ItemStack(Items.field_151122_aG));
        this.field_146126_j = NoppesStringUtils.translate("quest.quest") + "(" + GameSettings.func_74298_c(ClientProxy.QuestLog.func_151463_i()) + ")";
    }
    
    @Override
    public void onTabClicked() {
        CustomNPCsScheduler.runTack(() -> {
            final Minecraft mc = Minecraft.func_71410_x();
            mc.func_147108_a((GuiScreen)new GuiQuestLog((EntityPlayer)mc.field_71439_g));
        });
    }
    
    @Override
    public boolean shouldAddToList() {
        return true;
    }
    
    @Override
    public void func_191745_a(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146124_l || !this.field_146125_m) {
            super.func_191745_a(minecraft, mouseX, mouseY, partialTicks);
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final boolean hovered = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
        if (hovered) {
            final int x = mouseX + mc.field_71466_p.func_78256_a(this.field_146126_j);
            GlStateManager.func_179109_b((float)x, (float)(this.field_146129_i + 2), 0.0f);
            this.drawHoveringText(Arrays.asList(this.field_146126_j), 0, 0, mc.field_71466_p);
            GlStateManager.func_179109_b((float)(-x), (float)(-(this.field_146129_i + 2)), 0.0f);
        }
        super.func_191745_a(minecraft, mouseX, mouseY, partialTicks);
    }
    
    protected void drawHoveringText(final List list, final int x, final int y, final FontRenderer font) {
        if (list.isEmpty()) {
            return;
        }
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        int k = 0;
        for (final String s : list) {
            final int l = font.func_78256_a(s);
            if (l > k) {
                k = l;
            }
        }
        int j2 = x + 12;
        int k2 = y - 12;
        int i1 = 8;
        if (list.size() > 1) {
            i1 += 2 + (list.size() - 1) * 10;
        }
        if (j2 + k > this.field_146120_f) {
            j2 -= 28 + k;
        }
        if (k2 + i1 + 6 > this.field_146121_g) {
            k2 = this.field_146121_g - i1 - 6;
        }
        this.field_73735_i = 300.0f;
        this.itemRender.field_77023_b = 300.0f;
        final int j3 = -267386864;
        this.func_73733_a(j2 - 3, k2 - 4, j2 + k + 3, k2 - 3, j3, j3);
        this.func_73733_a(j2 - 3, k2 + i1 + 3, j2 + k + 3, k2 + i1 + 4, j3, j3);
        this.func_73733_a(j2 - 3, k2 - 3, j2 + k + 3, k2 + i1 + 3, j3, j3);
        this.func_73733_a(j2 - 4, k2 - 3, j2 - 3, k2 + i1 + 3, j3, j3);
        this.func_73733_a(j2 + k + 3, k2 - 3, j2 + k + 4, k2 + i1 + 3, j3, j3);
        final int k3 = 1347420415;
        final int l2 = (k3 & 0xFEFEFE) >> 1 | (k3 & 0xFF000000);
        this.func_73733_a(j2 - 3, k2 - 3 + 1, j2 - 3 + 1, k2 + i1 + 3 - 1, k3, l2);
        this.func_73733_a(j2 + k + 2, k2 - 3 + 1, j2 + k + 3, k2 + i1 + 3 - 1, k3, l2);
        this.func_73733_a(j2 - 3, k2 - 3, j2 + k + 3, k2 - 3 + 1, k3, k3);
        this.func_73733_a(j2 - 3, k2 + i1 + 2, j2 + k + 3, k2 + i1 + 3, l2, l2);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            final String s2 = list.get(i2);
            font.func_175063_a(s2, (float)j2, (float)k2, -1);
            if (i2 == 0) {
                k2 += 2;
            }
            k2 += 10;
        }
        this.field_73735_i = 0.0f;
        this.itemRender.field_77023_b = 0.0f;
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        RenderHelper.func_74519_b();
        GlStateManager.func_179091_B();
    }
}
