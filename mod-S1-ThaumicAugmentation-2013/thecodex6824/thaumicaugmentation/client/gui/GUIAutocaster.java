// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocaster;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketInteractGUI;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.client.gui.component.ButtonToggle;
import net.minecraft.inventory.Container;
import thecodex6824.thaumicaugmentation.common.container.ContainerAutocaster;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GUIAutocaster extends GuiContainer
{
    protected static final ResourceLocation TEXTURE;
    
    public GUIAutocaster(final ContainerAutocaster c) {
        super((Container)c);
        this.field_146999_f = 175;
        this.field_147000_g = 232;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final EntityAutocaster e = ((ContainerAutocaster)this.field_147002_h).getEntity();
        this.field_146292_n.add(new ButtonToggle(0, this.field_147003_i + 80, this.field_147009_r, 8, 8, e.getTargetAnimals()) {
            @Override
            public String getLabel() {
                return new TextComponentTranslation("button.turretfocus.1", new Object[0]).func_150254_d();
            }
            
            @Override
            public void onToggle(final boolean newState) {
                TANetwork.INSTANCE.sendToServer((IMessage)new PacketInteractGUI(this.field_146127_k, newState ? 1 : 0));
            }
        });
        this.field_146292_n.add(new ButtonToggle(1, this.field_147003_i + 80, this.field_147009_r + 14, 8, 8, e.getTargetMobs()) {
            @Override
            public String getLabel() {
                return new TextComponentTranslation("button.turretfocus.2", new Object[0]).func_150254_d();
            }
            
            @Override
            public void onToggle(final boolean newState) {
                TANetwork.INSTANCE.sendToServer((IMessage)new PacketInteractGUI(this.field_146127_k, newState ? 1 : 0));
            }
        });
        this.field_146292_n.add(new ButtonToggle(2, this.field_147003_i + 80, this.field_147009_r + 28, 8, 8, e.getTargetPlayers()) {
            @Override
            public String getLabel() {
                return new TextComponentTranslation("button.turretfocus.3", new Object[0]).func_150254_d();
            }
            
            @Override
            public void onToggle(final boolean newState) {
                TANetwork.INSTANCE.sendToServer((IMessage)new PacketInteractGUI(this.field_146127_k, newState ? 1 : 0));
            }
        });
        this.field_146292_n.add(new ButtonToggle(3, this.field_147003_i + 80, this.field_147009_r + 42, 8, 8, e.getTargetFriendly()) {
            @Override
            public String getLabel() {
                return new TextComponentTranslation("button.turretfocus.4", new Object[0]).func_150254_d();
            }
            
            @Override
            public void onToggle(final boolean newState) {
                TANetwork.INSTANCE.sendToServer((IMessage)new PacketInteractGUI(this.field_146127_k, newState ? 1 : 0));
            }
        });
        this.field_146292_n.add(new ButtonToggle(4, this.field_147003_i + 80, this.field_147009_r + 56, 8, 8, e.getRedstoneControl()) {
            @Override
            public String getLabel() {
                return new TextComponentTranslation("thaumicaugmentation.gui.redstone", new Object[0]).func_150254_d();
            }
            
            @Override
            public void onToggle(final boolean newState) {
                TANetwork.INSTANCE.sendToServer((IMessage)new PacketInteractGUI(this.field_146127_k, newState ? 1 : 0));
            }
        });
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.field_146297_k.field_71446_o.func_110577_a(GUIAutocaster.TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        final int x = (this.field_146294_l - this.field_146999_f) / 2;
        final int y = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(x, y, 0, 0, this.field_146999_f, this.field_147000_g);
        final ContainerAutocaster container = (ContainerAutocaster)this.field_147002_h;
        final int health = (int)(39.0f * container.getEntity().func_110143_aJ() / container.getEntity().func_110138_aP());
        this.func_73729_b(x + 24, y + 59, 192, 48, health, 6);
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/gui/autocaster.png");
    }
}
