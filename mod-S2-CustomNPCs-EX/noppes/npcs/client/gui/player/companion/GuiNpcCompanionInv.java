// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player.companion;

import noppes.npcs.constants.EnumCompanionTalent;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcs;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.Container;
import noppes.npcs.containers.ContainerNPCCompanion;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface;

public class GuiNpcCompanionInv extends GuiContainerNPCInterface
{
    private final ResourceLocation resource;
    private final ResourceLocation slot;
    private EntityNPCInterface npc;
    private RoleCompanion role;
    
    public GuiNpcCompanionInv(final EntityNPCInterface npc, final ContainerNPCCompanion container) {
        super(npc, container);
        this.resource = new ResourceLocation("customnpcs", "textures/gui/companioninv.png");
        this.slot = new ResourceLocation("customnpcs", "textures/gui/slot.png");
        this.npc = npc;
        this.role = (RoleCompanion)npc.roleInterface;
        this.closeOnEsc = true;
        this.field_146999_f = 171;
        this.field_147000_g = 166;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        GuiNpcCompanionStats.addTopMenu(this.role, (GuiScreen)this, 3);
    }
    
    public void func_146284_a(final GuiButton guibutton) {
        super.func_146284_a(guibutton);
        final int id = guibutton.field_146127_k;
        if (id == 1) {
            CustomNpcs.proxy.openGui(this.npc, EnumGuiType.Companion);
        }
        if (id == 2) {
            CustomNpcs.proxy.openGui(this.npc, EnumGuiType.CompanionTalent);
        }
    }
    
    @Override
    protected void func_146979_b(final int par1, final int par2) {
    }
    
    @Override
    protected void func_146976_a(final float f, final int xMouse, final int yMouse) {
        this.func_146270_b(0);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.resource);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        this.field_146297_k.field_71446_o.func_110577_a(this.slot);
        if (this.role.getTalentLevel(EnumCompanionTalent.ARMOR) > 0) {
            for (int i = 0; i < 4; ++i) {
                this.func_73729_b(this.field_147003_i + 5, this.field_147009_r + 7 + i * 18, 0, 0, 18, 18);
            }
        }
        if (this.role.getTalentLevel(EnumCompanionTalent.SWORD) > 0) {
            this.func_73729_b(this.field_147003_i + 78, this.field_147009_r + 16, 0, (this.npc.inventory.weapons.get(0) == null) ? 18 : 0, 18, 18);
        }
        if (this.role.getTalentLevel(EnumCompanionTalent.RANGED) > 0) {}
        if (this.role.talents.containsKey(EnumCompanionTalent.INVENTORY)) {
            for (int size = (this.role.getTalentLevel(EnumCompanionTalent.INVENTORY) + 1) * 2, j = 0; j < size; ++j) {
                this.func_73729_b(this.field_147003_i + 113 + j % 3 * 18, this.field_147009_r + 7 + j / 3 * 18, 0, 0, 18, 18);
            }
        }
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        super.func_73863_a(i, j, f);
        super.drawNpc(52, 70);
    }
    
    @Override
    public void save() {
    }
}
