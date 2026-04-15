// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import net.minecraft.item.ItemArmor;

public abstract class VampirismHunterArmor extends ItemArmor
{
    protected static final UUID[] VAMPIRISM_ARMOR_MODIFIER;
    private final String registeredName;
    private final String oldRegisteredName;
    
    public VampirismHunterArmor(final ItemArmor.ArmorMaterial materialIn, final EntityEquipmentSlot equipmentSlotIn, final String baseRegName) {
        super(materialIn, 0, equipmentSlotIn);
        this.func_77637_a(VampirismMod.creativeTab);
        final String regName = baseRegName + "_" + equipmentSlotIn.func_188450_d();
        this.setRegistryName("vampirism", regName);
        this.func_77655_b("vampirism." + baseRegName + "." + equipmentSlotIn.func_188450_d());
        this.registeredName = regName;
        this.oldRegisteredName = baseRegName.replaceAll("_", "") + "_" + equipmentSlotIn.func_188450_d();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final EntityPlayer sp = VampirismMod.proxy.getSPPlayer();
        if (sp != null && Helper.isVampire((Entity)sp)) {
            tooltip.add(TextFormatting.RED + UtilLib.translate("text.vampirism.poisonous_to_vampires"));
        }
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> map = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == this.field_77881_a) {
            map.put((Object)SharedMonsterAttributes.field_188791_g.func_111108_a(), (Object)new AttributeModifier(VampirismHunterArmor.VAMPIRISM_ARMOR_MODIFIER[slot.func_188454_b()], "Armor modifier", (double)this.getDamageReduction(slot.func_188454_b(), stack), 0));
            map.put((Object)SharedMonsterAttributes.field_189429_h.func_111108_a(), (Object)new AttributeModifier(VampirismHunterArmor.VAMPIRISM_ARMOR_MODIFIER[slot.func_188454_b()], "Armor toughness", this.getToughness(slot.func_188454_b(), stack), 0));
        }
        return map;
    }
    
    public String getOldRegisteredName() {
        return this.oldRegisteredName;
    }
    
    public String getRegisteredName() {
        return this.registeredName;
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        super.onArmorTick(world, player, itemStack);
        if (player.field_70173_aa % 16 == 8 && Helper.isVampire((Entity)player)) {
            player.func_70690_d(new PotionEffect(ModPotions.poison, 20, 1));
        }
    }
    
    protected abstract int getDamageReduction(final int p0, final ItemStack p1);
    
    protected String getTextureLocation(final String name, final EntityEquipmentSlot slot, final String type) {
        return String.format("vampirism:textures/models/armor/%s_layer_%d%s.png", name, (slot == EntityEquipmentSlot.LEGS) ? 2 : 1, (type == null) ? "" : "_overlay");
    }
    
    protected double getToughness(final int slot, final ItemStack stack) {
        return this.field_189415_e;
    }
    
    static {
        VAMPIRISM_ARMOR_MODIFIER = new UUID[] { UUID.fromString("f0b9a417-0cec-4629-8623-053cd0feec3c"), UUID.fromString("e54474a9-62a0-48ee-baaf-7efddca3d711"), UUID.fromString("ac0c33f4-ebbf-44fe-9be3-a729f7633329"), UUID.fromString("8839e157-d576-4cff-bf34-0a788131fe0f") };
    }
}
