// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item;

import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.Preconditions;
import thaumicenergistics.api.IThEUpgrade;
import java.util.Optional;
import thaumicenergistics.api.ThEApi;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import thaumicenergistics.client.render.IThEModel;

public class ItemMaterial extends ItemBase implements IThEModel
{
    public ItemMaterial(final String id) {
        super(id);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final Optional<IThEUpgrade> optional = ThEApi.instance().upgrades().getUpgrade(stack);
        optional.ifPresent(upgrade -> upgrade.getSupported().forEach((stack1, integer) -> tooltip.add(stack1.func_82833_r() + " (" + integer + ")")));
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    @Override
    public void initModel() {
        Preconditions.checkNotNull((Object)this.getRegistryName());
        Preconditions.checkNotNull((Object)this.getRegistryName().func_110623_a());
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("thaumicenergistics:material/" + this.getRegistryName().func_110623_a(), "inventory"));
    }
}
