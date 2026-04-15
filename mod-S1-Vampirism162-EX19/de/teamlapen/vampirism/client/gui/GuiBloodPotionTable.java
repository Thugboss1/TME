// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import java.util.Iterator;
import java.util.List;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.inventory.Container;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.gui.GuiButton;
import de.teamlapen.vampirism.inventory.BloodPotionTableContainer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiBloodPotionTable extends GuiContainer
{
    private final ResourceLocation TABLE_GUI_TEXTURES;
    private final BloodPotionTableContainer container;
    private GuiButton craftBtn;
    private ISound sound;
    
    public GuiBloodPotionTable(final InventoryPlayer playerInv, final BlockPos pos, final World world) {
        super((Container)new BloodPotionTableContainer(playerInv, pos, world));
        this.TABLE_GUI_TEXTURES = new ResourceLocation("vampirism", "textures/gui/blood_potion_table.png");
        this.container = (BloodPotionTableContainer)this.field_147002_h;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(this.craftBtn = new GuiButton(0, this.field_146294_l / 2 - 77, this.field_146295_m / 2 - 78, 80, 20, UtilLib.translate("gui.vampirism.blood_potion_table.create")));
        this.craftBtn.field_146124_l = false;
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        this.stopSound();
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.craftBtn.field_146124_l = this.container.canCurrentlyStartCrafting();
        if (this.container.getCraftingPercentage() == 0.0f || this.container.getCraftingPercentage() == 1.0f) {
            this.stopSound();
        }
        else {
            this.startSound();
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146124_l && button.field_146127_k == 0) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("cb", ""));
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.field_146297_k.func_110434_K().func_110577_a(this.TABLE_GUI_TEXTURES);
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.container.getCraftingPercentage() > 0.0f) {
            final int j2 = (int)(28.0f * this.container.getCraftingPercentage());
            if (j2 > 0) {
                this.func_73729_b(i + 145, j + 23, 176, 0, 9, j2);
            }
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final List<String> hints = this.container.getLocalizedCraftingHint();
        if (hints != null) {
            final int i = (this.field_146294_l - this.field_146999_f) / 2;
            int j = (this.field_146295_m - this.field_147000_g) / 2;
            for (final String hint : hints) {
                this.field_146289_q.func_78279_b(hint, i + 5, j + 28, 92, Color.WHITE.getRGB());
                j += this.field_146289_q.func_78267_b(hint, 92);
            }
        }
    }
    
    private void startSound() {
        if (this.sound == null) {
            this.sound = (ISound)new PositionedSoundRecord(ModSounds.boiling, SoundCategory.BLOCKS, 1.0f, 1.0f, this.container.getBlockPos());
            this.field_146297_k.func_147118_V().func_147682_a(this.sound);
        }
    }
    
    private void stopSound() {
        if (this.sound != null) {
            this.field_146297_k.func_147118_V().func_147683_b(this.sound);
            this.sound = null;
        }
    }
}
