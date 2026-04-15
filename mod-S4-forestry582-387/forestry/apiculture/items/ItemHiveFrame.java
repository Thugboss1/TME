// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.DefaultBeeModifier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.Translator;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.apiculture.IBee;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.core.Tabs;
import forestry.api.apiculture.IHiveFrame;
import forestry.core.items.ItemForestry;

public class ItemHiveFrame extends ItemForestry implements IHiveFrame
{
    private final HiveFrameBeeModifier beeModifier;
    
    public ItemHiveFrame(final int maxDamage, final float geneticDecay) {
        this.func_77625_d(1);
        this.func_77656_e(maxDamage);
        this.func_77637_a(Tabs.tabApiculture);
        this.beeModifier = new HiveFrameBeeModifier(geneticDecay);
    }
    
    @Override
    public ItemStack frameUsed(final IBeeHousing housing, final ItemStack frame, final IBee queen, final int wear) {
        frame.func_77964_b(frame.func_77952_i() + wear);
        if (frame.func_77952_i() >= frame.func_77958_k()) {
            return ItemStack.field_190927_a;
        }
        return frame;
    }
    
    @Override
    public IBeeModifier getBeeModifier(final ItemStack frame) {
        return this.beeModifier;
    }
    
    @Override
    public IBeeModifier getBeeModifier() {
        return this.beeModifier;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_77624_a(stack, world, tooltip, advanced);
        this.beeModifier.addInformation(stack, world, tooltip, advanced);
        if (!stack.func_77951_h()) {
            tooltip.add(Translator.translateToLocalFormatted("item.for.durability", stack.func_77958_k()));
        }
    }
    
    private static class HiveFrameBeeModifier extends DefaultBeeModifier
    {
        private static final float production = 2.0f;
        private final float geneticDecay;
        
        public HiveFrameBeeModifier(final float geneticDecay) {
            this.geneticDecay = geneticDecay;
        }
        
        @Override
        public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
            return (currentModifier < 10.0f) ? 2.0f : 1.0f;
        }
        
        @Override
        public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
            return this.geneticDecay;
        }
        
        @SideOnly(Side.CLIENT)
        public void addInformation(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
            tooltip.add(Translator.translateToLocalFormatted("item.for.bee.modifier.production", 2.0f));
            tooltip.add(Translator.translateToLocalFormatted("item.for.bee.modifier.genetic.decay", this.geneticDecay));
        }
    }
}
