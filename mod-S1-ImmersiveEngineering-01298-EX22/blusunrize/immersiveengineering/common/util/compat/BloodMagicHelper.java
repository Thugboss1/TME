// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import blusunrize.immersiveengineering.common.items.ItemBullet;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.Config;

public class BloodMagicHelper extends IECompatModule
{
    @Override
    public void preInit() {
        BulletHandler.registerBullet("crystalwill", new ItemBullet.HomingBullet(Config.IEConfig.Tools.bulletDamage_Homing, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_crystalwill") }));
        BulletHandler.homingCartridges.add("crystalwill");
    }
    
    @Override
    public void registerRecipes() {
        final Item crystal = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("bloodmagic:item_demon_crystal"));
        if (crystal != null) {
            BlueprintCraftingRecipe.addRecipe("specialBullet", BulletHandler.getBulletStack("crystalwill"), new ItemStack((Item)IEContent.itemBullet, 1, 0), Items.field_151016_H, crystal);
        }
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
}
