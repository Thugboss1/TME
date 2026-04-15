// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import net.minecraft.village.MerchantRecipe;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.village.MerchantRecipeList;
import noppes.npcs.client.CustomNpcResourceListener;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.containers.ContainerMerchantAdd;
import noppes.npcs.ServerEventsHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.IMerchant;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiMerchantAdd extends GuiContainer
{
    private static final ResourceLocation merchantGuiTextures;
    private IMerchant theIMerchant;
    private MerchantButton nextRecipeButtonIndex;
    private MerchantButton previousRecipeButtonIndex;
    private int currentRecipeIndex;
    private String field_94082_v;
    
    public GuiMerchantAdd() {
        super((Container)new ContainerMerchantAdd((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (IMerchant)ServerEventsHandler.Merchant, (World)Minecraft.func_71410_x().field_71441_e));
        this.theIMerchant = (IMerchant)ServerEventsHandler.Merchant;
        this.field_94082_v = I18n.func_135052_a("entity.Villager.name", new Object[0]);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.field_146292_n.add(this.nextRecipeButtonIndex = new MerchantButton(1, i + 120 + 27, j + 24 - 1, true));
        this.field_146292_n.add(this.previousRecipeButtonIndex = new MerchantButton(2, i + 36 - 19, j + 24 - 1, false));
        this.field_146292_n.add(new GuiNpcButton(4, i + this.field_146999_f, j + 20, 60, 20, "gui.remove"));
        this.field_146292_n.add(new GuiNpcButton(5, i + this.field_146999_f, j + 50, 60, 20, "gui.add"));
        this.nextRecipeButtonIndex.field_146124_l = false;
        this.previousRecipeButtonIndex.field_146124_l = false;
    }
    
    protected void func_146979_b(final int par1, final int par2) {
        this.field_146289_q.func_78276_b(this.field_94082_v, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.field_94082_v) / 2, 6, CustomNpcResourceListener.DefaultTextColor);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 96 + 2, CustomNpcResourceListener.DefaultTextColor);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        final Minecraft mc = Minecraft.func_71410_x();
        final MerchantRecipeList merchantrecipelist = this.theIMerchant.func_70934_b((EntityPlayer)mc.field_71439_g);
        if (merchantrecipelist != null) {
            this.nextRecipeButtonIndex.field_146124_l = (this.currentRecipeIndex < merchantrecipelist.size() - 1);
            this.previousRecipeButtonIndex.field_146124_l = (this.currentRecipeIndex > 0);
        }
    }
    
    protected void func_146284_a(final GuiButton par1GuiButton) {
        boolean flag = false;
        final Minecraft mc = Minecraft.func_71410_x();
        if (par1GuiButton == this.nextRecipeButtonIndex) {
            ++this.currentRecipeIndex;
            flag = true;
        }
        else if (par1GuiButton == this.previousRecipeButtonIndex) {
            --this.currentRecipeIndex;
            flag = true;
        }
        if (par1GuiButton.field_146127_k == 4) {
            final MerchantRecipeList merchantrecipelist = this.theIMerchant.func_70934_b((EntityPlayer)mc.field_71439_g);
            if (this.currentRecipeIndex < merchantrecipelist.size()) {
                merchantrecipelist.remove(this.currentRecipeIndex);
                if (this.currentRecipeIndex > 0) {
                    --this.currentRecipeIndex;
                }
                Client.sendData(EnumPacketServer.MerchantUpdate, ServerEventsHandler.Merchant.func_145782_y(), merchantrecipelist);
            }
        }
        if (par1GuiButton.field_146127_k == 5) {
            ItemStack item1 = this.field_147002_h.func_75139_a(0).func_75211_c();
            ItemStack item2 = this.field_147002_h.func_75139_a(1).func_75211_c();
            ItemStack sold = this.field_147002_h.func_75139_a(2).func_75211_c();
            if (item1 == null && item2 != null) {
                item1 = item2;
                item2 = null;
            }
            if (item1 != null && sold != null) {
                item1 = item1.func_77946_l();
                sold = sold.func_77946_l();
                if (item2 != null) {
                    item2 = item2.func_77946_l();
                }
                final MerchantRecipe recipe = new MerchantRecipe(item1, item2, sold);
                recipe.func_82783_a(2147483639);
                final MerchantRecipeList merchantrecipelist2 = this.theIMerchant.func_70934_b((EntityPlayer)mc.field_71439_g);
                merchantrecipelist2.add((Object)recipe);
                Client.sendData(EnumPacketServer.MerchantUpdate, ServerEventsHandler.Merchant.func_145782_y(), merchantrecipelist2);
            }
        }
        if (flag) {
            ((ContainerMerchantAdd)this.field_147002_h).setCurrentRecipeIndex(this.currentRecipeIndex);
            final PacketBuffer packetbuffer = new PacketBuffer(Unpooled.buffer());
            packetbuffer.writeInt(this.currentRecipeIndex);
            this.field_146297_k.func_147114_u().func_147297_a((Packet)new CPacketCustomPayload("MC|TrSel", packetbuffer));
        }
    }
    
    protected void func_146976_a(final float par1, final int par2, final int par3) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        mc.func_110434_K().func_110577_a(GuiMerchantAdd.merchantGuiTextures);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
        final MerchantRecipeList merchantrecipelist = this.theIMerchant.func_70934_b((EntityPlayer)mc.field_71439_g);
        if (merchantrecipelist != null && !merchantrecipelist.isEmpty()) {
            final int i1 = this.currentRecipeIndex;
            final MerchantRecipe merchantrecipe = (MerchantRecipe)merchantrecipelist.get(i1);
            if (merchantrecipe.func_82784_g()) {
                mc.func_110434_K().func_110577_a(GuiMerchantAdd.merchantGuiTextures);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179140_f();
                this.func_73729_b(this.field_147003_i + 83, this.field_147009_r + 21, 212, 0, 28, 21);
                this.func_73729_b(this.field_147003_i + 83, this.field_147009_r + 51, 212, 0, 28, 21);
            }
        }
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        super.func_73863_a(par1, par2, par3);
        final Minecraft mc = Minecraft.func_71410_x();
        final MerchantRecipeList merchantrecipelist = this.theIMerchant.func_70934_b((EntityPlayer)mc.field_71439_g);
        if (merchantrecipelist != null && !merchantrecipelist.isEmpty()) {
            final int k = (this.field_146294_l - this.field_146999_f) / 2;
            final int l = (this.field_146295_m - this.field_147000_g) / 2;
            final int i1 = this.currentRecipeIndex;
            final MerchantRecipe merchantrecipe = (MerchantRecipe)merchantrecipelist.get(i1);
            GlStateManager.func_179094_E();
            final ItemStack itemstack = merchantrecipe.func_77394_a();
            final ItemStack itemstack2 = merchantrecipe.func_77396_b();
            final ItemStack itemstack3 = merchantrecipe.func_77397_d();
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            GlStateManager.func_179142_g();
            GlStateManager.func_179145_e();
            this.field_146296_j.field_77023_b = 100.0f;
            this.field_146296_j.func_180450_b(itemstack, k + 36, l + 24);
            this.field_146296_j.func_175030_a(this.field_146289_q, itemstack, k + 36, l + 24);
            if (itemstack2 != null) {
                this.field_146296_j.func_180450_b(itemstack2, k + 62, l + 24);
                this.field_146296_j.func_175030_a(this.field_146289_q, itemstack2, k + 62, l + 24);
            }
            this.field_146296_j.func_180450_b(itemstack3, k + 120, l + 24);
            this.field_146296_j.func_175030_a(this.field_146289_q, itemstack3, k + 120, l + 24);
            this.field_146296_j.field_77023_b = 0.0f;
            GlStateManager.func_179140_f();
            if (this.func_146978_c(36, 24, 16, 16, par1, par2)) {
                this.func_146285_a(itemstack, par1, par2);
            }
            else if (itemstack2 != null && this.func_146978_c(62, 24, 16, 16, par1, par2)) {
                this.func_146285_a(itemstack2, par1, par2);
            }
            else if (this.func_146978_c(120, 24, 16, 16, par1, par2)) {
                this.func_146285_a(itemstack3, par1, par2);
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74519_b();
        }
    }
    
    public IMerchant getIMerchant() {
        return this.theIMerchant;
    }
    
    static ResourceLocation func_110417_h() {
        return GuiMerchantAdd.merchantGuiTextures;
    }
    
    static {
        merchantGuiTextures = new ResourceLocation("textures/gui/container/villager.png");
    }
    
    @SideOnly(Side.CLIENT)
    static class MerchantButton extends GuiButton
    {
        private final boolean field_146157_o;
        private static final String __OBFID = "CL_00000763";
        
        public MerchantButton(final int par1, final int par2, final int par3, final boolean par4) {
            super(par1, par2, par3, 12, 19, "");
            this.field_146157_o = par4;
        }
        
        public void func_191745_a(final Minecraft minecraft, final int p_146112_2_, final int p_146112_3_, final float partialTicks) {
            if (this.field_146125_m) {
                minecraft.func_110434_K().func_110577_a(GuiMerchantAdd.merchantGuiTextures);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                final boolean flag = p_146112_2_ >= this.field_146128_h && p_146112_3_ >= this.field_146129_i && p_146112_2_ < this.field_146128_h + this.field_146120_f && p_146112_3_ < this.field_146129_i + this.field_146121_g;
                int k = 0;
                int l = 176;
                if (!this.field_146124_l) {
                    l += this.field_146120_f * 2;
                }
                else if (flag) {
                    l += this.field_146120_f;
                }
                if (!this.field_146157_o) {
                    k += this.field_146121_g;
                }
                this.func_73729_b(this.field_146128_h, this.field_146129_i, l, k, this.field_146120_f, this.field_146121_g);
            }
        }
    }
}
