// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import java.util.Map;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import baubles.api.IBauble;

public abstract class ItemAttributeBauble extends ItemBase implements IBauble
{
    protected final Multimap<String, AttributeModifier> attributeMap;
    
    public ItemAttributeBauble(final String name) {
        super(name);
        this.attributeMap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        this.func_77625_d(1);
    }
    
    public void onEquipped(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            player.func_110140_aT().func_111147_b((Multimap)this.attributeMap);
        }
    }
    
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            player.func_110140_aT().func_111148_a((Multimap)this.attributeMap);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add("");
        tooltip.add(I18n.func_135052_a("bauble.worn", new Object[0]));
        for (final Map.Entry<String, AttributeModifier> entry : this.attributeMap.entries()) {
            final AttributeModifier modifier = entry.getValue();
            final int op = modifier.func_111169_c();
            double amount = modifier.func_111164_d();
            final String name = "attribute.name." + entry.getKey();
            if (op == 1) {
                amount *= 100.0;
            }
            if (modifier.func_111164_d() < 0.0) {
                tooltip.add(TextFormatting.RED + " " + I18n.func_135052_a("attribute.modifier.take." + op, new Object[] { ItemStack.field_111284_a.format(Math.abs(amount)), I18n.func_135052_a(name, new Object[0]) }));
            }
            else {
                tooltip.add(TextFormatting.BLUE + " " + I18n.func_135052_a("attribute.modifier.plus." + op, new Object[] { ItemStack.field_111284_a.format(amount), I18n.func_135052_a(name, new Object[0]) }));
            }
        }
    }
}
