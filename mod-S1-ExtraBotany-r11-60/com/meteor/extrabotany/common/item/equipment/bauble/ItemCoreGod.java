// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import java.util.ArrayList;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import baubles.api.BaubleType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import com.google.common.collect.HashMultimap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import com.meteor.extrabotany.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.api.mana.ManaItemHandler;
import baubles.api.BaublesApi;
import net.minecraftforge.event.entity.living.LivingEvent;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import vazkii.botania.api.item.ICosmeticBauble;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemCoreGod extends ItemBaubleRelic implements IManaUsingItem, ICosmeticBauble
{
    public static final List<String> playersWithFlight;
    private static final int COST = 35;
    public static final int types = 5;
    
    public ItemCoreGod() {
        super("coregod");
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 5; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (player instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)player;
            final boolean flying = p.field_71075_bZ.field_75100_b;
            if (flying && player instanceof EntityPlayerMP) {
                BotaniaAPI.internalHandler.sendBaubleUpdatePacket((EntityPlayer)player, 5);
            }
        }
    }
    
    @SubscribeEvent
    public void updatePlayerFlyStatus(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            final ItemStack core = BaublesApi.getBaublesHandler(player).getStackInSlot(5);
            if (ItemCoreGod.playersWithFlight.contains(playerStr(player))) {
                if (this.shouldPlayerHaveFlight(player)) {
                    player.field_71075_bZ.field_75101_c = true;
                    if (player.field_71075_bZ.field_75100_b && !player.field_70170_p.field_72995_K) {
                        ManaItemHandler.requestManaExact(core, player, 35, true);
                    }
                }
                else {
                    if (!player.func_175149_v() && !player.field_71075_bZ.field_75098_d) {
                        player.field_71075_bZ.field_75101_c = false;
                        player.field_71075_bZ.field_75100_b = false;
                        player.field_71075_bZ.field_75102_a = false;
                    }
                    ItemCoreGod.playersWithFlight.remove(playerStr(player));
                }
            }
            else if (this.shouldPlayerHaveFlight(player)) {
                ItemCoreGod.playersWithFlight.add(playerStr(player));
                player.field_71075_bZ.field_75101_c = true;
            }
        }
    }
    
    @SubscribeEvent
    public void playerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        final String username = event.player.func_146103_bH().getName();
        ItemCoreGod.playersWithFlight.remove(username + ":false");
        ItemCoreGod.playersWithFlight.remove(username + ":true");
    }
    
    public static String playerStr(final EntityPlayer player) {
        return player.func_146103_bH().getName() + ":" + player.field_70170_p.field_72995_K;
    }
    
    private boolean shouldPlayerHaveFlight(final EntityPlayer player) {
        final ItemStack armor = BaublesApi.getBaublesHandler(player).getStackInSlot(5);
        return !armor.func_190926_b() && armor.func_77973_b() == this && ManaItemHandler.requestManaExact(armor, player, 35, false);
    }
    
    @SideOnly(Side.CLIENT)
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        if (type == IBaubleRender.RenderType.BODY) {
            TextureAtlasSprite icon = null;
            final int meta = stack.func_77960_j();
            final boolean flying = player.field_71075_bZ.field_75100_b;
            float rz = 120.0f;
            float rx = 20.0f + (float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.3f : 0.2f)) + 0.5) * (flying ? 15.0f : 5.0f));
            float ry = 0.0f;
            float h = 0.2f;
            float i = 0.15f;
            float s = 1.0f;
            float x = 0.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final int light = 15728880;
            final int lightmapX = light % 65536;
            final int lightmapY = light / 65536;
            final float lbx = OpenGlHelper.lastBrightnessX;
            final float lby = OpenGlHelper.lastBrightnessY;
            switch (meta) {
                case 0: {
                    rz = 170.0f;
                    h = 1.0f;
                    rx = 0.0f;
                    ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.3f : 0.2f)) + 0.6000000238418579) * (flying ? 15.0f : 5.0f));
                    icon = MiscellaneousIcons.INSTANCE.godcoreIcons[0];
                    break;
                }
                case 1: {
                    rz = 180.0f;
                    h = 1.0f;
                    i = 0.22f;
                    x = 0.16f;
                    rx = 0.0f;
                    ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * 0.20000000298023224) + 0.6000000238418579) * 3.0);
                    icon = MiscellaneousIcons.INSTANCE.volantoroIcon;
                    break;
                }
                case 2: {
                    rz = 180.0f;
                    h = 1.0f;
                    i = 0.22f;
                    x = 0.16f;
                    rx = 0.0f;
                    ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.3f : 0.2f)) + 0.6000000238418579) * (flying ? 8.0f : 5.0f));
                    icon = MiscellaneousIcons.INSTANCE.elfwingIcons[0];
                    break;
                }
                case 3: {
                    rz = 180.0f;
                    h = 1.03f;
                    i = 0.22f;
                    rx = 0.0f;
                    ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.3f : 0.2f)) + 0.6000000238418579) * (flying ? 8.0f : 5.0f));
                    icon = MiscellaneousIcons.INSTANCE.mechanicalIcon;
                    break;
                }
                case 4: {
                    rz = 180.0f;
                    h = 1.03f;
                    i = 0.22f;
                    x = 0.16f;
                    rx = 0.0f;
                    ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.45f : 0.25f)) + 0.6000000238418579) * (flying ? 12.0f : 6.0f));
                    icon = MiscellaneousIcons.INSTANCE.jimIcon;
                    break;
                }
            }
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            final float mul = 1.6f;
            s *= mul;
            final float f = icon.func_94209_e();
            final float f2 = icon.func_94212_f();
            final float f3 = icon.func_94206_g();
            final float f4 = icon.func_94210_h();
            final float sr = 1.0f / s;
            IBaubleRender.Helper.rotateIfSneaking(player);
            GlStateManager.func_179109_b(0.0f, h, i);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(-x, 0.0f, 0.0f);
            GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(s, s, s);
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
            GlStateManager.func_179152_a(sr, sr, sr);
            GlStateManager.func_179114_b(-ry, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179121_F();
            if (meta == 2) {
                for (int j = 1; j < 7; ++j) {
                    GlStateManager.func_179094_E();
                    final TextureAtlasSprite icon2 = MiscellaneousIcons.INSTANCE.elfwingIcons[j];
                    Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(-x, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(-8.0f * j, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(1.6f * j, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(s, s, s);
                    GlStateManager.func_179139_a(Math.pow(0.8500000238418579, j), Math.pow(0.8500000238418579, j), Math.pow(0.8500000238418579, j));
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), icon2.func_94212_f(), icon2.func_94206_g(), icon2.func_94209_e(), icon2.func_94210_h(), icon2.func_94211_a(), icon2.func_94216_b(), 0.03125f);
                    GlStateManager.func_179139_a(1.0 / Math.pow(0.8500000238418579, j), 1.0 / Math.pow(0.8500000238418579, j), 1.0 / Math.pow(0.8500000238418579, j));
                    GlStateManager.func_179152_a(sr, sr, sr);
                    GlStateManager.func_179114_b(-ry, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179114_b(-1.6f * j, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(8.0f * j, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179121_F();
                }
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(x, 0.0f, 0.0f);
            switch (meta) {
                case 0: {
                    final TextureAtlasSprite icon3 = MiscellaneousIcons.INSTANCE.godcoreIcons[1];
                    Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
                    GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(s, s, s);
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), icon3.func_94212_f(), icon3.func_94206_g(), icon3.func_94209_e(), icon3.func_94210_h(), icon3.func_94211_a(), icon3.func_94216_b(), 0.03125f);
                    GlStateManager.func_179152_a(sr, sr, sr);
                    GlStateManager.func_179094_E();
                    final TextureAtlasSprite icon4 = MiscellaneousIcons.INSTANCE.godcoreIcons[2];
                    Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
                    GlStateManager.func_179152_a(s, s, s);
                    GlStateManager.func_179131_c(0.85f, 0.42f, 0.02f, Math.max(0.5f, Math.min(1.0f, 0.45f + (float)Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.4f : 0.2f)))));
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), icon4.func_94212_f(), icon4.func_94206_g(), icon4.func_94209_e(), icon4.func_94210_h(), icon4.func_94211_a(), icon4.func_94216_b(), 0.03125f);
                    GlStateManager.func_179152_a(sr, sr, sr);
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                    break;
                }
                case 1: {
                    GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(s, s, s);
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), icon.func_94212_f(), icon.func_94206_g(), icon.func_94209_e(), icon.func_94210_h(), icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
                    GlStateManager.func_179152_a(sr, sr, sr);
                    GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                    break;
                }
                case 2: {
                    for (int k = 0; k < 7; ++k) {
                        GlStateManager.func_179094_E();
                        icon = MiscellaneousIcons.INSTANCE.elfwingIcons[k];
                        GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
                        GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179114_b(-8.0f * k, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(1.6f * k, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179152_a(s, s, s);
                        GlStateManager.func_179139_a(Math.pow(0.8500000238418579, k), Math.pow(0.8500000238418579, k), Math.pow(0.8500000238418579, k));
                        IconHelper.renderIconIn3D(Tessellator.func_178181_a(), icon.func_94212_f(), icon.func_94206_g(), icon.func_94209_e(), icon.func_94210_h(), icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
                        GlStateManager.func_179139_a(1.0 / Math.pow(0.8500000238418579, k), 1.0 / Math.pow(0.8500000238418579, k), 1.0 / Math.pow(0.8500000238418579, k));
                        GlStateManager.func_179152_a(sr, sr, sr);
                        GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(-1.6f * k, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                        GlStateManager.func_179114_b(8.0f * k, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                        GlStateManager.func_179121_F();
                    }
                    break;
                }
                case 3: {
                    GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(s, s, s);
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), icon.func_94212_f(), icon.func_94206_g(), icon.func_94209_e(), icon.func_94210_h(), icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
                    GlStateManager.func_179152_a(sr, sr, sr);
                    GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                    break;
                }
                case 4: {
                    GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(s, s, s);
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), icon.func_94212_f(), icon.func_94206_g(), icon.func_94209_e(), icon.func_94210_h(), icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
                    GlStateManager.func_179152_a(sr, sr, sr);
                    GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                    break;
                }
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lbx, lby);
        }
    }
    
    public void onEquippedOrLoadedIntoWorld(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111147_b((Multimap)attributes);
        }
    }
    
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111148_a((Multimap)attributes);
        }
    }
    
    void fillModifiers(final Multimap<String, AttributeModifier> attributes, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        attributes.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(ItemBauble.getBaubleUUID(stack), "Core God", 0.25, 1).func_111168_a(false));
        attributes.put((Object)SharedMonsterAttributes.field_193334_e.func_111108_a(), (Object)new AttributeModifier(ItemBauble.getBaubleUUID(stack), "Core God", 0.6000000238418579, 1).func_111168_a(false));
        attributes.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemBauble.getBaubleUUID(stack), "Core God", 0.25, 1).func_111168_a(false));
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.BODY;
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < 5; ++i) {
            ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("extrabotany:coregod", "inventory"));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addBindInfo(final List<String> list, final ItemStack stack) {
        super.addBindInfo(list, stack);
        if (GuiScreen.func_146272_n()) {
            this.addStringToTooltip(I18n.func_135052_a("extrabotany.wings" + stack.func_77952_i(), new Object[0]), list);
        }
    }
    
    static {
        playersWithFlight = new ArrayList<String>();
    }
}
