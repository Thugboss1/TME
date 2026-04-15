// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.armor;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.init.Items;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.foxmcloud.draconicadditions.client.model.ModelPotatoArmor;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.item.ItemArmor;
import com.brandon3055.draconicevolution.items.armor.WyvernArmor;

public class PotatoArmor extends WyvernArmor
{
    private static ItemArmor.ArmorMaterial potatoMaterial;
    @SideOnly(Side.CLIENT)
    public ModelBiped model;
    
    public PotatoArmor(final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(PotatoArmor.potatoMaterial, renderIndexIn, equipmentSlotIn);
    }
    
    public PotatoArmor(final ItemArmor.ArmorMaterial materialIn, final int renderIndexIn, final EntityEquipmentSlot equipmentSlotIn) {
        super(materialIn, renderIndexIn, equipmentSlotIn);
    }
    
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return ArmorStats.POTATO_UPGRADE_LEVEL;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        return registry;
    }
    
    @SideOnly(Side.CLIENT)
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        if (DEConfig.disable3DModels) {
            return super.getArmorModel(entityLiving, itemStack, armorSlot, _default);
        }
        if (this.model == null) {
            if (this.field_77881_a == EntityEquipmentSlot.HEAD) {
                this.model = new ModelPotatoArmor(0.5f, true, false, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.CHEST) {
                this.model = new ModelPotatoArmor(1.5f, false, true, false, false);
            }
            else if (this.field_77881_a == EntityEquipmentSlot.LEGS) {
                this.model = new ModelPotatoArmor(1.5f, false, false, true, false);
            }
            else {
                this.model = new ModelPotatoArmor(1.0f, false, false, false, true);
            }
            this.model.field_78116_c.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_178720_f.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
            this.model.field_78115_e.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST || this.field_77881_a == EntityEquipmentSlot.LEGS);
            this.model.field_178724_i.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178723_h.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
            this.model.field_178722_k.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
            this.model.field_178721_j.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        }
        if (entityLiving == null) {
            return this.model;
        }
        this.model.field_78117_n = entityLiving.func_70093_af();
        this.model.field_78093_q = entityLiving.func_184218_aH();
        this.model.field_78091_s = entityLiving.func_70631_g_();
        this.model.field_178720_f.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.HEAD);
        this.model.field_78115_e.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST || this.field_77881_a == EntityEquipmentSlot.LEGS);
        this.model.field_178724_i.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
        this.model.field_178723_h.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.CHEST);
        this.model.field_178722_k.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        this.model.field_178721_j.field_78806_j = (this.field_77881_a == EntityEquipmentSlot.LEGS || this.field_77881_a == EntityEquipmentSlot.FEET);
        return this.model;
    }
    
    public float getProtectionPoints(final ItemStack stack) {
        final float points = ArmorStats.POTATO_BASE_SHIELD_CAPACITY * this.getProtectionShare();
        return points;
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (!stack.func_190926_b() && ArmorStats.POTATO_BREAK_ON_EXHAUST) {
            final PotatoArmor armor = (PotatoArmor)stack.func_77973_b();
            if (armor.getEnergyStored(stack) < 1000 && ItemNBTHelper.getFloat(stack, "ProtectionPoints", 0.0f) == 0.0f) {
                final ItemStack draconiumDust = new ItemStack(DEFeatures.draconiumDust);
                final ItemStack diamond = new ItemStack(Items.field_151045_i);
                if (DEConfig.hardMode) {
                    draconiumDust.func_190920_e(36 + (int)Math.round(Math.random() * 28.0));
                    diamond.func_190920_e(9 + (int)Math.round(Math.random() * 9.0));
                }
                else {
                    draconiumDust.func_190920_e(4 + (int)Math.round(Math.random() * 3.0));
                    diamond.func_190920_e(1 + (int)Math.round(Math.random()));
                }
                if (ArmorStats.POTATO_DROP_ON_EXHAUST) {
                    player.func_191521_c(draconiumDust);
                    player.func_191521_c(diamond);
                }
                player.field_71071_by.func_184437_d(stack);
                player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.energizedBreak", new Object[0]), true);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(I18n.func_135052_a("item.draconicadditions:potato.lore", new Object[0]));
        tooltip.add(I18n.func_135052_a("item.draconicadditions:potato.lore2", new Object[0]));
    }
    
    public float getRecoveryRate(final ItemStack stack) {
        return (float)ArmorStats.POTATO_SHIELD_RECOVERY;
    }
    
    public boolean hasHillStep(final ItemStack stack, final EntityPlayer player) {
        return false;
    }
    
    public float getFireResistance(final ItemStack stack) {
        return 0.0f;
    }
    
    public boolean[] hasFlight(final ItemStack stack) {
        return new boolean[] { false, false, false };
    }
    
    public float getFlightSpeedModifier(final ItemStack stack, final EntityPlayer player) {
        return 0.0f;
    }
    
    public float getFlightVModifier(final ItemStack stack, final EntityPlayer player) {
        return 0.0f;
    }
    
    public int getEnergyPerProtectionPoint() {
        return ArmorStats.POTATO_SHIELD_RECHARGE_COST;
    }
    
    protected int getCapacity(final ItemStack stack) {
        return ArmorStats.POTATO_BASE_CAPACITY;
    }
    
    protected int getMaxReceive(final ItemStack stack) {
        return ArmorStats.POTATO_MAX_RECIEVE;
    }
    
    static {
        PotatoArmor.potatoMaterial = EnumHelper.addArmorMaterial("potatoArmor", "draconicadditions:potato_armor", -1, new int[] { 1, 1, 2, 1 }, 0, SoundEvents.field_187728_s, 0.0f);
    }
}
