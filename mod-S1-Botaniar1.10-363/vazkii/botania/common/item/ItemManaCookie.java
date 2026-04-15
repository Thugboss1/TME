// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import java.util.Locale;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import vazkii.botania.client.render.IModelRegister;
import net.minecraft.item.ItemFood;

public class ItemManaCookie extends ItemFood implements IModelRegister
{
    public ItemManaCookie() {
        super(0, 0.1f, false);
        this.func_185070_a(new PotionEffect(MobEffects.field_76443_y, 20, 0), 1.0f);
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", "manaCookie"));
        this.func_77655_b("manaCookie");
        this.func_185043_a(new ResourceLocation("botania", "totalbiscuit"), (stack, worldIn, entityIn) -> stack.func_82833_r().toLowerCase(Locale.ROOT).contains("totalbiscuit") ? 1.0f : 0.0f);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item.", "item.botania:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
