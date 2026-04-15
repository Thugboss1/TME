// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;
import java.awt.Color;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.init.MobEffects;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.potion.PotionEffect;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.item.Item;
import vazkii.botania.api.brew.Brew;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.item.IBaubleRender;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.brew.IBrewItem;
import vazkii.botania.api.brew.IBrewContainer;

public class ItemBloodPendant extends ItemBauble implements IBrewContainer, IBrewItem, IManaUsingItem, IBaubleRender
{
    private static final String TAG_BREW_KEY = "brewKey";
    
    public ItemBloodPendant() {
        super("bloodPendant");
        this.func_77625_d(1);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        super.func_150895_a(tab, (NonNullList)list);
        if (this.func_194125_a(tab)) {
            for (final String s : BotaniaAPI.brewMap.keySet()) {
                final ItemStack brewStack = this.getItemForBrew(BotaniaAPI.brewMap.get(s), new ItemStack((Item)this));
                if (!brewStack.func_190926_b()) {
                    list.add((Object)brewStack);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addHiddenTooltip(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag adv) {
        super.addHiddenTooltip(stack, world, list, adv);
        final Brew brew = this.getBrew(stack);
        if (brew == BotaniaAPI.fallbackBrew) {
            this.addStringToTooltip(TextFormatting.LIGHT_PURPLE + I18n.func_135052_a("botaniamisc.notInfused", new Object[0]), list);
            return;
        }
        this.addStringToTooltip(TextFormatting.LIGHT_PURPLE + I18n.func_135052_a("botaniamisc.brewOf", new Object[] { I18n.func_135052_a(brew.getUnlocalizedName(stack), new Object[0]) }), list);
        for (final PotionEffect effect : brew.getPotionEffects(stack)) {
            final TextFormatting format = effect.func_188419_a().func_76398_f() ? TextFormatting.RED : TextFormatting.GRAY;
            this.addStringToTooltip(" " + format + I18n.func_135052_a(effect.func_76453_d(), new Object[0]) + ((effect.func_76458_c() == 0) ? "" : (" " + I18n.func_135052_a("botania.roman" + (effect.func_76458_c() + 1), new Object[0]))), list);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.AMULET;
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        final Brew brew = this.getBrew(stack);
        if (brew != BotaniaAPI.fallbackBrew && player instanceof EntityPlayer && !player.field_70170_p.field_72995_K) {
            final EntityPlayer eplayer = (EntityPlayer)player;
            final PotionEffect effect = brew.getPotionEffects(stack).get(0);
            final float cost = brew.getManaCost(stack) / (float)effect.func_76459_b() / (1 + effect.func_76458_c()) * 2.5f;
            final boolean doRand = cost < 1.0f;
            if (ManaItemHandler.requestManaExact(stack, eplayer, (int)Math.ceil(cost), false)) {
                final PotionEffect currentEffect = player.func_70660_b(effect.func_188419_a());
                final boolean nightVision = effect.func_188419_a() == MobEffects.field_76439_r;
                if (currentEffect == null || currentEffect.func_76459_b() < (nightVision ? 305 : 3)) {
                    final PotionEffect applyEffect = new PotionEffect(effect.func_188419_a(), nightVision ? 385 : 80, effect.func_76458_c(), true, true);
                    player.func_70690_d(applyEffect);
                }
                if (!doRand || Math.random() < cost) {
                    ManaItemHandler.requestManaExact(stack, eplayer, (int)Math.ceil(cost), true);
                }
            }
        }
    }
    
    @Override
    public Brew getBrew(final ItemStack stack) {
        final String key = ItemNBTHelper.getString(stack, "brewKey", "");
        return BotaniaAPI.getBrewFromKey(key);
    }
    
    public static void setBrew(final ItemStack stack, final Brew brew) {
        setBrew(stack, brew.getKey());
    }
    
    public static void setBrew(final ItemStack stack, final String brew) {
        ItemNBTHelper.setString(stack, "brewKey", brew);
    }
    
    @Override
    public ItemStack getItemForBrew(final Brew brew, final ItemStack stack) {
        if (!brew.canInfuseBloodPendant() || brew.getPotionEffects(stack).size() != 1 || brew.getPotionEffects(stack).get(0).func_188419_a().func_76403_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack brewStack = new ItemStack((Item)this);
        setBrew(brewStack, brew);
        return brewStack;
    }
    
    @Override
    public int getManaCost(final Brew brew, final ItemStack stack) {
        return brew.getManaCost() * 10;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return this.getBrew(stack) != BotaniaAPI.fallbackBrew;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.BODY) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(-0.26f, -0.4f, armor ? 0.2f : 0.15f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            for (final TextureAtlasSprite icon : new TextureAtlasSprite[] { MiscellaneousIcons.INSTANCE.bloodPendantChain, MiscellaneousIcons.INSTANCE.bloodPendantGem }) {
                final float f = icon.func_94209_e();
                final float f2 = icon.func_94212_f();
                final float f3 = icon.func_94206_g();
                final float f4 = icon.func_94210_h();
                IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
                final Color color = new Color(Minecraft.func_71410_x().getItemColors().func_186728_a(stack, 1));
                GL11.glColor3ub((byte)color.getRed(), (byte)color.getGreen(), (byte)color.getBlue());
                final int light = 15728880;
                final int lightmapX = light % 65536;
                final int lightmapY = light / 65536;
                OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            }
            GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
        }
    }
}
