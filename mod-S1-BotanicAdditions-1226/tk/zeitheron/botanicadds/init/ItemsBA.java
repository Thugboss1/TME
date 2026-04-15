// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import tk.zeitheron.botanicadds.items.ItemOD;
import tk.zeitheron.botanicadds.items.ItemManaStealerSword;
import tk.zeitheron.botanicadds.items.ItemGaiaAuraRing;
import tk.zeitheron.botanicadds.items.ItemTerraProtector;
import net.minecraft.item.Item;

public class ItemsBA
{
    public static final Item RUNE_TP;
    public static final Item RUNE_ENERGY;
    public static final Item MANA_LAPIS;
    public static final Item ELVEN_LAPIS;
    public static final Item GAIA_SHARD;
    public static final Item GAIASTEEL_INGOT;
    public static final ItemTerraProtector TERRA_PROTECTOR;
    public static final ItemGaiaAuraRing RING_AURA_GAIA;
    public static final ItemManaStealerSword MANA_STEALER_SWORD;
    
    static {
        RUNE_TP = new Item().func_77655_b("rune_tp");
        RUNE_ENERGY = new Item().func_77655_b("rune_energy");
        MANA_LAPIS = new Item().func_77655_b("mana_lapis");
        ELVEN_LAPIS = new Item().func_77655_b("elven_lapis");
        GAIA_SHARD = new Item().func_77655_b("gaia_shard");
        GAIASTEEL_INGOT = new ItemOD("gaiasteel_ingot", new String[] { "ingotGaiasteel" });
        TERRA_PROTECTOR = new ItemTerraProtector();
        RING_AURA_GAIA = new ItemGaiaAuraRing();
        MANA_STEALER_SWORD = new ItemManaStealerSword();
    }
}
