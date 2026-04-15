// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import artifacts.common.loot.functions.AddRandomEffect;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;
import artifacts.common.loot.functions.GenerateEverlastingFish;
import net.minecraft.util.ResourceLocation;

public class ModLootTables
{
    public static final ResourceLocation MIMIC_UNDERGROUND;
    public static final ResourceLocation CHEST_UNDERGROUND;
    
    public static void init() {
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new GenerateEverlastingFish.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new AddRandomEffect.Serializer());
    }
    
    static {
        MIMIC_UNDERGROUND = new ResourceLocation("artifacts", "mimic_underground");
        CHEST_UNDERGROUND = new ResourceLocation("artifacts", "chest_underground");
    }
}
