// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import java.util.ArrayList;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.client.gui.Gui;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.block.material.Material;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import vazkii.botania.common.item.ModItems;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.common.Botania;
import vazkii.botania.api.mana.ManaItemHandler;
import baubles.api.BaublesApi;
import net.minecraftforge.event.entity.living.LivingEvent;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.helper.StringObfuscator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IBaubleRender;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemFlightTiara extends ItemBauble implements IManaUsingItem, IBaubleRender
{
    private static final ResourceLocation textureHud;
    private static final ResourceLocation textureHalo;
    private static final String TAG_FLYING = "flying";
    private static final String TAG_TIME_LEFT = "timeLeft";
    private static final String TAG_INFINITE_FLIGHT = "infiniteFlight";
    private static final String TAG_DASH_COOLDOWN = "dashCooldown";
    private static final String TAG_IS_SPRINTING = "isSprinting";
    public static final List<String> playersWithFlight;
    private static final int COST = 35;
    private static final int COST_OVERKILL = 105;
    private static final int MAX_FLY_TIME = 1200;
    private static final int SUBTYPES = 8;
    public static final int WING_TYPES = 9;
    public static final String SUPER_AWESOME_HASH = "4D0F274C5E3001C95640B5E88A821422C8B1E132264492C043A3D746B705C025";
    
    public ItemFlightTiara() {
        super("flightTiara");
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_77627_a(true);
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.HEAD;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 9; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addHiddenTooltip(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        super.addHiddenTooltip(par1ItemStack, world, stacks, flags);
        stacks.add(I18n.func_135052_a("botania.wings" + par1ItemStack.func_77952_i(), new Object[0]));
    }
    
    @Override
    public void onEquipped(final ItemStack stack, final EntityLivingBase player) {
        super.onEquipped(stack, player);
        if (stack.func_77952_i() != 9 && StringObfuscator.matchesHash(stack.func_82833_r(), "4D0F274C5E3001C95640B5E88A821422C8B1E132264492C043A3D746B705C025")) {
            stack.func_77964_b(9);
            stack.func_77978_p().func_82580_o("display");
        }
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (player instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)player;
            final boolean flying = p.field_71075_bZ.field_75100_b;
            final boolean wasSprting = ItemNBTHelper.getBoolean(stack, "isSprinting", false);
            final boolean isSprinting = p.func_70051_ag();
            if (isSprinting != wasSprting) {
                ItemNBTHelper.setBoolean(stack, "isSprinting", isSprinting);
            }
            int newTime;
            final int time = newTime = ItemNBTHelper.getInt(stack, "timeLeft", 1200);
            final Vector3 look = new Vector3(p.func_70040_Z()).multiply(1.0, 0.0, 1.0).normalize();
            if (flying) {
                if (time > 0 && !ItemNBTHelper.getBoolean(stack, "infiniteFlight", false)) {
                    --newTime;
                }
                final int maxCd = 80;
                final int cooldown = ItemNBTHelper.getInt(stack, "dashCooldown", 0);
                if (!wasSprting && isSprinting && cooldown == 0) {
                    final EntityPlayer entityPlayer = p;
                    entityPlayer.field_70159_w += look.x;
                    final EntityPlayer entityPlayer2 = p;
                    entityPlayer2.field_70179_y += look.z;
                    p.field_70170_p.func_184148_a((EntityPlayer)null, p.field_70165_t, p.field_70163_u, p.field_70161_v, ModSounds.dash, SoundCategory.PLAYERS, 1.0f, 1.0f);
                    ItemNBTHelper.setInt(stack, "dashCooldown", 80);
                }
                else if (cooldown > 0) {
                    if (80 - cooldown < 2) {
                        player.func_191958_b(0.0f, 0.0f, 1.0f, 5.0f);
                    }
                    else if (80 - cooldown < 10) {
                        player.func_70031_b(false);
                    }
                    ItemNBTHelper.setInt(stack, "dashCooldown", cooldown - 2);
                    if (player instanceof EntityPlayerMP) {
                        BotaniaAPI.internalHandler.sendBaubleUpdatePacket((EntityPlayer)player, 4);
                    }
                }
            }
            else if (!flying) {
                final boolean doGlide = player.func_70093_af() && !player.field_70122_E && player.field_70143_R >= 2.0f;
                if (time < 1200 && player.field_70173_aa % (doGlide ? 6 : 2) == 0) {
                    ++newTime;
                }
                if (doGlide) {
                    player.field_70181_x = Math.max(-0.15000000596046448, player.field_70181_x);
                    final float mul = 0.6f;
                    player.field_70159_w = look.x * mul;
                    player.field_70179_y = look.z * mul;
                    player.field_70143_R = 2.0f;
                }
            }
            ItemNBTHelper.setBoolean(stack, "flying", flying);
            if (newTime != time) {
                ItemNBTHelper.setInt(stack, "timeLeft", newTime);
            }
        }
    }
    
    @SubscribeEvent
    public void updatePlayerFlyStatus(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            final ItemStack tiara = BaublesApi.getBaublesHandler(player).getStackInSlot(4);
            final int left = ItemNBTHelper.getInt(tiara, "timeLeft", 1200);
            if (ItemFlightTiara.playersWithFlight.contains(playerStr(player))) {
                if (this.shouldPlayerHaveFlight(player)) {
                    player.field_71075_bZ.field_75101_c = true;
                    if (player.field_71075_bZ.field_75100_b) {
                        if (!player.field_70170_p.field_72995_K) {
                            ManaItemHandler.requestManaExact(tiara, player, this.getCost(tiara, left), true);
                        }
                        else if (Math.abs(player.field_70159_w) > 0.1 || Math.abs(player.field_70179_y) > 0.1) {
                            final double x = event.getEntityLiving().field_70165_t - 0.5;
                            final double y = event.getEntityLiving().field_70163_u - 0.5;
                            final double z = event.getEntityLiving().field_70161_v - 0.5;
                            player.func_146103_bH().getName();
                            float r = 1.0f;
                            float g = 1.0f;
                            float b = 1.0f;
                            switch (tiara.func_77952_i()) {
                                case 2: {
                                    r = 0.1f;
                                    g = 0.1f;
                                    b = 0.1f;
                                    break;
                                }
                                case 3: {
                                    r = 0.0f;
                                    g = 0.6f;
                                    break;
                                }
                                case 4: {
                                    g = 0.3f;
                                    b = 0.3f;
                                    break;
                                }
                                case 5: {
                                    r = 0.6f;
                                    g = 0.0f;
                                    b = 0.6f;
                                    break;
                                }
                                case 6: {
                                    r = 0.4f;
                                    g = 0.0f;
                                    b = 0.0f;
                                    break;
                                }
                                case 7: {
                                    r = 0.2f;
                                    g = 0.6f;
                                    b = 0.2f;
                                    break;
                                }
                                case 8: {
                                    r = 0.85f;
                                    g = 0.85f;
                                    b = 0.0f;
                                    break;
                                }
                                case 9: {
                                    r = 0.0f;
                                    b = 0.0f;
                                    break;
                                }
                            }
                            for (int i = 0; i < 2; ++i) {
                                Botania.proxy.sparkleFX(x + Math.random() * event.getEntityLiving().field_70130_N, y + Math.random() * 0.4, z + Math.random() * event.getEntityLiving().field_70130_N, r, g, b, 2.0f * (float)Math.random(), 20);
                            }
                        }
                    }
                }
                else {
                    if (!player.func_175149_v() && !player.field_71075_bZ.field_75098_d) {
                        player.field_71075_bZ.field_75101_c = false;
                        player.field_71075_bZ.field_75100_b = false;
                        player.field_71075_bZ.field_75102_a = false;
                    }
                    ItemFlightTiara.playersWithFlight.remove(playerStr(player));
                }
            }
            else if (this.shouldPlayerHaveFlight(player)) {
                ItemFlightTiara.playersWithFlight.add(playerStr(player));
                player.field_71075_bZ.field_75101_c = true;
            }
        }
    }
    
    @SubscribeEvent
    public void playerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        final String username = event.player.func_146103_bH().getName();
        ItemFlightTiara.playersWithFlight.remove(username + ":false");
        ItemFlightTiara.playersWithFlight.remove(username + ":true");
    }
    
    public static String playerStr(final EntityPlayer player) {
        return player.func_146103_bH().getName() + ":" + player.field_70170_p.field_72995_K;
    }
    
    private boolean shouldPlayerHaveFlight(final EntityPlayer player) {
        final ItemStack armor = BaublesApi.getBaublesHandler(player).getStackInSlot(4);
        if (!armor.func_190926_b() && armor.func_77973_b() == this) {
            final int left = ItemNBTHelper.getInt(armor, "timeLeft", 1200);
            final boolean flying = ItemNBTHelper.getBoolean(armor, "flying", false);
            return (left > (flying ? 0 : 120) || player.field_71071_by.func_70431_c(new ItemStack(ModItems.flugelEye))) && ManaItemHandler.requestManaExact(armor, player, this.getCost(armor, left), false);
        }
        return false;
    }
    
    public int getCost(final ItemStack stack, final int timeLeft) {
        return (timeLeft <= 0) ? 105 : 35;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        final int meta = stack.func_77952_i();
        if (type == RenderType.BODY) {
            if (meta > 0 && meta <= MiscellaneousIcons.INSTANCE.tiaraWingIcons.length) {
                final TextureAtlasSprite icon = MiscellaneousIcons.INSTANCE.tiaraWingIcons[meta - 1];
                Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
                final boolean flying = player.field_71075_bZ.field_75100_b;
                float rz = 120.0f;
                float rx = 20.0f + (float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.4f : 0.2f)) + 0.5) * (flying ? 30.0f : 5.0f));
                float ry = 0.0f;
                float h = 0.2f;
                float i = 0.15f;
                float s = 1.0f;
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
                    case 1: {
                        h = 0.4f;
                        break;
                    }
                    case 2: {
                        s = 1.3f;
                        break;
                    }
                    case 3: {
                        h = -0.1f;
                        rz = 0.0f;
                        rx = 0.0f;
                        i = 0.3f;
                        break;
                    }
                    case 4: {
                        rz = 180.0f;
                        h = 0.5f;
                        rx = 20.0f;
                        ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.4f : 0.2f)) + 0.6000000238418579) * (flying ? 30.0f : 5.0f));
                        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
                        break;
                    }
                    case 5: {
                        h = 0.8f;
                        rz = 180.0f;
                        ry = -rx;
                        rx = 0.0f;
                        s = 2.0f;
                        break;
                    }
                    case 6: {
                        rz = 150.0f;
                        break;
                    }
                    case 7: {
                        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
                        h = -0.1f;
                        rz = 0.0f;
                        ry = -rx;
                        rx = 0.0f;
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f + (float)Math.cos((player.field_70173_aa + partialTicks) * 0.30000001192092896) * 0.2f);
                        break;
                    }
                    case 8: {
                        h = 0.1f;
                        break;
                    }
                    case 9: {
                        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
                        rz = 180.0f;
                        rx = 0.0f;
                        h = 1.1f;
                        ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * 0.20000000298023224) + 0.6000000238418579) * (flying ? 12.0f : 5.0f));
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f + (flying ? ((float)Math.cos((player.field_70173_aa + partialTicks) * 0.30000001192092896) * 0.25f + 0.25f) : 0.0f));
                        break;
                    }
                }
                final float mul = 1.6f;
                s *= mul;
                final float f = icon.func_94209_e();
                final float f2 = icon.func_94212_f();
                final float f3 = icon.func_94206_g();
                final float f4 = icon.func_94210_h();
                final float sr = 1.0f / s;
                Helper.rotateIfSneaking(player);
                GlStateManager.func_179109_b(0.0f, h, i);
                GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179152_a(s, s, s);
                IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
                GlStateManager.func_179152_a(sr, sr, sr);
                GlStateManager.func_179114_b(-ry, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                if (meta != 2) {
                    GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(s, s, s);
                    IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
                    GlStateManager.func_179152_a(sr, sr, sr);
                    GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
                }
                GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                GlStateManager.func_179121_F();
                OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lbx, lby);
            }
        }
        else if (meta == 1) {
            renderHalo(player, partialTicks);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHalo(final EntityPlayer player, final float partialTicks) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179103_j(7425);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179129_p();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ItemFlightTiara.textureHalo);
        if (player != null) {
            Helper.translateToHeadLevel(player);
        }
        GlStateManager.func_179109_b(0.0f, 1.5f, 0.0f);
        GlStateManager.func_179114_b(30.0f, 1.0f, 0.0f, -1.0f);
        GlStateManager.func_179109_b(-0.1f, -0.5f, -0.1f);
        if (player != null) {
            GlStateManager.func_179114_b(player.field_70173_aa + partialTicks, 0.0f, 1.0f, 0.0f);
        }
        else {
            GlStateManager.func_179114_b((float)Botania.proxy.getWorldElapsedTicks(), 0.0f, 1.0f, 0.0f);
        }
        final Tessellator tes = Tessellator.func_178181_a();
        ShaderHelper.useShader(ShaderHelper.halo);
        tes.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        tes.func_178180_c().func_181662_b(-0.75, 0.0, -0.75).func_187315_a(0.0, 0.0).func_181675_d();
        tes.func_178180_c().func_181662_b(-0.75, 0.0, 0.75).func_187315_a(0.0, 1.0).func_181675_d();
        tes.func_178180_c().func_181662_b(0.75, 0.0, 0.75).func_187315_a(1.0, 1.0).func_181675_d();
        tes.func_178180_c().func_181662_b(0.75, 0.0, -0.75).func_187315_a(1.0, 0.0).func_181675_d();
        tes.func_78381_a();
        ShaderHelper.releaseShader();
        GlStateManager.func_179145_e();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179089_o();
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHUD(final ScaledResolution resolution, final EntityPlayer player, final ItemStack stack) {
        final int u = Math.max(1, stack.func_77952_i()) * 9 - 9;
        final int v = 0;
        final Minecraft mc = Minecraft.func_71410_x();
        mc.field_71446_o.func_110577_a(ItemFlightTiara.textureHud);
        int x;
        final int xo = x = resolution.func_78326_a() / 2 + 10;
        int y = resolution.func_78328_b() - ConfigHandler.flightBarHeight;
        if (player.func_70055_a(Material.field_151586_h)) {
            y = resolution.func_78328_b() - ConfigHandler.flightBarBreathHeight;
        }
        final int left = ItemNBTHelper.getInt(stack, "timeLeft", 1200);
        final int segTime = 120;
        final int segs = left / segTime + 1;
        final int last = left % segTime;
        for (int i = 0; i < segs; ++i) {
            float trans = 1.0f;
            if (i == segs - 1) {
                trans = last / (float)segTime;
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
                GlStateManager.func_179118_c();
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, trans);
            RenderHelper.drawTexturedModalRect(x, y, 0.0f, u, v, 9, 9);
            x += 8;
        }
        if (player.field_71075_bZ.field_75100_b) {
            final int width = ItemNBTHelper.getInt(stack, "dashCooldown", 0);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            if (width > 0) {
                Gui.func_73734_a(xo, y - 2, xo + 80, y - 1, -2013265920);
            }
            Gui.func_73734_a(xo, y - 2, xo + width, y - 1, -1);
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        mc.field_71446_o.func_110577_a(Gui.field_110324_m);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAllMeta(this, 10);
    }
    
    static {
        textureHud = new ResourceLocation("botania:textures/gui/hudIcons.png");
        textureHalo = new ResourceLocation("botania:textures/misc/halo.png");
        playersWithFlight = new ArrayList<String>();
    }
}
