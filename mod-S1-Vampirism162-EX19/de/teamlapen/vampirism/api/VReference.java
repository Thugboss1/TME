// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import de.teamlapen.vampirism.api.items.IVampirismCrossbow;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVision;
import net.minecraft.item.ItemArmor;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.entity.ai.attributes.IAttribute;

public class VReference
{
    public static final int FOOD_TO_FLUID_BLOOD = 100;
    public static final float BLOOD_IMPURE_TO_PURE = 0.75f;
    public static final String FLUID_BLOOD_NAME = "vampirismblood";
    public static final String FLUID_IMPURE_BLOOD_NAME = "impure_vampirismblood";
    public static final IAttribute sunDamage;
    public static final IAttribute bloodExhaustion;
    public static final IAttribute biteDamage;
    public static final EnumPlantType VAMPIRE_PLANT_TYPE;
    public static final DamageSource SUNDAMAGE;
    public static final DamageSource VAMPIRE_ON_FIRE;
    public static final DamageSource VAMPIRE_IN_FIRE;
    public static final DamageSource HOLY_WATER;
    public static final EnumEnchantmentType CROSSBOW_ENCHANTMENT;
    public static EnumCreatureType HUNTER_CREATURE_TYPE;
    public static EnumCreatureType VAMPIRE_CREATURE_TYPE;
    public static EnumCreatureAttribute VAMPIRE_CREATURE_ATTRIBUTE;
    public static IPlayableFaction<IVampirePlayer> VAMPIRE_FACTION;
    public static IPlayableFaction<IHunterPlayer> HUNTER_FACTION;
    public static ItemArmor.ArmorMaterial OBSIDIAN_ARMOR_MATERIAL;
    public static int castleDimId;
    public static IVampireVision vision_nightVision;
    public static IVampireVision vision_bloodVision;
    
    static {
        sunDamage = (IAttribute)new RangedAttribute((IAttribute)null, "vampirism.sundamage", 0.0, 0.0, 1000.0);
        bloodExhaustion = (IAttribute)new RangedAttribute((IAttribute)null, "vampirism.blood_exhaustion", 1.0, 0.0, 10.0).func_111112_a(true);
        biteDamage = (IAttribute)new RangedAttribute((IAttribute)null, "vampirism.bite_damage", 0.0, 0.0, 100.0);
        VAMPIRE_PLANT_TYPE = EnumPlantType.getPlantType("VAMPIRISM_VAMPIRE");
        SUNDAMAGE = new DamageSource("sun").func_76348_h().func_82726_p();
        VAMPIRE_ON_FIRE = new DamageSource("vampire_on_fire").func_76348_h().func_82726_p();
        VAMPIRE_IN_FIRE = new DamageSource("vampire_in_fire").func_82726_p();
        HOLY_WATER = new DamageSource("holy_water").func_82726_p();
        CROSSBOW_ENCHANTMENT = EnumHelper.addEnchantmentType("vampirism:crossbow", input -> input instanceof IVampirismCrossbow);
        VReference.castleDimId = 1000;
    }
}
