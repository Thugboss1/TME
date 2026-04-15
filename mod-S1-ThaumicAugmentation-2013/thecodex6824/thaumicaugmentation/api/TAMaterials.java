// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api;

import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemArmor;

public final class TAMaterials
{
    public static final ItemArmor.ArmorMaterial VOID_BOOTS;
    public static final IRarity RARITY_MAGICAL;
    public static final IRarity RARITY_ARCANE;
    public static final IRarity RARITY_ELDRITCH;
    
    private TAMaterials() {
    }
    
    static {
        VOID_BOOTS = EnumHelper.addArmorMaterial("thaumicaugmentation_VOID_BOOTS", "thaumicaugmentation:void_boots", 18, new int[] { 4, 7, 9, 3 }, 10, SoundEvents.field_187728_s, 2.0f);
        RARITY_MAGICAL = (IRarity)new IRarity() {
            public String getName() {
                return "Magical";
            }
            
            public TextFormatting getColor() {
                return TextFormatting.YELLOW;
            }
        };
        RARITY_ARCANE = (IRarity)new IRarity() {
            public String getName() {
                return "Arcane";
            }
            
            public TextFormatting getColor() {
                return TextFormatting.AQUA;
            }
        };
        RARITY_ELDRITCH = (IRarity)new IRarity() {
            public String getName() {
                return "Eldritch";
            }
            
            public TextFormatting getColor() {
                return TextFormatting.LIGHT_PURPLE;
            }
        };
    }
}
