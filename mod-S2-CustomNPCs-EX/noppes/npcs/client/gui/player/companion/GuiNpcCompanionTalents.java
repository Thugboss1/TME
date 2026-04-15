// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player.companion;

import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.CustomNpcResourceListener;
import net.minecraft.client.gui.Gui;
import org.lwjgl.input.Mouse;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcs;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import noppes.npcs.constants.EnumCompanionTalent;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import noppes.npcs.NoppesStringUtils;
import java.util.HashMap;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.client.gui.util.GuiNpcButton;
import java.util.Map;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiNpcCompanionTalents extends GuiNPCInterface
{
    private RoleCompanion role;
    private Map<Integer, GuiTalent> talents;
    private GuiNpcButton selected;
    private long lastPressedTime;
    private long startPressedTime;
    
    public GuiNpcCompanionTalents(final EntityNPCInterface npc) {
        super(npc);
        this.talents = new HashMap<Integer, GuiTalent>();
        this.lastPressedTime = 0L;
        this.startPressedTime = 0L;
        this.role = (RoleCompanion)npc.roleInterface;
        this.closeOnEsc = true;
        this.setBackground("companion_empty.png");
        this.xSize = 171;
        this.ySize = 166;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.talents = new HashMap<Integer, GuiTalent>();
        final int y = this.guiTop + 12;
        this.addLabel(new GuiNpcLabel(0, NoppesStringUtils.translate("quest.exp", ": "), this.guiLeft + 4, this.guiTop + 10));
        GuiNpcCompanionStats.addTopMenu(this.role, this, 2);
        int i = 0;
        for (final EnumCompanionTalent e : this.role.talents.keySet()) {
            this.addTalent(i++, e);
        }
    }
    
    private void addTalent(final int i, final EnumCompanionTalent talent) {
        int y = this.guiTop + 28 + i / 2 * 26;
        final int x = this.guiLeft + 4 + i % 2 * 84;
        final GuiTalent gui = new GuiTalent(this.role, talent, x, y);
        gui.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        this.talents.put(i, gui);
        if (this.role.getTalentLevel(talent) < 5) {
            this.addButton(new GuiNpcButton(i + 10, x + 26, y, 14, 14, "+"));
            y += 8;
        }
        this.addLabel(new GuiNpcLabel(i, this.role.talents.get(talent) + "/" + this.role.getNextLevel(talent), x + 26, y + 8));
    }
    
    public void func_146284_a(final GuiButton guibutton) {
        super.func_146284_a(guibutton);
        final int id = guibutton.field_146127_k;
        if (id == 1) {
            CustomNpcs.proxy.openGui(this.npc, EnumGuiType.Companion);
        }
        if (id == 3) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.CompanionOpenInv, new Object[0]);
        }
        if (id >= 10) {
            this.selected = (GuiNpcButton)guibutton;
            final long func_72820_D = this.field_146297_k.field_71441_e.func_72820_D();
            this.startPressedTime = func_72820_D;
            this.lastPressedTime = func_72820_D;
            this.addExperience(1);
        }
    }
    
    private void addExperience(int exp) {
        final EnumCompanionTalent talent = this.talents.get(this.selected.field_146127_k - 10).talent;
        if (!this.role.canAddExp(-exp) && this.role.currentExp <= 0) {
            return;
        }
        if (exp > this.role.currentExp) {
            exp = this.role.currentExp;
        }
        NoppesUtilPlayer.sendData(EnumPlayerPacket.CompanionTalentExp, talent.ordinal(), exp);
        this.role.talents.put(talent, this.role.talents.get(talent) + exp);
        this.role.addExp(-exp);
        this.getLabel(this.selected.field_146127_k - 10).label = this.role.talents.get(talent) + "/" + this.role.getNextLevel(talent);
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        super.func_73863_a(i, j, f);
        if (this.selected != null && this.field_146297_k.field_71441_e.func_72820_D() - this.startPressedTime > 4L && this.lastPressedTime < this.field_146297_k.field_71441_e.func_72820_D() && this.field_146297_k.field_71441_e.func_72820_D() % 4L == 0L) {
            if (this.selected.func_146116_c(this.field_146297_k, i, j) && Mouse.isButtonDown(0)) {
                this.lastPressedTime = this.field_146297_k.field_71441_e.func_72820_D();
                if (this.lastPressedTime - this.startPressedTime < 20L) {
                    this.addExperience(1);
                }
                else if (this.lastPressedTime - this.startPressedTime < 40L) {
                    this.addExperience(2);
                }
                else if (this.lastPressedTime - this.startPressedTime < 60L) {
                    this.addExperience(4);
                }
                else if (this.lastPressedTime - this.startPressedTime < 90L) {
                    this.addExperience(8);
                }
                else if (this.lastPressedTime - this.startPressedTime < 140L) {
                    this.addExperience(14);
                }
                else {
                    this.addExperience(28);
                }
            }
            else {
                this.lastPressedTime = 0L;
                this.selected = null;
            }
        }
        this.field_146297_k.func_110434_K().func_110577_a(Gui.field_110324_m);
        this.func_73729_b(this.guiLeft + 4, this.guiTop + 20, 10, 64, 162, 5);
        if (this.role.currentExp > 0) {
            float v = 1.0f * this.role.currentExp / this.role.getMaxExp();
            if (v > 1.0f) {
                v = 1.0f;
            }
            this.func_73729_b(this.guiLeft + 4, this.guiTop + 20, 10, 69, (int)(v * 162.0f), 5);
        }
        final String s = this.role.currentExp + "\\" + this.role.getMaxExp();
        this.field_146297_k.field_71466_p.func_78276_b(s, this.guiLeft + this.xSize / 2 - this.field_146297_k.field_71466_p.func_78256_a(s) / 2, this.guiTop + 10, CustomNpcResourceListener.DefaultTextColor);
        for (final GuiTalent talent : this.talents.values()) {
            talent.func_73863_a(i, j, f);
        }
    }
    
    @Override
    public void save() {
    }
    
    public static class GuiTalent extends GuiScreen
    {
        private EnumCompanionTalent talent;
        private int x;
        private int y;
        private RoleCompanion role;
        private static final ResourceLocation resource;
        
        public GuiTalent(final RoleCompanion role, final EnumCompanionTalent talent, final int x, final int y) {
            this.talent = talent;
            this.x = x;
            this.y = y;
            this.role = role;
        }
        
        public void func_73863_a(final int i, final int j, final float f) {
            final Minecraft mc = Minecraft.func_71410_x();
            mc.func_110434_K().func_110577_a(GuiTalent.resource);
            ItemStack item = this.talent.item;
            if (item.func_77973_b() == null) {
                item = new ItemStack(Blocks.field_150346_d);
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GlStateManager.func_179147_l();
            final boolean hover = this.x < i && this.x + 24 > i && this.y < j && this.y + 24 > j;
            this.func_73729_b(this.x, this.y, 0, hover ? 24 : 0, 24, 24);
            this.field_73735_i = 100.0f;
            this.field_146296_j.field_77023_b = 100.0f;
            GlStateManager.func_179145_e();
            GlStateManager.func_179091_B();
            RenderHelper.func_74520_c();
            this.field_146296_j.func_180450_b(item, this.x + 4, this.y + 4);
            this.field_146296_j.func_175030_a(mc.field_71466_p, item, this.x + 4, this.y + 4);
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179109_b(0.0f, 0.0f, 200.0f);
            this.func_73732_a(mc.field_71466_p, this.role.getTalentLevel(this.talent) + "", this.x + 20, this.y + 16, 16777215);
            this.field_146296_j.field_77023_b = 0.0f;
            this.field_73735_i = 0.0f;
            GlStateManager.func_179121_F();
        }
        
        static {
            resource = new ResourceLocation("customnpcs:textures/gui/talent.png");
        }
    }
}
