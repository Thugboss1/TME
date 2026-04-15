// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumHandSide;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerRevolver;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiRevolver extends GuiIEContainerBase
{
    private int[] bullets;
    private boolean otherRevolver;
    private int offset;
    
    public GuiRevolver(final InventoryPlayer inventoryPlayer, final World world, final EntityEquipmentSlot slot, final ItemStack revolver) {
        super(new ContainerRevolver(inventoryPlayer, world, slot, revolver));
        this.bullets = new int[2];
        this.otherRevolver = false;
        this.offset = 0;
        if (!revolver.func_190926_b() && revolver.func_77973_b() instanceof IEItemInterfaces.IBulletContainer) {
            this.bullets[0] = ((IEItemInterfaces.IBulletContainer)revolver.func_77973_b()).getBulletCount(revolver);
        }
        this.otherRevolver = !((ContainerRevolver)this.field_147002_h).secondRevolver.func_190926_b();
        if (this.otherRevolver) {
            this.bullets[1] = ((IEItemInterfaces.IBulletContainer)((ContainerRevolver)this.field_147002_h).secondRevolver.func_77973_b()).getBulletCount(((ContainerRevolver)this.field_147002_h).secondRevolver);
            this.offset = (((this.bullets[0] >= 18) ? 150 : ((this.bullets[0] > 8) ? 136 : 74)) + ((this.bullets[1] >= 18) ? 150 : ((this.bullets[1] > 8) ? 136 : 74)) + 4 - 176) / 2;
            if (this.offset > 0) {
                this.field_146999_f += this.offset * 2;
            }
        }
        else {
            this.offset = (((this.bullets[0] >= 18) ? 150 : ((this.bullets[0] > 8) ? 136 : 74)) - 176) / 2;
        }
    }
    
    protected void func_146976_a(final float par1, final int par2, final int par3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/revolver.png");
        this.func_73729_b(this.field_147003_i + ((this.offset > 0) ? this.offset : 0), this.field_147009_r + 77, 0, 125, 176, 89);
        int off = (this.offset < 0) ? (-this.offset) : 0;
        for (int hand = 0; hand < (this.otherRevolver ? 2 : 1); ++hand) {
            final int side = (this.otherRevolver && hand == 0 == (ImmersiveEngineering.proxy.getClientPlayer().func_184591_cq() == EnumHandSide.RIGHT)) ? 1 : 0;
            this.func_73729_b(this.field_147003_i + off + 0, this.field_147009_r + 1, 0, 51, 74, 74);
            if (this.bullets[side] >= 18) {
                this.func_73729_b(this.field_147003_i + off + 47, this.field_147009_r + 1, 74, 51, 103, 74);
            }
            else if (this.bullets[side] > 8) {
                this.func_73729_b(this.field_147003_i + off + 57, this.field_147009_r + 1, 57, 12, 79, 39);
            }
            off += ((this.bullets[side] >= 18) ? 150 : ((this.bullets[side] > 8) ? 136 : 74)) + 4;
        }
    }
    
    public static void drawExternalGUI(final NonNullList<ItemStack> bullets, final int bulletAmount) {
        ClientUtils.bindTexture("immersiveengineering:textures/gui/revolver.png");
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.func_74518_a();
        ClientUtils.drawTexturedRect(0.0f, 1.0f, 74.0f, 74.0f, 0.0, 0.2890625, 0.19921875, 0.48828125);
        if (bulletAmount >= 18) {
            ClientUtils.drawTexturedRect(47.0f, 1.0f, 103.0f, 74.0f, 0.2890625, 0.69140625, 0.19921875, 0.48828125);
        }
        else if (bulletAmount > 8) {
            ClientUtils.drawTexturedRect(57.0f, 1.0f, 79.0f, 39.0f, 0.22265625, 0.53125, 0.046875, 0.19921875);
        }
        RenderHelper.func_74520_c();
        GlStateManager.func_179126_j();
        final RenderItem ir = ClientUtils.mc().func_175599_af();
        final int[][] slots = ContainerRevolver.slotPositions[(bulletAmount >= 18) ? 2 : ((bulletAmount > 8) ? 1 : 0)];
        for (int i = 0; i < bulletAmount; ++i) {
            final ItemStack b = (ItemStack)bullets.get(i);
            if (!b.func_190926_b()) {
                int x;
                int y;
                if (i == 0) {
                    x = 29;
                    y = 3;
                }
                else if (i - 1 < slots.length) {
                    x = slots[i - 1][0];
                    y = slots[i - 1][1];
                }
                else {
                    final int ii = i - (slots.length + 1);
                    x = ((ii == 0) ? 48 : ((ii == 1) ? 29 : ((ii == 3) ? 2 : 10)));
                    y = ((ii == 1) ? 57 : ((ii == 3) ? 30 : ((ii == 4) ? 11 : 49)));
                }
                ir.func_175042_a(b, x, y);
            }
        }
        GlStateManager.func_179097_i();
    }
}
