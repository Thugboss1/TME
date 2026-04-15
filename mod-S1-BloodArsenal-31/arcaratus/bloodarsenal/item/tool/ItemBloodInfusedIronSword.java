// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.EnumRarity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.player.EntityPlayer;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.ItemSword;

public class ItemBloodInfusedIronSword extends ItemSword implements IVariantProvider
{
    public ItemBloodInfusedIronSword() {
        super(RegistrarBloodArsenalItems.BLOOD_INFUSED_IRON);
        this.func_77655_b("bloodarsenal.blood_infused_iron.sword");
        this.setRegistryName("blood_infused_iron_sword");
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (stack.func_77952_i() > 0 && world.func_72820_D() % ConfigHandler.values.bloodInfusedIronToolsRepairUpdate == 0L && !world.field_72995_K && entity instanceof EntityPlayer) {
            NetworkHelper.getSoulNetwork((EntityPlayer)entity).syphonAndDamage((EntityPlayer)entity, SoulTicket.item(stack, world, entity, ConfigHandler.values.bloodInfusedIronToolsRepairCost));
            stack.func_77964_b(stack.func_77952_i() - 2);
        }
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public int func_77619_b() {
        return 21;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (I18n.func_188566_a("tooltip.bloodarsenal.blood_infused_iron.sword.desc")) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.blood_infused_iron.sword.desc", new Object[0]));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedIronSword.field_111210_e, "Weapon modifier", 8.0, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedIronSword.field_185050_h, "Tool modifier", -3.0, 0));
        }
        return multimap;
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
