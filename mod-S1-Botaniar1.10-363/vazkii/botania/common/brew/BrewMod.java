// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew;

import java.util.Collection;
import net.minecraft.potion.PotionUtils;
import java.util.Arrays;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.potion.PotionEffect;
import vazkii.botania.api.brew.Brew;

public class BrewMod extends Brew
{
    public BrewMod(final String key, final int color, final int cost, final PotionEffect... effects) {
        super(key, key, color, cost, effects);
        BotaniaAPI.registerBrew(this);
    }
    
    public BrewMod(final String key, final int cost, final PotionEffect... effects) {
        this(key, PotionUtils.func_185181_a((Collection)Arrays.asList(effects)), cost, effects);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "botania.brew." + super.getUnlocalizedName();
    }
}
