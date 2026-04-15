// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import net.minecraft.world.IBlockAccess;
import java.util.Collections;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.arboriculture.ITreeGenome;
import java.awt.Color;
import java.util.HashMap;
import forestry.api.genetics.IFruitFamily;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class FruitProviderRipening extends FruitProviderNone
{
    private final Map<ItemStack, Float> products;
    private int colourCallow;
    private int diffR;
    private int diffG;
    private int diffB;
    
    public FruitProviderRipening(final String unlocalizedDescription, final IFruitFamily family, final ItemStack product, final float modifier) {
        super(unlocalizedDescription, family);
        this.products = new HashMap<ItemStack, Float>();
        this.colourCallow = 16777215;
        this.products.put(product, modifier);
    }
    
    public FruitProviderRipening setColours(final Color ripe, final Color callow) {
        this.colourCallow = callow.getRGB();
        final int ripeRGB = ripe.getRGB();
        this.diffR = (ripeRGB >> 16 & 0xFF) - (this.colourCallow >> 16 & 0xFF);
        this.diffG = (ripeRGB >> 8 & 0xFF) - (this.colourCallow >> 8 & 0xFF);
        this.diffB = (ripeRGB & 0xFF) - (this.colourCallow & 0xFF);
        return this;
    }
    
    public FruitProviderRipening setRipeningPeriod(final int period) {
        this.ripeningPeriod = period;
        return this;
    }
    
    private float getRipeningStage(final int ripeningTime) {
        if (ripeningTime >= this.ripeningPeriod) {
            return 1.0f;
        }
        return ripeningTime / (float)this.ripeningPeriod;
    }
    
    @Override
    public NonNullList<ItemStack> getFruits(final ITreeGenome genome, final World world, final BlockPos pos, final int ripeningTime) {
        final NonNullList<ItemStack> product = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Map.Entry<ItemStack, Float> entry : this.products.entrySet()) {
            if (world.field_73012_v.nextFloat() <= entry.getValue()) {
                product.add((Object)entry.getKey().func_77946_l());
            }
        }
        return product;
    }
    
    @Override
    public Map<ItemStack, Float> getProducts() {
        return Collections.unmodifiableMap((Map<? extends ItemStack, ? extends Float>)this.products);
    }
    
    @Override
    public boolean isFruitLeaf(final ITreeGenome genome, final World world, final BlockPos pos) {
        return true;
    }
    
    @Override
    public int getColour(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        final float stage = this.getRipeningStage(ripeningTime);
        return this.getColour(stage);
    }
    
    private int getColour(final float stage) {
        final int r = (this.colourCallow >> 16 & 0xFF) + (int)(this.diffR * stage);
        final int g = (this.colourCallow >> 8 & 0xFF) + (int)(this.diffG * stage);
        final int b = (this.colourCallow & 0xFF) + (int)(this.diffB * stage);
        return (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }
    
    @Override
    public int getDecorativeColor() {
        return this.getColour(1.0f);
    }
}
