// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import baubles.api.BaubleType;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketRemoveEntityEffect;
import net.minecraft.world.WorldServer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.Items;
import net.minecraft.potion.Potion;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.entity.gaia.EntityGaiaIII;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaGivingItem;
import com.meteor.extrabotany.api.item.INatureOrb;
import com.meteor.extrabotany.common.item.equipment.bauble.ItemBauble;

public class ItemNatureOrb extends ItemBauble implements INatureOrb, IManaGivingItem
{
    public static final String TAG_XP = "xp";
    public static int max;
    
    public ItemNatureOrb() {
        super("natureorb");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addHiddenTooltip(final ItemStack stack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final String key = RenderHelper.getKeyDisplayString("Baubles Inventory");
        final String i = I18n.func_135052_a("extrabotany.natureorb", new Object[0]);
        final String ci = i + this.getXP(stack) + "/" + ItemNatureOrb.max;
        final String a = I18n.func_135052_a("extrabotany.natureorbeffect1" + (this.getXP(stack) > 100000), new Object[0]);
        final String b = I18n.func_135052_a("extrabotany.natureorbeffect2" + (this.getXP(stack) > 300000), new Object[0]);
        final String c = I18n.func_135052_a("extrabotany.natureorbeffect3" + (this.getXP(stack) > 400000), new Object[0]);
        if (key != null) {
            this.addStringToTooltip(I18n.func_135052_a("botania.baubletooltip", new Object[] { key }), stacks);
        }
        final ItemStack cosmetic = this.getCosmeticItem(stack);
        if (!cosmetic.func_190926_b()) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.hasCosmetic", new Object[] { cosmetic.func_82833_r() }), stacks);
        }
        if (this.hasPhantomInk(stack)) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.hasPhantomInk", new Object[0]), stacks);
        }
        this.addStringToTooltip(ci, stacks);
        this.addStringToTooltip(a, stacks);
        this.addStringToTooltip(b, stacks);
        this.addStringToTooltip(c, stacks);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af() && this.getXP(player.func_184586_b(hand)) >= 200000 && ConfigHandler.GAIA_ENABLE) {
            return EntityGaiaIII.spawn(player, player.func_184586_b(hand), worldIn, pos, false) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        return EnumActionResult.SUCCESS;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this));
            final ItemStack s = new ItemStack((Item)this);
            this.setXP(s, this.getMaxXP(s));
            list.add((Object)s);
        }
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (entity instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)entity;
            if (this.getXP(stack) > 100000) {
                ManaItemHandler.dispatchManaExact(stack, p, 1, true);
            }
            if (this.getXP(stack) > 200000) {
                ManaItemHandler.dispatchManaExact(stack, p, 1, true);
            }
            if (this.getXP(stack) > 300000) {
                ManaItemHandler.dispatchManaExact(stack, p, 1, true);
                if (p.field_70173_aa % 60 == 0) {
                    p.func_70691_i(1.0f);
                }
            }
            if (this.getXP(stack) > 400000 && p.field_70173_aa % 40 == 0) {
                clearPotions(p);
                this.addXP(stack, -10);
            }
        }
    }
    
    public static void clearPotions(final EntityPlayer player) {
        final int posXInt = MathHelper.func_76141_d((float)player.func_180425_c().func_177958_n());
        final int posZInt = MathHelper.func_76141_d((float)player.func_180425_c().func_177952_p());
        final List<Potion> potionsToRemove = player.func_70651_bq().stream().filter(effect -> effect.func_188419_a().func_76398_f()).filter(effect -> effect.func_188419_a().getCurativeItems().contains(new ItemStack(Items.field_151117_aB))).map((Function<? super Object, ?>)PotionEffect::func_188419_a).distinct().collect((Collector<? super Object, ?, List<Potion>>)Collectors.toList());
        potionsToRemove.forEach(potion -> {
            player.func_184589_d(potion);
            if (!player.func_130014_f_().field_72995_K) {
                ((WorldServer)player.func_130014_f_()).func_184164_w().func_187301_b(posXInt >> 4, posZInt >> 4).func_187267_a((Packet)new SPacketRemoveEntityEffect(player.func_145782_y(), potion));
            }
        });
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getXP(stack) / (float)this.getMaxXP(stack);
    }
    
    @Override
    public void addXP(final ItemStack stack, final int xp) {
        this.setXP(stack, Math.min(Math.max(this.getXP(stack) + xp, 0), this.getMaxXP(stack)));
    }
    
    @Override
    public void setXP(final ItemStack stack, final int xp) {
        ItemNBTHelper.setInt(stack, "xp", xp);
    }
    
    @Override
    public int getXP(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "xp", 0);
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.CHARM;
    }
    
    @Override
    public int getMaxXP(final ItemStack stack) {
        return ItemNatureOrb.max;
    }
    
    @Override
    public boolean canExportTo(final ItemStack stack, final ItemStack otherstack) {
        return true;
    }
    
    @Override
    public boolean canReceiveFrom(final ItemStack stack, final ItemStack otherstack) {
        return true;
    }
    
    static {
        ItemNatureOrb.max = 500000;
    }
}
