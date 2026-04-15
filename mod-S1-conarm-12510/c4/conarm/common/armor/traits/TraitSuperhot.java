// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import c4.conarm.lib.utils.ConstructUtils;
import net.minecraft.entity.EntityLivingBase;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.potion.TinkerPotion;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitSuperhot extends AbstractArmorTrait
{
    public static TinkerPotion superhotPotion;
    
    public TraitSuperhot() {
        super("superhot", 16777215);
    }
    
    @Override
    public void onAbilityTick(final int level, final World world, final EntityPlayer player) {
        if (player.func_70027_ad()) {
            TraitSuperhot.superhotPotion.apply((EntityLivingBase)player, 25, (int)ArmorHelper.getArmorAbilityLevel(player, this.getIdentifier()));
        }
    }
    
    static {
        TraitSuperhot.superhotPotion = new SuperhotPotion();
    }
    
    private static class SuperhotPotion extends TinkerPotion
    {
        public static final String UUID = "da1c3163-029c-4b7f-974b-de9a6dcf3c00";
        
        public SuperhotPotion() {
            super(ConstructUtils.getResource("superhotPotion"), false, false);
            this.func_111184_a(SharedMonsterAttributes.field_111263_d, "da1c3163-029c-4b7f-974b-de9a6dcf3c00", 0.15, 2);
        }
        
        public double func_111183_a(final int amplifier, final AttributeModifier modifier) {
            return modifier.func_111164_d() * amplifier;
        }
    }
}
