// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import binnie.core.util.I18N;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeeHousing;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBeeGenome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import binnie.extrabees.items.types.EnumHiveFrame;
import forestry.api.core.IItemModelRegister;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.apiculture.IHiveFrame;
import net.minecraft.item.Item;

public class ItemHiveFrame extends Item implements IHiveFrame, IBeeModifier, IItemModelRegister
{
    private final EnumHiveFrame frame;
    
    public ItemHiveFrame(final EnumHiveFrame frame) {
        this.frame = frame;
        this.func_77656_e(frame.getMaxDamage());
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77625_d(1);
        this.func_77655_b("hive_frame");
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        return this.frame.getName();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        final ResourceLocation location = new ResourceLocation("extrabees", "frames/" + this.getRegistryName().func_110623_a());
        final ModelResourceLocation inventory = new ModelResourceLocation(location, "inventory");
        ModelLoader.setCustomModelResourceLocation(item, 0, inventory);
    }
    
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return this.frame.getTerritoryModifier(genome, currentModifier);
    }
    
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return this.frame.getMutationModifier(genome, mate, currentModifier);
    }
    
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return this.frame.getLifespanModifier(genome, mate, currentModifier);
    }
    
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return this.frame.getProductionModifier(genome, currentModifier);
    }
    
    public ItemStack frameUsed(final IBeeHousing housing, final ItemStack frame, final IBee queen, final int wear) {
        frame.func_77964_b(frame.func_77952_i() + wear);
        if (frame.func_77952_i() >= frame.func_77958_k()) {
            return ItemStack.field_190927_a;
        }
        return frame;
    }
    
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public boolean isSealed() {
        return false;
    }
    
    public boolean isSelfLighted() {
        return false;
    }
    
    public boolean isSunlightSimulated() {
        return false;
    }
    
    public boolean isHellish() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        this.frame.addInformation(stack, tooltip, flagIn);
        if (!stack.func_77951_h()) {
            tooltip.add(I18N.localise("item.for.durability", stack.func_77958_k()));
        }
    }
    
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    public IBeeModifier getBeeModifier() {
        return (IBeeModifier)this;
    }
}
