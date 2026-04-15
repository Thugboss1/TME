// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.manual;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageShaderManual;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import blusunrize.lib.manual.gui.GuiButtonManual;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.client.resources.I18n;
import blusunrize.lib.manual.gui.GuiButtonManualNavigation;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.lib.manual.ManualUtils;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import blusunrize.lib.manual.gui.GuiManual;
import blusunrize.lib.manual.ManualInstance;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import blusunrize.lib.manual.ManualPages;

public class ManualPageShader extends ManualPages
{
    final ShaderRegistry.ShaderRegistryEntry shader;
    ItemStack shaderItem;
    ItemStack[] exampleItems;
    IngredientStack replicationCost;
    int example;
    boolean unlocked;
    
    public ManualPageShader(final ManualInstance manual, final ShaderRegistry.ShaderRegistryEntry shader) {
        super(manual, "");
        this.example = 0;
        this.shader = shader;
    }
    
    @Override
    public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
        final EntityPlayer player = (EntityPlayer)ManualUtils.mc().field_71439_g;
        final String username = player.func_70005_c_();
        this.unlocked = ShaderRegistry.receivedShaders.get((Object)username).contains(this.shader.getName());
        (this.shaderItem = new ItemStack(ShaderRegistry.itemShader)).func_77982_d(new NBTTagCompound());
        this.shaderItem.func_77978_p().func_74778_a("shader_name", this.shader.getName());
        this.replicationCost = this.shader.replicationCost;
        if (this.unlocked) {
            final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
            for (final ItemStack is : ShaderRegistry.itemExamples) {
                if (!is.func_190926_b() && is.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
                    final ItemStack s = is.func_77946_l();
                    final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)s.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
                    if (wrapper == null) {
                        continue;
                    }
                    wrapper.setShaderItem(this.shaderItem);
                    list.add(s);
                }
            }
            this.exampleItems = list.toArray(new ItemStack[list.size()]);
            this.example = 0;
            if (this.exampleItems.length > 1) {
                pageButtons.add(new GuiButtonManualNavigation(gui, 100, x + 50, y, 10, 16, 0));
                pageButtons.add(new GuiButtonManualNavigation(gui, 101, x + 100, y, 10, 16, 1));
            }
        }
        else {
            this.exampleItems = null;
        }
        this.text = "\u00c2§lRarity: \u00c2§r " + this.shader.rarity.field_77934_f;
        if (this.unlocked) {
            final String set = (this.shader.info_set == null || this.shader.info_set.isEmpty()) ? null : ManualUtils.attemptStringTranslation("desc.immersiveengineering.info.shader.set.%s", this.shader.info_set);
            final String reference = (this.shader.info_reference == null || this.shader.info_reference.isEmpty()) ? null : ManualUtils.attemptStringTranslation("desc.immersiveengineering.info.shader.reference.%s", this.shader.info_reference);
            final String details = (this.shader.info_details == null || this.shader.info_details.isEmpty()) ? null : ManualUtils.attemptStringTranslation("desc.immersiveengineering.info.shader.details.%s", this.shader.info_details);
            if (set != null) {
                this.text = this.text + "<br><br>" + I18n.func_135052_a("desc.immersiveengineering.info.shader.set", new Object[0]) + " " + set;
            }
            if (reference != null) {
                this.text = this.text + "<br><br>" + I18n.func_135052_a("desc.immersiveengineering.info.shader.reference", new Object[0]) + "<br>" + reference;
            }
            if (details != null) {
                this.text = this.text + "<br><br>" + I18n.func_135052_a("desc.immersiveengineering.info.shader.details", new Object[0]) + "<br>" + details;
            }
            String cost = Integer.toString(this.replicationCost.inputSize);
            if (!ApiUtils.hasPlayerIngredient((EntityPlayer)gui.field_146297_k.field_71439_g, this.replicationCost) && !gui.field_146297_k.field_71439_g.field_71075_bZ.field_75098_d) {
                cost = TextFormatting.RED + cost;
            }
            pageButtons.add(new GuiButtonManual(gui, 102, x + 50, y + 138, 70, 12, TextFormatting.BOLD + I18n.func_135052_a("ie.manual.entry.shaderList.order", new Object[0]) + " " + cost + "x   ").setTextColour(gui.getManual().getTextColour(), gui.getManual().getHighlightColour()));
        }
        else {
            this.text = this.text + "<br><br>" + I18n.func_135052_a("ie.manual.entry.shaderList.noInfo", new Object[0]);
            if (player.field_71075_bZ.field_75098_d) {
                pageButtons.add(new GuiButtonManual(gui, 103, x + 10, y + 80, 100, 16, I18n.func_135052_a("ie.manual.entry.shaderList.unlock", new Object[0])).setTextColour(gui.getManual().getTextColour(), gui.getManual().getHighlightColour()));
            }
        }
        super.initPage(gui, x, y, pageButtons);
    }
    
    @Override
    public void renderPage(final GuiManual gui, final int x, final int y, final int mx, final int my) {
        GlStateManager.func_179091_B();
        RenderHelper.func_74520_c();
        final float scale = 2.0f;
        GlStateManager.func_179152_a(scale, scale, scale);
        final boolean examples = this.exampleItems != null && this.exampleItems.length > 0;
        ManualUtils.renderItem().func_180450_b(this.shaderItem, (int)((x + 10 + (examples ? 0 : 34)) / scale), (int)((y - 8) / scale));
        if (examples && this.example >= 0 && this.example < this.exampleItems.length) {
            ManualUtils.renderItem().func_180450_b(this.exampleItems[this.example], (int)((x + 63) / scale), (int)((y - 8) / scale));
        }
        GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
        if (this.unlocked) {
            ManualUtils.renderItem().func_180450_b(this.replicationCost.getRandomizedExampleStack(gui.field_146297_k.field_71439_g.field_70173_aa), x + 102, y + 136);
        }
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        this.manual.fontRenderer.func_78264_a(true);
        final String name = "\u00c2§l" + this.shader.getName();
        final int w = this.manual.fontRenderer.func_78256_a(name);
        this.manual.fontRenderer.func_175065_a(name, (float)(x + 60 - w / 2), (float)(y + 24), this.manual.getTextColour(), false);
        if (this.localizedText != null && !this.localizedText.isEmpty()) {
            this.manual.fontRenderer.func_78279_b(this.localizedText, x, y + 38, 120, this.manual.getTextColour());
        }
    }
    
    @Override
    public void mouseDragged(final int x, final int y, final int clickX, final int clickY, final int mx, final int my, final int lastX, final int lastY, final int button) {
    }
    
    @Override
    public void buttonPressed(final GuiManual gui, final GuiButton button) {
        if (button.field_146127_k == 100) {
            --this.example;
            if (this.example < 0) {
                this.example = this.exampleItems.length - 1;
            }
        }
        else if (button.field_146127_k == 101) {
            this.example = (this.example + 1) % this.exampleItems.length;
        }
        else if (button.field_146127_k == 102) {
            if (ApiUtils.hasPlayerIngredient((EntityPlayer)gui.field_146297_k.field_71439_g, this.replicationCost) || gui.field_146297_k.field_71439_g.field_71075_bZ.field_75098_d) {
                ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageShaderManual(MessageShaderManual.MessageType.SPAWN, new String[] { this.shader.getName() }));
            }
            gui.func_73866_w_();
        }
        else if (button.field_146127_k == 103) {
            final String player = ManualUtils.mc().field_71439_g.func_70005_c_();
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageShaderManual(MessageShaderManual.MessageType.UNLOCK, new String[] { this.shader.getName() }));
            ShaderRegistry.receivedShaders.put((Object)player, (Object)this.shader.getName());
            gui.func_73866_w_();
        }
        super.buttonPressed(gui, button);
    }
    
    @Override
    public boolean listForSearch(final String searchTag) {
        return false;
    }
}
