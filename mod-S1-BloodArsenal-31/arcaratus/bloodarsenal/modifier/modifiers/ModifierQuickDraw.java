// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierQuickDraw extends Modifier
{
    public ModifierQuickDraw() {
        super("quick_draw", Constants.Modifiers.QUICK_DRAW_COUNTER.length, EnumModifierType.HANDLE);
    }
    
    @Override
    public void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final int level) {
        if (world.func_72820_D() % 200L == 0L) {
            StasisModifiable.getModifiableFromStack(itemStack).incrementModifierTracker(itemStack, this);
        }
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final int level) {
        final Multimap<String, AttributeModifier> multimap = super.getAttributeModifiers(level);
        multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(Constants.Misc.ATTACK_SPEED_MODIFIER, "Tool modifier", (double)((level + 1) * 2 / 4), 0));
        return multimap;
    }
}
