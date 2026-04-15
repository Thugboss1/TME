// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.meteor;

import WayofTime.bloodmagic.util.Utils;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Random;

public class Meteor
{
    private static final Random RAND;
    private final ItemStack catalystStack;
    private final List<MeteorComponent> components;
    private final float explosionStrength;
    private final int radius;
    private final int maxWeight;
    public int version;
    public int cost;
    
    public Meteor(final ItemStack catalystStack, final List<MeteorComponent> components, final float explosionStrength, final int radius) {
        this.cost = 1000000;
        this.catalystStack = catalystStack;
        this.components = components;
        this.explosionStrength = explosionStrength;
        this.radius = radius;
        int weight = 0;
        for (final MeteorComponent component : components) {
            weight += component.getWeight();
        }
        this.maxWeight = weight;
    }
    
    public void generateMeteor(final World world, final BlockPos pos, final IBlockState fillerBlock, final double radiusModifier, final double explosionModifier, final double fillerChance) {
        world.func_72885_a((Entity)null, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (float)(this.explosionStrength * explosionModifier), true, true);
        final int radius = (int)Math.ceil(this.getRadius() * radiusModifier);
        final double floatingRadius = this.getRadius() * radiusModifier;
        for (int i = -radius; i <= radius; ++i) {
            for (int j = -radius; j <= radius; ++j) {
                for (int k = -radius; k <= radius; ++k) {
                    if (i * i + j * j + k * k <= (floatingRadius + 0.5) * (floatingRadius + 0.5)) {
                        final BlockPos newPos = pos.func_177982_a(i, j, k);
                        final IBlockState state = world.func_180495_p(newPos);
                        if (world.func_175623_d(newPos) || Utils.isBlockLiquid(state)) {
                            final IBlockState placedState = this.getRandomOreFromComponents(fillerBlock, fillerChance);
                            if (placedState != null) {
                                world.func_175656_a(newPos, placedState);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public IBlockState getRandomOreFromComponents(final IBlockState fillerBlock, final double fillerChance) {
        int goal = Meteor.RAND.nextInt(this.getMaxWeight());
        for (final MeteorComponent component : this.getComponents()) {
            goal -= component.getWeight();
            if (goal < 0) {
                final IBlockState state = component.getStateFromOre();
                if (state != null) {
                    return state;
                }
                return (Meteor.RAND.nextDouble() > fillerChance) ? fillerBlock : null;
            }
        }
        return (Meteor.RAND.nextDouble() > fillerChance) ? fillerBlock : null;
    }
    
    public ItemStack getCatalystStack() {
        return this.catalystStack;
    }
    
    public List<MeteorComponent> getComponents() {
        return this.components;
    }
    
    public float getExplosionStrength() {
        return this.explosionStrength;
    }
    
    public int getRadius() {
        return this.radius;
    }
    
    public int getMaxWeight() {
        return this.maxWeight;
    }
    
    public int getVersion() {
        return this.version;
    }
    
    public void setVersion(final int version) {
        this.version = version;
    }
    
    public void setCost(final int performCost) {
        this.cost = performCost;
    }
    
    public int getCost() {
        return this.cost;
    }
    
    static {
        RAND = new Random();
    }
}
