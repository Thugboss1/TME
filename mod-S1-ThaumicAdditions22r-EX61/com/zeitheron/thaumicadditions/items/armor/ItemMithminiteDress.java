// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import java.util.Iterator;
import com.zeitheron.thaumicadditions.events.LivingEventsTAR;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.thaumicadditions.net.PacketRemovePotionEffect;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.RayTraceResult;
import com.zeitheron.hammercore.raytracer.RayTracer;
import com.zeitheron.thaumicadditions.utils.ThaumicHelper;
import net.minecraft.inventory.IInventory;
import com.zeitheron.thaumicadditions.items.baubles.ItemFragnantPendant;
import thaumcraft.common.lib.potions.PotionWarpWard;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import com.zeitheron.thaumicadditions.init.PotionsTAR;
import net.minecraft.potion.Potion;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.inventory.EntityEquipmentSlot;
import thaumcraft.api.items.IGoggles;
import thaumcraft.api.items.IVisDiscountGear;
import net.minecraft.item.ItemArmor;

public class ItemMithminiteDress extends ItemArmor implements IVisDiscountGear, IGoggles
{
    public static final ItemArmor.ArmorMaterial MITHMINITE;
    private final int[] discounts;
    
    public ItemMithminiteDress(final EntityEquipmentSlot slot) {
        super(ItemMithminiteDress.MITHMINITE, (int)((slot == EntityEquipmentSlot.LEGS) ? 1 : 0), slot);
        this.discounts = new int[] { 0, 0, 10, 15, 20, 15 };
    }
    
    public void onArmorTick(final World world, final EntityPlayer mp, final ItemStack itemStack) {
        ItemStack tmp;
        final boolean headWorn = !(tmp = mp.func_184582_a(EntityEquipmentSlot.HEAD)).func_190926_b() && tmp.func_77973_b() instanceof ItemMithminiteDress;
        final boolean bodyWorn = !(tmp = mp.func_184582_a(EntityEquipmentSlot.CHEST)).func_190926_b() && tmp.func_77973_b() instanceof ItemMithminiteDress;
        final boolean beltWorn = !(tmp = mp.func_184582_a(EntityEquipmentSlot.LEGS)).func_190926_b() && tmp.func_77973_b() instanceof ItemMithminiteDress;
        final boolean bootsWorn = !(tmp = mp.func_184582_a(EntityEquipmentSlot.FEET)).func_190926_b() && tmp.func_77973_b() instanceof ItemMithminiteDress;
        final boolean fullSet = headWorn && bodyWorn && beltWorn && bootsWorn;
        if (fullSet && mp.field_70173_aa % 20 == 0) {
            for (final Potion p : new HashSet(mp.func_193076_bZ().keySet())) {
                if (p.func_76398_f()) {
                    mp.func_184589_d(p);
                }
            }
        }
        switch (this.field_77881_a) {
            case HEAD: {
                mp.func_70690_d(new PotionEffect((Potion)PotionsTAR.SANITY_CHECKER, 2, 0, true, false));
                if (mp.func_70090_H() && mp.field_70173_aa % 10 == 0) {
                    mp.func_70690_d(new PotionEffect(MobEffects.field_76427_o, 31, 0, true, false));
                }
                if (!mp.func_70644_a(PotionWarpWard.instance) && mp.field_70173_aa % 40 == 0 && ItemFragnantPendant.ODOUR_POWDER.canConsume((IInventory)mp.field_71071_by)) {
                    if (world.field_73012_v.nextBoolean()) {
                        ItemFragnantPendant.ODOUR_POWDER.consume((IInventory)mp.field_71071_by);
                    }
                    ThaumicHelper.applyWarpWard(mp);
                }
                if (mp.field_70173_aa % 10 == 0 && !world.field_72995_K) {
                    boolean nightVision = world.func_175724_o(mp.func_180425_c()) * 16.0f < 7.0f;
                    if (!nightVision && itemStack.func_77942_o() && itemStack.func_77978_p().func_74767_n("AimNightVision")) {
                        final RayTraceResult rtr = RayTracer.retrace(mp, 12.0);
                        if (rtr != null && rtr.field_72313_a == RayTraceResult.Type.BLOCK) {
                            nightVision = (world.func_175724_o(rtr.func_178782_a().func_177972_a(rtr.field_178784_b)) * 16.0f < 3.0f);
                        }
                    }
                    if (nightVision) {
                        mp.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 299, 0, true, false));
                    }
                    else if (mp.func_70644_a(MobEffects.field_76439_r)) {
                        mp.func_184596_c(MobEffects.field_76439_r);
                        if (mp instanceof EntityPlayerMP && !world.field_72995_K) {
                            HCNet.INSTANCE.sendTo((IPacket)new PacketRemovePotionEffect(MobEffects.field_76439_r), (EntityPlayerMP)mp);
                        }
                    }
                    break;
                }
                break;
            }
            case CHEST: {
                mp.getEntityData().func_74757_a("TAR_Flight", true);
                if (mp.func_70027_ad()) {
                    mp.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 119, 0, true, false));
                    mp.func_70066_B();
                    break;
                }
                break;
            }
            case LEGS: {
                mp.getEntityData().func_74768_a("TAR_LockFOV", 5);
                break;
            }
            case FEET: {
                if (mp.field_71075_bZ.field_75100_b || mp.field_191988_bg <= 0.0f) {
                    break;
                }
                if (mp.field_70170_p.field_72995_K && !mp.func_70093_af()) {
                    if (!LivingEventsTAR.prevStep.containsKey(mp.func_145782_y())) {
                        LivingEventsTAR.prevStep.put(mp.func_145782_y(), mp.field_70138_W);
                    }
                    mp.field_70138_W = 1.0f;
                }
                if (mp.field_70122_E) {
                    float bonus = 0.06f;
                    if (mp.func_70090_H()) {
                        bonus /= 2.0f;
                    }
                    mp.func_191958_b(0.0f, 0.0f, bonus, 1.0f);
                    break;
                }
                if (mp.func_70090_H()) {
                    mp.func_191958_b(0.0f, 0.0f, 0.03f, 1.0f);
                }
                mp.field_70747_aH = 0.05f;
                break;
            }
        }
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> map = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        if (slot == this.field_77881_a) {
            if (slot == EntityEquipmentSlot.HEAD) {
                map.put((Object)"generic.luck", (Object)new AttributeModifier(UUID.fromString("de9fc7ce-b49f-21d8-a3db-8ecb26505405"), "TAR_MHEAD_LUCK", 1.0, 1));
            }
            else if (slot == EntityEquipmentSlot.CHEST) {
                map.put((Object)"generic.maxHealth", (Object)new AttributeModifier(UUID.fromString("6d9fc7ce-b49f-41d8-93db-8ecb26505405"), "TAR_MCHEST_HP", 20.0, 0));
            }
            else if (slot == EntityEquipmentSlot.LEGS) {
                map.put((Object)"generic.movementSpeed", (Object)new AttributeModifier(UUID.fromString("6e9fc7ce-b49b-21d8-a3da-8ecb26505423"), "TAR_MHEAD_LUCK", 1.0, 1));
                map.put((Object)"generic.flyingSpeed", (Object)new AttributeModifier(UUID.fromString("6e9fc7ce-b49b-46f6-a3da-8ecb26505423"), "TAR_MHEAD_LUCK", 1.0, 1));
            }
            else if (slot == EntityEquipmentSlot.FEET) {}
        }
        return map;
    }
    
    public ItemMithminiteDress setTranslationKey(final String key) {
        return (ItemMithminiteDress)super.func_77655_b(key);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return (slot == EntityEquipmentSlot.LEGS) ? "thaumadditions:textures/armor/mithminite_1.png" : "thaumadditions:textures/armor/mithminite_0.png";
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        return null;
    }
    
    public int getVisDiscount(final ItemStack stack, final EntityPlayer player) {
        return this.discounts[this.field_77881_a.ordinal()];
    }
    
    public boolean showIngamePopups(final ItemStack stack, final EntityLivingBase owner) {
        return this.field_77881_a == EntityEquipmentSlot.HEAD;
    }
    
    static {
        MITHMINITE = EnumHelper.addArmorMaterial("TAR_MITHMINITE", "tar_mithminite", 0, new int[] { 6, 10, 15, 8 }, 40, SoundEvents.field_187728_s, 8.0f);
    }
}
