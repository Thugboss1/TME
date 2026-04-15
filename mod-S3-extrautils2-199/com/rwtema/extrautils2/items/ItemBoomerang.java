// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.enchants.XUEnchantment;
import net.minecraft.enchantment.Enchantment;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import net.minecraft.potion.PotionEffect;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraft.potion.PotionUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.entity.EntityBoomerang;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.enchants.BoomerangEnchantment;
import com.rwtema.extrautils2.backend.XUItemFlat;

public class ItemBoomerang extends XUItemFlat
{
    public static final String TEXTURE_NAME = "boomerang";
    public static final String TEXTURE_NAME_EMPTY = "boomerang_missing";
    public static final BoomerangEnchantment EXPLODE;
    public static final BoomerangEnchantment SPEED;
    public static final BoomerangEnchantment FLAMING;
    public static final BoomerangEnchantment SHARPNESS;
    public static final BoomerangEnchantment DIGGING;
    
    public ItemBoomerang() {
        this.func_77625_d(1);
        this.func_77656_e(64);
    }
    
    public int func_77619_b() {
        return 1;
    }
    
    public boolean func_77616_k(@Nonnull final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        Textures.register("boomerang", "boomerang_missing");
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        if (!this.canThrowBoomerang((EntityPlayer)Minecraft.func_71410_x().field_71439_g, EntityBoomerang.boomerangOwnersClient)) {
            final InventoryPlayer inventory = Minecraft.func_71410_x().field_71439_g.field_71071_by;
            if (inventory.func_70445_o() == itemStack) {
                return "boomerang_missing";
            }
            for (int i = 0; i < inventory.func_70302_i_(); ++i) {
                if (inventory.func_70301_a(i) == itemStack) {
                    return "boomerang_missing";
                }
            }
        }
        return "boomerang";
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (!worldIn.field_72995_K) {
            if (!this.canThrowBoomerang(playerIn, EntityBoomerang.boomerangOwners)) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
            }
            final EntityBoomerang boomerang = new EntityBoomerang(worldIn, (EntityLivingBase)playerIn, itemStackIn.func_77946_l());
            final List<PotionEffect> potionEffects = PotionUtils.func_185189_a(itemStackIn);
            if (!potionEffects.isEmpty()) {
                CompatHelper112.damage(itemStackIn, 1, playerIn.func_70681_au());
                final int damage = itemStackIn.func_77952_i();
                if (damage >= this.func_77612_l()) {
                    itemStackIn.func_77964_b(0);
                    final NBTTagCompound nbt = itemStackIn.func_77978_p();
                    if (nbt != null) {
                        nbt.func_82580_o("Potion");
                        nbt.func_82580_o("CustomPotionEffects");
                        if (nbt.func_82582_d()) {
                            itemStackIn.func_77982_d((NBTTagCompound)null);
                        }
                    }
                }
                else {
                    itemStackIn.func_77964_b(damage);
                }
            }
            worldIn.func_72838_d((Entity)boomerang);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    public boolean canThrowBoomerang(final EntityPlayer playerIn, final WeakHashMap<Object, WeakReference<EntityBoomerang>> boomerangOwners) {
        if (playerIn != null && !playerIn.field_71075_bZ.field_75098_d) {
            final WeakReference<EntityBoomerang> reference = boomerangOwners.get(playerIn);
            if (reference != null) {
                final EntityBoomerang boomerang = reference.get();
                return boomerang == null || boomerang.field_70128_L;
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final List<PotionEffect> list = PotionUtils.func_185189_a(stack);
        if (!list.isEmpty()) {
            PotionUtils.func_185182_a(stack, (List)tooltip, 0.125f);
        }
    }
    
    static {
        EXPLODE = new BoomerangEnchantment("Kaboomerang", 3, Enchantment.Rarity.COMMON);
        SPEED = new BoomerangEnchantment("Zoomerang", 3, Enchantment.Rarity.COMMON);
        FLAMING = new BoomerangEnchantment("Burnerang", 1, Enchantment.Rarity.COMMON);
        SHARPNESS = new BoomerangEnchantment("Bladerang", 5, Enchantment.Rarity.COMMON);
        DIGGING = new BoomerangEnchantment("Boomereaperang", 1, Enchantment.Rarity.COMMON);
        XUEnchantment.makeMutuallyExclusive(ItemBoomerang.DIGGING, ItemBoomerang.EXPLODE);
    }
}
