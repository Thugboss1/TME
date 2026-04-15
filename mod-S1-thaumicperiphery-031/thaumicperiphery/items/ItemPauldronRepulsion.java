// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import baubles.api.BaubleType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;

public class ItemPauldronRepulsion extends ItemAttributeBauble
{
    public static final String TAG_COOLDOWN = "cooldown";
    protected static final UUID ARMOR_MODIFIER;
    protected static final UUID TOUGHNESS_MODIFIER;
    
    public ItemPauldronRepulsion() {
        super("pauldron_repulsion");
        this.attributeMap.put((Object)SharedMonsterAttributes.field_188791_g.func_111108_a(), (Object)new AttributeModifier(ItemPauldronRepulsion.ARMOR_MODIFIER, "pauldron armor", 2.0, 0));
        this.attributeMap.put((Object)SharedMonsterAttributes.field_189429_h.func_111108_a(), (Object)new AttributeModifier(ItemPauldronRepulsion.TOUGHNESS_MODIFIER, "pauldron armor toughness", 1.0, 0));
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        final int cooldown = this.getCooldown(stack);
        if (cooldown > 0) {
            this.setCooldown(stack, cooldown - 1);
        }
    }
    
    protected int getCooldown(final ItemStack stack) {
        if (stack.func_77942_o()) {
            final NBTTagCompound tag = stack.func_77978_p();
            if (tag.func_150297_b("cooldown", 3)) {
                return tag.func_74762_e("cooldown");
            }
        }
        return 0;
    }
    
    protected void setCooldown(final ItemStack stack, int cooldown) {
        if (cooldown < 0) {
            cooldown = 0;
        }
        NBTTagCompound tag = stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound();
        if (cooldown <= 0) {
            tag.func_82580_o("cooldown");
            if (tag.func_82582_d()) {
                tag = null;
            }
        }
        else {
            tag.func_74768_a("cooldown", cooldown);
        }
        stack.func_77982_d(tag);
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BODY;
    }
    
    public boolean willAutoSync(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    @SubscribeEvent
    public void onPlayerDamaged(final LivingDamageEvent event) {
        final EntityLivingBase entity = event.getEntityLiving();
        final Entity source = event.getSource().func_76364_f();
        if (source != null && source instanceof EntityLivingBase && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final ItemStack body = BaublesApi.getBaublesHandler(player).getStackInSlot(5);
            if (!body.func_190926_b() && body.func_77973_b() == this && this.getCooldown(body) <= 0) {
                if (!player.field_70170_p.field_72995_K) {
                    player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundsTC.poof, SoundCategory.PLAYERS, 1.0f, 1.0f + (float)player.func_130014_f_().field_73012_v.nextGaussian() * 0.05f);
                    final List<Entity> entities = player.field_70170_p.func_72839_b((Entity)player, player.func_174813_aQ().func_72314_b(4.5, 2.0, 4.5));
                    for (final Entity e : entities) {
                        if (e instanceof EntityLivingBase) {
                            final EntityLivingBase mob = (EntityLivingBase)e;
                            mob.func_70653_a((Entity)player, 2.0f, player.field_70165_t - mob.field_70165_t, player.field_70161_v - mob.field_70161_v);
                        }
                    }
                }
                this.setCooldown(body, 50);
            }
        }
    }
    
    static {
        ARMOR_MODIFIER = UUID.fromString("371929FC-4CBC-11E8-842F-0ED5F89F718B");
        TOUGHNESS_MODIFIER = UUID.fromString("22E6BD72-4CBD-11E8-842F-0ED5F89F718B");
    }
}
