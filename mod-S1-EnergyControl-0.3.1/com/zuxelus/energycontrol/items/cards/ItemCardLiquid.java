// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import com.zuxelus.energycontrol.utils.FluidInfo;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.api.IHasBars;

public class ItemCardLiquid extends ItemCardBase implements IHasBars
{
    public ItemCardLiquid() {
        super(2, "card_liquid");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            reader.reset();
            return CardState.NO_TARGET;
        }
        final List<FluidInfo> list = CrossModLoader.getAllTanks(world, target);
        if (list == null || list.size() < 1) {
            reader.reset();
            return CardState.NO_TARGET;
        }
        final FluidInfo tank = list.get(0);
        tank.write(reader);
        return CardState.OK;
    }
    
    @Override
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        final long capacity = reader.getLong("capacity");
        final long amount = reader.getLong("amount");
        if ((settings & 0x1) > 0) {
            String name = reader.getString("name");
            if (name.isEmpty()) {
                name = (isServer ? "N/A" : I18n.func_135052_a("msg.ec.None", new Object[0]));
            }
            result.add(new PanelString("msg.ec.InfoPanelName", net.minecraft.util.text.translation.I18n.func_74838_a(name), showLabels));
        }
        if ((settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelAmount", (double)amount, "mB", showLabels));
        }
        if ((settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFree", capacity - (double)amount, "mB", showLabels));
        }
        if ((settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", (double)capacity, "mB", showLabels));
        }
        if ((settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelPercentage", (capacity == 0L) ? 100.0 : ((double)(amount * 100L / capacity)), showLabels));
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(5);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidName", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidAmount", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidFree", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidCapacity", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidPercentage", new Object[0]), 16));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelShowBar", new Object[0]), 1024));
        return result;
    }
    
    @Override
    public boolean enableBars(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void renderBars(final TextureManager manager, final double displayWidth, final double displayHeight, final ICardReader reader) {
        final double x = -0.4375;
        final double y = -0.4375;
        final double z = 0.0;
        final String texture = reader.getString("texture");
        if (texture.isEmpty()) {
            return;
        }
        final TextureAtlasSprite sprite = Minecraft.func_71410_x().func_147117_R().getTextureExtry(texture);
        if (sprite == null) {
            return;
        }
        final double textureX = sprite.func_94209_e();
        final double textureY = sprite.func_94206_g();
        final double width = 0.875f * reader.getInt("amount") / reader.getInt("capacity");
        final double height = 0.4375;
        final int color = reader.getInt("color");
        final float f = (color >> 24 & 0xFF) / 255.0f;
        final float f2 = (color >> 16 & 0xFF) / 255.0f;
        final float f3 = (color >> 8 & 0xFF) / 255.0f;
        final float f4 = (color & 0xFF) / 255.0f;
        GlStateManager.func_179139_a(displayWidth / 0.875, displayHeight / 0.875, 1.0);
        manager.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179126_j();
        GlStateManager.func_179084_k();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferbuilder.func_181662_b(x, y + 0.21875 + height, z).func_187315_a(textureX + 0.0, textureY + sprite.func_94210_h() - sprite.func_94206_g()).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b(x + 0.875, y + 0.21875 + height, z).func_187315_a(textureX + sprite.func_94212_f() - sprite.func_94209_e(), textureY + sprite.func_94210_h() - sprite.func_94206_g()).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b(x + 0.875, y + 0.21875, z).func_187315_a(textureX + sprite.func_94212_f() - sprite.func_94209_e(), textureY + 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b(x, y + 0.21875, z).func_187315_a(textureX + 0.0, textureY + 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        tessellator.func_78381_a();
        IHasBars.drawTransparentRect(x + 0.875 - width, y + height + 0.21875, x, y + 0.21875, -1.0E-4, -1342177280);
        GlStateManager.func_179139_a(0.875 / displayWidth, 0.875 / displayHeight, 1.0);
    }
}
