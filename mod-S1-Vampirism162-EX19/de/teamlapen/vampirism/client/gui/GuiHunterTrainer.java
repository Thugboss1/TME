// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.GuiButton;
import de.teamlapen.vampirism.inventory.HunterTrainerContainer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiHunterTrainer extends GuiContainer
{
    private static final ResourceLocation altarGuiTextures;
    private final HunterTrainerContainer container;
    private GuiButton buttonLevelup;
    
    public GuiHunterTrainer(final HunterTrainerContainer container) {
        super((Container)container);
        this.container = container;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        final String name = I18n.func_135052_a("text.vampirism.level_up", new Object[0]);
        this.field_146292_n.add(this.buttonLevelup = new GuiButton(1, i + 120, j + 24, this.field_146289_q.func_78256_a(name) + 5, 20, name));
        this.buttonLevelup.field_146124_l = false;
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.container.hasChanged() || this.field_146297_k.field_71439_g.func_70681_au().nextInt(40) == 6) {
            this.buttonLevelup.field_146124_l = this.container.canLevelup();
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k == 1) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("tl", ""));
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            UtilLib.spawnParticles(player.func_130014_f_(), EnumParticleTypes.ENCHANTMENT_TABLE, player.field_70165_t, player.field_70163_u, player.field_70161_v, 1.0, 1.0, 1.0, 100, 1.0f, new int[0]);
            player.func_184185_a(SoundEvents.field_187682_dG, 4.0f, (1.0f + (player.func_70681_au().nextFloat() - player.func_70681_au().nextFloat()) * 0.2f) * 0.7f);
        }
        else {
            super.func_146284_a(button);
        }
    }
    
    protected void func_146976_a(final float var1, final int var2, final int var3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiHunterTrainer.altarGuiTextures);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_146979_b(final int par1, final int par2) {
        final String string = this.container.getHunterTrainerInventory().func_145818_k_() ? this.container.getHunterTrainerInventory().func_70005_c_() : I18n.func_135052_a(this.container.getHunterTrainerInventory().func_70005_c_(), new Object[0]);
        this.field_146289_q.func_78276_b(string, 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 94, 4210752);
        String text = null;
        if (!this.container.getMissingItems().func_190926_b()) {
            final ItemStack missing = this.container.getMissingItems();
            final ITextComponent item = (ITextComponent)(missing.func_77973_b().equals(ModItems.hunter_intel) ? ModItems.hunter_intel.getDisplayName(missing) : new TextComponentTranslation(missing.func_77977_a() + ".name", new Object[0]));
            text = I18n.func_135052_a("text.vampirism.ritual_missing_items", new Object[] { missing.func_190916_E(), item.func_150260_c() });
        }
        if (text != null) {
            this.field_146289_q.func_78279_b(text, 8, 50, this.field_146999_f - 10, 0);
        }
    }
    
    static {
        altarGuiTextures = new ResourceLocation("vampirism", "textures/gui/hunter_trainer.png");
    }
}
