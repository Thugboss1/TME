// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import baubles.api.BaubleType;
import vazkii.botania.common.Botania;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.model.ModelCloak;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IBaubleRender;

public class ItemHolyCloak extends ItemBauble implements IBaubleRender
{
    private static final ResourceLocation texture;
    private static final ResourceLocation textureGlow;
    @SideOnly(Side.CLIENT)
    private static ModelCloak model;
    private static final String TAG_COOLDOWN = "cooldown";
    private static final String TAG_IN_EFFECT = "inEffect";
    
    public ItemHolyCloak() {
        this("holyCloak");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public ItemHolyCloak(final String name) {
        super(name);
    }
    
    @SubscribeEvent
    public void onPlayerDamage(final LivingHurtEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer && !event.getSource().func_76357_e()) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            final ItemStack belt = BaublesApi.getBaublesHandler(player).getStackInSlot(5);
            if (!belt.func_190926_b() && belt.func_77973_b() instanceof ItemHolyCloak && !isInEffect(belt)) {
                final ItemHolyCloak cloak = (ItemHolyCloak)belt.func_77973_b();
                final int cooldown = getCooldown(belt);
                setInEffect(belt, true);
                if (cooldown == 0 && cloak.effectOnDamage(event, player, belt)) {
                    setCooldown(belt, cloak.getCooldownTime(belt));
                }
                setInEffect(belt, false);
            }
        }
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        final int cooldown = getCooldown(stack);
        if (cooldown > 0) {
            setCooldown(stack, cooldown - 1);
        }
    }
    
    public boolean effectOnDamage(final LivingHurtEvent event, final EntityPlayer player, final ItemStack stack) {
        if (!event.getSource().func_82725_o()) {
            event.setCanceled(true);
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.holyCloak, SoundCategory.PLAYERS, 1.0f, 1.0f);
            for (int i = 0; i < 30; ++i) {
                final double x = player.field_70165_t + Math.random() * player.field_70130_N * 2.0 - player.field_70130_N;
                final double y = player.field_70163_u + Math.random() * player.field_70131_O;
                final double z = player.field_70161_v + Math.random() * player.field_70130_N * 2.0 - player.field_70130_N;
                final boolean yellow = Math.random() > 0.5;
                Botania.proxy.sparkleFX(x, y, z, yellow ? 1.0f : 0.3f, yellow ? 1.0f : 0.3f, yellow ? 0.3f : 1.0f, 0.8f + (float)Math.random() * 0.4f, 3);
            }
            return true;
        }
        return false;
    }
    
    public int getCooldownTime(final ItemStack stack) {
        return 200;
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.BODY;
    }
    
    public static int getCooldown(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "cooldown", 0);
    }
    
    public static void setCooldown(final ItemStack stack, final int cooldown) {
        ItemNBTHelper.setInt(stack, "cooldown", cooldown);
    }
    
    public static boolean isInEffect(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "inEffect", false);
    }
    
    public static void setInEffect(final ItemStack stack, final boolean effect) {
        ItemNBTHelper.setBoolean(stack, "inEffect", effect);
    }
    
    @SideOnly(Side.CLIENT)
    ResourceLocation getCloakTexture() {
        return ItemHolyCloak.texture;
    }
    
    @SideOnly(Side.CLIENT)
    ResourceLocation getCloakGlowTexture() {
        return ItemHolyCloak.textureGlow;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.BODY) {
            Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179109_b(0.0f, armor ? -0.07f : -0.01f, 0.0f);
            final float s = 0.0625f;
            GlStateManager.func_179152_a(s, s, s);
            if (ItemHolyCloak.model == null) {
                ItemHolyCloak.model = new ModelCloak();
            }
            GlStateManager.func_179145_e();
            GlStateManager.func_179091_B();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getCloakTexture());
            ItemHolyCloak.model.render(1.0f);
            final int light = 15728880;
            final int lightmapX = light % 65536;
            final int lightmapY = light / 65536;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getCloakGlowTexture());
            ItemHolyCloak.model.render(1.0f);
        }
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/cloak_holy.png");
        textureGlow = new ResourceLocation("botania:textures/model/cloak_holy_glow.png");
    }
}
