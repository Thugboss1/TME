// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.brew;

import net.minecraft.item.ItemStack;
import com.google.common.collect.ImmutableList;
import net.minecraft.potion.PotionEffect;
import java.util.List;

public class Brew
{
    private final String key;
    private final String name;
    private final int color;
    private final int cost;
    private final List<PotionEffect> effects;
    private boolean canInfuseBloodPendant;
    private boolean canInfuseIncense;
    
    public Brew(final String key, final String name, final int color, final int cost, final PotionEffect... effects) {
        this.canInfuseBloodPendant = true;
        this.canInfuseIncense = true;
        this.key = key;
        this.name = name;
        this.color = color;
        this.cost = cost;
        this.effects = (List<PotionEffect>)ImmutableList.copyOf((Object[])effects);
    }
    
    public Brew setNotBloodPendantInfusable() {
        this.canInfuseBloodPendant = false;
        return this;
    }
    
    public Brew setNotIncenseInfusable() {
        this.canInfuseIncense = false;
        return this;
    }
    
    public boolean canInfuseBloodPendant() {
        return this.canInfuseBloodPendant;
    }
    
    public boolean canInfuseIncense() {
        return this.canInfuseIncense;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public String getUnlocalizedName() {
        return this.name;
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return this.getUnlocalizedName();
    }
    
    public int getColor(final ItemStack stack) {
        return this.color;
    }
    
    public int getManaCost() {
        return this.cost;
    }
    
    public int getManaCost(final ItemStack stack) {
        return this.getManaCost();
    }
    
    public List<PotionEffect> getPotionEffects(final ItemStack stack) {
        return this.effects;
    }
}
