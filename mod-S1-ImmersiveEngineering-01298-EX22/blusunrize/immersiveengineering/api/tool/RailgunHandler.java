// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.entity.Entity;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import org.apache.commons.lang3.tuple.Pair;
import java.util.ArrayList;

public class RailgunHandler
{
    public static ArrayList<Pair<IngredientStack, RailgunProjectileProperties>> projectilePropertyMap;
    
    public static RailgunProjectileProperties registerProjectileProperties(final IngredientStack stack, final double damage, final double gravity) {
        final RailgunProjectileProperties properties = new RailgunProjectileProperties(damage, gravity);
        RailgunHandler.projectilePropertyMap.add((Pair<IngredientStack, RailgunProjectileProperties>)Pair.of((Object)stack, (Object)properties));
        return properties;
    }
    
    public static RailgunProjectileProperties registerProjectileProperties(final ItemStack stack, final double damage, final double gravity) {
        return registerProjectileProperties(ApiUtils.createIngredientStack(stack), damage, gravity);
    }
    
    public static RailgunProjectileProperties getProjectileProperties(final ItemStack stack) {
        for (final Pair<IngredientStack, RailgunProjectileProperties> pair : RailgunHandler.projectilePropertyMap) {
            if (((IngredientStack)pair.getLeft()).matchesItemStack(stack)) {
                return (RailgunProjectileProperties)pair.getRight();
            }
        }
        return null;
    }
    
    static {
        RailgunHandler.projectilePropertyMap = new ArrayList<Pair<IngredientStack, RailgunProjectileProperties>>();
    }
    
    public static class RailgunProjectileProperties
    {
        public double damage;
        public double gravity;
        public int[][] colourMap;
        
        public RailgunProjectileProperties(final double damage, final double gravity) {
            this.colourMap = new int[][] { { 6842472, 10790052, 10790052, 10790052, 6842472 } };
            this.damage = damage;
            this.gravity = gravity;
        }
        
        public RailgunProjectileProperties setColourMap(final int[][] map) {
            this.colourMap = map;
            return this;
        }
        
        public boolean overrideHitEntity(final Entity entityHit, final Entity shooter) {
            return false;
        }
    }
}
