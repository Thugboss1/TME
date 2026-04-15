// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import com.meteor.extrabotany.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.judah.EntityJudahOath;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.lib.LibItemsName;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.api.mana.IManaUsingItem;
import com.meteor.extrabotany.client.render.ICosmeticItem;

public class ItemJudahOath extends ItemModRelic implements ICosmeticItem, IManaUsingItem
{
    final int types = 3;
    
    public ItemJudahOath() {
        super("judahoath");
        this.func_77627_a(true);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot.toString()).hashCode(), 0L);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 12.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemJudahOath.field_185050_h, "Tool modifier", -3.6, 0));
        }
        return attrib;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        return "item." + LibItemsName.JUDAHOATHS[Math.min(2, par1ItemStack.func_77952_i())];
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 3; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (this.isRightPlayer(player, stack) && ManaItemHandler.requestManaExactForTool(stack, player, 2500, true)) {
            player.func_184811_cZ().func_185145_a((Item)this, 80);
            final EntityJudahOath judah = new EntityJudahOath(world, (EntityLivingBase)player);
            judah.shoot((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 0.5f, 0.0f);
            judah.func_70107_b(player.field_70165_t, player.field_70163_u + 1.0, player.field_70161_v);
            judah.setRotation(MathHelper.func_76142_g(-player.field_70177_z + 180.0f));
            judah.setDamage(7);
            judah.setUUID(player.func_110124_au());
            judah.setType(EntityJudahOath.Type.byId(stack.func_77960_j()));
            if (!world.field_72995_K) {
                world.func_72838_d((Entity)judah);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onItemRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        if (type == IBaubleRender.RenderType.BODY) {
            IBaubleRender.Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(-1.0f, -1.23f, armor ? -0.23f : -0.18f);
            GlStateManager.func_179152_a(1.7f, 1.7f, 1.7f);
            final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.judahIcons2[stack.func_77960_j()];
            final float f = gemIcon.func_94209_e();
            final float f2 = gemIcon.func_94212_f();
            final float f3 = gemIcon.func_94206_g();
            final float f4 = gemIcon.func_94210_h();
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), 0.03125f);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < LibItemsName.JUDAHOATHS.length; ++i) {
            ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("extrabotany:" + LibItemsName.JUDAHOATHS[i], "inventory"));
        }
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
}
