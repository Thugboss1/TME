// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.items.consumables;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.item.Item;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import thaumcraft.common.config.ConfigItems;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import thaumcraft.common.items.IThaumcraftItems;
import net.minecraft.item.ItemFood;

public class ItemZombieBrain extends ItemFood implements IThaumcraftItems
{
    public ItemZombieBrain() {
        super(4, 0.2f, true);
        this.func_185070_a(new PotionEffect(MobEffects.field_76438_s, 30, 0), 0.8f);
        this.func_77637_a(ConfigItems.TABTC);
        this.setRegistryName("brain");
        this.func_77655_b("brain");
        ConfigItems.ITEM_VARIANT_HOLDERS.add(this);
    }
    
    public void func_77849_c(final ItemStack stack, final World world, final EntityPlayer player) {
        if (!world.field_72995_K) {
            if (world.field_73012_v.nextFloat() < 0.1f) {
                ThaumcraftApi.internalMethods.addWarpToPlayer(player, 1, IPlayerWarp.EnumWarpType.NORMAL);
            }
            else {
                ThaumcraftApi.internalMethods.addWarpToPlayer(player, 1 + world.field_73012_v.nextInt(3), IPlayerWarp.EnumWarpType.TEMPORARY);
            }
        }
    }
    
    public Item getItem() {
        return (Item)this;
    }
    
    public String[] getVariantNames() {
        return new String[] { "normal" };
    }
    
    public int[] getVariantMeta() {
        return new int[] { 0 };
    }
    
    public ItemMeshDefinition getCustomMesh() {
        return null;
    }
    
    public ModelResourceLocation getCustomModelResourceLocation(final String variant) {
        return new ModelResourceLocation("thaumcraft:" + variant);
    }
}
